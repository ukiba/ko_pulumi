package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object datareplication:
  object DatareplicationFunctions:
    /**
     * Gets the details of the fabric agent.
     * 
     * Uses Azure REST API version 2021-02-16-preview.
     */
    inline def getDra(args: Endofunction[com.pulumi.azurenative.datareplication.inputs.GetDraArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.datareplication.outputs.GetDraResult] =
      val argsBuilder = com.pulumi.azurenative.datareplication.inputs.GetDraArgs.builder
      com.pulumi.azurenative.datareplication.DatareplicationFunctions.getDra(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the details of the fabric agent.
     * 
     * Uses Azure REST API version 2021-02-16-preview.
     */
    inline def getDraPlain(args: Endofunction[com.pulumi.azurenative.datareplication.inputs.GetDraPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.datareplication.outputs.GetDraResult] =
      val argsBuilder = com.pulumi.azurenative.datareplication.inputs.GetDraPlainArgs.builder
      com.pulumi.azurenative.datareplication.DatareplicationFunctions.getDraPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the details of the fabric.
     * 
     * Uses Azure REST API version 2021-02-16-preview.
     * 
     * Other available API versions: 2024-09-01, 2026-05-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native datareplication [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getFabric(args: Endofunction[com.pulumi.azurenative.datareplication.inputs.GetFabricArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.datareplication.outputs.GetFabricResult] =
      val argsBuilder = com.pulumi.azurenative.datareplication.inputs.GetFabricArgs.builder
      com.pulumi.azurenative.datareplication.DatareplicationFunctions.getFabric(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the details of the fabric.
     * 
     * Uses Azure REST API version 2021-02-16-preview.
     * 
     * Other available API versions: 2024-09-01, 2026-05-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native datareplication [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getFabricPlain(args: Endofunction[com.pulumi.azurenative.datareplication.inputs.GetFabricPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.datareplication.outputs.GetFabricResult] =
      val argsBuilder = com.pulumi.azurenative.datareplication.inputs.GetFabricPlainArgs.builder
      com.pulumi.azurenative.datareplication.DatareplicationFunctions.getFabricPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the details of the fabric agent.
     * 
     * Uses Azure REST API version 2024-09-01.
     * 
     * Other available API versions: 2026-05-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native datareplication [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getFabricAgent(args: Endofunction[com.pulumi.azurenative.datareplication.inputs.GetFabricAgentArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.datareplication.outputs.GetFabricAgentResult] =
      val argsBuilder = com.pulumi.azurenative.datareplication.inputs.GetFabricAgentArgs.builder
      com.pulumi.azurenative.datareplication.DatareplicationFunctions.getFabricAgent(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the details of the fabric agent.
     * 
     * Uses Azure REST API version 2024-09-01.
     * 
     * Other available API versions: 2026-05-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native datareplication [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getFabricAgentPlain(args: Endofunction[com.pulumi.azurenative.datareplication.inputs.GetFabricAgentPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.datareplication.outputs.GetFabricAgentResult] =
      val argsBuilder = com.pulumi.azurenative.datareplication.inputs.GetFabricAgentPlainArgs.builder
      com.pulumi.azurenative.datareplication.DatareplicationFunctions.getFabricAgentPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the details of the policy.
     * 
     * Uses Azure REST API version 2021-02-16-preview.
     * 
     * Other available API versions: 2024-09-01, 2026-05-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native datareplication [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPolicy(args: Endofunction[com.pulumi.azurenative.datareplication.inputs.GetPolicyArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.datareplication.outputs.GetPolicyResult] =
      val argsBuilder = com.pulumi.azurenative.datareplication.inputs.GetPolicyArgs.builder
      com.pulumi.azurenative.datareplication.DatareplicationFunctions.getPolicy(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the details of the policy.
     * 
     * Uses Azure REST API version 2021-02-16-preview.
     * 
     * Other available API versions: 2024-09-01, 2026-05-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native datareplication [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPolicyPlain(args: Endofunction[com.pulumi.azurenative.datareplication.inputs.GetPolicyPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.datareplication.outputs.GetPolicyResult] =
      val argsBuilder = com.pulumi.azurenative.datareplication.inputs.GetPolicyPlainArgs.builder
      com.pulumi.azurenative.datareplication.DatareplicationFunctions.getPolicyPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the private endpoint connection details.
     * 
     * Uses Azure REST API version 2024-09-01.
     * 
     * Other available API versions: 2026-05-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native datareplication [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPrivateEndpointConnection(args: Endofunction[com.pulumi.azurenative.datareplication.inputs.GetPrivateEndpointConnectionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.datareplication.outputs.GetPrivateEndpointConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.datareplication.inputs.GetPrivateEndpointConnectionArgs.builder
      com.pulumi.azurenative.datareplication.DatareplicationFunctions.getPrivateEndpointConnection(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the private endpoint connection details.
     * 
     * Uses Azure REST API version 2024-09-01.
     * 
     * Other available API versions: 2026-05-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native datareplication [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPrivateEndpointConnectionPlain(args: Endofunction[com.pulumi.azurenative.datareplication.inputs.GetPrivateEndpointConnectionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.datareplication.outputs.GetPrivateEndpointConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.datareplication.inputs.GetPrivateEndpointConnectionPlainArgs.builder
      com.pulumi.azurenative.datareplication.DatareplicationFunctions.getPrivateEndpointConnectionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the details of the protected item.
     * 
     * Uses Azure REST API version 2021-02-16-preview.
     * 
     * Other available API versions: 2024-09-01, 2026-05-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native datareplication [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getProtectedItem(args: Endofunction[com.pulumi.azurenative.datareplication.inputs.GetProtectedItemArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.datareplication.outputs.GetProtectedItemResult] =
      val argsBuilder = com.pulumi.azurenative.datareplication.inputs.GetProtectedItemArgs.builder
      com.pulumi.azurenative.datareplication.DatareplicationFunctions.getProtectedItem(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the details of the protected item.
     * 
     * Uses Azure REST API version 2021-02-16-preview.
     * 
     * Other available API versions: 2024-09-01, 2026-05-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native datareplication [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getProtectedItemPlain(args: Endofunction[com.pulumi.azurenative.datareplication.inputs.GetProtectedItemPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.datareplication.outputs.GetProtectedItemResult] =
      val argsBuilder = com.pulumi.azurenative.datareplication.inputs.GetProtectedItemPlainArgs.builder
      com.pulumi.azurenative.datareplication.DatareplicationFunctions.getProtectedItemPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the details of the replication extension.
     * 
     * Uses Azure REST API version 2021-02-16-preview.
     * 
     * Other available API versions: 2024-09-01, 2026-05-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native datareplication [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getReplicationExtension(args: Endofunction[com.pulumi.azurenative.datareplication.inputs.GetReplicationExtensionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.datareplication.outputs.GetReplicationExtensionResult] =
      val argsBuilder = com.pulumi.azurenative.datareplication.inputs.GetReplicationExtensionArgs.builder
      com.pulumi.azurenative.datareplication.DatareplicationFunctions.getReplicationExtension(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the details of the replication extension.
     * 
     * Uses Azure REST API version 2021-02-16-preview.
     * 
     * Other available API versions: 2024-09-01, 2026-05-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native datareplication [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getReplicationExtensionPlain(args: Endofunction[com.pulumi.azurenative.datareplication.inputs.GetReplicationExtensionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.datareplication.outputs.GetReplicationExtensionResult] =
      val argsBuilder = com.pulumi.azurenative.datareplication.inputs.GetReplicationExtensionPlainArgs.builder
      com.pulumi.azurenative.datareplication.DatareplicationFunctions.getReplicationExtensionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the details of the vault.
     * 
     * Uses Azure REST API version 2021-02-16-preview.
     * 
     * Other available API versions: 2024-09-01, 2026-05-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native datareplication [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getVault(args: Endofunction[com.pulumi.azurenative.datareplication.inputs.GetVaultArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.datareplication.outputs.GetVaultResult] =
      val argsBuilder = com.pulumi.azurenative.datareplication.inputs.GetVaultArgs.builder
      com.pulumi.azurenative.datareplication.DatareplicationFunctions.getVault(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the details of the vault.
     * 
     * Uses Azure REST API version 2021-02-16-preview.
     * 
     * Other available API versions: 2024-09-01, 2026-05-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native datareplication [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getVaultPlain(args: Endofunction[com.pulumi.azurenative.datareplication.inputs.GetVaultPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.datareplication.outputs.GetVaultResult] =
      val argsBuilder = com.pulumi.azurenative.datareplication.inputs.GetVaultPlainArgs.builder
      com.pulumi.azurenative.datareplication.DatareplicationFunctions.getVaultPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * Dra model.
   * 
   * Uses Azure REST API version 2021-02-16-preview. In version 2.x of the Azure Native provider, it used API version 2021-02-16-preview.
   */
  inline def Dra(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.datareplication.DraArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.datareplication.DraArgs.builder
    com.pulumi.azurenative.datareplication.Dra(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Fabric model.
   * 
   * Uses Azure REST API version 2021-02-16-preview. In version 2.x of the Azure Native provider, it used API version 2021-02-16-preview.
   * 
   * Other available API versions: 2024-09-01, 2026-05-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native datareplication [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   * ## Import
   * 
   * An existing resource can be imported using its type token, name, and identifier, e.g.
   * 
   * ```sh
   * \$ pulumi import azure-native:datareplication:Fabric rhojydcwjgvgexpdwswjib /subscriptions/{subscriptionId}/resourceGroups/{resourceGroupName}/providers/Microsoft.DataReplication/replicationFabrics/{fabricName}
   * ```
   */
  inline def Fabric(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.datareplication.FabricArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.datareplication.FabricArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.datareplication.Fabric(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Fabric agent model.
   * 
   * Uses Azure REST API version 2024-09-01.
   * 
   * Other available API versions: 2026-05-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native datareplication [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def FabricAgent(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.datareplication.FabricAgentArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.datareplication.FabricAgentArgs.builder
    com.pulumi.azurenative.datareplication.FabricAgent(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Policy model.
   * 
   * Uses Azure REST API version 2021-02-16-preview. In version 2.x of the Azure Native provider, it used API version 2021-02-16-preview.
   * 
   * Other available API versions: 2024-09-01, 2026-05-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native datareplication [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   * ## Import
   * 
   * An existing resource can be imported using its type token, name, and identifier, e.g.
   * 
   * ```sh
   * \$ pulumi import azure-native:datareplication:Policy ocmty /subscriptions/{subscriptionId}/resourceGroups/{resourceGroupName}/providers/Microsoft.DataReplication/replicationVaults/{vaultName}/replicationPolicies/{policyName}
   * ```
   */
  inline def Policy(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.datareplication.PolicyArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.datareplication.PolicyArgs.builder
    com.pulumi.azurenative.datareplication.Policy(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Represents private endpoint connection.
   * 
   * Uses Azure REST API version 2024-09-01.
   * 
   * Other available API versions: 2026-05-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native datareplication [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def PrivateEndpointConnection(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.datareplication.PrivateEndpointConnectionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.datareplication.PrivateEndpointConnectionArgs.builder
    com.pulumi.azurenative.datareplication.PrivateEndpointConnection(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Protected item model.
   * 
   * Uses Azure REST API version 2021-02-16-preview. In version 2.x of the Azure Native provider, it used API version 2021-02-16-preview.
   * 
   * Other available API versions: 2024-09-01, 2026-05-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native datareplication [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   * ## Import
   * 
   * An existing resource can be imported using its type token, name, and identifier, e.g.
   * 
   * ```sh
   * \$ pulumi import azure-native:datareplication:ProtectedItem t /subscriptions/{subscriptionId}/resourceGroups/{resourceGroupName}/providers/Microsoft.DataReplication/replicationVaults/{vaultName}/protectedItems/{protectedItemName}
   * ```
   */
  inline def ProtectedItem(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.datareplication.ProtectedItemArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.datareplication.ProtectedItemArgs.builder
    com.pulumi.azurenative.datareplication.ProtectedItem(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Replication extension model.
   * 
   * Uses Azure REST API version 2021-02-16-preview. In version 2.x of the Azure Native provider, it used API version 2021-02-16-preview.
   * 
   * Other available API versions: 2024-09-01, 2026-05-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native datareplication [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   * ## Import
   * 
   * An existing resource can be imported using its type token, name, and identifier, e.g.
   * 
   * ```sh
   * \$ pulumi import azure-native:datareplication:ReplicationExtension xvjffbiecsd /subscriptions/{subscriptionId}/resourceGroups/{resourceGroupName}/providers/Microsoft.DataReplication/replicationVaults/{vaultName}/replicationExtensions/{replicationExtensionName}
   * ```
   */
  inline def ReplicationExtension(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.datareplication.ReplicationExtensionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.datareplication.ReplicationExtensionArgs.builder
    com.pulumi.azurenative.datareplication.ReplicationExtension(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Vault model.
   * 
   * Uses Azure REST API version 2021-02-16-preview. In version 2.x of the Azure Native provider, it used API version 2021-02-16-preview.
   * 
   * Other available API versions: 2024-09-01, 2026-05-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native datareplication [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Vault(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.datareplication.VaultArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.datareplication.VaultArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.datareplication.Vault(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
