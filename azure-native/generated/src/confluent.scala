package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object confluent:
  object ConfluentFunctions:
    /**
     * Get confluent connector by Name
     * 
     * Uses Azure REST API version 2024-07-01.
     * 
     * Other available API versions: 2025-07-17-preview, 2025-08-18-preview, 2026-05-01-preview, 2026-06-02-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native confluent [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getConnector(args: Endofunction[com.pulumi.azurenative.confluent.inputs.GetConnectorArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.confluent.outputs.GetConnectorResult] =
      val argsBuilder = com.pulumi.azurenative.confluent.inputs.GetConnectorArgs.builder
      com.pulumi.azurenative.confluent.ConfluentFunctions.getConnector(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get confluent connector by Name
     * 
     * Uses Azure REST API version 2024-07-01.
     * 
     * Other available API versions: 2025-07-17-preview, 2025-08-18-preview, 2026-05-01-preview, 2026-06-02-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native confluent [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getConnectorPlain(args: Endofunction[com.pulumi.azurenative.confluent.inputs.GetConnectorPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.confluent.outputs.GetConnectorResult] =
      val argsBuilder = com.pulumi.azurenative.confluent.inputs.GetConnectorPlainArgs.builder
      com.pulumi.azurenative.confluent.ConfluentFunctions.getConnectorPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the properties of a specific Organization resource.
     * 
     * Uses Azure REST API version 2024-07-01.
     * 
     * Other available API versions: 2021-12-01, 2023-08-22, 2024-02-13, 2025-07-17-preview, 2025-08-18-preview, 2026-05-01-preview, 2026-06-02-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native confluent [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getOrganization(args: Endofunction[com.pulumi.azurenative.confluent.inputs.GetOrganizationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.confluent.outputs.GetOrganizationResult] =
      val argsBuilder = com.pulumi.azurenative.confluent.inputs.GetOrganizationArgs.builder
      com.pulumi.azurenative.confluent.ConfluentFunctions.getOrganization(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the properties of a specific Organization resource.
     * 
     * Uses Azure REST API version 2024-07-01.
     * 
     * Other available API versions: 2021-12-01, 2023-08-22, 2024-02-13, 2025-07-17-preview, 2025-08-18-preview, 2026-05-01-preview, 2026-06-02-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native confluent [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getOrganizationPlain(args: Endofunction[com.pulumi.azurenative.confluent.inputs.GetOrganizationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.confluent.outputs.GetOrganizationResult] =
      val argsBuilder = com.pulumi.azurenative.confluent.inputs.GetOrganizationPlainArgs.builder
      com.pulumi.azurenative.confluent.ConfluentFunctions.getOrganizationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get cluster by Id
     * 
     * Uses Azure REST API version 2024-07-01.
     * 
     * Other available API versions: 2025-07-17-preview, 2025-08-18-preview, 2026-05-01-preview, 2026-06-02-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native confluent [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getOrganizationClusterById(args: Endofunction[com.pulumi.azurenative.confluent.inputs.GetOrganizationClusterByIdArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.confluent.outputs.GetOrganizationClusterByIdResult] =
      val argsBuilder = com.pulumi.azurenative.confluent.inputs.GetOrganizationClusterByIdArgs.builder
      com.pulumi.azurenative.confluent.ConfluentFunctions.getOrganizationClusterById(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get cluster by Id
     * 
     * Uses Azure REST API version 2024-07-01.
     * 
     * Other available API versions: 2025-07-17-preview, 2025-08-18-preview, 2026-05-01-preview, 2026-06-02-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native confluent [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getOrganizationClusterByIdPlain(args: Endofunction[com.pulumi.azurenative.confluent.inputs.GetOrganizationClusterByIdPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.confluent.outputs.GetOrganizationClusterByIdResult] =
      val argsBuilder = com.pulumi.azurenative.confluent.inputs.GetOrganizationClusterByIdPlainArgs.builder
      com.pulumi.azurenative.confluent.ConfluentFunctions.getOrganizationClusterByIdPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get Environment details by environment Id
     * 
     * Uses Azure REST API version 2024-07-01.
     * 
     * Other available API versions: 2025-07-17-preview, 2025-08-18-preview, 2026-05-01-preview, 2026-06-02-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native confluent [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getOrganizationEnvironmentById(args: Endofunction[com.pulumi.azurenative.confluent.inputs.GetOrganizationEnvironmentByIdArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.confluent.outputs.GetOrganizationEnvironmentByIdResult] =
      val argsBuilder = com.pulumi.azurenative.confluent.inputs.GetOrganizationEnvironmentByIdArgs.builder
      com.pulumi.azurenative.confluent.ConfluentFunctions.getOrganizationEnvironmentById(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get Environment details by environment Id
     * 
     * Uses Azure REST API version 2024-07-01.
     * 
     * Other available API versions: 2025-07-17-preview, 2025-08-18-preview, 2026-05-01-preview, 2026-06-02-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native confluent [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getOrganizationEnvironmentByIdPlain(args: Endofunction[com.pulumi.azurenative.confluent.inputs.GetOrganizationEnvironmentByIdPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.confluent.outputs.GetOrganizationEnvironmentByIdResult] =
      val argsBuilder = com.pulumi.azurenative.confluent.inputs.GetOrganizationEnvironmentByIdPlainArgs.builder
      com.pulumi.azurenative.confluent.ConfluentFunctions.getOrganizationEnvironmentByIdPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get confluent topic by Name
     * 
     * Uses Azure REST API version 2024-07-01.
     * 
     * Other available API versions: 2025-07-17-preview, 2025-08-18-preview, 2026-05-01-preview, 2026-06-02-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native confluent [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getTopic(args: Endofunction[com.pulumi.azurenative.confluent.inputs.GetTopicArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.confluent.outputs.GetTopicResult] =
      val argsBuilder = com.pulumi.azurenative.confluent.inputs.GetTopicArgs.builder
      com.pulumi.azurenative.confluent.ConfluentFunctions.getTopic(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get confluent topic by Name
     * 
     * Uses Azure REST API version 2024-07-01.
     * 
     * Other available API versions: 2025-07-17-preview, 2025-08-18-preview, 2026-05-01-preview, 2026-06-02-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native confluent [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getTopicPlain(args: Endofunction[com.pulumi.azurenative.confluent.inputs.GetTopicPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.confluent.outputs.GetTopicResult] =
      val argsBuilder = com.pulumi.azurenative.confluent.inputs.GetTopicPlainArgs.builder
      com.pulumi.azurenative.confluent.ConfluentFunctions.getTopicPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Cluster details
     * 
     * Uses Azure REST API version 2024-07-01.
     * 
     * Other available API versions: 2023-08-22, 2024-02-13, 2025-07-17-preview, 2025-08-18-preview, 2026-05-01-preview, 2026-06-02-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native confluent [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listAccessClusters(args: Endofunction[com.pulumi.azurenative.confluent.inputs.ListAccessClustersArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.confluent.outputs.ListAccessClustersResult] =
      val argsBuilder = com.pulumi.azurenative.confluent.inputs.ListAccessClustersArgs.builder
      com.pulumi.azurenative.confluent.ConfluentFunctions.listAccessClusters(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Cluster details
     * 
     * Uses Azure REST API version 2024-07-01.
     * 
     * Other available API versions: 2023-08-22, 2024-02-13, 2025-07-17-preview, 2025-08-18-preview, 2026-05-01-preview, 2026-06-02-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native confluent [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listAccessClustersPlain(args: Endofunction[com.pulumi.azurenative.confluent.inputs.ListAccessClustersPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.confluent.outputs.ListAccessClustersResult] =
      val argsBuilder = com.pulumi.azurenative.confluent.inputs.ListAccessClustersPlainArgs.builder
      com.pulumi.azurenative.confluent.ConfluentFunctions.listAccessClustersPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Environment list of an organization
     * 
     * Uses Azure REST API version 2024-07-01.
     * 
     * Other available API versions: 2023-08-22, 2024-02-13, 2025-07-17-preview, 2025-08-18-preview, 2026-05-01-preview, 2026-06-02-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native confluent [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listAccessEnvironments(args: Endofunction[com.pulumi.azurenative.confluent.inputs.ListAccessEnvironmentsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.confluent.outputs.ListAccessEnvironmentsResult] =
      val argsBuilder = com.pulumi.azurenative.confluent.inputs.ListAccessEnvironmentsArgs.builder
      com.pulumi.azurenative.confluent.ConfluentFunctions.listAccessEnvironments(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Environment list of an organization
     * 
     * Uses Azure REST API version 2024-07-01.
     * 
     * Other available API versions: 2023-08-22, 2024-02-13, 2025-07-17-preview, 2025-08-18-preview, 2026-05-01-preview, 2026-06-02-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native confluent [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listAccessEnvironmentsPlain(args: Endofunction[com.pulumi.azurenative.confluent.inputs.ListAccessEnvironmentsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.confluent.outputs.ListAccessEnvironmentsResult] =
      val argsBuilder = com.pulumi.azurenative.confluent.inputs.ListAccessEnvironmentsPlainArgs.builder
      com.pulumi.azurenative.confluent.ConfluentFunctions.listAccessEnvironmentsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Organization accounts invitation details
     * 
     * Uses Azure REST API version 2024-07-01.
     * 
     * Other available API versions: 2023-08-22, 2024-02-13, 2025-07-17-preview, 2025-08-18-preview, 2026-05-01-preview, 2026-06-02-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native confluent [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listAccessInvitations(args: Endofunction[com.pulumi.azurenative.confluent.inputs.ListAccessInvitationsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.confluent.outputs.ListAccessInvitationsResult] =
      val argsBuilder = com.pulumi.azurenative.confluent.inputs.ListAccessInvitationsArgs.builder
      com.pulumi.azurenative.confluent.ConfluentFunctions.listAccessInvitations(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Organization accounts invitation details
     * 
     * Uses Azure REST API version 2024-07-01.
     * 
     * Other available API versions: 2023-08-22, 2024-02-13, 2025-07-17-preview, 2025-08-18-preview, 2026-05-01-preview, 2026-06-02-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native confluent [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listAccessInvitationsPlain(args: Endofunction[com.pulumi.azurenative.confluent.inputs.ListAccessInvitationsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.confluent.outputs.ListAccessInvitationsResult] =
      val argsBuilder = com.pulumi.azurenative.confluent.inputs.ListAccessInvitationsPlainArgs.builder
      com.pulumi.azurenative.confluent.ConfluentFunctions.listAccessInvitationsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Organization role bindings
     * 
     * Uses Azure REST API version 2024-07-01.
     * 
     * Other available API versions: 2024-02-13, 2025-07-17-preview, 2025-08-18-preview, 2026-05-01-preview, 2026-06-02-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native confluent [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listAccessRoleBindingName(args: Endofunction[com.pulumi.azurenative.confluent.inputs.ListAccessRoleBindingNameArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.confluent.outputs.ListAccessRoleBindingNameResult] =
      val argsBuilder = com.pulumi.azurenative.confluent.inputs.ListAccessRoleBindingNameArgs.builder
      com.pulumi.azurenative.confluent.ConfluentFunctions.listAccessRoleBindingName(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Organization role bindings
     * 
     * Uses Azure REST API version 2024-07-01.
     * 
     * Other available API versions: 2024-02-13, 2025-07-17-preview, 2025-08-18-preview, 2026-05-01-preview, 2026-06-02-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native confluent [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listAccessRoleBindingNamePlain(args: Endofunction[com.pulumi.azurenative.confluent.inputs.ListAccessRoleBindingNamePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.confluent.outputs.ListAccessRoleBindingNameResult] =
      val argsBuilder = com.pulumi.azurenative.confluent.inputs.ListAccessRoleBindingNamePlainArgs.builder
      com.pulumi.azurenative.confluent.ConfluentFunctions.listAccessRoleBindingNamePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Organization role bindings
     * 
     * Uses Azure REST API version 2024-07-01.
     * 
     * Other available API versions: 2023-08-22, 2024-02-13, 2025-07-17-preview, 2025-08-18-preview, 2026-05-01-preview, 2026-06-02-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native confluent [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listAccessRoleBindings(args: Endofunction[com.pulumi.azurenative.confluent.inputs.ListAccessRoleBindingsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.confluent.outputs.ListAccessRoleBindingsResult] =
      val argsBuilder = com.pulumi.azurenative.confluent.inputs.ListAccessRoleBindingsArgs.builder
      com.pulumi.azurenative.confluent.ConfluentFunctions.listAccessRoleBindings(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Organization role bindings
     * 
     * Uses Azure REST API version 2024-07-01.
     * 
     * Other available API versions: 2023-08-22, 2024-02-13, 2025-07-17-preview, 2025-08-18-preview, 2026-05-01-preview, 2026-06-02-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native confluent [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listAccessRoleBindingsPlain(args: Endofunction[com.pulumi.azurenative.confluent.inputs.ListAccessRoleBindingsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.confluent.outputs.ListAccessRoleBindingsResult] =
      val argsBuilder = com.pulumi.azurenative.confluent.inputs.ListAccessRoleBindingsPlainArgs.builder
      com.pulumi.azurenative.confluent.ConfluentFunctions.listAccessRoleBindingsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Organization service accounts details
     * 
     * Uses Azure REST API version 2024-07-01.
     * 
     * Other available API versions: 2023-08-22, 2024-02-13, 2025-07-17-preview, 2025-08-18-preview, 2026-05-01-preview, 2026-06-02-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native confluent [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listAccessServiceAccounts(args: Endofunction[com.pulumi.azurenative.confluent.inputs.ListAccessServiceAccountsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.confluent.outputs.ListAccessServiceAccountsResult] =
      val argsBuilder = com.pulumi.azurenative.confluent.inputs.ListAccessServiceAccountsArgs.builder
      com.pulumi.azurenative.confluent.ConfluentFunctions.listAccessServiceAccounts(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Organization service accounts details
     * 
     * Uses Azure REST API version 2024-07-01.
     * 
     * Other available API versions: 2023-08-22, 2024-02-13, 2025-07-17-preview, 2025-08-18-preview, 2026-05-01-preview, 2026-06-02-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native confluent [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listAccessServiceAccountsPlain(args: Endofunction[com.pulumi.azurenative.confluent.inputs.ListAccessServiceAccountsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.confluent.outputs.ListAccessServiceAccountsResult] =
      val argsBuilder = com.pulumi.azurenative.confluent.inputs.ListAccessServiceAccountsPlainArgs.builder
      com.pulumi.azurenative.confluent.ConfluentFunctions.listAccessServiceAccountsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Organization users details
     * 
     * Uses Azure REST API version 2024-07-01.
     * 
     * Other available API versions: 2023-08-22, 2024-02-13, 2025-07-17-preview, 2025-08-18-preview, 2026-05-01-preview, 2026-06-02-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native confluent [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listAccessUsers(args: Endofunction[com.pulumi.azurenative.confluent.inputs.ListAccessUsersArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.confluent.outputs.ListAccessUsersResult] =
      val argsBuilder = com.pulumi.azurenative.confluent.inputs.ListAccessUsersArgs.builder
      com.pulumi.azurenative.confluent.ConfluentFunctions.listAccessUsers(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Organization users details
     * 
     * Uses Azure REST API version 2024-07-01.
     * 
     * Other available API versions: 2023-08-22, 2024-02-13, 2025-07-17-preview, 2025-08-18-preview, 2026-05-01-preview, 2026-06-02-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native confluent [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listAccessUsersPlain(args: Endofunction[com.pulumi.azurenative.confluent.inputs.ListAccessUsersPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.confluent.outputs.ListAccessUsersResult] =
      val argsBuilder = com.pulumi.azurenative.confluent.inputs.ListAccessUsersPlainArgs.builder
      com.pulumi.azurenative.confluent.ConfluentFunctions.listAccessUsersPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * cloud provider regions available for creating Schema Registry clusters.
     * 
     * Uses Azure REST API version 2024-07-01.
     * 
     * Other available API versions: 2024-02-13, 2025-07-17-preview, 2025-08-18-preview, 2026-05-01-preview, 2026-06-02-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native confluent [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listOrganizationRegions(args: Endofunction[com.pulumi.azurenative.confluent.inputs.ListOrganizationRegionsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.confluent.outputs.ListOrganizationRegionsResult] =
      val argsBuilder = com.pulumi.azurenative.confluent.inputs.ListOrganizationRegionsArgs.builder
      com.pulumi.azurenative.confluent.ConfluentFunctions.listOrganizationRegions(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * cloud provider regions available for creating Schema Registry clusters.
     * 
     * Uses Azure REST API version 2024-07-01.
     * 
     * Other available API versions: 2024-02-13, 2025-07-17-preview, 2025-08-18-preview, 2026-05-01-preview, 2026-06-02-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native confluent [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listOrganizationRegionsPlain(args: Endofunction[com.pulumi.azurenative.confluent.inputs.ListOrganizationRegionsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.confluent.outputs.ListOrganizationRegionsResult] =
      val argsBuilder = com.pulumi.azurenative.confluent.inputs.ListOrganizationRegionsPlainArgs.builder
      com.pulumi.azurenative.confluent.ConfluentFunctions.listOrganizationRegionsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * Details of connector record
   * 
   * Uses Azure REST API version 2024-07-01. In version 2.x of the Azure Native provider, it used API version 2024-07-01.
   * 
   * Other available API versions: 2025-07-17-preview, 2025-08-18-preview, 2026-05-01-preview, 2026-06-02-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native confluent [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Connector(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.confluent.ConnectorArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.confluent.ConnectorArgs.builder
    com.pulumi.azurenative.confluent.Connector(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Organization resource.
   * 
   * Uses Azure REST API version 2024-07-01. In version 2.x of the Azure Native provider, it used API version 2021-12-01.
   * 
   * Other available API versions: 2021-12-01, 2023-08-22, 2024-02-13, 2025-07-17-preview, 2025-08-18-preview, 2026-05-01-preview, 2026-06-02-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native confluent [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Organization(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.confluent.OrganizationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.confluent.OrganizationArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.confluent.Organization(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Details of cluster record
   * 
   * Uses Azure REST API version 2024-07-01. In version 2.x of the Azure Native provider, it used API version 2024-07-01.
   * 
   * Other available API versions: 2025-07-17-preview, 2025-08-18-preview, 2026-05-01-preview, 2026-06-02-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native confluent [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def OrganizationClusterById(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.confluent.OrganizationClusterByIdArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.confluent.OrganizationClusterByIdArgs.builder
    com.pulumi.azurenative.confluent.OrganizationClusterById(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Details about environment name, metadata and environment id of an environment
   * 
   * Uses Azure REST API version 2024-07-01. In version 2.x of the Azure Native provider, it used API version 2024-07-01.
   * 
   * Other available API versions: 2025-07-17-preview, 2025-08-18-preview, 2026-05-01-preview, 2026-06-02-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native confluent [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def OrganizationEnvironmentById(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.confluent.OrganizationEnvironmentByIdArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.confluent.OrganizationEnvironmentByIdArgs.builder
    com.pulumi.azurenative.confluent.OrganizationEnvironmentById(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Details of topic record
   * 
   * Uses Azure REST API version 2024-07-01. In version 2.x of the Azure Native provider, it used API version 2024-07-01.
   * 
   * Other available API versions: 2025-07-17-preview, 2025-08-18-preview, 2026-05-01-preview, 2026-06-02-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native confluent [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Topic(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.confluent.TopicArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.confluent.TopicArgs.builder
    com.pulumi.azurenative.confluent.Topic(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
