package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object apimanagement:
  /**
   * API details.
   * 
   * Uses Azure REST API version 2024-05-01. In version 2.x of the Azure Native provider, it used API version 2022-08-01.
   * 
   * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Api(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apimanagement.ApiArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apimanagement.ApiArgs.builder
    com.pulumi.azurenative.apimanagement.Api(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Diagnostic details.
   * 
   * Uses Azure REST API version 2024-05-01. In version 2.x of the Azure Native provider, it used API version 2022-08-01.
   * 
   * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ApiDiagnostic(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apimanagement.ApiDiagnosticArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apimanagement.ApiDiagnosticArgs.builder
    com.pulumi.azurenative.apimanagement.ApiDiagnostic(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A single API Management gateway resource in List or Get response.
   * 
   * Uses Azure REST API version 2024-05-01. In version 2.x of the Azure Native provider, it used API version 2023-09-01-preview.
   * 
   * Other available API versions: 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ApiGateway(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apimanagement.ApiGatewayArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.apimanagement.ApiGatewayArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.apimanagement.ApiGateway(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A single API Management gateway resource in List or Get response.
   * 
   * Uses Azure REST API version 2024-05-01. In version 2.x of the Azure Native provider, it used API version 2023-09-01-preview.
   * 
   * Other available API versions: 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ApiGatewayConfigConnection(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apimanagement.ApiGatewayConfigConnectionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apimanagement.ApiGatewayConfigConnectionArgs.builder
    com.pulumi.azurenative.apimanagement.ApiGatewayConfigConnection(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A single API Management gateway hostname binding resource in List or Get response.
   * 
   * Uses Azure REST API version 2025-03-01-preview.
   * 
   * Other available API versions: 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ApiGatewayHostnameBinding(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apimanagement.ApiGatewayHostnameBindingArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apimanagement.ApiGatewayHostnameBindingArgs.builder
    com.pulumi.azurenative.apimanagement.ApiGatewayHostnameBinding(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Issue Contract details.
   * 
   * Uses Azure REST API version 2024-05-01. In version 2.x of the Azure Native provider, it used API version 2022-08-01.
   * 
   * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ApiIssue(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apimanagement.ApiIssueArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apimanagement.ApiIssueArgs.builder
    com.pulumi.azurenative.apimanagement.ApiIssue(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Issue Attachment Contract details.
   * 
   * Uses Azure REST API version 2024-05-01. In version 2.x of the Azure Native provider, it used API version 2022-08-01.
   * 
   * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ApiIssueAttachment(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apimanagement.ApiIssueAttachmentArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apimanagement.ApiIssueAttachmentArgs.builder
    com.pulumi.azurenative.apimanagement.ApiIssueAttachment(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Issue Comment Contract details.
   * 
   * Uses Azure REST API version 2024-05-01. In version 2.x of the Azure Native provider, it used API version 2022-08-01.
   * 
   * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ApiIssueComment(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apimanagement.ApiIssueCommentArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apimanagement.ApiIssueCommentArgs.builder
    com.pulumi.azurenative.apimanagement.ApiIssueComment(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A single API Management service resource in List or Get response.
   * 
   * Uses Azure REST API version 2024-05-01. In version 2.x of the Azure Native provider, it used API version 2022-08-01.
   * 
   * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ApiManagementService(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apimanagement.ApiManagementServiceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.apimanagement.ApiManagementServiceArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.apimanagement.ApiManagementService(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * API Operation details.
   * 
   * Uses Azure REST API version 2024-05-01. In version 2.x of the Azure Native provider, it used API version 2022-08-01.
   * 
   * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ApiOperation(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apimanagement.ApiOperationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apimanagement.ApiOperationArgs.builder
    com.pulumi.azurenative.apimanagement.ApiOperation(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Policy Contract details.
   * 
   * Uses Azure REST API version 2024-05-01. In version 2.x of the Azure Native provider, it used API version 2022-08-01.
   * 
   * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ApiOperationPolicy(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apimanagement.ApiOperationPolicyArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apimanagement.ApiOperationPolicyArgs.builder
    com.pulumi.azurenative.apimanagement.ApiOperationPolicy(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Policy Contract details.
   * 
   * Uses Azure REST API version 2024-05-01. In version 2.x of the Azure Native provider, it used API version 2022-08-01.
   * 
   * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ApiPolicy(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apimanagement.ApiPolicyArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apimanagement.ApiPolicyArgs.builder
    com.pulumi.azurenative.apimanagement.ApiPolicy(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * ApiRelease details.
   * 
   * Uses Azure REST API version 2024-05-01. In version 2.x of the Azure Native provider, it used API version 2022-08-01.
   * 
   * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ApiRelease(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apimanagement.ApiReleaseArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apimanagement.ApiReleaseArgs.builder
    com.pulumi.azurenative.apimanagement.ApiRelease(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * API Schema Contract details.
   * 
   * Uses Azure REST API version 2024-05-01. In version 2.x of the Azure Native provider, it used API version 2022-08-01.
   * 
   * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ApiSchema(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apimanagement.ApiSchemaArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apimanagement.ApiSchemaArgs.builder
    com.pulumi.azurenative.apimanagement.ApiSchema(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Contract details.
   * 
   * Uses Azure REST API version 2024-05-01. In version 2.x of the Azure Native provider, it used API version 2022-08-01.
   * 
   * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ApiTagDescription(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apimanagement.ApiTagDescriptionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apimanagement.ApiTagDescriptionArgs.builder
    com.pulumi.azurenative.apimanagement.ApiTagDescription(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Tool details.
   * 
   * Uses Azure REST API version 2025-03-01-preview.
   * 
   * Other available API versions: 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ApiTool(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apimanagement.ApiToolArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apimanagement.ApiToolArgs.builder
    com.pulumi.azurenative.apimanagement.ApiTool(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * API Version Set Contract details.
   * 
   * Uses Azure REST API version 2024-05-01. In version 2.x of the Azure Native provider, it used API version 2022-08-01.
   * 
   * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ApiVersionSet(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apimanagement.ApiVersionSetArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apimanagement.ApiVersionSetArgs.builder
    com.pulumi.azurenative.apimanagement.ApiVersionSet(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Wiki properties
   * 
   * Uses Azure REST API version 2024-05-01. In version 2.x of the Azure Native provider, it used API version 2022-08-01.
   * 
   * Other available API versions: 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ApiWiki(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apimanagement.ApiWikiArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apimanagement.ApiWikiArgs.builder
    com.pulumi.azurenative.apimanagement.ApiWiki(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object ApimanagementFunctions:
    /**
     * Gets the details of the API specified by its identifier.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getApi(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetApiArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.GetApiResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetApiArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getApi(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the details of the API specified by its identifier.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getApiPlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetApiPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.GetApiResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetApiPlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getApiPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the details of the Diagnostic for an API specified by its identifier.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getApiDiagnostic(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetApiDiagnosticArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.GetApiDiagnosticResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetApiDiagnosticArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getApiDiagnostic(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the details of the Diagnostic for an API specified by its identifier.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getApiDiagnosticPlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetApiDiagnosticPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.GetApiDiagnosticResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetApiDiagnosticPlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getApiDiagnosticPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets an API Management gateway resource description.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getApiGateway(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetApiGatewayArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.GetApiGatewayResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetApiGatewayArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getApiGateway(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets an API Management gateway resource description.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getApiGatewayPlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetApiGatewayPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.GetApiGatewayResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetApiGatewayPlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getApiGatewayPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets an API Management gateway config connection resource description.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getApiGatewayConfigConnection(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetApiGatewayConfigConnectionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.GetApiGatewayConfigConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetApiGatewayConfigConnectionArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getApiGatewayConfigConnection(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets an API Management gateway config connection resource description.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getApiGatewayConfigConnectionPlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetApiGatewayConfigConnectionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.GetApiGatewayConfigConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetApiGatewayConfigConnectionPlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getApiGatewayConfigConnectionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets an API Management gateway hostname binding resource description.
     * 
     * Uses Azure REST API version 2025-03-01-preview.
     * 
     * Other available API versions: 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getApiGatewayHostnameBinding(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetApiGatewayHostnameBindingArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.GetApiGatewayHostnameBindingResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetApiGatewayHostnameBindingArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getApiGatewayHostnameBinding(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets an API Management gateway hostname binding resource description.
     * 
     * Uses Azure REST API version 2025-03-01-preview.
     * 
     * Other available API versions: 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getApiGatewayHostnameBindingPlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetApiGatewayHostnameBindingPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.GetApiGatewayHostnameBindingResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetApiGatewayHostnameBindingPlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getApiGatewayHostnameBindingPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the details of the Issue for an API specified by its identifier.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getApiIssue(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetApiIssueArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.GetApiIssueResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetApiIssueArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getApiIssue(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the details of the Issue for an API specified by its identifier.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getApiIssuePlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetApiIssuePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.GetApiIssueResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetApiIssuePlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getApiIssuePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the details of the issue Attachment for an API specified by its identifier.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getApiIssueAttachment(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetApiIssueAttachmentArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.GetApiIssueAttachmentResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetApiIssueAttachmentArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getApiIssueAttachment(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the details of the issue Attachment for an API specified by its identifier.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getApiIssueAttachmentPlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetApiIssueAttachmentPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.GetApiIssueAttachmentResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetApiIssueAttachmentPlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getApiIssueAttachmentPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the details of the issue Comment for an API specified by its identifier.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getApiIssueComment(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetApiIssueCommentArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.GetApiIssueCommentResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetApiIssueCommentArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getApiIssueComment(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the details of the issue Comment for an API specified by its identifier.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getApiIssueCommentPlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetApiIssueCommentPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.GetApiIssueCommentResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetApiIssueCommentPlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getApiIssueCommentPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets an API Management service resource description.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getApiManagementService(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetApiManagementServiceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.GetApiManagementServiceResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetApiManagementServiceArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getApiManagementService(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets an API Management service resource description.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getApiManagementServicePlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetApiManagementServicePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.GetApiManagementServiceResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetApiManagementServicePlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getApiManagementServicePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the custom domain ownership identifier for an API Management service.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getApiManagementServiceDomainOwnershipIdentifier(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetApiManagementServiceDomainOwnershipIdentifierArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.GetApiManagementServiceDomainOwnershipIdentifierResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetApiManagementServiceDomainOwnershipIdentifierArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getApiManagementServiceDomainOwnershipIdentifier(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the custom domain ownership identifier for an API Management service.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getApiManagementServiceDomainOwnershipIdentifierPlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetApiManagementServiceDomainOwnershipIdentifierPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.GetApiManagementServiceDomainOwnershipIdentifierResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetApiManagementServiceDomainOwnershipIdentifierPlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getApiManagementServiceDomainOwnershipIdentifierPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the Single-Sign-On token for the API Management Service which is valid for 5 Minutes.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getApiManagementServiceSsoToken(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetApiManagementServiceSsoTokenArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.GetApiManagementServiceSsoTokenResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetApiManagementServiceSsoTokenArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getApiManagementServiceSsoToken(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the Single-Sign-On token for the API Management Service which is valid for 5 Minutes.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getApiManagementServiceSsoTokenPlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetApiManagementServiceSsoTokenPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.GetApiManagementServiceSsoTokenResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetApiManagementServiceSsoTokenPlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getApiManagementServiceSsoTokenPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the details of the API Operation specified by its identifier.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getApiOperation(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetApiOperationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.GetApiOperationResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetApiOperationArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getApiOperation(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the details of the API Operation specified by its identifier.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getApiOperationPlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetApiOperationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.GetApiOperationResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetApiOperationPlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getApiOperationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the policy configuration at the API Operation level.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getApiOperationPolicy(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetApiOperationPolicyArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.GetApiOperationPolicyResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetApiOperationPolicyArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getApiOperationPolicy(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the policy configuration at the API Operation level.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getApiOperationPolicyPlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetApiOperationPolicyPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.GetApiOperationPolicyResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetApiOperationPolicyPlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getApiOperationPolicyPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the policy configuration at the API level.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getApiPolicy(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetApiPolicyArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.GetApiPolicyResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetApiPolicyArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getApiPolicy(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the policy configuration at the API level.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getApiPolicyPlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetApiPolicyPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.GetApiPolicyResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetApiPolicyPlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getApiPolicyPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Returns the details of an API release.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getApiRelease(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetApiReleaseArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.GetApiReleaseResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetApiReleaseArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getApiRelease(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns the details of an API release.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getApiReleasePlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetApiReleasePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.GetApiReleaseResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetApiReleasePlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getApiReleasePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the schema configuration at the API level.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getApiSchema(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetApiSchemaArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.GetApiSchemaResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetApiSchemaArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getApiSchema(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the schema configuration at the API level.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getApiSchemaPlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetApiSchemaPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.GetApiSchemaResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetApiSchemaPlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getApiSchemaPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get Tag description in scope of API
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getApiTagDescription(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetApiTagDescriptionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.GetApiTagDescriptionResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetApiTagDescriptionArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getApiTagDescription(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get Tag description in scope of API
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getApiTagDescriptionPlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetApiTagDescriptionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.GetApiTagDescriptionResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetApiTagDescriptionPlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getApiTagDescriptionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the details of the API Tool specified by its identifier.
     * 
     * Uses Azure REST API version 2025-03-01-preview.
     * 
     * Other available API versions: 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getApiTool(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetApiToolArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.GetApiToolResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetApiToolArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getApiTool(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the details of the API Tool specified by its identifier.
     * 
     * Uses Azure REST API version 2025-03-01-preview.
     * 
     * Other available API versions: 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getApiToolPlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetApiToolPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.GetApiToolResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetApiToolPlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getApiToolPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the details of the Api Version Set specified by its identifier.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getApiVersionSet(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetApiVersionSetArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.GetApiVersionSetResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetApiVersionSetArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getApiVersionSet(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the details of the Api Version Set specified by its identifier.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getApiVersionSetPlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetApiVersionSetPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.GetApiVersionSetResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetApiVersionSetPlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getApiVersionSetPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the details of the Wiki for an API specified by its identifier.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getApiWiki(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetApiWikiArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.GetApiWikiResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetApiWikiArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getApiWiki(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the details of the Wiki for an API specified by its identifier.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getApiWikiPlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetApiWikiPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.GetApiWikiResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetApiWikiPlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getApiWikiPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the details of the authorization specified by its identifier.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAuthorization(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetAuthorizationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.GetAuthorizationResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetAuthorizationArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getAuthorization(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the details of the authorization specified by its identifier.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAuthorizationPlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetAuthorizationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.GetAuthorizationResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetAuthorizationPlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getAuthorizationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the details of the authorization access policy specified by its identifier.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAuthorizationAccessPolicy(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetAuthorizationAccessPolicyArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.GetAuthorizationAccessPolicyResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetAuthorizationAccessPolicyArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getAuthorizationAccessPolicy(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the details of the authorization access policy specified by its identifier.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAuthorizationAccessPolicyPlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetAuthorizationAccessPolicyPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.GetAuthorizationAccessPolicyResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetAuthorizationAccessPolicyPlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getAuthorizationAccessPolicyPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets authorization login links.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAuthorizationLoginLinkPost(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetAuthorizationLoginLinkPostArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.GetAuthorizationLoginLinkPostResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetAuthorizationLoginLinkPostArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getAuthorizationLoginLinkPost(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets authorization login links.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAuthorizationLoginLinkPostPlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetAuthorizationLoginLinkPostPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.GetAuthorizationLoginLinkPostResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetAuthorizationLoginLinkPostPlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getAuthorizationLoginLinkPostPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the details of the authorization provider specified by its identifier.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAuthorizationProvider(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetAuthorizationProviderArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.GetAuthorizationProviderResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetAuthorizationProviderArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getAuthorizationProvider(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the details of the authorization provider specified by its identifier.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAuthorizationProviderPlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetAuthorizationProviderPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.GetAuthorizationProviderResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetAuthorizationProviderPlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getAuthorizationProviderPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the details of the authorization server specified by its identifier.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAuthorizationServer(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetAuthorizationServerArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.GetAuthorizationServerResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetAuthorizationServerArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getAuthorizationServer(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the details of the authorization server specified by its identifier.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAuthorizationServerPlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetAuthorizationServerPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.GetAuthorizationServerResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetAuthorizationServerPlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getAuthorizationServerPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the details of the backend specified by its identifier.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getBackend(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetBackendArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.GetBackendResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetBackendArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getBackend(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the details of the backend specified by its identifier.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getBackendPlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetBackendPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.GetBackendResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetBackendPlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getBackendPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the details of the Cache specified by its identifier.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getCache(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetCacheArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.GetCacheResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetCacheArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getCache(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the details of the Cache specified by its identifier.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getCachePlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetCachePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.GetCacheResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetCachePlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getCachePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the details of the certificate specified by its identifier.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getCertificate(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetCertificateArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.GetCertificateResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetCertificateArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getCertificate(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the details of the certificate specified by its identifier.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getCertificatePlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetCertificatePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.GetCertificateResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetCertificatePlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getCertificatePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the details of the client application specified by its identifier.
     * 
     * Uses Azure REST API version 2024-10-01-preview.
     * 
     * Other available API versions: 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getClientApplication(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetClientApplicationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.GetClientApplicationResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetClientApplicationArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getClientApplication(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the details of the client application specified by its identifier.
     * 
     * Uses Azure REST API version 2024-10-01-preview.
     * 
     * Other available API versions: 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getClientApplicationPlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetClientApplicationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.GetClientApplicationResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetClientApplicationPlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getClientApplicationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the product link for the client application.
     * 
     * Uses Azure REST API version 2024-10-01-preview.
     * 
     * Other available API versions: 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getClientApplicationProductLink(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetClientApplicationProductLinkArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.GetClientApplicationProductLinkResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetClientApplicationProductLinkArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getClientApplicationProductLink(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the product link for the client application.
     * 
     * Uses Azure REST API version 2024-10-01-preview.
     * 
     * Other available API versions: 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getClientApplicationProductLinkPlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetClientApplicationProductLinkPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.GetClientApplicationProductLinkResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetClientApplicationProductLinkPlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getClientApplicationProductLinkPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Returns the developer portal&#39;s content item specified by its identifier.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getContentItem(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetContentItemArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.GetContentItemResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetContentItemArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getContentItem(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns the developer portal&#39;s content item specified by its identifier.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getContentItemPlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetContentItemPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.GetContentItemResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetContentItemPlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getContentItemPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the details of the developer portal&#39;s content type. Content types describe content items&#39; properties, validation rules, and constraints.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getContentType(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetContentTypeArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.GetContentTypeResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetContentTypeArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getContentType(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the details of the developer portal&#39;s content type. Content types describe content items&#39; properties, validation rules, and constraints.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getContentTypePlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetContentTypePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.GetContentTypeResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetContentTypePlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getContentTypePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the details of the Diagnostic specified by its identifier.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDiagnostic(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetDiagnosticArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.GetDiagnosticResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetDiagnosticArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getDiagnostic(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the details of the Diagnostic specified by its identifier.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDiagnosticPlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetDiagnosticPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.GetDiagnosticResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetDiagnosticPlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getDiagnosticPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the details of the Documentation specified by its identifier.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDocumentation(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetDocumentationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.GetDocumentationResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetDocumentationArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getDocumentation(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the details of the Documentation specified by its identifier.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDocumentationPlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetDocumentationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.GetDocumentationResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetDocumentationPlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getDocumentationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the details of the email template specified by its identifier.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getEmailTemplate(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetEmailTemplateArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.GetEmailTemplateResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetEmailTemplateArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getEmailTemplate(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the details of the email template specified by its identifier.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getEmailTemplatePlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetEmailTemplatePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.GetEmailTemplateResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetEmailTemplatePlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getEmailTemplatePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the details of the Gateway specified by its identifier.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getGateway(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetGatewayArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.GetGatewayResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetGatewayArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getGateway(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the details of the Gateway specified by its identifier.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getGatewayPlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetGatewayPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.GetGatewayResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetGatewayPlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getGatewayPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get assigned Gateway Certificate Authority details.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getGatewayCertificateAuthority(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetGatewayCertificateAuthorityArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.GetGatewayCertificateAuthorityResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetGatewayCertificateAuthorityArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getGatewayCertificateAuthority(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get assigned Gateway Certificate Authority details.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getGatewayCertificateAuthorityPlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetGatewayCertificateAuthorityPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.GetGatewayCertificateAuthorityResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetGatewayCertificateAuthorityPlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getGatewayCertificateAuthorityPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get details of a hostname configuration
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getGatewayHostnameConfiguration(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetGatewayHostnameConfigurationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.GetGatewayHostnameConfigurationResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetGatewayHostnameConfigurationArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getGatewayHostnameConfiguration(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get details of a hostname configuration
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getGatewayHostnameConfigurationPlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetGatewayHostnameConfigurationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.GetGatewayHostnameConfigurationResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetGatewayHostnameConfigurationPlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getGatewayHostnameConfigurationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the details of the Schema specified by its identifier.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getGlobalSchema(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetGlobalSchemaArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.GetGlobalSchemaResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetGlobalSchemaArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getGlobalSchema(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the details of the Schema specified by its identifier.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getGlobalSchemaPlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetGlobalSchemaPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.GetGlobalSchemaResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetGlobalSchemaPlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getGlobalSchemaPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the details of the GraphQL API Resolver specified by its identifier.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getGraphQLApiResolver(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetGraphQLApiResolverArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.GetGraphQLApiResolverResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetGraphQLApiResolverArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getGraphQLApiResolver(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the details of the GraphQL API Resolver specified by its identifier.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getGraphQLApiResolverPlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetGraphQLApiResolverPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.GetGraphQLApiResolverResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetGraphQLApiResolverPlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getGraphQLApiResolverPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the policy configuration at the GraphQL API Resolver level.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getGraphQLApiResolverPolicy(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetGraphQLApiResolverPolicyArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.GetGraphQLApiResolverPolicyResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetGraphQLApiResolverPolicyArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getGraphQLApiResolverPolicy(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the policy configuration at the GraphQL API Resolver level.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getGraphQLApiResolverPolicyPlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetGraphQLApiResolverPolicyPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.GetGraphQLApiResolverPolicyResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetGraphQLApiResolverPolicyPlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getGraphQLApiResolverPolicyPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the details of the group specified by its identifier.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getGroup(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetGroupArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.GetGroupResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetGroupArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getGroup(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the details of the group specified by its identifier.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getGroupPlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetGroupPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.GetGroupResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetGroupPlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getGroupPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the configuration details of the identity Provider configured in specified service instance.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getIdentityProvider(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetIdentityProviderArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.GetIdentityProviderResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetIdentityProviderArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getIdentityProvider(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the configuration details of the identity Provider configured in specified service instance.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getIdentityProviderPlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetIdentityProviderPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.GetIdentityProviderResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetIdentityProviderPlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getIdentityProviderPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the details of the logger specified by its identifier.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getLogger(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetLoggerArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.GetLoggerResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetLoggerArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getLogger(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the details of the logger specified by its identifier.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getLoggerPlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetLoggerPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.GetLoggerResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetLoggerPlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getLoggerPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the details of the named value specified by its identifier.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNamedValue(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetNamedValueArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.GetNamedValueResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetNamedValueArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getNamedValue(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the details of the named value specified by its identifier.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNamedValuePlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetNamedValuePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.GetNamedValueResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetNamedValuePlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getNamedValuePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets specific OpenID Connect Provider without secrets.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getOpenIdConnectProvider(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetOpenIdConnectProviderArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.GetOpenIdConnectProviderResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetOpenIdConnectProviderArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getOpenIdConnectProvider(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets specific OpenID Connect Provider without secrets.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getOpenIdConnectProviderPlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetOpenIdConnectProviderPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.GetOpenIdConnectProviderResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetOpenIdConnectProviderPlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getOpenIdConnectProviderPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the Global policy definition of the Api Management service.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPolicy(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetPolicyArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.GetPolicyResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetPolicyArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getPolicy(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the Global policy definition of the Api Management service.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPolicyPlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetPolicyPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.GetPolicyResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetPolicyPlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getPolicyPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a policy fragment.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPolicyFragment(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetPolicyFragmentArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.GetPolicyFragmentResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetPolicyFragmentArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getPolicyFragment(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a policy fragment.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPolicyFragmentPlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetPolicyFragmentPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.GetPolicyFragmentResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetPolicyFragmentPlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getPolicyFragmentPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the policy restriction of the Api Management service.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPolicyRestriction(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetPolicyRestrictionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.GetPolicyRestrictionResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetPolicyRestrictionArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getPolicyRestriction(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the policy restriction of the Api Management service.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPolicyRestrictionPlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetPolicyRestrictionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.GetPolicyRestrictionResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetPolicyRestrictionPlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getPolicyRestrictionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the details of the Private Endpoint Connection specified by its identifier.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPrivateEndpointConnectionByName(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetPrivateEndpointConnectionByNameArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.GetPrivateEndpointConnectionByNameResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetPrivateEndpointConnectionByNameArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getPrivateEndpointConnectionByName(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the details of the Private Endpoint Connection specified by its identifier.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPrivateEndpointConnectionByNamePlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetPrivateEndpointConnectionByNamePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.GetPrivateEndpointConnectionByNameResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetPrivateEndpointConnectionByNamePlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getPrivateEndpointConnectionByNamePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the details of the product specified by its identifier.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getProduct(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetProductArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.GetProductResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetProductArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getProduct(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the details of the product specified by its identifier.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getProductPlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetProductPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.GetProductResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetProductPlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getProductPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the API link for the product.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getProductApiLink(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetProductApiLinkArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.GetProductApiLinkResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetProductApiLinkArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getProductApiLink(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the API link for the product.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getProductApiLinkPlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetProductApiLinkPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.GetProductApiLinkResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetProductApiLinkPlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getProductApiLinkPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the group link for the product.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getProductGroupLink(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetProductGroupLinkArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.GetProductGroupLinkResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetProductGroupLinkArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getProductGroupLink(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the group link for the product.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getProductGroupLinkPlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetProductGroupLinkPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.GetProductGroupLinkResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetProductGroupLinkPlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getProductGroupLinkPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the policy configuration at the Product level.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getProductPolicy(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetProductPolicyArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.GetProductPolicyResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetProductPolicyArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getProductPolicy(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the policy configuration at the Product level.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getProductPolicyPlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetProductPolicyPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.GetProductPolicyResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetProductPolicyPlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getProductPolicyPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the details of the Wiki for a Product specified by its identifier.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getProductWiki(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetProductWikiArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.GetProductWikiResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetProductWikiArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getProductWiki(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the details of the Wiki for a Product specified by its identifier.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getProductWikiPlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetProductWikiPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.GetProductWikiResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetProductWikiPlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getProductWikiPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the details of the Schema specified by its identifier.
     * 
     * Uses Azure REST API version 2021-04-01-preview.
     */
    inline def getSchema(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetSchemaArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.GetSchemaResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetSchemaArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getSchema(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the details of the Schema specified by its identifier.
     * 
     * Uses Azure REST API version 2021-04-01-preview.
     */
    inline def getSchemaPlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetSchemaPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.GetSchemaResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetSchemaPlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getSchemaPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the specified Subscription entity.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSubscription(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetSubscriptionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.GetSubscriptionResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetSubscriptionArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getSubscription(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the specified Subscription entity.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSubscriptionPlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetSubscriptionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.GetSubscriptionResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetSubscriptionPlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getSubscriptionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the details of the tag specified by its identifier.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getTag(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetTagArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.GetTagResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetTagArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getTag(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the details of the tag specified by its identifier.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getTagPlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetTagPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.GetTagResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetTagPlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getTagPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the API link for the tag.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getTagApiLink(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetTagApiLinkArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.GetTagApiLinkResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetTagApiLinkArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getTagApiLink(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the API link for the tag.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getTagApiLinkPlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetTagApiLinkPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.GetTagApiLinkResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetTagApiLinkPlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getTagApiLinkPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get tag associated with the API.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getTagByApi(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetTagByApiArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.GetTagByApiResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetTagByApiArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getTagByApi(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get tag associated with the API.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getTagByApiPlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetTagByApiPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.GetTagByApiResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetTagByApiPlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getTagByApiPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get tag associated with the Operation.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getTagByOperation(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetTagByOperationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.GetTagByOperationResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetTagByOperationArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getTagByOperation(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get tag associated with the Operation.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getTagByOperationPlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetTagByOperationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.GetTagByOperationResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetTagByOperationPlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getTagByOperationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get tag associated with the Product.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getTagByProduct(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetTagByProductArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.GetTagByProductResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetTagByProductArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getTagByProduct(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get tag associated with the Product.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getTagByProductPlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetTagByProductPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.GetTagByProductResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetTagByProductPlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getTagByProductPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the operation link for the tag.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getTagOperationLink(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetTagOperationLinkArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.GetTagOperationLinkResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetTagOperationLinkArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getTagOperationLink(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the operation link for the tag.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getTagOperationLinkPlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetTagOperationLinkPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.GetTagOperationLinkResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetTagOperationLinkPlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getTagOperationLinkPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the product link for the tag.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getTagProductLink(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetTagProductLinkArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.GetTagProductLinkResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetTagProductLinkArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getTagProductLink(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the product link for the tag.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getTagProductLinkPlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetTagProductLinkPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.GetTagProductLinkResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetTagProductLinkPlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getTagProductLinkPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the details of the user specified by its identifier.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getUser(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetUserArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.GetUserResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetUserArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getUser(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the details of the user specified by its identifier.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getUserPlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetUserPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.GetUserResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetUserPlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getUserPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the Shared Access Authorization Token for the User.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getUserSharedAccessToken(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetUserSharedAccessTokenArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.GetUserSharedAccessTokenResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetUserSharedAccessTokenArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getUserSharedAccessToken(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the Shared Access Authorization Token for the User.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getUserSharedAccessTokenPlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetUserSharedAccessTokenPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.GetUserSharedAccessTokenResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetUserSharedAccessTokenPlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getUserSharedAccessTokenPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the details of the workspace specified by its identifier.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkspace(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetWorkspaceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.GetWorkspaceResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetWorkspaceArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getWorkspace(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the details of the workspace specified by its identifier.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkspacePlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetWorkspacePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.GetWorkspaceResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetWorkspacePlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getWorkspacePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the details of the API specified by its identifier.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkspaceApi(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetWorkspaceApiArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.GetWorkspaceApiResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetWorkspaceApiArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getWorkspaceApi(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the details of the API specified by its identifier.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkspaceApiPlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetWorkspaceApiPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.GetWorkspaceApiResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetWorkspaceApiPlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getWorkspaceApiPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the details of the Diagnostic for an API specified by its identifier.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkspaceApiDiagnostic(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetWorkspaceApiDiagnosticArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.GetWorkspaceApiDiagnosticResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetWorkspaceApiDiagnosticArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getWorkspaceApiDiagnostic(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the details of the Diagnostic for an API specified by its identifier.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkspaceApiDiagnosticPlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetWorkspaceApiDiagnosticPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.GetWorkspaceApiDiagnosticResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetWorkspaceApiDiagnosticPlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getWorkspaceApiDiagnosticPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the details of the API Operation specified by its identifier.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkspaceApiOperation(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetWorkspaceApiOperationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.GetWorkspaceApiOperationResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetWorkspaceApiOperationArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getWorkspaceApiOperation(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the details of the API Operation specified by its identifier.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkspaceApiOperationPlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetWorkspaceApiOperationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.GetWorkspaceApiOperationResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetWorkspaceApiOperationPlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getWorkspaceApiOperationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the policy configuration at the API Operation level.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkspaceApiOperationPolicy(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetWorkspaceApiOperationPolicyArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.GetWorkspaceApiOperationPolicyResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetWorkspaceApiOperationPolicyArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getWorkspaceApiOperationPolicy(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the policy configuration at the API Operation level.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkspaceApiOperationPolicyPlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetWorkspaceApiOperationPolicyPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.GetWorkspaceApiOperationPolicyResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetWorkspaceApiOperationPolicyPlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getWorkspaceApiOperationPolicyPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the policy configuration at the API level.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkspaceApiPolicy(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetWorkspaceApiPolicyArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.GetWorkspaceApiPolicyResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetWorkspaceApiPolicyArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getWorkspaceApiPolicy(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the policy configuration at the API level.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkspaceApiPolicyPlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetWorkspaceApiPolicyPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.GetWorkspaceApiPolicyResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetWorkspaceApiPolicyPlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getWorkspaceApiPolicyPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Returns the details of an API release.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkspaceApiRelease(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetWorkspaceApiReleaseArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.GetWorkspaceApiReleaseResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetWorkspaceApiReleaseArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getWorkspaceApiRelease(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns the details of an API release.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkspaceApiReleasePlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetWorkspaceApiReleasePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.GetWorkspaceApiReleaseResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetWorkspaceApiReleasePlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getWorkspaceApiReleasePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the schema configuration at the API level.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkspaceApiSchema(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetWorkspaceApiSchemaArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.GetWorkspaceApiSchemaResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetWorkspaceApiSchemaArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getWorkspaceApiSchema(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the schema configuration at the API level.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkspaceApiSchemaPlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetWorkspaceApiSchemaPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.GetWorkspaceApiSchemaResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetWorkspaceApiSchemaPlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getWorkspaceApiSchemaPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the details of the Api Version Set specified by its identifier.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkspaceApiVersionSet(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetWorkspaceApiVersionSetArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.GetWorkspaceApiVersionSetResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetWorkspaceApiVersionSetArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getWorkspaceApiVersionSet(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the details of the Api Version Set specified by its identifier.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkspaceApiVersionSetPlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetWorkspaceApiVersionSetPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.GetWorkspaceApiVersionSetResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetWorkspaceApiVersionSetPlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getWorkspaceApiVersionSetPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the details of the backend specified by its identifier.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkspaceBackend(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetWorkspaceBackendArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.GetWorkspaceBackendResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetWorkspaceBackendArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getWorkspaceBackend(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the details of the backend specified by its identifier.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkspaceBackendPlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetWorkspaceBackendPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.GetWorkspaceBackendResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetWorkspaceBackendPlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getWorkspaceBackendPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the details of the certificate specified by its identifier.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkspaceCertificate(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetWorkspaceCertificateArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.GetWorkspaceCertificateResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetWorkspaceCertificateArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getWorkspaceCertificate(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the details of the certificate specified by its identifier.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkspaceCertificatePlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetWorkspaceCertificatePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.GetWorkspaceCertificateResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetWorkspaceCertificatePlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getWorkspaceCertificatePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the details of the Diagnostic specified by its identifier.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkspaceDiagnostic(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetWorkspaceDiagnosticArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.GetWorkspaceDiagnosticResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetWorkspaceDiagnosticArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getWorkspaceDiagnostic(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the details of the Diagnostic specified by its identifier.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkspaceDiagnosticPlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetWorkspaceDiagnosticPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.GetWorkspaceDiagnosticResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetWorkspaceDiagnosticPlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getWorkspaceDiagnosticPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the details of the Schema specified by its identifier.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkspaceGlobalSchema(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetWorkspaceGlobalSchemaArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.GetWorkspaceGlobalSchemaResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetWorkspaceGlobalSchemaArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getWorkspaceGlobalSchema(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the details of the Schema specified by its identifier.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkspaceGlobalSchemaPlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetWorkspaceGlobalSchemaPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.GetWorkspaceGlobalSchemaResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetWorkspaceGlobalSchemaPlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getWorkspaceGlobalSchemaPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the details of the group specified by its identifier.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkspaceGroup(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetWorkspaceGroupArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.GetWorkspaceGroupResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetWorkspaceGroupArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getWorkspaceGroup(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the details of the group specified by its identifier.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkspaceGroupPlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetWorkspaceGroupPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.GetWorkspaceGroupResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetWorkspaceGroupPlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getWorkspaceGroupPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the details of the logger specified by its identifier.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkspaceLogger(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetWorkspaceLoggerArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.GetWorkspaceLoggerResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetWorkspaceLoggerArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getWorkspaceLogger(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the details of the logger specified by its identifier.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkspaceLoggerPlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetWorkspaceLoggerPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.GetWorkspaceLoggerResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetWorkspaceLoggerPlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getWorkspaceLoggerPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the details of the named value specified by its identifier.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkspaceNamedValue(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetWorkspaceNamedValueArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.GetWorkspaceNamedValueResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetWorkspaceNamedValueArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getWorkspaceNamedValue(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the details of the named value specified by its identifier.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkspaceNamedValuePlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetWorkspaceNamedValuePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.GetWorkspaceNamedValueResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetWorkspaceNamedValuePlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getWorkspaceNamedValuePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the policy configuration at the API level.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkspacePolicy(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetWorkspacePolicyArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.GetWorkspacePolicyResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetWorkspacePolicyArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getWorkspacePolicy(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the policy configuration at the API level.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkspacePolicyPlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetWorkspacePolicyPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.GetWorkspacePolicyResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetWorkspacePolicyPlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getWorkspacePolicyPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a policy fragment.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkspacePolicyFragment(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetWorkspacePolicyFragmentArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.GetWorkspacePolicyFragmentResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetWorkspacePolicyFragmentArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getWorkspacePolicyFragment(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a policy fragment.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkspacePolicyFragmentPlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetWorkspacePolicyFragmentPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.GetWorkspacePolicyFragmentResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetWorkspacePolicyFragmentPlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getWorkspacePolicyFragmentPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the details of the product specified by its identifier.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkspaceProduct(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetWorkspaceProductArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.GetWorkspaceProductResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetWorkspaceProductArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getWorkspaceProduct(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the details of the product specified by its identifier.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkspaceProductPlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetWorkspaceProductPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.GetWorkspaceProductResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetWorkspaceProductPlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getWorkspaceProductPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the API link for the product.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkspaceProductApiLink(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetWorkspaceProductApiLinkArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.GetWorkspaceProductApiLinkResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetWorkspaceProductApiLinkArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getWorkspaceProductApiLink(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the API link for the product.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkspaceProductApiLinkPlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetWorkspaceProductApiLinkPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.GetWorkspaceProductApiLinkResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetWorkspaceProductApiLinkPlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getWorkspaceProductApiLinkPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the group link for the product.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkspaceProductGroupLink(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetWorkspaceProductGroupLinkArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.GetWorkspaceProductGroupLinkResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetWorkspaceProductGroupLinkArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getWorkspaceProductGroupLink(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the group link for the product.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkspaceProductGroupLinkPlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetWorkspaceProductGroupLinkPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.GetWorkspaceProductGroupLinkResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetWorkspaceProductGroupLinkPlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getWorkspaceProductGroupLinkPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the policy configuration at the Product level.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkspaceProductPolicy(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetWorkspaceProductPolicyArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.GetWorkspaceProductPolicyResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetWorkspaceProductPolicyArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getWorkspaceProductPolicy(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the policy configuration at the Product level.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkspaceProductPolicyPlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetWorkspaceProductPolicyPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.GetWorkspaceProductPolicyResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetWorkspaceProductPolicyPlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getWorkspaceProductPolicyPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the specified Subscription entity.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkspaceSubscription(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetWorkspaceSubscriptionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.GetWorkspaceSubscriptionResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetWorkspaceSubscriptionArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getWorkspaceSubscription(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the specified Subscription entity.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkspaceSubscriptionPlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetWorkspaceSubscriptionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.GetWorkspaceSubscriptionResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetWorkspaceSubscriptionPlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getWorkspaceSubscriptionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the details of the tag specified by its identifier.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkspaceTag(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetWorkspaceTagArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.GetWorkspaceTagResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetWorkspaceTagArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getWorkspaceTag(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the details of the tag specified by its identifier.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkspaceTagPlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetWorkspaceTagPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.GetWorkspaceTagResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetWorkspaceTagPlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getWorkspaceTagPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the API link for the tag.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkspaceTagApiLink(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetWorkspaceTagApiLinkArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.GetWorkspaceTagApiLinkResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetWorkspaceTagApiLinkArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getWorkspaceTagApiLink(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the API link for the tag.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkspaceTagApiLinkPlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetWorkspaceTagApiLinkPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.GetWorkspaceTagApiLinkResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetWorkspaceTagApiLinkPlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getWorkspaceTagApiLinkPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the operation link for the tag.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkspaceTagOperationLink(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetWorkspaceTagOperationLinkArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.GetWorkspaceTagOperationLinkResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetWorkspaceTagOperationLinkArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getWorkspaceTagOperationLink(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the operation link for the tag.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkspaceTagOperationLinkPlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetWorkspaceTagOperationLinkPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.GetWorkspaceTagOperationLinkResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetWorkspaceTagOperationLinkPlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getWorkspaceTagOperationLinkPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the product link for the tag.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkspaceTagProductLink(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetWorkspaceTagProductLinkArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.GetWorkspaceTagProductLinkResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetWorkspaceTagProductLinkArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getWorkspaceTagProductLink(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the product link for the tag.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkspaceTagProductLinkPlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.GetWorkspaceTagProductLinkPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.GetWorkspaceTagProductLinkResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.GetWorkspaceTagProductLinkPlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.getWorkspaceTagProductLinkPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the client secret details of the authorization server.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listAuthorizationServerSecrets(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.ListAuthorizationServerSecretsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.ListAuthorizationServerSecretsResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.ListAuthorizationServerSecretsArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.listAuthorizationServerSecrets(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the client secret details of the authorization server.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listAuthorizationServerSecretsPlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.ListAuthorizationServerSecretsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.ListAuthorizationServerSecretsResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.ListAuthorizationServerSecretsPlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.listAuthorizationServerSecretsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Retrived client application secrets.
     * 
     * Uses Azure REST API version 2024-10-01-preview.
     * 
     * Other available API versions: 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listClientApplicationSecrets(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.ListClientApplicationSecretsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.ListClientApplicationSecretsResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.ListClientApplicationSecretsArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.listClientApplicationSecrets(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Retrived client application secrets.
     * 
     * Uses Azure REST API version 2024-10-01-preview.
     * 
     * Other available API versions: 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listClientApplicationSecretsPlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.ListClientApplicationSecretsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.ListClientApplicationSecretsResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.ListClientApplicationSecretsPlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.listClientApplicationSecretsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the secret validation key of the DelegationSettings.
     * 
     * Uses Azure REST API version 2021-08-01.
     * 
     * Other available API versions: 2021-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listDelegationSettingSecrets(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.ListDelegationSettingSecretsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.ListDelegationSettingSecretsResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.ListDelegationSettingSecretsArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.listDelegationSettingSecrets(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the secret validation key of the DelegationSettings.
     * 
     * Uses Azure REST API version 2021-08-01.
     * 
     * Other available API versions: 2021-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listDelegationSettingSecretsPlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.ListDelegationSettingSecretsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.ListDelegationSettingSecretsResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.ListDelegationSettingSecretsPlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.listDelegationSettingSecretsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Create new debug credentials for gateway.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listGatewayDebugCredentials(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.ListGatewayDebugCredentialsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.ListGatewayDebugCredentialsResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.ListGatewayDebugCredentialsArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.listGatewayDebugCredentials(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Create new debug credentials for gateway.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listGatewayDebugCredentialsPlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.ListGatewayDebugCredentialsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.ListGatewayDebugCredentialsResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.ListGatewayDebugCredentialsPlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.listGatewayDebugCredentialsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Retrieves gateway keys.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listGatewayKeys(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.ListGatewayKeysArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.ListGatewayKeysResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.ListGatewayKeysArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.listGatewayKeys(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Retrieves gateway keys.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listGatewayKeysPlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.ListGatewayKeysPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.ListGatewayKeysResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.ListGatewayKeysPlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.listGatewayKeysPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the client secret details of the Identity Provider.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listIdentityProviderSecrets(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.ListIdentityProviderSecretsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.ListIdentityProviderSecretsResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.ListIdentityProviderSecretsArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.listIdentityProviderSecrets(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the client secret details of the Identity Provider.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listIdentityProviderSecretsPlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.ListIdentityProviderSecretsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.ListIdentityProviderSecretsResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.ListIdentityProviderSecretsPlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.listIdentityProviderSecretsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the secret of the named value specified by its identifier.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listNamedValue(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.ListNamedValueArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.ListNamedValueResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.ListNamedValueArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.listNamedValue(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the secret of the named value specified by its identifier.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listNamedValuePlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.ListNamedValuePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.ListNamedValueResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.ListNamedValuePlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.listNamedValuePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the client secret details of the OpenID Connect Provider.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listOpenIdConnectProviderSecrets(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.ListOpenIdConnectProviderSecretsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.ListOpenIdConnectProviderSecretsResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.ListOpenIdConnectProviderSecretsArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.listOpenIdConnectProviderSecrets(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the client secret details of the OpenID Connect Provider.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listOpenIdConnectProviderSecretsPlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.ListOpenIdConnectProviderSecretsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.ListOpenIdConnectProviderSecretsResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.ListOpenIdConnectProviderSecretsPlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.listOpenIdConnectProviderSecretsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Lists policy resources that reference the policy fragment.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listPolicyFragmentReferences(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.ListPolicyFragmentReferencesArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.ListPolicyFragmentReferencesResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.ListPolicyFragmentReferencesArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.listPolicyFragmentReferences(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Lists policy resources that reference the policy fragment.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listPolicyFragmentReferencesPlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.ListPolicyFragmentReferencesPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.ListPolicyFragmentReferencesResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.ListPolicyFragmentReferencesPlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.listPolicyFragmentReferencesPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the specified Subscription keys.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listSubscriptionSecrets(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.ListSubscriptionSecretsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.ListSubscriptionSecretsResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.ListSubscriptionSecretsArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.listSubscriptionSecrets(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the specified Subscription keys.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listSubscriptionSecretsPlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.ListSubscriptionSecretsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.ListSubscriptionSecretsResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.ListSubscriptionSecretsPlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.listSubscriptionSecretsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get tenant access information details.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listTenantAccessSecrets(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.ListTenantAccessSecretsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.ListTenantAccessSecretsResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.ListTenantAccessSecretsArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.listTenantAccessSecrets(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get tenant access information details.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listTenantAccessSecretsPlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.ListTenantAccessSecretsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.ListTenantAccessSecretsResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.ListTenantAccessSecretsPlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.listTenantAccessSecretsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the secret of the named value specified by its identifier.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listWorkspaceNamedValue(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.ListWorkspaceNamedValueArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.ListWorkspaceNamedValueResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.ListWorkspaceNamedValueArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.listWorkspaceNamedValue(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the secret of the named value specified by its identifier.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listWorkspaceNamedValuePlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.ListWorkspaceNamedValuePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.ListWorkspaceNamedValueResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.ListWorkspaceNamedValuePlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.listWorkspaceNamedValuePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Lists policy resources that reference the policy fragment.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listWorkspacePolicyFragmentReferences(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.ListWorkspacePolicyFragmentReferencesArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.ListWorkspacePolicyFragmentReferencesResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.ListWorkspacePolicyFragmentReferencesArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.listWorkspacePolicyFragmentReferences(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Lists policy resources that reference the policy fragment.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listWorkspacePolicyFragmentReferencesPlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.ListWorkspacePolicyFragmentReferencesPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.ListWorkspacePolicyFragmentReferencesResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.ListWorkspacePolicyFragmentReferencesPlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.listWorkspacePolicyFragmentReferencesPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the specified Subscription keys.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listWorkspaceSubscriptionSecrets(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.ListWorkspaceSubscriptionSecretsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apimanagement.outputs.ListWorkspaceSubscriptionSecretsResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.ListWorkspaceSubscriptionSecretsArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.listWorkspaceSubscriptionSecrets(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the specified Subscription keys.
     * 
     * Uses Azure REST API version 2024-05-01.
     * 
     * Other available API versions: 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listWorkspaceSubscriptionSecretsPlain(args: Endofunction[com.pulumi.azurenative.apimanagement.inputs.ListWorkspaceSubscriptionSecretsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apimanagement.outputs.ListWorkspaceSubscriptionSecretsResult] =
      val argsBuilder = com.pulumi.azurenative.apimanagement.inputs.ListWorkspaceSubscriptionSecretsPlainArgs.builder
      com.pulumi.azurenative.apimanagement.ApimanagementFunctions.listWorkspaceSubscriptionSecretsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * Authorization contract.
   * 
   * Uses Azure REST API version 2024-05-01. In version 2.x of the Azure Native provider, it used API version 2022-08-01.
   * 
   * Other available API versions: 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Authorization(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apimanagement.AuthorizationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apimanagement.AuthorizationArgs.builder
    com.pulumi.azurenative.apimanagement.Authorization(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Authorization access policy contract.
   * 
   * Uses Azure REST API version 2024-05-01. In version 2.x of the Azure Native provider, it used API version 2022-08-01.
   * 
   * Other available API versions: 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def AuthorizationAccessPolicy(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apimanagement.AuthorizationAccessPolicyArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apimanagement.AuthorizationAccessPolicyArgs.builder
    com.pulumi.azurenative.apimanagement.AuthorizationAccessPolicy(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Authorization Provider contract.
   * 
   * Uses Azure REST API version 2024-05-01. In version 2.x of the Azure Native provider, it used API version 2022-08-01.
   * 
   * Other available API versions: 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def AuthorizationProvider(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apimanagement.AuthorizationProviderArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apimanagement.AuthorizationProviderArgs.builder
    com.pulumi.azurenative.apimanagement.AuthorizationProvider(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * External OAuth authorization server settings.
   * 
   * Uses Azure REST API version 2024-05-01. In version 2.x of the Azure Native provider, it used API version 2022-08-01.
   * 
   * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def AuthorizationServer(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apimanagement.AuthorizationServerArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apimanagement.AuthorizationServerArgs.builder
    com.pulumi.azurenative.apimanagement.AuthorizationServer(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Backend details.
   * 
   * Uses Azure REST API version 2024-05-01. In version 2.x of the Azure Native provider, it used API version 2022-08-01.
   * 
   * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Backend(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apimanagement.BackendArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apimanagement.BackendArgs.builder
    com.pulumi.azurenative.apimanagement.Backend(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Cache details.
   * 
   * Uses Azure REST API version 2024-05-01. In version 2.x of the Azure Native provider, it used API version 2022-08-01.
   * 
   * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Cache(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apimanagement.CacheArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apimanagement.CacheArgs.builder
    com.pulumi.azurenative.apimanagement.Cache(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Certificate details.
   * 
   * Uses Azure REST API version 2024-05-01. In version 2.x of the Azure Native provider, it used API version 2022-08-01.
   * 
   * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Certificate(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apimanagement.CertificateArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apimanagement.CertificateArgs.builder
    com.pulumi.azurenative.apimanagement.Certificate(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Client application details.
   * 
   * Uses Azure REST API version 2024-10-01-preview.
   * 
   * Other available API versions: 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ClientApplication(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apimanagement.ClientApplicationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apimanagement.ClientApplicationArgs.builder
    com.pulumi.azurenative.apimanagement.ClientApplication(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Specifies Client Application - Product link assignment
   * 
   * Uses Azure REST API version 2024-10-01-preview.
   * 
   * Other available API versions: 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ClientApplicationProductLink(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apimanagement.ClientApplicationProductLinkArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apimanagement.ClientApplicationProductLinkArgs.builder
    com.pulumi.azurenative.apimanagement.ClientApplicationProductLink(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Content type contract details.
   * 
   * Uses Azure REST API version 2024-05-01. In version 2.x of the Azure Native provider, it used API version 2022-08-01.
   * 
   * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ContentItem(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apimanagement.ContentItemArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apimanagement.ContentItemArgs.builder
    com.pulumi.azurenative.apimanagement.ContentItem(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Content type contract details.
   * 
   * Uses Azure REST API version 2024-05-01. In version 2.x of the Azure Native provider, it used API version 2022-08-01.
   * 
   * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ContentType(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apimanagement.ContentTypeArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.apimanagement.ContentTypeArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    com.pulumi.azurenative.apimanagement.ContentType(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Diagnostic details.
   * 
   * Uses Azure REST API version 2024-05-01. In version 2.x of the Azure Native provider, it used API version 2022-08-01.
   * 
   * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Diagnostic(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apimanagement.DiagnosticArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apimanagement.DiagnosticArgs.builder
    com.pulumi.azurenative.apimanagement.Diagnostic(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Markdown documentation details.
   * 
   * Uses Azure REST API version 2024-05-01. In version 2.x of the Azure Native provider, it used API version 2022-08-01.
   * 
   * Other available API versions: 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Documentation(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apimanagement.DocumentationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apimanagement.DocumentationArgs.builder
    com.pulumi.azurenative.apimanagement.Documentation(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Email Template details.
   * 
   * Uses Azure REST API version 2024-05-01. In version 2.x of the Azure Native provider, it used API version 2022-08-01.
   * 
   * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def EmailTemplate(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apimanagement.EmailTemplateArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apimanagement.EmailTemplateArgs.builder
    com.pulumi.azurenative.apimanagement.EmailTemplate(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Gateway details.
   * 
   * Uses Azure REST API version 2024-05-01. In version 2.x of the Azure Native provider, it used API version 2022-08-01.
   * 
   * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Gateway(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apimanagement.GatewayArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apimanagement.GatewayArgs.builder
    com.pulumi.azurenative.apimanagement.Gateway(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * API details.
   * 
   * Uses Azure REST API version 2024-05-01. In version 2.x of the Azure Native provider, it used API version 2022-08-01.
   * 
   * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def GatewayApiEntityTag(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apimanagement.GatewayApiEntityTagArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apimanagement.GatewayApiEntityTagArgs.builder
    com.pulumi.azurenative.apimanagement.GatewayApiEntityTag(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Gateway certificate authority details.
   * 
   * Uses Azure REST API version 2024-05-01. In version 2.x of the Azure Native provider, it used API version 2022-08-01.
   * 
   * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def GatewayCertificateAuthority(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apimanagement.GatewayCertificateAuthorityArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apimanagement.GatewayCertificateAuthorityArgs.builder
    com.pulumi.azurenative.apimanagement.GatewayCertificateAuthority(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Gateway hostname configuration details.
   * 
   * Uses Azure REST API version 2024-05-01. In version 2.x of the Azure Native provider, it used API version 2022-08-01.
   * 
   * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def GatewayHostnameConfiguration(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apimanagement.GatewayHostnameConfigurationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apimanagement.GatewayHostnameConfigurationArgs.builder
    com.pulumi.azurenative.apimanagement.GatewayHostnameConfiguration(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Global Schema Contract details.
   * 
   * Uses Azure REST API version 2024-05-01. In version 2.x of the Azure Native provider, it used API version 2022-08-01.
   * 
   * Other available API versions: 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def GlobalSchema(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apimanagement.GlobalSchemaArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apimanagement.GlobalSchemaArgs.builder
    com.pulumi.azurenative.apimanagement.GlobalSchema(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * GraphQL API Resolver details.
   * 
   * Uses Azure REST API version 2024-05-01. In version 2.x of the Azure Native provider, it used API version 2022-08-01.
   * 
   * Other available API versions: 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def GraphQLApiResolver(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apimanagement.GraphQLApiResolverArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apimanagement.GraphQLApiResolverArgs.builder
    com.pulumi.azurenative.apimanagement.GraphQLApiResolver(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Policy Contract details.
   * 
   * Uses Azure REST API version 2024-05-01. In version 2.x of the Azure Native provider, it used API version 2022-08-01.
   * 
   * Other available API versions: 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def GraphQLApiResolverPolicy(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apimanagement.GraphQLApiResolverPolicyArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apimanagement.GraphQLApiResolverPolicyArgs.builder
    com.pulumi.azurenative.apimanagement.GraphQLApiResolverPolicy(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Contract details.
   * 
   * Uses Azure REST API version 2024-05-01. In version 2.x of the Azure Native provider, it used API version 2022-08-01.
   * 
   * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Group(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apimanagement.GroupArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apimanagement.GroupArgs.builder
    com.pulumi.azurenative.apimanagement.Group(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * User details.
   * 
   * Uses Azure REST API version 2024-05-01. In version 2.x of the Azure Native provider, it used API version 2022-08-01.
   * 
   * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def GroupUser(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apimanagement.GroupUserArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apimanagement.GroupUserArgs.builder
    com.pulumi.azurenative.apimanagement.GroupUser(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Identity Provider details.
   * 
   * Uses Azure REST API version 2024-05-01. In version 2.x of the Azure Native provider, it used API version 2022-08-01.
   * 
   * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def IdentityProvider(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apimanagement.IdentityProviderArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apimanagement.IdentityProviderArgs.builder
    com.pulumi.azurenative.apimanagement.IdentityProvider(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Logger details.
   * 
   * Uses Azure REST API version 2024-05-01. In version 2.x of the Azure Native provider, it used API version 2022-08-01.
   * 
   * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Logger(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apimanagement.LoggerArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apimanagement.LoggerArgs.builder
    com.pulumi.azurenative.apimanagement.Logger(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * NamedValue details.
   * 
   * Uses Azure REST API version 2024-05-01. In version 2.x of the Azure Native provider, it used API version 2022-08-01.
   * 
   * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def NamedValue(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apimanagement.NamedValueArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apimanagement.NamedValueArgs.builder
    com.pulumi.azurenative.apimanagement.NamedValue(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Recipient Email details.
   * 
   * Uses Azure REST API version 2024-05-01. In version 2.x of the Azure Native provider, it used API version 2022-08-01.
   * 
   * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def NotificationRecipientEmail(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apimanagement.NotificationRecipientEmailArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apimanagement.NotificationRecipientEmailArgs.builder
    com.pulumi.azurenative.apimanagement.NotificationRecipientEmail(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Recipient User details.
   * 
   * Uses Azure REST API version 2024-05-01. In version 2.x of the Azure Native provider, it used API version 2022-08-01.
   * 
   * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def NotificationRecipientUser(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apimanagement.NotificationRecipientUserArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apimanagement.NotificationRecipientUserArgs.builder
    com.pulumi.azurenative.apimanagement.NotificationRecipientUser(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * OpenId Connect Provider details.
   * 
   * Uses Azure REST API version 2024-05-01. In version 2.x of the Azure Native provider, it used API version 2022-08-01.
   * 
   * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def OpenIdConnectProvider(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apimanagement.OpenIdConnectProviderArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apimanagement.OpenIdConnectProviderArgs.builder
    com.pulumi.azurenative.apimanagement.OpenIdConnectProvider(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Policy Contract details.
   * 
   * Uses Azure REST API version 2024-05-01. In version 2.x of the Azure Native provider, it used API version 2022-08-01.
   * 
   * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Policy(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apimanagement.PolicyArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apimanagement.PolicyArgs.builder
    com.pulumi.azurenative.apimanagement.Policy(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Policy fragment contract details.
   * 
   * Uses Azure REST API version 2024-05-01. In version 2.x of the Azure Native provider, it used API version 2022-08-01.
   * 
   * Other available API versions: 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def PolicyFragment(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apimanagement.PolicyFragmentArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apimanagement.PolicyFragmentArgs.builder
    com.pulumi.azurenative.apimanagement.PolicyFragment(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Policy restriction contract details.
   * 
   * Uses Azure REST API version 2024-05-01. In version 2.x of the Azure Native provider, it used API version 2023-05-01-preview.
   * 
   * Other available API versions: 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def PolicyRestriction(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apimanagement.PolicyRestrictionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apimanagement.PolicyRestrictionArgs.builder
    com.pulumi.azurenative.apimanagement.PolicyRestriction(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The Private Endpoint Connection resource.
   * 
   * Uses Azure REST API version 2024-05-01. In version 2.x of the Azure Native provider, it used API version 2022-08-01.
   * 
   * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def PrivateEndpointConnectionByName(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apimanagement.PrivateEndpointConnectionByNameArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apimanagement.PrivateEndpointConnectionByNameArgs.builder
    com.pulumi.azurenative.apimanagement.PrivateEndpointConnectionByName(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Product details.
   * 
   * Uses Azure REST API version 2024-05-01. In version 2.x of the Azure Native provider, it used API version 2022-08-01.
   * 
   * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Product(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apimanagement.ProductArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apimanagement.ProductArgs.builder
    com.pulumi.azurenative.apimanagement.Product(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * API details.
   * 
   * Uses Azure REST API version 2024-05-01. In version 2.x of the Azure Native provider, it used API version 2022-08-01.
   * 
   * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ProductApi(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apimanagement.ProductApiArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apimanagement.ProductApiArgs.builder
    com.pulumi.azurenative.apimanagement.ProductApi(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Product-API link details.
   * 
   * Uses Azure REST API version 2024-05-01. In version 2.x of the Azure Native provider, it used API version 2022-09-01-preview.
   * 
   * Other available API versions: 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ProductApiLink(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apimanagement.ProductApiLinkArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apimanagement.ProductApiLinkArgs.builder
    com.pulumi.azurenative.apimanagement.ProductApiLink(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Contract details.
   * 
   * Uses Azure REST API version 2024-05-01. In version 2.x of the Azure Native provider, it used API version 2022-08-01.
   * 
   * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ProductGroup(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apimanagement.ProductGroupArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apimanagement.ProductGroupArgs.builder
    com.pulumi.azurenative.apimanagement.ProductGroup(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Product-group link details.
   * 
   * Uses Azure REST API version 2024-05-01. In version 2.x of the Azure Native provider, it used API version 2022-09-01-preview.
   * 
   * Other available API versions: 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ProductGroupLink(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apimanagement.ProductGroupLinkArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apimanagement.ProductGroupLinkArgs.builder
    com.pulumi.azurenative.apimanagement.ProductGroupLink(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Policy Contract details.
   * 
   * Uses Azure REST API version 2024-05-01. In version 2.x of the Azure Native provider, it used API version 2022-08-01.
   * 
   * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ProductPolicy(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apimanagement.ProductPolicyArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apimanagement.ProductPolicyArgs.builder
    com.pulumi.azurenative.apimanagement.ProductPolicy(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Wiki properties
   * 
   * Uses Azure REST API version 2024-05-01. In version 2.x of the Azure Native provider, it used API version 2022-08-01.
   * 
   * Other available API versions: 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ProductWiki(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apimanagement.ProductWikiArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apimanagement.ProductWikiArgs.builder
    com.pulumi.azurenative.apimanagement.ProductWiki(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Schema Contract details.
   * 
   * Uses Azure REST API version 2021-04-01-preview. In version 2.x of the Azure Native provider, it used API version 2021-04-01-preview.
   */
  inline def Schema(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apimanagement.SchemaArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apimanagement.SchemaArgs.builder
    com.pulumi.azurenative.apimanagement.Schema(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Subscription details.
   * 
   * Uses Azure REST API version 2024-05-01. In version 2.x of the Azure Native provider, it used API version 2022-08-01.
   * 
   * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Subscription(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apimanagement.SubscriptionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apimanagement.SubscriptionArgs.builder
    com.pulumi.azurenative.apimanagement.Subscription(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Tag Contract details.
   * 
   * Uses Azure REST API version 2024-05-01. In version 2.x of the Azure Native provider, it used API version 2022-08-01.
   * 
   * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Tag(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apimanagement.TagArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apimanagement.TagArgs.builder
    com.pulumi.azurenative.apimanagement.Tag(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Tag-API link details.
   * 
   * Uses Azure REST API version 2024-05-01. In version 2.x of the Azure Native provider, it used API version 2022-09-01-preview.
   * 
   * Other available API versions: 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def TagApiLink(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apimanagement.TagApiLinkArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apimanagement.TagApiLinkArgs.builder
    com.pulumi.azurenative.apimanagement.TagApiLink(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Tag Contract details.
   * 
   * Uses Azure REST API version 2024-05-01. In version 2.x of the Azure Native provider, it used API version 2022-08-01.
   * 
   * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def TagByApi(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apimanagement.TagByApiArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apimanagement.TagByApiArgs.builder
    com.pulumi.azurenative.apimanagement.TagByApi(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Tag Contract details.
   * 
   * Uses Azure REST API version 2024-05-01. In version 2.x of the Azure Native provider, it used API version 2022-08-01.
   * 
   * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def TagByOperation(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apimanagement.TagByOperationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apimanagement.TagByOperationArgs.builder
    com.pulumi.azurenative.apimanagement.TagByOperation(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Tag Contract details.
   * 
   * Uses Azure REST API version 2024-05-01. In version 2.x of the Azure Native provider, it used API version 2022-08-01.
   * 
   * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def TagByProduct(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apimanagement.TagByProductArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apimanagement.TagByProductArgs.builder
    com.pulumi.azurenative.apimanagement.TagByProduct(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Tag-operation link details.
   * 
   * Uses Azure REST API version 2024-05-01. In version 2.x of the Azure Native provider, it used API version 2022-09-01-preview.
   * 
   * Other available API versions: 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def TagOperationLink(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apimanagement.TagOperationLinkArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apimanagement.TagOperationLinkArgs.builder
    com.pulumi.azurenative.apimanagement.TagOperationLink(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Tag-product link details.
   * 
   * Uses Azure REST API version 2024-05-01. In version 2.x of the Azure Native provider, it used API version 2022-09-01-preview.
   * 
   * Other available API versions: 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def TagProductLink(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apimanagement.TagProductLinkArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apimanagement.TagProductLinkArgs.builder
    com.pulumi.azurenative.apimanagement.TagProductLink(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * User details.
   * 
   * Uses Azure REST API version 2024-05-01. In version 2.x of the Azure Native provider, it used API version 2022-08-01.
   * 
   * Other available API versions: 2021-04-01-preview, 2021-08-01, 2021-12-01-preview, 2022-04-01-preview, 2022-08-01, 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def User(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apimanagement.UserArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apimanagement.UserArgs.builder
    com.pulumi.azurenative.apimanagement.User(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Workspace details.
   * 
   * Uses Azure REST API version 2024-05-01. In version 2.x of the Azure Native provider, it used API version 2022-09-01-preview.
   * 
   * Other available API versions: 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Workspace(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apimanagement.WorkspaceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apimanagement.WorkspaceArgs.builder
    com.pulumi.azurenative.apimanagement.Workspace(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * API details.
   * 
   * Uses Azure REST API version 2024-05-01. In version 2.x of the Azure Native provider, it used API version 2022-09-01-preview.
   * 
   * Other available API versions: 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def WorkspaceApi(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apimanagement.WorkspaceApiArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apimanagement.WorkspaceApiArgs.builder
    com.pulumi.azurenative.apimanagement.WorkspaceApi(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Diagnostic details.
   * 
   * Uses Azure REST API version 2024-05-01. In version 2.x of the Azure Native provider, it used API version 2023-09-01-preview.
   * 
   * Other available API versions: 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def WorkspaceApiDiagnostic(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apimanagement.WorkspaceApiDiagnosticArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apimanagement.WorkspaceApiDiagnosticArgs.builder
    com.pulumi.azurenative.apimanagement.WorkspaceApiDiagnostic(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * API Operation details.
   * 
   * Uses Azure REST API version 2024-05-01. In version 2.x of the Azure Native provider, it used API version 2022-09-01-preview.
   * 
   * Other available API versions: 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def WorkspaceApiOperation(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apimanagement.WorkspaceApiOperationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apimanagement.WorkspaceApiOperationArgs.builder
    com.pulumi.azurenative.apimanagement.WorkspaceApiOperation(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Policy Contract details.
   * 
   * Uses Azure REST API version 2024-05-01. In version 2.x of the Azure Native provider, it used API version 2022-09-01-preview.
   * 
   * Other available API versions: 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def WorkspaceApiOperationPolicy(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apimanagement.WorkspaceApiOperationPolicyArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apimanagement.WorkspaceApiOperationPolicyArgs.builder
    com.pulumi.azurenative.apimanagement.WorkspaceApiOperationPolicy(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Policy Contract details.
   * 
   * Uses Azure REST API version 2024-05-01. In version 2.x of the Azure Native provider, it used API version 2022-09-01-preview.
   * 
   * Other available API versions: 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def WorkspaceApiPolicy(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apimanagement.WorkspaceApiPolicyArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apimanagement.WorkspaceApiPolicyArgs.builder
    com.pulumi.azurenative.apimanagement.WorkspaceApiPolicy(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * ApiRelease details.
   * 
   * Uses Azure REST API version 2024-05-01. In version 2.x of the Azure Native provider, it used API version 2022-09-01-preview.
   * 
   * Other available API versions: 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def WorkspaceApiRelease(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apimanagement.WorkspaceApiReleaseArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apimanagement.WorkspaceApiReleaseArgs.builder
    com.pulumi.azurenative.apimanagement.WorkspaceApiRelease(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * API Schema Contract details.
   * 
   * Uses Azure REST API version 2024-05-01. In version 2.x of the Azure Native provider, it used API version 2022-09-01-preview.
   * 
   * Other available API versions: 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def WorkspaceApiSchema(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apimanagement.WorkspaceApiSchemaArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apimanagement.WorkspaceApiSchemaArgs.builder
    com.pulumi.azurenative.apimanagement.WorkspaceApiSchema(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * API Version Set Contract details.
   * 
   * Uses Azure REST API version 2024-05-01. In version 2.x of the Azure Native provider, it used API version 2022-09-01-preview.
   * 
   * Other available API versions: 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def WorkspaceApiVersionSet(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apimanagement.WorkspaceApiVersionSetArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apimanagement.WorkspaceApiVersionSetArgs.builder
    com.pulumi.azurenative.apimanagement.WorkspaceApiVersionSet(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Backend details.
   * 
   * Uses Azure REST API version 2024-05-01. In version 2.x of the Azure Native provider, it used API version 2023-09-01-preview.
   * 
   * Other available API versions: 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def WorkspaceBackend(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apimanagement.WorkspaceBackendArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apimanagement.WorkspaceBackendArgs.builder
    com.pulumi.azurenative.apimanagement.WorkspaceBackend(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Certificate details.
   * 
   * Uses Azure REST API version 2024-05-01. In version 2.x of the Azure Native provider, it used API version 2023-09-01-preview.
   * 
   * Other available API versions: 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def WorkspaceCertificate(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apimanagement.WorkspaceCertificateArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apimanagement.WorkspaceCertificateArgs.builder
    com.pulumi.azurenative.apimanagement.WorkspaceCertificate(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Diagnostic details.
   * 
   * Uses Azure REST API version 2024-05-01. In version 2.x of the Azure Native provider, it used API version 2023-09-01-preview.
   * 
   * Other available API versions: 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def WorkspaceDiagnostic(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apimanagement.WorkspaceDiagnosticArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apimanagement.WorkspaceDiagnosticArgs.builder
    com.pulumi.azurenative.apimanagement.WorkspaceDiagnostic(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Global Schema Contract details.
   * 
   * Uses Azure REST API version 2024-05-01. In version 2.x of the Azure Native provider, it used API version 2022-09-01-preview.
   * 
   * Other available API versions: 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def WorkspaceGlobalSchema(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apimanagement.WorkspaceGlobalSchemaArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apimanagement.WorkspaceGlobalSchemaArgs.builder
    com.pulumi.azurenative.apimanagement.WorkspaceGlobalSchema(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Contract details.
   * 
   * Uses Azure REST API version 2024-05-01. In version 2.x of the Azure Native provider, it used API version 2022-09-01-preview.
   * 
   * Other available API versions: 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def WorkspaceGroup(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apimanagement.WorkspaceGroupArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apimanagement.WorkspaceGroupArgs.builder
    com.pulumi.azurenative.apimanagement.WorkspaceGroup(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * User details.
   * 
   * Uses Azure REST API version 2024-05-01. In version 2.x of the Azure Native provider, it used API version 2022-09-01-preview.
   * 
   * Other available API versions: 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def WorkspaceGroupUser(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apimanagement.WorkspaceGroupUserArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apimanagement.WorkspaceGroupUserArgs.builder
    com.pulumi.azurenative.apimanagement.WorkspaceGroupUser(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Logger details.
   * 
   * Uses Azure REST API version 2024-05-01. In version 2.x of the Azure Native provider, it used API version 2023-09-01-preview.
   * 
   * Other available API versions: 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def WorkspaceLogger(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apimanagement.WorkspaceLoggerArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apimanagement.WorkspaceLoggerArgs.builder
    com.pulumi.azurenative.apimanagement.WorkspaceLogger(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * NamedValue details.
   * 
   * Uses Azure REST API version 2024-05-01. In version 2.x of the Azure Native provider, it used API version 2022-09-01-preview.
   * 
   * Other available API versions: 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def WorkspaceNamedValue(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apimanagement.WorkspaceNamedValueArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apimanagement.WorkspaceNamedValueArgs.builder
    com.pulumi.azurenative.apimanagement.WorkspaceNamedValue(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Recipient Email details.
   * 
   * Uses Azure REST API version 2024-05-01. In version 2.x of the Azure Native provider, it used API version 2022-09-01-preview.
   * 
   * Other available API versions: 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def WorkspaceNotificationRecipientEmail(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apimanagement.WorkspaceNotificationRecipientEmailArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apimanagement.WorkspaceNotificationRecipientEmailArgs.builder
    com.pulumi.azurenative.apimanagement.WorkspaceNotificationRecipientEmail(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Recipient User details.
   * 
   * Uses Azure REST API version 2024-05-01. In version 2.x of the Azure Native provider, it used API version 2022-09-01-preview.
   * 
   * Other available API versions: 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def WorkspaceNotificationRecipientUser(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apimanagement.WorkspaceNotificationRecipientUserArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apimanagement.WorkspaceNotificationRecipientUserArgs.builder
    com.pulumi.azurenative.apimanagement.WorkspaceNotificationRecipientUser(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Policy Contract details.
   * 
   * Uses Azure REST API version 2024-05-01. In version 2.x of the Azure Native provider, it used API version 2022-09-01-preview.
   * 
   * Other available API versions: 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def WorkspacePolicy(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apimanagement.WorkspacePolicyArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apimanagement.WorkspacePolicyArgs.builder
    com.pulumi.azurenative.apimanagement.WorkspacePolicy(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Policy fragment contract details.
   * 
   * Uses Azure REST API version 2024-05-01. In version 2.x of the Azure Native provider, it used API version 2022-09-01-preview.
   * 
   * Other available API versions: 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def WorkspacePolicyFragment(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apimanagement.WorkspacePolicyFragmentArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apimanagement.WorkspacePolicyFragmentArgs.builder
    com.pulumi.azurenative.apimanagement.WorkspacePolicyFragment(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Product details.
   * 
   * Uses Azure REST API version 2024-05-01. In version 2.x of the Azure Native provider, it used API version 2022-09-01-preview.
   * 
   * Other available API versions: 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def WorkspaceProduct(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apimanagement.WorkspaceProductArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apimanagement.WorkspaceProductArgs.builder
    com.pulumi.azurenative.apimanagement.WorkspaceProduct(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Product-API link details.
   * 
   * Uses Azure REST API version 2024-05-01. In version 2.x of the Azure Native provider, it used API version 2022-09-01-preview.
   * 
   * Other available API versions: 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def WorkspaceProductApiLink(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apimanagement.WorkspaceProductApiLinkArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apimanagement.WorkspaceProductApiLinkArgs.builder
    com.pulumi.azurenative.apimanagement.WorkspaceProductApiLink(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Product-group link details.
   * 
   * Uses Azure REST API version 2024-05-01. In version 2.x of the Azure Native provider, it used API version 2022-09-01-preview.
   * 
   * Other available API versions: 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def WorkspaceProductGroupLink(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apimanagement.WorkspaceProductGroupLinkArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apimanagement.WorkspaceProductGroupLinkArgs.builder
    com.pulumi.azurenative.apimanagement.WorkspaceProductGroupLink(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Policy Contract details.
   * 
   * Uses Azure REST API version 2024-05-01. In version 2.x of the Azure Native provider, it used API version 2022-09-01-preview.
   * 
   * Other available API versions: 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def WorkspaceProductPolicy(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apimanagement.WorkspaceProductPolicyArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apimanagement.WorkspaceProductPolicyArgs.builder
    com.pulumi.azurenative.apimanagement.WorkspaceProductPolicy(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Subscription details.
   * 
   * Uses Azure REST API version 2024-05-01. In version 2.x of the Azure Native provider, it used API version 2022-09-01-preview.
   * 
   * Other available API versions: 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def WorkspaceSubscription(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apimanagement.WorkspaceSubscriptionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apimanagement.WorkspaceSubscriptionArgs.builder
    com.pulumi.azurenative.apimanagement.WorkspaceSubscription(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Tag Contract details.
   * 
   * Uses Azure REST API version 2024-05-01. In version 2.x of the Azure Native provider, it used API version 2022-09-01-preview.
   * 
   * Other available API versions: 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def WorkspaceTag(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apimanagement.WorkspaceTagArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apimanagement.WorkspaceTagArgs.builder
    com.pulumi.azurenative.apimanagement.WorkspaceTag(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Tag-API link details.
   * 
   * Uses Azure REST API version 2024-05-01. In version 2.x of the Azure Native provider, it used API version 2022-09-01-preview.
   * 
   * Other available API versions: 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def WorkspaceTagApiLink(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apimanagement.WorkspaceTagApiLinkArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apimanagement.WorkspaceTagApiLinkArgs.builder
    com.pulumi.azurenative.apimanagement.WorkspaceTagApiLink(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Tag-operation link details.
   * 
   * Uses Azure REST API version 2024-05-01. In version 2.x of the Azure Native provider, it used API version 2022-09-01-preview.
   * 
   * Other available API versions: 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def WorkspaceTagOperationLink(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apimanagement.WorkspaceTagOperationLinkArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apimanagement.WorkspaceTagOperationLinkArgs.builder
    com.pulumi.azurenative.apimanagement.WorkspaceTagOperationLink(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Tag-product link details.
   * 
   * Uses Azure REST API version 2024-05-01. In version 2.x of the Azure Native provider, it used API version 2022-09-01-preview.
   * 
   * Other available API versions: 2022-09-01-preview, 2023-03-01-preview, 2023-05-01-preview, 2023-09-01-preview, 2024-06-01-preview, 2024-10-01-preview, 2025-03-01-preview, 2025-09-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apimanagement [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def WorkspaceTagProductLink(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apimanagement.WorkspaceTagProductLinkArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apimanagement.WorkspaceTagProductLinkArgs.builder
    com.pulumi.azurenative.apimanagement.WorkspaceTagProductLink(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
