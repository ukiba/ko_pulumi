package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object eventgrid:
  /**
   * The CA Certificate resource.
   * 
   * Uses Azure REST API version 2025-02-15. In version 2.x of the Azure Native provider, it used API version 2023-06-01-preview.
   * 
   * Other available API versions: 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def CaCertificate(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.eventgrid.CaCertificateArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.eventgrid.CaCertificateArgs.builder
    com.pulumi.azurenative.eventgrid.CaCertificate(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Channel info.
   * 
   * Uses Azure REST API version 2025-02-15. In version 2.x of the Azure Native provider, it used API version 2022-06-15.
   * 
   * Other available API versions: 2022-06-15, 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Channel(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.eventgrid.ChannelArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.eventgrid.ChannelArgs.builder
    com.pulumi.azurenative.eventgrid.Channel(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The Client resource.
   * 
   * Uses Azure REST API version 2025-02-15. In version 2.x of the Azure Native provider, it used API version 2023-06-01-preview.
   * 
   * Other available API versions: 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Client(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.eventgrid.ClientArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.eventgrid.ClientArgs.builder
    com.pulumi.azurenative.eventgrid.Client(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The Client group resource.
   * 
   * Uses Azure REST API version 2025-02-15. In version 2.x of the Azure Native provider, it used API version 2023-06-01-preview.
   * 
   * Other available API versions: 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ClientGroup(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.eventgrid.ClientGroupArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.eventgrid.ClientGroupArgs.builder
    com.pulumi.azurenative.eventgrid.ClientGroup(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * EventGrid Domain.
   * 
   * Uses Azure REST API version 2025-02-15. In version 2.x of the Azure Native provider, it used API version 2022-06-15.
   * 
   * Other available API versions: 2022-06-15, 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Domain(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.eventgrid.DomainArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.eventgrid.DomainArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.eventgrid.Domain(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Event Subscription.
   * 
   * Uses Azure REST API version 2025-02-15. In version 2.x of the Azure Native provider, it used API version 2022-06-15.
   * 
   * Other available API versions: 2022-06-15, 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def DomainEventSubscription(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.eventgrid.DomainEventSubscriptionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.eventgrid.DomainEventSubscriptionArgs.builder
    com.pulumi.azurenative.eventgrid.DomainEventSubscription(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Domain Topic.
   * 
   * Uses Azure REST API version 2025-02-15. In version 2.x of the Azure Native provider, it used API version 2022-06-15.
   * 
   * Other available API versions: 2022-06-15, 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def DomainTopic(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.eventgrid.DomainTopicArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.eventgrid.DomainTopicArgs.builder
    com.pulumi.azurenative.eventgrid.DomainTopic(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Event Subscription.
   * 
   * Uses Azure REST API version 2025-02-15. In version 2.x of the Azure Native provider, it used API version 2022-06-15.
   * 
   * Other available API versions: 2022-06-15, 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def DomainTopicEventSubscription(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.eventgrid.DomainTopicEventSubscriptionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.eventgrid.DomainTopicEventSubscriptionArgs.builder
    com.pulumi.azurenative.eventgrid.DomainTopicEventSubscription(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Event Subscription.
   * 
   * Uses Azure REST API version 2025-02-15. In version 2.x of the Azure Native provider, it used API version 2022-06-15.
   * 
   * Other available API versions: 2022-06-15, 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def EventSubscription(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.eventgrid.EventSubscriptionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.eventgrid.EventSubscriptionArgs.builder
    com.pulumi.azurenative.eventgrid.EventSubscription(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object EventgridFunctions:
    /**
     * Get properties of a CA certificate.
     * 
     * Uses Azure REST API version 2025-02-15.
     * 
     * Other available API versions: 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getCaCertificate(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.GetCaCertificateArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.eventgrid.outputs.GetCaCertificateResult] =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.GetCaCertificateArgs.builder
      com.pulumi.azurenative.eventgrid.EventgridFunctions.getCaCertificate(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get properties of a CA certificate.
     * 
     * Uses Azure REST API version 2025-02-15.
     * 
     * Other available API versions: 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getCaCertificatePlain(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.GetCaCertificatePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.eventgrid.outputs.GetCaCertificateResult] =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.GetCaCertificatePlainArgs.builder
      com.pulumi.azurenative.eventgrid.EventgridFunctions.getCaCertificatePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get properties of a channel.
     * 
     * Uses Azure REST API version 2025-02-15.
     * 
     * Other available API versions: 2022-06-15, 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getChannel(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.GetChannelArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.eventgrid.outputs.GetChannelResult] =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.GetChannelArgs.builder
      com.pulumi.azurenative.eventgrid.EventgridFunctions.getChannel(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get properties of a channel.
     * 
     * Uses Azure REST API version 2025-02-15.
     * 
     * Other available API versions: 2022-06-15, 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getChannelPlain(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.GetChannelPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.eventgrid.outputs.GetChannelResult] =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.GetChannelPlainArgs.builder
      com.pulumi.azurenative.eventgrid.EventgridFunctions.getChannelPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the full endpoint URL of a partner destination channel.
     * 
     * Uses Azure REST API version 2025-02-15.
     * 
     * Other available API versions: 2022-06-15, 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getChannelFullUrl(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.GetChannelFullUrlArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.eventgrid.outputs.GetChannelFullUrlResult] =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.GetChannelFullUrlArgs.builder
      com.pulumi.azurenative.eventgrid.EventgridFunctions.getChannelFullUrl(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the full endpoint URL of a partner destination channel.
     * 
     * Uses Azure REST API version 2025-02-15.
     * 
     * Other available API versions: 2022-06-15, 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getChannelFullUrlPlain(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.GetChannelFullUrlPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.eventgrid.outputs.GetChannelFullUrlResult] =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.GetChannelFullUrlPlainArgs.builder
      com.pulumi.azurenative.eventgrid.EventgridFunctions.getChannelFullUrlPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get properties of a client.
     * 
     * Uses Azure REST API version 2025-02-15.
     * 
     * Other available API versions: 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getClient(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.GetClientArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.eventgrid.outputs.GetClientResult] =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.GetClientArgs.builder
      com.pulumi.azurenative.eventgrid.EventgridFunctions.getClient(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get properties of a client.
     * 
     * Uses Azure REST API version 2025-02-15.
     * 
     * Other available API versions: 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getClientPlain(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.GetClientPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.eventgrid.outputs.GetClientResult] =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.GetClientPlainArgs.builder
      com.pulumi.azurenative.eventgrid.EventgridFunctions.getClientPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get properties of a client group.
     * 
     * Uses Azure REST API version 2025-02-15.
     * 
     * Other available API versions: 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getClientGroup(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.GetClientGroupArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.eventgrid.outputs.GetClientGroupResult] =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.GetClientGroupArgs.builder
      com.pulumi.azurenative.eventgrid.EventgridFunctions.getClientGroup(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get properties of a client group.
     * 
     * Uses Azure REST API version 2025-02-15.
     * 
     * Other available API versions: 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getClientGroupPlain(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.GetClientGroupPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.eventgrid.outputs.GetClientGroupResult] =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.GetClientGroupPlainArgs.builder
      com.pulumi.azurenative.eventgrid.EventgridFunctions.getClientGroupPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get properties of a domain.
     * 
     * Uses Azure REST API version 2025-02-15.
     * 
     * Other available API versions: 2022-06-15, 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDomain(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.GetDomainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.eventgrid.outputs.GetDomainResult] =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.GetDomainArgs.builder
      com.pulumi.azurenative.eventgrid.EventgridFunctions.getDomain(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get properties of a domain.
     * 
     * Uses Azure REST API version 2025-02-15.
     * 
     * Other available API versions: 2022-06-15, 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDomainPlain(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.GetDomainPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.eventgrid.outputs.GetDomainResult] =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.GetDomainPlainArgs.builder
      com.pulumi.azurenative.eventgrid.EventgridFunctions.getDomainPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get properties of an event subscription of a domain.
     * 
     * Uses Azure REST API version 2025-02-15.
     * 
     * Other available API versions: 2022-06-15, 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDomainEventSubscription(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.GetDomainEventSubscriptionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.eventgrid.outputs.GetDomainEventSubscriptionResult] =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.GetDomainEventSubscriptionArgs.builder
      com.pulumi.azurenative.eventgrid.EventgridFunctions.getDomainEventSubscription(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get properties of an event subscription of a domain.
     * 
     * Uses Azure REST API version 2025-02-15.
     * 
     * Other available API versions: 2022-06-15, 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDomainEventSubscriptionPlain(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.GetDomainEventSubscriptionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.eventgrid.outputs.GetDomainEventSubscriptionResult] =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.GetDomainEventSubscriptionPlainArgs.builder
      com.pulumi.azurenative.eventgrid.EventgridFunctions.getDomainEventSubscriptionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get all delivery attributes for an event subscription for domain.
     * 
     * Uses Azure REST API version 2025-02-15.
     * 
     * Other available API versions: 2022-06-15, 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDomainEventSubscriptionDeliveryAttributes(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.GetDomainEventSubscriptionDeliveryAttributesArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.eventgrid.outputs.GetDomainEventSubscriptionDeliveryAttributesResult] =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.GetDomainEventSubscriptionDeliveryAttributesArgs.builder
      com.pulumi.azurenative.eventgrid.EventgridFunctions.getDomainEventSubscriptionDeliveryAttributes(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get all delivery attributes for an event subscription for domain.
     * 
     * Uses Azure REST API version 2025-02-15.
     * 
     * Other available API versions: 2022-06-15, 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDomainEventSubscriptionDeliveryAttributesPlain(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.GetDomainEventSubscriptionDeliveryAttributesPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.eventgrid.outputs.GetDomainEventSubscriptionDeliveryAttributesResult] =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.GetDomainEventSubscriptionDeliveryAttributesPlainArgs.builder
      com.pulumi.azurenative.eventgrid.EventgridFunctions.getDomainEventSubscriptionDeliveryAttributesPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the full endpoint URL for an event subscription for domain.
     * 
     * Uses Azure REST API version 2025-02-15.
     * 
     * Other available API versions: 2022-06-15, 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDomainEventSubscriptionFullUrl(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.GetDomainEventSubscriptionFullUrlArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.eventgrid.outputs.GetDomainEventSubscriptionFullUrlResult] =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.GetDomainEventSubscriptionFullUrlArgs.builder
      com.pulumi.azurenative.eventgrid.EventgridFunctions.getDomainEventSubscriptionFullUrl(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the full endpoint URL for an event subscription for domain.
     * 
     * Uses Azure REST API version 2025-02-15.
     * 
     * Other available API versions: 2022-06-15, 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDomainEventSubscriptionFullUrlPlain(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.GetDomainEventSubscriptionFullUrlPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.eventgrid.outputs.GetDomainEventSubscriptionFullUrlResult] =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.GetDomainEventSubscriptionFullUrlPlainArgs.builder
      com.pulumi.azurenative.eventgrid.EventgridFunctions.getDomainEventSubscriptionFullUrlPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get properties of a domain topic.
     * 
     * Uses Azure REST API version 2025-02-15.
     * 
     * Other available API versions: 2022-06-15, 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDomainTopic(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.GetDomainTopicArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.eventgrid.outputs.GetDomainTopicResult] =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.GetDomainTopicArgs.builder
      com.pulumi.azurenative.eventgrid.EventgridFunctions.getDomainTopic(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get properties of a domain topic.
     * 
     * Uses Azure REST API version 2025-02-15.
     * 
     * Other available API versions: 2022-06-15, 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDomainTopicPlain(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.GetDomainTopicPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.eventgrid.outputs.GetDomainTopicResult] =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.GetDomainTopicPlainArgs.builder
      com.pulumi.azurenative.eventgrid.EventgridFunctions.getDomainTopicPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get properties of a nested event subscription for a domain topic.
     * 
     * Uses Azure REST API version 2025-02-15.
     * 
     * Other available API versions: 2022-06-15, 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDomainTopicEventSubscription(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.GetDomainTopicEventSubscriptionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.eventgrid.outputs.GetDomainTopicEventSubscriptionResult] =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.GetDomainTopicEventSubscriptionArgs.builder
      com.pulumi.azurenative.eventgrid.EventgridFunctions.getDomainTopicEventSubscription(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get properties of a nested event subscription for a domain topic.
     * 
     * Uses Azure REST API version 2025-02-15.
     * 
     * Other available API versions: 2022-06-15, 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDomainTopicEventSubscriptionPlain(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.GetDomainTopicEventSubscriptionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.eventgrid.outputs.GetDomainTopicEventSubscriptionResult] =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.GetDomainTopicEventSubscriptionPlainArgs.builder
      com.pulumi.azurenative.eventgrid.EventgridFunctions.getDomainTopicEventSubscriptionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get all delivery attributes for an event subscription for domain topic.
     * 
     * Uses Azure REST API version 2025-02-15.
     * 
     * Other available API versions: 2022-06-15, 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDomainTopicEventSubscriptionDeliveryAttributes(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.GetDomainTopicEventSubscriptionDeliveryAttributesArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.eventgrid.outputs.GetDomainTopicEventSubscriptionDeliveryAttributesResult] =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.GetDomainTopicEventSubscriptionDeliveryAttributesArgs.builder
      com.pulumi.azurenative.eventgrid.EventgridFunctions.getDomainTopicEventSubscriptionDeliveryAttributes(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get all delivery attributes for an event subscription for domain topic.
     * 
     * Uses Azure REST API version 2025-02-15.
     * 
     * Other available API versions: 2022-06-15, 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDomainTopicEventSubscriptionDeliveryAttributesPlain(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.GetDomainTopicEventSubscriptionDeliveryAttributesPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.eventgrid.outputs.GetDomainTopicEventSubscriptionDeliveryAttributesResult] =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.GetDomainTopicEventSubscriptionDeliveryAttributesPlainArgs.builder
      com.pulumi.azurenative.eventgrid.EventgridFunctions.getDomainTopicEventSubscriptionDeliveryAttributesPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the full endpoint URL for a nested event subscription for domain topic.
     * 
     * Uses Azure REST API version 2025-02-15.
     * 
     * Other available API versions: 2022-06-15, 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDomainTopicEventSubscriptionFullUrl(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.GetDomainTopicEventSubscriptionFullUrlArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.eventgrid.outputs.GetDomainTopicEventSubscriptionFullUrlResult] =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.GetDomainTopicEventSubscriptionFullUrlArgs.builder
      com.pulumi.azurenative.eventgrid.EventgridFunctions.getDomainTopicEventSubscriptionFullUrl(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the full endpoint URL for a nested event subscription for domain topic.
     * 
     * Uses Azure REST API version 2025-02-15.
     * 
     * Other available API versions: 2022-06-15, 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDomainTopicEventSubscriptionFullUrlPlain(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.GetDomainTopicEventSubscriptionFullUrlPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.eventgrid.outputs.GetDomainTopicEventSubscriptionFullUrlResult] =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.GetDomainTopicEventSubscriptionFullUrlPlainArgs.builder
      com.pulumi.azurenative.eventgrid.EventgridFunctions.getDomainTopicEventSubscriptionFullUrlPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get properties of an event subscription.
     * 
     * Uses Azure REST API version 2025-02-15.
     * 
     * Other available API versions: 2022-06-15, 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getEventSubscription(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.GetEventSubscriptionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.eventgrid.outputs.GetEventSubscriptionResult] =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.GetEventSubscriptionArgs.builder
      com.pulumi.azurenative.eventgrid.EventgridFunctions.getEventSubscription(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get properties of an event subscription.
     * 
     * Uses Azure REST API version 2025-02-15.
     * 
     * Other available API versions: 2022-06-15, 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getEventSubscriptionPlain(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.GetEventSubscriptionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.eventgrid.outputs.GetEventSubscriptionResult] =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.GetEventSubscriptionPlainArgs.builder
      com.pulumi.azurenative.eventgrid.EventgridFunctions.getEventSubscriptionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get all delivery attributes for an event subscription.
     * 
     * Uses Azure REST API version 2025-02-15.
     * 
     * Other available API versions: 2022-06-15, 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getEventSubscriptionDeliveryAttributes(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.GetEventSubscriptionDeliveryAttributesArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.eventgrid.outputs.GetEventSubscriptionDeliveryAttributesResult] =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.GetEventSubscriptionDeliveryAttributesArgs.builder
      com.pulumi.azurenative.eventgrid.EventgridFunctions.getEventSubscriptionDeliveryAttributes(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get all delivery attributes for an event subscription.
     * 
     * Uses Azure REST API version 2025-02-15.
     * 
     * Other available API versions: 2022-06-15, 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getEventSubscriptionDeliveryAttributesPlain(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.GetEventSubscriptionDeliveryAttributesPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.eventgrid.outputs.GetEventSubscriptionDeliveryAttributesResult] =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.GetEventSubscriptionDeliveryAttributesPlainArgs.builder
      com.pulumi.azurenative.eventgrid.EventgridFunctions.getEventSubscriptionDeliveryAttributesPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the full endpoint URL for an event subscription.
     * 
     * Uses Azure REST API version 2025-02-15.
     * 
     * Other available API versions: 2022-06-15, 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getEventSubscriptionFullUrl(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.GetEventSubscriptionFullUrlArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.eventgrid.outputs.GetEventSubscriptionFullUrlResult] =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.GetEventSubscriptionFullUrlArgs.builder
      com.pulumi.azurenative.eventgrid.EventgridFunctions.getEventSubscriptionFullUrl(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the full endpoint URL for an event subscription.
     * 
     * Uses Azure REST API version 2025-02-15.
     * 
     * Other available API versions: 2022-06-15, 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getEventSubscriptionFullUrlPlain(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.GetEventSubscriptionFullUrlPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.eventgrid.outputs.GetEventSubscriptionFullUrlResult] =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.GetEventSubscriptionFullUrlPlainArgs.builder
      com.pulumi.azurenative.eventgrid.EventgridFunctions.getEventSubscriptionFullUrlPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get properties of a namespace.
     * 
     * Uses Azure REST API version 2025-02-15.
     * 
     * Other available API versions: 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNamespace(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.GetNamespaceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.eventgrid.outputs.GetNamespaceResult] =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.GetNamespaceArgs.builder
      com.pulumi.azurenative.eventgrid.EventgridFunctions.getNamespace(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get properties of a namespace.
     * 
     * Uses Azure REST API version 2025-02-15.
     * 
     * Other available API versions: 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNamespacePlain(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.GetNamespacePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.eventgrid.outputs.GetNamespaceResult] =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.GetNamespacePlainArgs.builder
      com.pulumi.azurenative.eventgrid.EventgridFunctions.getNamespacePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get properties of a namespace topic.
     * 
     * Uses Azure REST API version 2025-02-15.
     * 
     * Other available API versions: 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNamespaceTopic(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.GetNamespaceTopicArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.eventgrid.outputs.GetNamespaceTopicResult] =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.GetNamespaceTopicArgs.builder
      com.pulumi.azurenative.eventgrid.EventgridFunctions.getNamespaceTopic(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get properties of a namespace topic.
     * 
     * Uses Azure REST API version 2025-02-15.
     * 
     * Other available API versions: 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNamespaceTopicPlain(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.GetNamespaceTopicPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.eventgrid.outputs.GetNamespaceTopicResult] =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.GetNamespaceTopicPlainArgs.builder
      com.pulumi.azurenative.eventgrid.EventgridFunctions.getNamespaceTopicPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get properties of an event subscription of a namespace topic.
     * 
     * Uses Azure REST API version 2025-02-15.
     * 
     * Other available API versions: 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNamespaceTopicEventSubscription(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.GetNamespaceTopicEventSubscriptionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.eventgrid.outputs.GetNamespaceTopicEventSubscriptionResult] =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.GetNamespaceTopicEventSubscriptionArgs.builder
      com.pulumi.azurenative.eventgrid.EventgridFunctions.getNamespaceTopicEventSubscription(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get properties of an event subscription of a namespace topic.
     * 
     * Uses Azure REST API version 2025-02-15.
     * 
     * Other available API versions: 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNamespaceTopicEventSubscriptionPlain(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.GetNamespaceTopicEventSubscriptionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.eventgrid.outputs.GetNamespaceTopicEventSubscriptionResult] =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.GetNamespaceTopicEventSubscriptionPlainArgs.builder
      com.pulumi.azurenative.eventgrid.EventgridFunctions.getNamespaceTopicEventSubscriptionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get all delivery attributes for an event subscription of a namespace topic.
     * 
     * Uses Azure REST API version 2025-02-15.
     * 
     * Other available API versions: 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNamespaceTopicEventSubscriptionDeliveryAttributes(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.GetNamespaceTopicEventSubscriptionDeliveryAttributesArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.eventgrid.outputs.GetNamespaceTopicEventSubscriptionDeliveryAttributesResult] =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.GetNamespaceTopicEventSubscriptionDeliveryAttributesArgs.builder
      com.pulumi.azurenative.eventgrid.EventgridFunctions.getNamespaceTopicEventSubscriptionDeliveryAttributes(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get all delivery attributes for an event subscription of a namespace topic.
     * 
     * Uses Azure REST API version 2025-02-15.
     * 
     * Other available API versions: 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNamespaceTopicEventSubscriptionDeliveryAttributesPlain(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.GetNamespaceTopicEventSubscriptionDeliveryAttributesPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.eventgrid.outputs.GetNamespaceTopicEventSubscriptionDeliveryAttributesResult] =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.GetNamespaceTopicEventSubscriptionDeliveryAttributesPlainArgs.builder
      com.pulumi.azurenative.eventgrid.EventgridFunctions.getNamespaceTopicEventSubscriptionDeliveryAttributesPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the full endpoint URL for an event subscription of a namespace topic.
     * 
     * Uses Azure REST API version 2025-02-15.
     * 
     * Other available API versions: 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNamespaceTopicEventSubscriptionFullUrl(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.GetNamespaceTopicEventSubscriptionFullUrlArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.eventgrid.outputs.GetNamespaceTopicEventSubscriptionFullUrlResult] =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.GetNamespaceTopicEventSubscriptionFullUrlArgs.builder
      com.pulumi.azurenative.eventgrid.EventgridFunctions.getNamespaceTopicEventSubscriptionFullUrl(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the full endpoint URL for an event subscription of a namespace topic.
     * 
     * Uses Azure REST API version 2025-02-15.
     * 
     * Other available API versions: 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNamespaceTopicEventSubscriptionFullUrlPlain(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.GetNamespaceTopicEventSubscriptionFullUrlPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.eventgrid.outputs.GetNamespaceTopicEventSubscriptionFullUrlResult] =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.GetNamespaceTopicEventSubscriptionFullUrlPlainArgs.builder
      com.pulumi.azurenative.eventgrid.EventgridFunctions.getNamespaceTopicEventSubscriptionFullUrlPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get properties of a partner configuration.
     * 
     * Uses Azure REST API version 2025-02-15.
     * 
     * Other available API versions: 2022-06-15, 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPartnerConfiguration(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.GetPartnerConfigurationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.eventgrid.outputs.GetPartnerConfigurationResult] =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.GetPartnerConfigurationArgs.builder
      com.pulumi.azurenative.eventgrid.EventgridFunctions.getPartnerConfiguration(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get properties of a partner configuration.
     * 
     * Uses Azure REST API version 2025-02-15.
     * 
     * Other available API versions: 2022-06-15, 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPartnerConfigurationPlain(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.GetPartnerConfigurationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.eventgrid.outputs.GetPartnerConfigurationResult] =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.GetPartnerConfigurationPlainArgs.builder
      com.pulumi.azurenative.eventgrid.EventgridFunctions.getPartnerConfigurationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get properties of a partner destination.
     * 
     * Uses Azure REST API version 2024-12-15-preview.
     * 
     * Other available API versions: 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPartnerDestination(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.GetPartnerDestinationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.eventgrid.outputs.GetPartnerDestinationResult] =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.GetPartnerDestinationArgs.builder
      com.pulumi.azurenative.eventgrid.EventgridFunctions.getPartnerDestination(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get properties of a partner destination.
     * 
     * Uses Azure REST API version 2024-12-15-preview.
     * 
     * Other available API versions: 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPartnerDestinationPlain(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.GetPartnerDestinationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.eventgrid.outputs.GetPartnerDestinationResult] =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.GetPartnerDestinationPlainArgs.builder
      com.pulumi.azurenative.eventgrid.EventgridFunctions.getPartnerDestinationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get properties of a partner namespace.
     * 
     * Uses Azure REST API version 2025-02-15.
     * 
     * Other available API versions: 2022-06-15, 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPartnerNamespace(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.GetPartnerNamespaceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.eventgrid.outputs.GetPartnerNamespaceResult] =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.GetPartnerNamespaceArgs.builder
      com.pulumi.azurenative.eventgrid.EventgridFunctions.getPartnerNamespace(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get properties of a partner namespace.
     * 
     * Uses Azure REST API version 2025-02-15.
     * 
     * Other available API versions: 2022-06-15, 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPartnerNamespacePlain(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.GetPartnerNamespacePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.eventgrid.outputs.GetPartnerNamespaceResult] =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.GetPartnerNamespacePlainArgs.builder
      com.pulumi.azurenative.eventgrid.EventgridFunctions.getPartnerNamespacePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a partner registration with the specified parameters.
     * 
     * Uses Azure REST API version 2025-02-15.
     * 
     * Other available API versions: 2022-06-15, 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPartnerRegistration(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.GetPartnerRegistrationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.eventgrid.outputs.GetPartnerRegistrationResult] =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.GetPartnerRegistrationArgs.builder
      com.pulumi.azurenative.eventgrid.EventgridFunctions.getPartnerRegistration(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a partner registration with the specified parameters.
     * 
     * Uses Azure REST API version 2025-02-15.
     * 
     * Other available API versions: 2022-06-15, 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPartnerRegistrationPlain(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.GetPartnerRegistrationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.eventgrid.outputs.GetPartnerRegistrationResult] =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.GetPartnerRegistrationPlainArgs.builder
      com.pulumi.azurenative.eventgrid.EventgridFunctions.getPartnerRegistrationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get properties of a partner topic.
     * 
     * Uses Azure REST API version 2025-02-15.
     * 
     * Other available API versions: 2022-06-15, 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPartnerTopic(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.GetPartnerTopicArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.eventgrid.outputs.GetPartnerTopicResult] =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.GetPartnerTopicArgs.builder
      com.pulumi.azurenative.eventgrid.EventgridFunctions.getPartnerTopic(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get properties of a partner topic.
     * 
     * Uses Azure REST API version 2025-02-15.
     * 
     * Other available API versions: 2022-06-15, 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPartnerTopicPlain(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.GetPartnerTopicPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.eventgrid.outputs.GetPartnerTopicResult] =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.GetPartnerTopicPlainArgs.builder
      com.pulumi.azurenative.eventgrid.EventgridFunctions.getPartnerTopicPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get properties of an event subscription of a partner topic.
     * 
     * Uses Azure REST API version 2025-02-15.
     * 
     * Other available API versions: 2022-06-15, 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPartnerTopicEventSubscription(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.GetPartnerTopicEventSubscriptionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.eventgrid.outputs.GetPartnerTopicEventSubscriptionResult] =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.GetPartnerTopicEventSubscriptionArgs.builder
      com.pulumi.azurenative.eventgrid.EventgridFunctions.getPartnerTopicEventSubscription(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get properties of an event subscription of a partner topic.
     * 
     * Uses Azure REST API version 2025-02-15.
     * 
     * Other available API versions: 2022-06-15, 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPartnerTopicEventSubscriptionPlain(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.GetPartnerTopicEventSubscriptionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.eventgrid.outputs.GetPartnerTopicEventSubscriptionResult] =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.GetPartnerTopicEventSubscriptionPlainArgs.builder
      com.pulumi.azurenative.eventgrid.EventgridFunctions.getPartnerTopicEventSubscriptionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get all delivery attributes for an event subscription of a partner topic.
     * 
     * Uses Azure REST API version 2025-02-15.
     * 
     * Other available API versions: 2022-06-15, 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPartnerTopicEventSubscriptionDeliveryAttributes(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.GetPartnerTopicEventSubscriptionDeliveryAttributesArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.eventgrid.outputs.GetPartnerTopicEventSubscriptionDeliveryAttributesResult] =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.GetPartnerTopicEventSubscriptionDeliveryAttributesArgs.builder
      com.pulumi.azurenative.eventgrid.EventgridFunctions.getPartnerTopicEventSubscriptionDeliveryAttributes(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get all delivery attributes for an event subscription of a partner topic.
     * 
     * Uses Azure REST API version 2025-02-15.
     * 
     * Other available API versions: 2022-06-15, 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPartnerTopicEventSubscriptionDeliveryAttributesPlain(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.GetPartnerTopicEventSubscriptionDeliveryAttributesPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.eventgrid.outputs.GetPartnerTopicEventSubscriptionDeliveryAttributesResult] =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.GetPartnerTopicEventSubscriptionDeliveryAttributesPlainArgs.builder
      com.pulumi.azurenative.eventgrid.EventgridFunctions.getPartnerTopicEventSubscriptionDeliveryAttributesPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the full endpoint URL for an event subscription of a partner topic.
     * 
     * Uses Azure REST API version 2025-02-15.
     * 
     * Other available API versions: 2022-06-15, 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPartnerTopicEventSubscriptionFullUrl(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.GetPartnerTopicEventSubscriptionFullUrlArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.eventgrid.outputs.GetPartnerTopicEventSubscriptionFullUrlResult] =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.GetPartnerTopicEventSubscriptionFullUrlArgs.builder
      com.pulumi.azurenative.eventgrid.EventgridFunctions.getPartnerTopicEventSubscriptionFullUrl(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the full endpoint URL for an event subscription of a partner topic.
     * 
     * Uses Azure REST API version 2025-02-15.
     * 
     * Other available API versions: 2022-06-15, 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPartnerTopicEventSubscriptionFullUrlPlain(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.GetPartnerTopicEventSubscriptionFullUrlPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.eventgrid.outputs.GetPartnerTopicEventSubscriptionFullUrlResult] =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.GetPartnerTopicEventSubscriptionFullUrlPlainArgs.builder
      com.pulumi.azurenative.eventgrid.EventgridFunctions.getPartnerTopicEventSubscriptionFullUrlPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get properties of a permission binding.
     * 
     * Uses Azure REST API version 2025-02-15.
     * 
     * Other available API versions: 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPermissionBinding(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.GetPermissionBindingArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.eventgrid.outputs.GetPermissionBindingResult] =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.GetPermissionBindingArgs.builder
      com.pulumi.azurenative.eventgrid.EventgridFunctions.getPermissionBinding(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get properties of a permission binding.
     * 
     * Uses Azure REST API version 2025-02-15.
     * 
     * Other available API versions: 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPermissionBindingPlain(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.GetPermissionBindingPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.eventgrid.outputs.GetPermissionBindingResult] =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.GetPermissionBindingPlainArgs.builder
      com.pulumi.azurenative.eventgrid.EventgridFunctions.getPermissionBindingPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a specific private endpoint connection under a topic, domain, or partner namespace or namespace.
     * 
     * Uses Azure REST API version 2025-02-15.
     * 
     * Other available API versions: 2022-06-15, 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPrivateEndpointConnection(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.GetPrivateEndpointConnectionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.eventgrid.outputs.GetPrivateEndpointConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.GetPrivateEndpointConnectionArgs.builder
      com.pulumi.azurenative.eventgrid.EventgridFunctions.getPrivateEndpointConnection(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a specific private endpoint connection under a topic, domain, or partner namespace or namespace.
     * 
     * Uses Azure REST API version 2025-02-15.
     * 
     * Other available API versions: 2022-06-15, 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPrivateEndpointConnectionPlain(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.GetPrivateEndpointConnectionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.eventgrid.outputs.GetPrivateEndpointConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.GetPrivateEndpointConnectionPlainArgs.builder
      com.pulumi.azurenative.eventgrid.EventgridFunctions.getPrivateEndpointConnectionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get properties of a system topic.
     * 
     * Uses Azure REST API version 2025-02-15.
     * 
     * Other available API versions: 2022-06-15, 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSystemTopic(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.GetSystemTopicArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.eventgrid.outputs.GetSystemTopicResult] =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.GetSystemTopicArgs.builder
      com.pulumi.azurenative.eventgrid.EventgridFunctions.getSystemTopic(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get properties of a system topic.
     * 
     * Uses Azure REST API version 2025-02-15.
     * 
     * Other available API versions: 2022-06-15, 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSystemTopicPlain(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.GetSystemTopicPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.eventgrid.outputs.GetSystemTopicResult] =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.GetSystemTopicPlainArgs.builder
      com.pulumi.azurenative.eventgrid.EventgridFunctions.getSystemTopicPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get an event subscription.
     * 
     * Uses Azure REST API version 2025-02-15.
     * 
     * Other available API versions: 2022-06-15, 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSystemTopicEventSubscription(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.GetSystemTopicEventSubscriptionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.eventgrid.outputs.GetSystemTopicEventSubscriptionResult] =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.GetSystemTopicEventSubscriptionArgs.builder
      com.pulumi.azurenative.eventgrid.EventgridFunctions.getSystemTopicEventSubscription(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get an event subscription.
     * 
     * Uses Azure REST API version 2025-02-15.
     * 
     * Other available API versions: 2022-06-15, 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSystemTopicEventSubscriptionPlain(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.GetSystemTopicEventSubscriptionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.eventgrid.outputs.GetSystemTopicEventSubscriptionResult] =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.GetSystemTopicEventSubscriptionPlainArgs.builder
      com.pulumi.azurenative.eventgrid.EventgridFunctions.getSystemTopicEventSubscriptionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get all delivery attributes for an event subscription.
     * 
     * Uses Azure REST API version 2025-02-15.
     * 
     * Other available API versions: 2022-06-15, 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSystemTopicEventSubscriptionDeliveryAttributes(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.GetSystemTopicEventSubscriptionDeliveryAttributesArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.eventgrid.outputs.GetSystemTopicEventSubscriptionDeliveryAttributesResult] =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.GetSystemTopicEventSubscriptionDeliveryAttributesArgs.builder
      com.pulumi.azurenative.eventgrid.EventgridFunctions.getSystemTopicEventSubscriptionDeliveryAttributes(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get all delivery attributes for an event subscription.
     * 
     * Uses Azure REST API version 2025-02-15.
     * 
     * Other available API versions: 2022-06-15, 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSystemTopicEventSubscriptionDeliveryAttributesPlain(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.GetSystemTopicEventSubscriptionDeliveryAttributesPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.eventgrid.outputs.GetSystemTopicEventSubscriptionDeliveryAttributesResult] =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.GetSystemTopicEventSubscriptionDeliveryAttributesPlainArgs.builder
      com.pulumi.azurenative.eventgrid.EventgridFunctions.getSystemTopicEventSubscriptionDeliveryAttributesPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the full endpoint URL for an event subscription of a system topic.
     * 
     * Uses Azure REST API version 2025-02-15.
     * 
     * Other available API versions: 2022-06-15, 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSystemTopicEventSubscriptionFullUrl(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.GetSystemTopicEventSubscriptionFullUrlArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.eventgrid.outputs.GetSystemTopicEventSubscriptionFullUrlResult] =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.GetSystemTopicEventSubscriptionFullUrlArgs.builder
      com.pulumi.azurenative.eventgrid.EventgridFunctions.getSystemTopicEventSubscriptionFullUrl(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the full endpoint URL for an event subscription of a system topic.
     * 
     * Uses Azure REST API version 2025-02-15.
     * 
     * Other available API versions: 2022-06-15, 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSystemTopicEventSubscriptionFullUrlPlain(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.GetSystemTopicEventSubscriptionFullUrlPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.eventgrid.outputs.GetSystemTopicEventSubscriptionFullUrlResult] =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.GetSystemTopicEventSubscriptionFullUrlPlainArgs.builder
      com.pulumi.azurenative.eventgrid.EventgridFunctions.getSystemTopicEventSubscriptionFullUrlPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get properties of a topic.
     * 
     * Uses Azure REST API version 2025-02-15.
     * 
     * Other available API versions: 2022-06-15, 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getTopic(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.GetTopicArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.eventgrid.outputs.GetTopicResult] =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.GetTopicArgs.builder
      com.pulumi.azurenative.eventgrid.EventgridFunctions.getTopic(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get properties of a topic.
     * 
     * Uses Azure REST API version 2025-02-15.
     * 
     * Other available API versions: 2022-06-15, 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getTopicPlain(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.GetTopicPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.eventgrid.outputs.GetTopicResult] =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.GetTopicPlainArgs.builder
      com.pulumi.azurenative.eventgrid.EventgridFunctions.getTopicPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get properties of an event subscription of a topic.
     * 
     * Uses Azure REST API version 2025-02-15.
     * 
     * Other available API versions: 2022-06-15, 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getTopicEventSubscription(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.GetTopicEventSubscriptionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.eventgrid.outputs.GetTopicEventSubscriptionResult] =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.GetTopicEventSubscriptionArgs.builder
      com.pulumi.azurenative.eventgrid.EventgridFunctions.getTopicEventSubscription(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get properties of an event subscription of a topic.
     * 
     * Uses Azure REST API version 2025-02-15.
     * 
     * Other available API versions: 2022-06-15, 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getTopicEventSubscriptionPlain(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.GetTopicEventSubscriptionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.eventgrid.outputs.GetTopicEventSubscriptionResult] =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.GetTopicEventSubscriptionPlainArgs.builder
      com.pulumi.azurenative.eventgrid.EventgridFunctions.getTopicEventSubscriptionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get all delivery attributes for an event subscription for topic.
     * 
     * Uses Azure REST API version 2025-02-15.
     * 
     * Other available API versions: 2022-06-15, 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getTopicEventSubscriptionDeliveryAttributes(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.GetTopicEventSubscriptionDeliveryAttributesArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.eventgrid.outputs.GetTopicEventSubscriptionDeliveryAttributesResult] =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.GetTopicEventSubscriptionDeliveryAttributesArgs.builder
      com.pulumi.azurenative.eventgrid.EventgridFunctions.getTopicEventSubscriptionDeliveryAttributes(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get all delivery attributes for an event subscription for topic.
     * 
     * Uses Azure REST API version 2025-02-15.
     * 
     * Other available API versions: 2022-06-15, 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getTopicEventSubscriptionDeliveryAttributesPlain(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.GetTopicEventSubscriptionDeliveryAttributesPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.eventgrid.outputs.GetTopicEventSubscriptionDeliveryAttributesResult] =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.GetTopicEventSubscriptionDeliveryAttributesPlainArgs.builder
      com.pulumi.azurenative.eventgrid.EventgridFunctions.getTopicEventSubscriptionDeliveryAttributesPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the full endpoint URL for an event subscription for topic.
     * 
     * Uses Azure REST API version 2025-02-15.
     * 
     * Other available API versions: 2022-06-15, 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getTopicEventSubscriptionFullUrl(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.GetTopicEventSubscriptionFullUrlArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.eventgrid.outputs.GetTopicEventSubscriptionFullUrlResult] =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.GetTopicEventSubscriptionFullUrlArgs.builder
      com.pulumi.azurenative.eventgrid.EventgridFunctions.getTopicEventSubscriptionFullUrl(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the full endpoint URL for an event subscription for topic.
     * 
     * Uses Azure REST API version 2025-02-15.
     * 
     * Other available API versions: 2022-06-15, 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getTopicEventSubscriptionFullUrlPlain(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.GetTopicEventSubscriptionFullUrlPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.eventgrid.outputs.GetTopicEventSubscriptionFullUrlResult] =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.GetTopicEventSubscriptionFullUrlPlainArgs.builder
      com.pulumi.azurenative.eventgrid.EventgridFunctions.getTopicEventSubscriptionFullUrlPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get properties of a topic space.
     * 
     * Uses Azure REST API version 2025-02-15.
     * 
     * Other available API versions: 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getTopicSpace(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.GetTopicSpaceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.eventgrid.outputs.GetTopicSpaceResult] =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.GetTopicSpaceArgs.builder
      com.pulumi.azurenative.eventgrid.EventgridFunctions.getTopicSpace(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get properties of a topic space.
     * 
     * Uses Azure REST API version 2025-02-15.
     * 
     * Other available API versions: 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getTopicSpacePlain(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.GetTopicSpacePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.eventgrid.outputs.GetTopicSpaceResult] =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.GetTopicSpacePlainArgs.builder
      com.pulumi.azurenative.eventgrid.EventgridFunctions.getTopicSpacePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * List the two keys used to publish to a domain.
     * 
     * Uses Azure REST API version 2025-02-15.
     * 
     * Other available API versions: 2022-06-15, 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listDomainSharedAccessKeys(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.ListDomainSharedAccessKeysArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.eventgrid.outputs.ListDomainSharedAccessKeysResult] =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.ListDomainSharedAccessKeysArgs.builder
      com.pulumi.azurenative.eventgrid.EventgridFunctions.listDomainSharedAccessKeys(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * List the two keys used to publish to a domain.
     * 
     * Uses Azure REST API version 2025-02-15.
     * 
     * Other available API versions: 2022-06-15, 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listDomainSharedAccessKeysPlain(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.ListDomainSharedAccessKeysPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.eventgrid.outputs.ListDomainSharedAccessKeysResult] =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.ListDomainSharedAccessKeysPlainArgs.builder
      com.pulumi.azurenative.eventgrid.EventgridFunctions.listDomainSharedAccessKeysPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * List the two keys used to publish to a namespace.
     * 
     * Uses Azure REST API version 2025-02-15.
     * 
     * Other available API versions: 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listNamespaceSharedAccessKeys(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.ListNamespaceSharedAccessKeysArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.eventgrid.outputs.ListNamespaceSharedAccessKeysResult] =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.ListNamespaceSharedAccessKeysArgs.builder
      com.pulumi.azurenative.eventgrid.EventgridFunctions.listNamespaceSharedAccessKeys(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * List the two keys used to publish to a namespace.
     * 
     * Uses Azure REST API version 2025-02-15.
     * 
     * Other available API versions: 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listNamespaceSharedAccessKeysPlain(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.ListNamespaceSharedAccessKeysPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.eventgrid.outputs.ListNamespaceSharedAccessKeysResult] =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.ListNamespaceSharedAccessKeysPlainArgs.builder
      com.pulumi.azurenative.eventgrid.EventgridFunctions.listNamespaceSharedAccessKeysPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * List the two keys used to publish to a namespace topic.
     * 
     * Uses Azure REST API version 2025-02-15.
     * 
     * Other available API versions: 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listNamespaceTopicSharedAccessKeys(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.ListNamespaceTopicSharedAccessKeysArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.eventgrid.outputs.ListNamespaceTopicSharedAccessKeysResult] =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.ListNamespaceTopicSharedAccessKeysArgs.builder
      com.pulumi.azurenative.eventgrid.EventgridFunctions.listNamespaceTopicSharedAccessKeys(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * List the two keys used to publish to a namespace topic.
     * 
     * Uses Azure REST API version 2025-02-15.
     * 
     * Other available API versions: 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listNamespaceTopicSharedAccessKeysPlain(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.ListNamespaceTopicSharedAccessKeysPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.eventgrid.outputs.ListNamespaceTopicSharedAccessKeysResult] =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.ListNamespaceTopicSharedAccessKeysPlainArgs.builder
      com.pulumi.azurenative.eventgrid.EventgridFunctions.listNamespaceTopicSharedAccessKeysPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * List the two keys used to publish to a partner namespace.
     * 
     * Uses Azure REST API version 2025-02-15.
     * 
     * Other available API versions: 2022-06-15, 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listPartnerNamespaceSharedAccessKeys(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.ListPartnerNamespaceSharedAccessKeysArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.eventgrid.outputs.ListPartnerNamespaceSharedAccessKeysResult] =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.ListPartnerNamespaceSharedAccessKeysArgs.builder
      com.pulumi.azurenative.eventgrid.EventgridFunctions.listPartnerNamespaceSharedAccessKeys(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * List the two keys used to publish to a partner namespace.
     * 
     * Uses Azure REST API version 2025-02-15.
     * 
     * Other available API versions: 2022-06-15, 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listPartnerNamespaceSharedAccessKeysPlain(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.ListPartnerNamespaceSharedAccessKeysPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.eventgrid.outputs.ListPartnerNamespaceSharedAccessKeysResult] =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.ListPartnerNamespaceSharedAccessKeysPlainArgs.builder
      com.pulumi.azurenative.eventgrid.EventgridFunctions.listPartnerNamespaceSharedAccessKeysPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * List the two keys used to publish to a topic.
     * 
     * Uses Azure REST API version 2025-02-15.
     * 
     * Other available API versions: 2022-06-15, 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listTopicSharedAccessKeys(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.ListTopicSharedAccessKeysArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.eventgrid.outputs.ListTopicSharedAccessKeysResult] =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.ListTopicSharedAccessKeysArgs.builder
      com.pulumi.azurenative.eventgrid.EventgridFunctions.listTopicSharedAccessKeys(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * List the two keys used to publish to a topic.
     * 
     * Uses Azure REST API version 2025-02-15.
     * 
     * Other available API versions: 2022-06-15, 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listTopicSharedAccessKeysPlain(args: Endofunction[com.pulumi.azurenative.eventgrid.inputs.ListTopicSharedAccessKeysPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.eventgrid.outputs.ListTopicSharedAccessKeysResult] =
      val argsBuilder = com.pulumi.azurenative.eventgrid.inputs.ListTopicSharedAccessKeysPlainArgs.builder
      com.pulumi.azurenative.eventgrid.EventgridFunctions.listTopicSharedAccessKeysPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * Namespace resource.
   * 
   * Uses Azure REST API version 2025-02-15. In version 2.x of the Azure Native provider, it used API version 2023-06-01-preview.
   * 
   * Other available API versions: 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Namespace(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.eventgrid.NamespaceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.eventgrid.NamespaceArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.eventgrid.Namespace(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Namespace topic details.
   * 
   * Uses Azure REST API version 2025-02-15. In version 2.x of the Azure Native provider, it used API version 2023-06-01-preview.
   * 
   * Other available API versions: 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def NamespaceTopic(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.eventgrid.NamespaceTopicArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.eventgrid.NamespaceTopicArgs.builder
    com.pulumi.azurenative.eventgrid.NamespaceTopic(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Event Subscription.
   * 
   * Uses Azure REST API version 2025-02-15. In version 2.x of the Azure Native provider, it used API version 2023-06-01-preview.
   * 
   * Other available API versions: 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def NamespaceTopicEventSubscription(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.eventgrid.NamespaceTopicEventSubscriptionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.eventgrid.NamespaceTopicEventSubscriptionArgs.builder
    com.pulumi.azurenative.eventgrid.NamespaceTopicEventSubscription(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Partner configuration information
   * 
   * Uses Azure REST API version 2025-02-15. In version 2.x of the Azure Native provider, it used API version 2022-06-15.
   * 
   * Other available API versions: 2022-06-15, 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def PartnerConfiguration(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.eventgrid.PartnerConfigurationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.eventgrid.PartnerConfigurationArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.eventgrid.PartnerConfiguration(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Event Grid Partner Destination.
   * 
   * Uses Azure REST API version 2024-12-15-preview. In version 2.x of the Azure Native provider, it used API version 2023-06-01-preview.
   * 
   * Other available API versions: 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def PartnerDestination(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.eventgrid.PartnerDestinationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.eventgrid.PartnerDestinationArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.eventgrid.PartnerDestination(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * EventGrid Partner Namespace.
   * 
   * Uses Azure REST API version 2025-02-15. In version 2.x of the Azure Native provider, it used API version 2022-06-15.
   * 
   * Other available API versions: 2022-06-15, 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def PartnerNamespace(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.eventgrid.PartnerNamespaceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.eventgrid.PartnerNamespaceArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.eventgrid.PartnerNamespace(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Information about a partner registration.
   * 
   * Uses Azure REST API version 2025-02-15. In version 2.x of the Azure Native provider, it used API version 2022-06-15.
   * 
   * Other available API versions: 2022-06-15, 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def PartnerRegistration(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.eventgrid.PartnerRegistrationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.eventgrid.PartnerRegistrationArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.eventgrid.PartnerRegistration(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Event Grid Partner Topic.
   * 
   * Uses Azure REST API version 2025-02-15. In version 2.x of the Azure Native provider, it used API version 2022-06-15.
   * 
   * Other available API versions: 2022-06-15, 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def PartnerTopic(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.eventgrid.PartnerTopicArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.eventgrid.PartnerTopicArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.eventgrid.PartnerTopic(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Event Subscription.
   * 
   * Uses Azure REST API version 2025-02-15. In version 2.x of the Azure Native provider, it used API version 2022-06-15.
   * 
   * Other available API versions: 2022-06-15, 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def PartnerTopicEventSubscription(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.eventgrid.PartnerTopicEventSubscriptionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.eventgrid.PartnerTopicEventSubscriptionArgs.builder
    com.pulumi.azurenative.eventgrid.PartnerTopicEventSubscription(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The Permission binding resource.
   * 
   * Uses Azure REST API version 2025-02-15. In version 2.x of the Azure Native provider, it used API version 2023-06-01-preview.
   * 
   * Other available API versions: 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def PermissionBinding(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.eventgrid.PermissionBindingArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.eventgrid.PermissionBindingArgs.builder
    com.pulumi.azurenative.eventgrid.PermissionBinding(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Uses Azure REST API version 2025-02-15. In version 2.x of the Azure Native provider, it used API version 2022-06-15.
   * 
   * Other available API versions: 2022-06-15, 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def PrivateEndpointConnection(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.eventgrid.PrivateEndpointConnectionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.eventgrid.PrivateEndpointConnectionArgs.builder
    com.pulumi.azurenative.eventgrid.PrivateEndpointConnection(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * EventGrid System Topic.
   * 
   * Uses Azure REST API version 2025-02-15. In version 2.x of the Azure Native provider, it used API version 2022-06-15.
   * 
   * Other available API versions: 2022-06-15, 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def SystemTopic(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.eventgrid.SystemTopicArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.eventgrid.SystemTopicArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.eventgrid.SystemTopic(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Event Subscription.
   * 
   * Uses Azure REST API version 2025-02-15. In version 2.x of the Azure Native provider, it used API version 2022-06-15.
   * 
   * Other available API versions: 2022-06-15, 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def SystemTopicEventSubscription(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.eventgrid.SystemTopicEventSubscriptionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.eventgrid.SystemTopicEventSubscriptionArgs.builder
    com.pulumi.azurenative.eventgrid.SystemTopicEventSubscription(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * EventGrid Topic
   * 
   * Uses Azure REST API version 2025-02-15. In version 2.x of the Azure Native provider, it used API version 2022-06-15.
   * 
   * Other available API versions: 2022-06-15, 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Topic(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.eventgrid.TopicArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.eventgrid.TopicArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.eventgrid.Topic(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Event Subscription.
   * 
   * Uses Azure REST API version 2025-02-15. In version 2.x of the Azure Native provider, it used API version 2022-06-15.
   * 
   * Other available API versions: 2022-06-15, 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def TopicEventSubscription(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.eventgrid.TopicEventSubscriptionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.eventgrid.TopicEventSubscriptionArgs.builder
    com.pulumi.azurenative.eventgrid.TopicEventSubscription(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The Topic space resource.
   * 
   * Uses Azure REST API version 2025-02-15. In version 2.x of the Azure Native provider, it used API version 2023-06-01-preview.
   * 
   * Other available API versions: 2023-06-01-preview, 2023-12-15-preview, 2024-06-01-preview, 2024-12-15-preview, 2025-04-01-preview, 2025-07-15-preview, 2025-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native eventgrid [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def TopicSpace(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.eventgrid.TopicSpaceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.eventgrid.TopicSpaceArgs.builder
    com.pulumi.azurenative.eventgrid.TopicSpace(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
