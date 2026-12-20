package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object kubernetes:
  /**
   * Represents a connected cluster.
   * 
   * Uses Azure REST API version 2024-02-01-preview. In version 2.x of the Azure Native provider, it used API version 2022-05-01-preview.
   * 
   * Other available API versions: 2021-04-01-preview, 2021-10-01, 2022-05-01-preview, 2022-10-01-preview, 2023-11-01-preview, 2024-01-01, 2024-06-01-preview, 2024-07-01-preview, 2024-07-15-preview, 2024-12-01-preview, 2025-08-01-preview, 2025-12-01-preview, 2026-02-01-preview, 2026-05-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native kubernetes [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ConnectedCluster(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.kubernetes.ConnectedClusterArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.kubernetes.ConnectedClusterArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.kubernetes.ConnectedCluster(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object KubernetesFunctions:
    /**
     * Returns the properties of the specified connected cluster, including name, identity, properties, and additional cluster details.
     * 
     * Uses Azure REST API version 2024-02-01-preview.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-10-01, 2022-05-01-preview, 2022-10-01-preview, 2023-11-01-preview, 2024-01-01, 2024-06-01-preview, 2024-07-01-preview, 2024-07-15-preview, 2024-12-01-preview, 2025-08-01-preview, 2025-12-01-preview, 2026-02-01-preview, 2026-05-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native kubernetes [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getConnectedCluster(args: Endofunction[com.pulumi.azurenative.kubernetes.inputs.GetConnectedClusterArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.kubernetes.outputs.GetConnectedClusterResult] =
      val argsBuilder = com.pulumi.azurenative.kubernetes.inputs.GetConnectedClusterArgs.builder
      com.pulumi.azurenative.kubernetes.KubernetesFunctions.getConnectedCluster(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns the properties of the specified connected cluster, including name, identity, properties, and additional cluster details.
     * 
     * Uses Azure REST API version 2024-02-01-preview.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-10-01, 2022-05-01-preview, 2022-10-01-preview, 2023-11-01-preview, 2024-01-01, 2024-06-01-preview, 2024-07-01-preview, 2024-07-15-preview, 2024-12-01-preview, 2025-08-01-preview, 2025-12-01-preview, 2026-02-01-preview, 2026-05-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native kubernetes [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getConnectedClusterPlain(args: Endofunction[com.pulumi.azurenative.kubernetes.inputs.GetConnectedClusterPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.kubernetes.outputs.GetConnectedClusterResult] =
      val argsBuilder = com.pulumi.azurenative.kubernetes.inputs.GetConnectedClusterPlainArgs.builder
      com.pulumi.azurenative.kubernetes.KubernetesFunctions.getConnectedClusterPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets cluster user credentials of the connected cluster with a specified resource group and name.
     * 
     * Uses Azure REST API version 2024-02-01-preview.
     * 
     * Other available API versions: 2021-10-01, 2022-05-01-preview, 2022-10-01-preview, 2023-11-01-preview, 2024-01-01, 2024-06-01-preview, 2024-07-01-preview, 2024-07-15-preview, 2024-12-01-preview, 2025-08-01-preview, 2025-12-01-preview, 2026-02-01-preview, 2026-05-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native kubernetes [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listConnectedClusterUserCredential(args: Endofunction[com.pulumi.azurenative.kubernetes.inputs.ListConnectedClusterUserCredentialArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.kubernetes.outputs.ListConnectedClusterUserCredentialResult] =
      val argsBuilder = com.pulumi.azurenative.kubernetes.inputs.ListConnectedClusterUserCredentialArgs.builder
      com.pulumi.azurenative.kubernetes.KubernetesFunctions.listConnectedClusterUserCredential(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets cluster user credentials of the connected cluster with a specified resource group and name.
     * 
     * Uses Azure REST API version 2024-02-01-preview.
     * 
     * Other available API versions: 2021-10-01, 2022-05-01-preview, 2022-10-01-preview, 2023-11-01-preview, 2024-01-01, 2024-06-01-preview, 2024-07-01-preview, 2024-07-15-preview, 2024-12-01-preview, 2025-08-01-preview, 2025-12-01-preview, 2026-02-01-preview, 2026-05-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native kubernetes [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listConnectedClusterUserCredentialPlain(args: Endofunction[com.pulumi.azurenative.kubernetes.inputs.ListConnectedClusterUserCredentialPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.kubernetes.outputs.ListConnectedClusterUserCredentialResult] =
      val argsBuilder = com.pulumi.azurenative.kubernetes.inputs.ListConnectedClusterUserCredentialPlainArgs.builder
      com.pulumi.azurenative.kubernetes.KubernetesFunctions.listConnectedClusterUserCredentialPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets cluster user credentials of the connected cluster with a specified resource group and name.
     * 
     * Uses Azure REST API version 2021-04-01-preview.
     */
    inline def listConnectedClusterUserCredentials(args: Endofunction[com.pulumi.azurenative.kubernetes.inputs.ListConnectedClusterUserCredentialsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.kubernetes.outputs.ListConnectedClusterUserCredentialsResult] =
      val argsBuilder = com.pulumi.azurenative.kubernetes.inputs.ListConnectedClusterUserCredentialsArgs.builder
      com.pulumi.azurenative.kubernetes.KubernetesFunctions.listConnectedClusterUserCredentials(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets cluster user credentials of the connected cluster with a specified resource group and name.
     * 
     * Uses Azure REST API version 2021-04-01-preview.
     */
    inline def listConnectedClusterUserCredentialsPlain(args: Endofunction[com.pulumi.azurenative.kubernetes.inputs.ListConnectedClusterUserCredentialsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.kubernetes.outputs.ListConnectedClusterUserCredentialsResult] =
      val argsBuilder = com.pulumi.azurenative.kubernetes.inputs.ListConnectedClusterUserCredentialsPlainArgs.builder
      com.pulumi.azurenative.kubernetes.KubernetesFunctions.listConnectedClusterUserCredentialsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)
