package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object communication:
  object CommunicationFunctions:
    /**
     * Get the CommunicationService and its properties.
     * 
     * Uses Azure REST API version 2026-03-18.
     * 
     * Other available API versions: 2023-03-31, 2023-04-01, 2023-04-01-preview, 2023-06-01-preview, 2024-09-01-preview, 2025-05-01, 2025-05-01-preview, 2025-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native communication [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getCommunicationService(args: Endofunction[com.pulumi.azurenative.communication.inputs.GetCommunicationServiceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.communication.outputs.GetCommunicationServiceResult] =
      val argsBuilder = com.pulumi.azurenative.communication.inputs.GetCommunicationServiceArgs.builder
      com.pulumi.azurenative.communication.CommunicationFunctions.getCommunicationService(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the CommunicationService and its properties.
     * 
     * Uses Azure REST API version 2026-03-18.
     * 
     * Other available API versions: 2023-03-31, 2023-04-01, 2023-04-01-preview, 2023-06-01-preview, 2024-09-01-preview, 2025-05-01, 2025-05-01-preview, 2025-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native communication [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getCommunicationServicePlain(args: Endofunction[com.pulumi.azurenative.communication.inputs.GetCommunicationServicePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.communication.outputs.GetCommunicationServiceResult] =
      val argsBuilder = com.pulumi.azurenative.communication.inputs.GetCommunicationServicePlainArgs.builder
      com.pulumi.azurenative.communication.CommunicationFunctions.getCommunicationServicePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the Domains resource and its properties.
     * 
     * Uses Azure REST API version 2026-03-18.
     * 
     * Other available API versions: 2023-03-31, 2023-04-01, 2023-04-01-preview, 2023-06-01-preview, 2024-09-01-preview, 2025-05-01, 2025-05-01-preview, 2025-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native communication [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDomain(args: Endofunction[com.pulumi.azurenative.communication.inputs.GetDomainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.communication.outputs.GetDomainResult] =
      val argsBuilder = com.pulumi.azurenative.communication.inputs.GetDomainArgs.builder
      com.pulumi.azurenative.communication.CommunicationFunctions.getDomain(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the Domains resource and its properties.
     * 
     * Uses Azure REST API version 2026-03-18.
     * 
     * Other available API versions: 2023-03-31, 2023-04-01, 2023-04-01-preview, 2023-06-01-preview, 2024-09-01-preview, 2025-05-01, 2025-05-01-preview, 2025-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native communication [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDomainPlain(args: Endofunction[com.pulumi.azurenative.communication.inputs.GetDomainPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.communication.outputs.GetDomainResult] =
      val argsBuilder = com.pulumi.azurenative.communication.inputs.GetDomainPlainArgs.builder
      com.pulumi.azurenative.communication.CommunicationFunctions.getDomainPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the EmailService and its properties.
     * 
     * Uses Azure REST API version 2026-03-18.
     * 
     * Other available API versions: 2023-03-31, 2023-04-01, 2023-04-01-preview, 2023-06-01-preview, 2024-09-01-preview, 2025-05-01, 2025-05-01-preview, 2025-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native communication [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getEmailService(args: Endofunction[com.pulumi.azurenative.communication.inputs.GetEmailServiceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.communication.outputs.GetEmailServiceResult] =
      val argsBuilder = com.pulumi.azurenative.communication.inputs.GetEmailServiceArgs.builder
      com.pulumi.azurenative.communication.CommunicationFunctions.getEmailService(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the EmailService and its properties.
     * 
     * Uses Azure REST API version 2026-03-18.
     * 
     * Other available API versions: 2023-03-31, 2023-04-01, 2023-04-01-preview, 2023-06-01-preview, 2024-09-01-preview, 2025-05-01, 2025-05-01-preview, 2025-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native communication [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getEmailServicePlain(args: Endofunction[com.pulumi.azurenative.communication.inputs.GetEmailServicePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.communication.outputs.GetEmailServiceResult] =
      val argsBuilder = com.pulumi.azurenative.communication.inputs.GetEmailServicePlainArgs.builder
      com.pulumi.azurenative.communication.CommunicationFunctions.getEmailServicePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a valid sender username for a domains resource.
     * 
     * Uses Azure REST API version 2026-03-18.
     * 
     * Other available API versions: 2023-03-31, 2023-04-01, 2023-04-01-preview, 2023-06-01-preview, 2024-09-01-preview, 2025-05-01, 2025-05-01-preview, 2025-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native communication [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSenderUsername(args: Endofunction[com.pulumi.azurenative.communication.inputs.GetSenderUsernameArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.communication.outputs.GetSenderUsernameResult] =
      val argsBuilder = com.pulumi.azurenative.communication.inputs.GetSenderUsernameArgs.builder
      com.pulumi.azurenative.communication.CommunicationFunctions.getSenderUsername(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a valid sender username for a domains resource.
     * 
     * Uses Azure REST API version 2026-03-18.
     * 
     * Other available API versions: 2023-03-31, 2023-04-01, 2023-04-01-preview, 2023-06-01-preview, 2024-09-01-preview, 2025-05-01, 2025-05-01-preview, 2025-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native communication [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSenderUsernamePlain(args: Endofunction[com.pulumi.azurenative.communication.inputs.GetSenderUsernamePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.communication.outputs.GetSenderUsernameResult] =
      val argsBuilder = com.pulumi.azurenative.communication.inputs.GetSenderUsernamePlainArgs.builder
      com.pulumi.azurenative.communication.CommunicationFunctions.getSenderUsernamePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a SmtpUsernameResource.
     * 
     * Uses Azure REST API version 2026-03-18.
     * 
     * Other available API versions: 2024-09-01-preview, 2025-05-01-preview, 2025-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native communication [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSmtpUsername(args: Endofunction[com.pulumi.azurenative.communication.inputs.GetSmtpUsernameArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.communication.outputs.GetSmtpUsernameResult] =
      val argsBuilder = com.pulumi.azurenative.communication.inputs.GetSmtpUsernameArgs.builder
      com.pulumi.azurenative.communication.CommunicationFunctions.getSmtpUsername(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a SmtpUsernameResource.
     * 
     * Uses Azure REST API version 2026-03-18.
     * 
     * Other available API versions: 2024-09-01-preview, 2025-05-01-preview, 2025-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native communication [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSmtpUsernamePlain(args: Endofunction[com.pulumi.azurenative.communication.inputs.GetSmtpUsernamePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.communication.outputs.GetSmtpUsernameResult] =
      val argsBuilder = com.pulumi.azurenative.communication.inputs.GetSmtpUsernamePlainArgs.builder
      com.pulumi.azurenative.communication.CommunicationFunctions.getSmtpUsernamePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a SuppressionList resource.
     * 
     * Uses Azure REST API version 2026-03-18.
     * 
     * Other available API versions: 2023-06-01-preview, 2024-09-01-preview, 2025-05-01-preview, 2025-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native communication [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSuppressionList(args: Endofunction[com.pulumi.azurenative.communication.inputs.GetSuppressionListArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.communication.outputs.GetSuppressionListResult] =
      val argsBuilder = com.pulumi.azurenative.communication.inputs.GetSuppressionListArgs.builder
      com.pulumi.azurenative.communication.CommunicationFunctions.getSuppressionList(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a SuppressionList resource.
     * 
     * Uses Azure REST API version 2026-03-18.
     * 
     * Other available API versions: 2023-06-01-preview, 2024-09-01-preview, 2025-05-01-preview, 2025-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native communication [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSuppressionListPlain(args: Endofunction[com.pulumi.azurenative.communication.inputs.GetSuppressionListPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.communication.outputs.GetSuppressionListResult] =
      val argsBuilder = com.pulumi.azurenative.communication.inputs.GetSuppressionListPlainArgs.builder
      com.pulumi.azurenative.communication.CommunicationFunctions.getSuppressionListPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a SuppressionListAddress.
     * 
     * Uses Azure REST API version 2026-03-18.
     * 
     * Other available API versions: 2023-06-01-preview, 2024-09-01-preview, 2025-05-01-preview, 2025-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native communication [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSuppressionListAddress(args: Endofunction[com.pulumi.azurenative.communication.inputs.GetSuppressionListAddressArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.communication.outputs.GetSuppressionListAddressResult] =
      val argsBuilder = com.pulumi.azurenative.communication.inputs.GetSuppressionListAddressArgs.builder
      com.pulumi.azurenative.communication.CommunicationFunctions.getSuppressionListAddress(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a SuppressionListAddress.
     * 
     * Uses Azure REST API version 2026-03-18.
     * 
     * Other available API versions: 2023-06-01-preview, 2024-09-01-preview, 2025-05-01-preview, 2025-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native communication [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSuppressionListAddressPlain(args: Endofunction[com.pulumi.azurenative.communication.inputs.GetSuppressionListAddressPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.communication.outputs.GetSuppressionListAddressResult] =
      val argsBuilder = com.pulumi.azurenative.communication.inputs.GetSuppressionListAddressPlainArgs.builder
      com.pulumi.azurenative.communication.CommunicationFunctions.getSuppressionListAddressPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the access keys of the CommunicationService resource.
     * 
     * Uses Azure REST API version 2026-03-18.
     * 
     * Other available API versions: 2023-03-31, 2023-04-01, 2023-04-01-preview, 2023-06-01-preview, 2024-09-01-preview, 2025-05-01, 2025-05-01-preview, 2025-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native communication [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listCommunicationServiceKeys(args: Endofunction[com.pulumi.azurenative.communication.inputs.ListCommunicationServiceKeysArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.communication.outputs.ListCommunicationServiceKeysResult] =
      val argsBuilder = com.pulumi.azurenative.communication.inputs.ListCommunicationServiceKeysArgs.builder
      com.pulumi.azurenative.communication.CommunicationFunctions.listCommunicationServiceKeys(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the access keys of the CommunicationService resource.
     * 
     * Uses Azure REST API version 2026-03-18.
     * 
     * Other available API versions: 2023-03-31, 2023-04-01, 2023-04-01-preview, 2023-06-01-preview, 2024-09-01-preview, 2025-05-01, 2025-05-01-preview, 2025-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native communication [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listCommunicationServiceKeysPlain(args: Endofunction[com.pulumi.azurenative.communication.inputs.ListCommunicationServiceKeysPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.communication.outputs.ListCommunicationServiceKeysResult] =
      val argsBuilder = com.pulumi.azurenative.communication.inputs.ListCommunicationServiceKeysPlainArgs.builder
      com.pulumi.azurenative.communication.CommunicationFunctions.listCommunicationServiceKeysPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * A class representing a CommunicationService resource.
   * 
   * Uses Azure REST API version 2026-03-18. In version 2.x of the Azure Native provider, it used API version 2023-03-31.
   * 
   * Other available API versions: 2023-03-31, 2023-04-01, 2023-04-01-preview, 2023-06-01-preview, 2024-09-01-preview, 2025-05-01, 2025-05-01-preview, 2025-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native communication [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def CommunicationService(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.communication.CommunicationServiceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.communication.CommunicationServiceArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.communication.CommunicationService(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A class representing a Domains resource.
   * 
   * Uses Azure REST API version 2026-03-18. In version 2.x of the Azure Native provider, it used API version 2023-03-31.
   * 
   * Other available API versions: 2023-03-31, 2023-04-01, 2023-04-01-preview, 2023-06-01-preview, 2024-09-01-preview, 2025-05-01, 2025-05-01-preview, 2025-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native communication [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   * 
   * Note: If `domainManagement` is set to `AzureManaged`, then `domainName` is required.
   */
  inline def Domain(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.communication.DomainArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.communication.DomainArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.communication.Domain(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A class representing an EmailService resource.
   * 
   * Uses Azure REST API version 2026-03-18. In version 2.x of the Azure Native provider, it used API version 2023-03-31.
   * 
   * Other available API versions: 2023-03-31, 2023-04-01, 2023-04-01-preview, 2023-06-01-preview, 2024-09-01-preview, 2025-05-01, 2025-05-01-preview, 2025-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native communication [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def EmailService(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.communication.EmailServiceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.communication.EmailServiceArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.communication.EmailService(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A class representing a SenderUsername resource.
   * 
   * Uses Azure REST API version 2026-03-18. In version 2.x of the Azure Native provider, it used API version 2023-03-31.
   * 
   * Other available API versions: 2023-03-31, 2023-04-01, 2023-04-01-preview, 2023-06-01-preview, 2024-09-01-preview, 2025-05-01, 2025-05-01-preview, 2025-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native communication [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def SenderUsername(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.communication.SenderUsernameArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.communication.SenderUsernameArgs.builder
    com.pulumi.azurenative.communication.SenderUsername(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The object describing the smtp username resource.
   * 
   * Uses Azure REST API version 2026-03-18.
   * 
   * Other available API versions: 2024-09-01-preview, 2025-05-01-preview, 2025-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native communication [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def SmtpUsername(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.communication.SmtpUsernameArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.communication.SmtpUsernameArgs.builder
    com.pulumi.azurenative.communication.SmtpUsername(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A class representing a SuppressionList resource.
   * 
   * Uses Azure REST API version 2026-03-18. In version 2.x of the Azure Native provider, it used API version 2023-06-01-preview.
   * 
   * Other available API versions: 2023-06-01-preview, 2024-09-01-preview, 2025-05-01-preview, 2025-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native communication [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def SuppressionList(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.communication.SuppressionListArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.communication.SuppressionListArgs.builder
    com.pulumi.azurenative.communication.SuppressionList(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A object that represents a SuppressionList record.
   * 
   * Uses Azure REST API version 2026-03-18. In version 2.x of the Azure Native provider, it used API version 2023-06-01-preview.
   * 
   * Other available API versions: 2023-06-01-preview, 2024-09-01-preview, 2025-05-01-preview, 2025-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native communication [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def SuppressionListAddress(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.communication.SuppressionListAddressArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.communication.SuppressionListAddressArgs.builder
    com.pulumi.azurenative.communication.SuppressionListAddress(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
