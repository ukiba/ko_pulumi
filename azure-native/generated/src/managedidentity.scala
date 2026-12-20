package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object managedidentity:
  /**
   * Describes a federated identity credential.
   * 
   * Uses Azure REST API version 2023-01-31. In version 2.x of the Azure Native provider, it used API version 2023-01-31.
   * 
   * Other available API versions: 2022-01-31-preview, 2023-07-31-preview, 2024-11-30, 2025-01-31-preview, 2025-05-31-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native managedidentity [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def FederatedIdentityCredential(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.managedidentity.FederatedIdentityCredentialArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.managedidentity.FederatedIdentityCredentialArgs.builder
    com.pulumi.azurenative.managedidentity.FederatedIdentityCredential(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object ManagedidentityFunctions:
    /**
     * Gets the federated identity credential.
     * 
     * Uses Azure REST API version 2023-01-31.
     * 
     * Other available API versions: 2022-01-31-preview, 2023-07-31-preview, 2024-11-30, 2025-01-31-preview, 2025-05-31-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native managedidentity [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getFederatedIdentityCredential(args: Endofunction[com.pulumi.azurenative.managedidentity.inputs.GetFederatedIdentityCredentialArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.managedidentity.outputs.GetFederatedIdentityCredentialResult] =
      val argsBuilder = com.pulumi.azurenative.managedidentity.inputs.GetFederatedIdentityCredentialArgs.builder
      com.pulumi.azurenative.managedidentity.ManagedidentityFunctions.getFederatedIdentityCredential(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the federated identity credential.
     * 
     * Uses Azure REST API version 2023-01-31.
     * 
     * Other available API versions: 2022-01-31-preview, 2023-07-31-preview, 2024-11-30, 2025-01-31-preview, 2025-05-31-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native managedidentity [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getFederatedIdentityCredentialPlain(args: Endofunction[com.pulumi.azurenative.managedidentity.inputs.GetFederatedIdentityCredentialPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.managedidentity.outputs.GetFederatedIdentityCredentialResult] =
      val argsBuilder = com.pulumi.azurenative.managedidentity.inputs.GetFederatedIdentityCredentialPlainArgs.builder
      com.pulumi.azurenative.managedidentity.ManagedidentityFunctions.getFederatedIdentityCredentialPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the identity.
     * 
     * Uses Azure REST API version 2023-01-31.
     * 
     * Other available API versions: 2022-01-31-preview, 2023-07-31-preview, 2024-11-30, 2025-01-31-preview, 2025-05-31-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native managedidentity [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getUserAssignedIdentity(args: Endofunction[com.pulumi.azurenative.managedidentity.inputs.GetUserAssignedIdentityArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.managedidentity.outputs.GetUserAssignedIdentityResult] =
      val argsBuilder = com.pulumi.azurenative.managedidentity.inputs.GetUserAssignedIdentityArgs.builder
      com.pulumi.azurenative.managedidentity.ManagedidentityFunctions.getUserAssignedIdentity(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the identity.
     * 
     * Uses Azure REST API version 2023-01-31.
     * 
     * Other available API versions: 2022-01-31-preview, 2023-07-31-preview, 2024-11-30, 2025-01-31-preview, 2025-05-31-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native managedidentity [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getUserAssignedIdentityPlain(args: Endofunction[com.pulumi.azurenative.managedidentity.inputs.GetUserAssignedIdentityPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.managedidentity.outputs.GetUserAssignedIdentityResult] =
      val argsBuilder = com.pulumi.azurenative.managedidentity.inputs.GetUserAssignedIdentityPlainArgs.builder
      com.pulumi.azurenative.managedidentity.ManagedidentityFunctions.getUserAssignedIdentityPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * Describes an identity resource.
   * 
   * Uses Azure REST API version 2023-01-31. In version 2.x of the Azure Native provider, it used API version 2023-01-31.
   * 
   * Other available API versions: 2022-01-31-preview, 2023-07-31-preview, 2024-11-30, 2025-01-31-preview, 2025-05-31-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native managedidentity [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def UserAssignedIdentity(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.managedidentity.UserAssignedIdentityArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.managedidentity.UserAssignedIdentityArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.managedidentity.UserAssignedIdentity(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
