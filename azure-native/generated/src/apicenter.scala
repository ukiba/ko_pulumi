package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object apicenter:
  /**
   * API entity.
   * 
   * Uses Azure REST API version 2024-03-15-preview. In version 2.x of the Azure Native provider, it used API version 2024-03-01.
   * 
   * Other available API versions: 2024-03-01, 2024-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apicenter [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Api(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apicenter.ApiArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apicenter.ApiArgs.builder
    com.pulumi.azurenative.apicenter.Api(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * API definition entity.
   * 
   * Uses Azure REST API version 2024-03-15-preview. In version 2.x of the Azure Native provider, it used API version 2024-03-01.
   * 
   * Other available API versions: 2024-03-01, 2024-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apicenter [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ApiDefinition(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apicenter.ApiDefinitionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apicenter.ApiDefinitionArgs.builder
    com.pulumi.azurenative.apicenter.ApiDefinition(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * API source entity.
   * 
   * Uses Azure REST API version 2024-06-01-preview. In version 2.x of the Azure Native provider, it used API version 2024-06-01-preview.
   */
  inline def ApiSource(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apicenter.ApiSourceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apicenter.ApiSourceArgs.builder
    com.pulumi.azurenative.apicenter.ApiSource(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * API version entity.
   * 
   * Uses Azure REST API version 2024-03-15-preview. In version 2.x of the Azure Native provider, it used API version 2024-03-01.
   * 
   * Other available API versions: 2024-03-01, 2024-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apicenter [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ApiVersion(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apicenter.ApiVersionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apicenter.ApiVersionArgs.builder
    com.pulumi.azurenative.apicenter.ApiVersion(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object ApicenterFunctions:
    /**
     * Returns details of the API.
     * 
     * Uses Azure REST API version 2024-03-15-preview.
     * 
     * Other available API versions: 2024-03-01, 2024-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apicenter [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getApi(args: Endofunction[com.pulumi.azurenative.apicenter.inputs.GetApiArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apicenter.outputs.GetApiResult] =
      val argsBuilder = com.pulumi.azurenative.apicenter.inputs.GetApiArgs.builder
      com.pulumi.azurenative.apicenter.ApicenterFunctions.getApi(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns details of the API.
     * 
     * Uses Azure REST API version 2024-03-15-preview.
     * 
     * Other available API versions: 2024-03-01, 2024-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apicenter [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getApiPlain(args: Endofunction[com.pulumi.azurenative.apicenter.inputs.GetApiPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apicenter.outputs.GetApiResult] =
      val argsBuilder = com.pulumi.azurenative.apicenter.inputs.GetApiPlainArgs.builder
      com.pulumi.azurenative.apicenter.ApicenterFunctions.getApiPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Returns details of the API definition.
     * 
     * Uses Azure REST API version 2024-03-15-preview.
     * 
     * Other available API versions: 2024-03-01, 2024-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apicenter [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getApiDefinition(args: Endofunction[com.pulumi.azurenative.apicenter.inputs.GetApiDefinitionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apicenter.outputs.GetApiDefinitionResult] =
      val argsBuilder = com.pulumi.azurenative.apicenter.inputs.GetApiDefinitionArgs.builder
      com.pulumi.azurenative.apicenter.ApicenterFunctions.getApiDefinition(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns details of the API definition.
     * 
     * Uses Azure REST API version 2024-03-15-preview.
     * 
     * Other available API versions: 2024-03-01, 2024-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apicenter [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getApiDefinitionPlain(args: Endofunction[com.pulumi.azurenative.apicenter.inputs.GetApiDefinitionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apicenter.outputs.GetApiDefinitionResult] =
      val argsBuilder = com.pulumi.azurenative.apicenter.inputs.GetApiDefinitionPlainArgs.builder
      com.pulumi.azurenative.apicenter.ApicenterFunctions.getApiDefinitionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Returns details of the API source.
     * 
     * Uses Azure REST API version 2024-06-01-preview.
     */
    inline def getApiSource(args: Endofunction[com.pulumi.azurenative.apicenter.inputs.GetApiSourceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apicenter.outputs.GetApiSourceResult] =
      val argsBuilder = com.pulumi.azurenative.apicenter.inputs.GetApiSourceArgs.builder
      com.pulumi.azurenative.apicenter.ApicenterFunctions.getApiSource(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns details of the API source.
     * 
     * Uses Azure REST API version 2024-06-01-preview.
     */
    inline def getApiSourcePlain(args: Endofunction[com.pulumi.azurenative.apicenter.inputs.GetApiSourcePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apicenter.outputs.GetApiSourceResult] =
      val argsBuilder = com.pulumi.azurenative.apicenter.inputs.GetApiSourcePlainArgs.builder
      com.pulumi.azurenative.apicenter.ApicenterFunctions.getApiSourcePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Returns details of the API version.
     * 
     * Uses Azure REST API version 2024-03-15-preview.
     * 
     * Other available API versions: 2024-03-01, 2024-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apicenter [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getApiVersion(args: Endofunction[com.pulumi.azurenative.apicenter.inputs.GetApiVersionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apicenter.outputs.GetApiVersionResult] =
      val argsBuilder = com.pulumi.azurenative.apicenter.inputs.GetApiVersionArgs.builder
      com.pulumi.azurenative.apicenter.ApicenterFunctions.getApiVersion(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns details of the API version.
     * 
     * Uses Azure REST API version 2024-03-15-preview.
     * 
     * Other available API versions: 2024-03-01, 2024-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apicenter [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getApiVersionPlain(args: Endofunction[com.pulumi.azurenative.apicenter.inputs.GetApiVersionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apicenter.outputs.GetApiVersionResult] =
      val argsBuilder = com.pulumi.azurenative.apicenter.inputs.GetApiVersionPlainArgs.builder
      com.pulumi.azurenative.apicenter.ApicenterFunctions.getApiVersionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Returns details of the API deployment.
     * 
     * Uses Azure REST API version 2024-03-15-preview.
     * 
     * Other available API versions: 2024-03-01, 2024-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apicenter [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDeployment(args: Endofunction[com.pulumi.azurenative.apicenter.inputs.GetDeploymentArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apicenter.outputs.GetDeploymentResult] =
      val argsBuilder = com.pulumi.azurenative.apicenter.inputs.GetDeploymentArgs.builder
      com.pulumi.azurenative.apicenter.ApicenterFunctions.getDeployment(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns details of the API deployment.
     * 
     * Uses Azure REST API version 2024-03-15-preview.
     * 
     * Other available API versions: 2024-03-01, 2024-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apicenter [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDeploymentPlain(args: Endofunction[com.pulumi.azurenative.apicenter.inputs.GetDeploymentPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apicenter.outputs.GetDeploymentResult] =
      val argsBuilder = com.pulumi.azurenative.apicenter.inputs.GetDeploymentPlainArgs.builder
      com.pulumi.azurenative.apicenter.ApicenterFunctions.getDeploymentPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Returns details of the environment.
     * 
     * Uses Azure REST API version 2024-03-15-preview.
     * 
     * Other available API versions: 2024-03-01, 2024-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apicenter [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getEnvironment(args: Endofunction[com.pulumi.azurenative.apicenter.inputs.GetEnvironmentArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apicenter.outputs.GetEnvironmentResult] =
      val argsBuilder = com.pulumi.azurenative.apicenter.inputs.GetEnvironmentArgs.builder
      com.pulumi.azurenative.apicenter.ApicenterFunctions.getEnvironment(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns details of the environment.
     * 
     * Uses Azure REST API version 2024-03-15-preview.
     * 
     * Other available API versions: 2024-03-01, 2024-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apicenter [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getEnvironmentPlain(args: Endofunction[com.pulumi.azurenative.apicenter.inputs.GetEnvironmentPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apicenter.outputs.GetEnvironmentResult] =
      val argsBuilder = com.pulumi.azurenative.apicenter.inputs.GetEnvironmentPlainArgs.builder
      com.pulumi.azurenative.apicenter.ApicenterFunctions.getEnvironmentPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Returns details of the metadata schema.
     * 
     * Uses Azure REST API version 2024-03-15-preview.
     * 
     * Other available API versions: 2024-03-01, 2024-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apicenter [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getMetadataSchema(args: Endofunction[com.pulumi.azurenative.apicenter.inputs.GetMetadataSchemaArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apicenter.outputs.GetMetadataSchemaResult] =
      val argsBuilder = com.pulumi.azurenative.apicenter.inputs.GetMetadataSchemaArgs.builder
      com.pulumi.azurenative.apicenter.ApicenterFunctions.getMetadataSchema(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns details of the metadata schema.
     * 
     * Uses Azure REST API version 2024-03-15-preview.
     * 
     * Other available API versions: 2024-03-01, 2024-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apicenter [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getMetadataSchemaPlain(args: Endofunction[com.pulumi.azurenative.apicenter.inputs.GetMetadataSchemaPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apicenter.outputs.GetMetadataSchemaResult] =
      val argsBuilder = com.pulumi.azurenative.apicenter.inputs.GetMetadataSchemaPlainArgs.builder
      com.pulumi.azurenative.apicenter.ApicenterFunctions.getMetadataSchemaPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Returns details of the service.
     * 
     * Uses Azure REST API version 2024-03-15-preview.
     * 
     * Other available API versions: 2023-07-01-preview, 2024-03-01, 2024-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apicenter [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getService(args: Endofunction[com.pulumi.azurenative.apicenter.inputs.GetServiceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apicenter.outputs.GetServiceResult] =
      val argsBuilder = com.pulumi.azurenative.apicenter.inputs.GetServiceArgs.builder
      com.pulumi.azurenative.apicenter.ApicenterFunctions.getService(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns details of the service.
     * 
     * Uses Azure REST API version 2024-03-15-preview.
     * 
     * Other available API versions: 2023-07-01-preview, 2024-03-01, 2024-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apicenter [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getServicePlain(args: Endofunction[com.pulumi.azurenative.apicenter.inputs.GetServicePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apicenter.outputs.GetServiceResult] =
      val argsBuilder = com.pulumi.azurenative.apicenter.inputs.GetServicePlainArgs.builder
      com.pulumi.azurenative.apicenter.ApicenterFunctions.getServicePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Returns details of the workspace.
     * 
     * Uses Azure REST API version 2024-03-15-preview.
     * 
     * Other available API versions: 2024-03-01, 2024-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apicenter [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkspace(args: Endofunction[com.pulumi.azurenative.apicenter.inputs.GetWorkspaceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.apicenter.outputs.GetWorkspaceResult] =
      val argsBuilder = com.pulumi.azurenative.apicenter.inputs.GetWorkspaceArgs.builder
      com.pulumi.azurenative.apicenter.ApicenterFunctions.getWorkspace(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns details of the workspace.
     * 
     * Uses Azure REST API version 2024-03-15-preview.
     * 
     * Other available API versions: 2024-03-01, 2024-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apicenter [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkspacePlain(args: Endofunction[com.pulumi.azurenative.apicenter.inputs.GetWorkspacePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.apicenter.outputs.GetWorkspaceResult] =
      val argsBuilder = com.pulumi.azurenative.apicenter.inputs.GetWorkspacePlainArgs.builder
      com.pulumi.azurenative.apicenter.ApicenterFunctions.getWorkspacePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * API deployment entity.
   * 
   * Uses Azure REST API version 2024-03-15-preview. In version 2.x of the Azure Native provider, it used API version 2024-03-01.
   * 
   * Other available API versions: 2024-03-01, 2024-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apicenter [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Deployment(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apicenter.DeploymentArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apicenter.DeploymentArgs.builder
    com.pulumi.azurenative.apicenter.Deployment(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Environment entity.
   * 
   * Uses Azure REST API version 2024-03-15-preview. In version 2.x of the Azure Native provider, it used API version 2024-03-01.
   * 
   * Other available API versions: 2024-03-01, 2024-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apicenter [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Environment(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apicenter.EnvironmentArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apicenter.EnvironmentArgs.builder
    com.pulumi.azurenative.apicenter.Environment(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Metadata schema entity. Used to define metadata for the entities in API catalog.
   * 
   * Uses Azure REST API version 2024-03-15-preview. In version 2.x of the Azure Native provider, it used API version 2024-03-01.
   * 
   * Other available API versions: 2024-03-01, 2024-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apicenter [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def MetadataSchema(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apicenter.MetadataSchemaArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apicenter.MetadataSchemaArgs.builder
    com.pulumi.azurenative.apicenter.MetadataSchema(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The service entity.
   * 
   * Uses Azure REST API version 2024-03-15-preview. In version 2.x of the Azure Native provider, it used API version 2023-07-01-preview.
   * 
   * Other available API versions: 2023-07-01-preview, 2024-03-01, 2024-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apicenter [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   * ## Import
   * 
   * An existing resource can be imported using its type token, name, and identifier, e.g.
   * 
   * ```sh
   * \$ pulumi import azure-native:apicenter:Service contoso /subscriptions/{subscriptionId}/resourceGroups/{resourceGroupName}/providers/Microsoft.ApiCenter/services/{serviceName}
   * ```
   */
  inline def Service(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apicenter.ServiceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.apicenter.ServiceArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.apicenter.Service(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Workspace entity.
   * 
   * Uses Azure REST API version 2024-03-15-preview. In version 2.x of the Azure Native provider, it used API version 2024-03-01.
   * 
   * Other available API versions: 2024-03-01, 2024-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native apicenter [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Workspace(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.apicenter.WorkspaceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.apicenter.WorkspaceArgs.builder
    com.pulumi.azurenative.apicenter.Workspace(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
