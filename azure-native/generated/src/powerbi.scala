package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object powerbi:
  /** Uses Azure REST API version 2020-06-01. In version 2.x of the Azure Native provider, it used API version 2020-06-01. */
  inline def PowerBIResource(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.powerbi.PowerBIResourceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.powerbi.PowerBIResourceArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.powerbi.PowerBIResource(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object PowerbiFunctions:
    /**
     * Get a specific private endpoint connection for Power BI by private endpoint name.
     * 
     * Uses Azure REST API version 2020-06-01.
     */
    inline def getPrivateEndpointConnection(args: Endofunction[com.pulumi.azurenative.powerbi.inputs.GetPrivateEndpointConnectionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.powerbi.outputs.GetPrivateEndpointConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.powerbi.inputs.GetPrivateEndpointConnectionArgs.builder
      com.pulumi.azurenative.powerbi.PowerbiFunctions.getPrivateEndpointConnection(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a specific private endpoint connection for Power BI by private endpoint name.
     * 
     * Uses Azure REST API version 2020-06-01.
     */
    inline def getPrivateEndpointConnectionPlain(args: Endofunction[com.pulumi.azurenative.powerbi.inputs.GetPrivateEndpointConnectionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.powerbi.outputs.GetPrivateEndpointConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.powerbi.inputs.GetPrivateEndpointConnectionPlainArgs.builder
      com.pulumi.azurenative.powerbi.PowerbiFunctions.getPrivateEndpointConnectionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Retrieves an existing Power BI Workspace Collection.
     * 
     * Uses Azure REST API version 2016-01-29.
     */
    inline def getWorkspaceCollection(args: Endofunction[com.pulumi.azurenative.powerbi.inputs.GetWorkspaceCollectionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.powerbi.outputs.GetWorkspaceCollectionResult] =
      val argsBuilder = com.pulumi.azurenative.powerbi.inputs.GetWorkspaceCollectionArgs.builder
      com.pulumi.azurenative.powerbi.PowerbiFunctions.getWorkspaceCollection(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Retrieves an existing Power BI Workspace Collection.
     * 
     * Uses Azure REST API version 2016-01-29.
     */
    inline def getWorkspaceCollectionPlain(args: Endofunction[com.pulumi.azurenative.powerbi.inputs.GetWorkspaceCollectionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.powerbi.outputs.GetWorkspaceCollectionResult] =
      val argsBuilder = com.pulumi.azurenative.powerbi.inputs.GetWorkspaceCollectionPlainArgs.builder
      com.pulumi.azurenative.powerbi.PowerbiFunctions.getWorkspaceCollectionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Retrieves the primary and secondary access keys for the specified Power BI Workspace Collection.
     * 
     * Uses Azure REST API version 2016-01-29.
     */
    inline def listWorkspaceCollectionAccessKeys(args: Endofunction[com.pulumi.azurenative.powerbi.inputs.ListWorkspaceCollectionAccessKeysArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.powerbi.outputs.ListWorkspaceCollectionAccessKeysResult] =
      val argsBuilder = com.pulumi.azurenative.powerbi.inputs.ListWorkspaceCollectionAccessKeysArgs.builder
      com.pulumi.azurenative.powerbi.PowerbiFunctions.listWorkspaceCollectionAccessKeys(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Retrieves the primary and secondary access keys for the specified Power BI Workspace Collection.
     * 
     * Uses Azure REST API version 2016-01-29.
     */
    inline def listWorkspaceCollectionAccessKeysPlain(args: Endofunction[com.pulumi.azurenative.powerbi.inputs.ListWorkspaceCollectionAccessKeysPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.powerbi.outputs.ListWorkspaceCollectionAccessKeysResult] =
      val argsBuilder = com.pulumi.azurenative.powerbi.inputs.ListWorkspaceCollectionAccessKeysPlainArgs.builder
      com.pulumi.azurenative.powerbi.PowerbiFunctions.listWorkspaceCollectionAccessKeysPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /** Uses Azure REST API version 2020-06-01. In version 2.x of the Azure Native provider, it used API version 2020-06-01. */
  inline def PrivateEndpointConnection(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.powerbi.PrivateEndpointConnectionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.powerbi.PrivateEndpointConnectionArgs.builder
    com.pulumi.azurenative.powerbi.PrivateEndpointConnection(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Uses Azure REST API version 2016-01-29. In version 2.x of the Azure Native provider, it used API version 2016-01-29.
   * ## Import
   * 
   * An existing resource can be imported using its type token, name, and identifier, e.g.
   * 
   * ```sh
   * \$ pulumi import azure-native:powerbi:WorkspaceCollection myresource1 /subscriptions/{subscriptionId}/resourceGroups/{resourceGroupName}/providers/Microsoft.PowerBI/workspaceCollections/{workspaceCollectionName}
   * ```
   */
  inline def WorkspaceCollection(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.powerbi.WorkspaceCollectionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.powerbi.WorkspaceCollectionArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.powerbi.WorkspaceCollection(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
