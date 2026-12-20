package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object redhatopenshift:
  /**
   * MachinePool represents a MachinePool
   * 
   * Uses Azure REST API version 2023-11-22. In version 2.x of the Azure Native provider, it used API version 2022-09-04.
   * 
   * Other available API versions: 2022-09-04, 2023-04-01, 2023-07-01-preview, 2023-09-04. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native redhatopenshift [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def MachinePool(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.redhatopenshift.MachinePoolArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.redhatopenshift.MachinePoolArgs.builder
    com.pulumi.azurenative.redhatopenshift.MachinePool(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * OpenShiftCluster represents an Azure Red Hat OpenShift cluster.
   * 
   * Uses Azure REST API version 2023-11-22. In version 2.x of the Azure Native provider, it used API version 2022-09-04.
   * 
   * Other available API versions: 2022-09-04, 2023-04-01, 2023-07-01-preview, 2023-09-04, 2024-08-12-preview, 2025-07-25. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native redhatopenshift [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def OpenShiftCluster(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.redhatopenshift.OpenShiftClusterArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.redhatopenshift.OpenShiftClusterArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.redhatopenshift.OpenShiftCluster(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object RedhatopenshiftFunctions:
    /**
     * The operation returns properties of a MachinePool.
     * 
     * Uses Azure REST API version 2023-11-22.
     * 
     * Other available API versions: 2022-09-04, 2023-04-01, 2023-07-01-preview, 2023-09-04. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native redhatopenshift [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getMachinePool(args: Endofunction[com.pulumi.azurenative.redhatopenshift.inputs.GetMachinePoolArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.redhatopenshift.outputs.GetMachinePoolResult] =
      val argsBuilder = com.pulumi.azurenative.redhatopenshift.inputs.GetMachinePoolArgs.builder
      com.pulumi.azurenative.redhatopenshift.RedhatopenshiftFunctions.getMachinePool(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * The operation returns properties of a MachinePool.
     * 
     * Uses Azure REST API version 2023-11-22.
     * 
     * Other available API versions: 2022-09-04, 2023-04-01, 2023-07-01-preview, 2023-09-04. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native redhatopenshift [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getMachinePoolPlain(args: Endofunction[com.pulumi.azurenative.redhatopenshift.inputs.GetMachinePoolPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.redhatopenshift.outputs.GetMachinePoolResult] =
      val argsBuilder = com.pulumi.azurenative.redhatopenshift.inputs.GetMachinePoolPlainArgs.builder
      com.pulumi.azurenative.redhatopenshift.RedhatopenshiftFunctions.getMachinePoolPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * The operation returns properties of a OpenShift cluster.
     * 
     * Uses Azure REST API version 2023-11-22.
     * 
     * Other available API versions: 2022-09-04, 2023-04-01, 2023-07-01-preview, 2023-09-04, 2024-08-12-preview, 2025-07-25. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native redhatopenshift [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getOpenShiftCluster(args: Endofunction[com.pulumi.azurenative.redhatopenshift.inputs.GetOpenShiftClusterArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.redhatopenshift.outputs.GetOpenShiftClusterResult] =
      val argsBuilder = com.pulumi.azurenative.redhatopenshift.inputs.GetOpenShiftClusterArgs.builder
      com.pulumi.azurenative.redhatopenshift.RedhatopenshiftFunctions.getOpenShiftCluster(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * The operation returns properties of a OpenShift cluster.
     * 
     * Uses Azure REST API version 2023-11-22.
     * 
     * Other available API versions: 2022-09-04, 2023-04-01, 2023-07-01-preview, 2023-09-04, 2024-08-12-preview, 2025-07-25. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native redhatopenshift [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getOpenShiftClusterPlain(args: Endofunction[com.pulumi.azurenative.redhatopenshift.inputs.GetOpenShiftClusterPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.redhatopenshift.outputs.GetOpenShiftClusterResult] =
      val argsBuilder = com.pulumi.azurenative.redhatopenshift.inputs.GetOpenShiftClusterPlainArgs.builder
      com.pulumi.azurenative.redhatopenshift.RedhatopenshiftFunctions.getOpenShiftClusterPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * The operation returns properties of a Secret.
     * 
     * Uses Azure REST API version 2023-11-22.
     * 
     * Other available API versions: 2022-09-04, 2023-04-01, 2023-07-01-preview, 2023-09-04. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native redhatopenshift [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSecret(args: Endofunction[com.pulumi.azurenative.redhatopenshift.inputs.GetSecretArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.redhatopenshift.outputs.GetSecretResult] =
      val argsBuilder = com.pulumi.azurenative.redhatopenshift.inputs.GetSecretArgs.builder
      com.pulumi.azurenative.redhatopenshift.RedhatopenshiftFunctions.getSecret(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * The operation returns properties of a Secret.
     * 
     * Uses Azure REST API version 2023-11-22.
     * 
     * Other available API versions: 2022-09-04, 2023-04-01, 2023-07-01-preview, 2023-09-04. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native redhatopenshift [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSecretPlain(args: Endofunction[com.pulumi.azurenative.redhatopenshift.inputs.GetSecretPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.redhatopenshift.outputs.GetSecretResult] =
      val argsBuilder = com.pulumi.azurenative.redhatopenshift.inputs.GetSecretPlainArgs.builder
      com.pulumi.azurenative.redhatopenshift.RedhatopenshiftFunctions.getSecretPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * The operation returns properties of a SyncIdentityProvider.
     * 
     * Uses Azure REST API version 2023-11-22.
     * 
     * Other available API versions: 2022-09-04, 2023-04-01, 2023-07-01-preview, 2023-09-04. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native redhatopenshift [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSyncIdentityProvider(args: Endofunction[com.pulumi.azurenative.redhatopenshift.inputs.GetSyncIdentityProviderArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.redhatopenshift.outputs.GetSyncIdentityProviderResult] =
      val argsBuilder = com.pulumi.azurenative.redhatopenshift.inputs.GetSyncIdentityProviderArgs.builder
      com.pulumi.azurenative.redhatopenshift.RedhatopenshiftFunctions.getSyncIdentityProvider(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * The operation returns properties of a SyncIdentityProvider.
     * 
     * Uses Azure REST API version 2023-11-22.
     * 
     * Other available API versions: 2022-09-04, 2023-04-01, 2023-07-01-preview, 2023-09-04. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native redhatopenshift [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSyncIdentityProviderPlain(args: Endofunction[com.pulumi.azurenative.redhatopenshift.inputs.GetSyncIdentityProviderPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.redhatopenshift.outputs.GetSyncIdentityProviderResult] =
      val argsBuilder = com.pulumi.azurenative.redhatopenshift.inputs.GetSyncIdentityProviderPlainArgs.builder
      com.pulumi.azurenative.redhatopenshift.RedhatopenshiftFunctions.getSyncIdentityProviderPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * The operation returns properties of a SyncSet.
     * 
     * Uses Azure REST API version 2023-11-22.
     * 
     * Other available API versions: 2022-09-04, 2023-04-01, 2023-07-01-preview, 2023-09-04. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native redhatopenshift [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSyncSet(args: Endofunction[com.pulumi.azurenative.redhatopenshift.inputs.GetSyncSetArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.redhatopenshift.outputs.GetSyncSetResult] =
      val argsBuilder = com.pulumi.azurenative.redhatopenshift.inputs.GetSyncSetArgs.builder
      com.pulumi.azurenative.redhatopenshift.RedhatopenshiftFunctions.getSyncSet(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * The operation returns properties of a SyncSet.
     * 
     * Uses Azure REST API version 2023-11-22.
     * 
     * Other available API versions: 2022-09-04, 2023-04-01, 2023-07-01-preview, 2023-09-04. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native redhatopenshift [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSyncSetPlain(args: Endofunction[com.pulumi.azurenative.redhatopenshift.inputs.GetSyncSetPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.redhatopenshift.outputs.GetSyncSetResult] =
      val argsBuilder = com.pulumi.azurenative.redhatopenshift.inputs.GetSyncSetPlainArgs.builder
      com.pulumi.azurenative.redhatopenshift.RedhatopenshiftFunctions.getSyncSetPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * The operation returns the admin kubeconfig.
     * 
     * Uses Azure REST API version 2023-11-22.
     * 
     * Other available API versions: 2022-09-04, 2023-04-01, 2023-07-01-preview, 2023-09-04, 2024-08-12-preview, 2025-07-25. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native redhatopenshift [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listOpenShiftClusterAdminCredentials(args: Endofunction[com.pulumi.azurenative.redhatopenshift.inputs.ListOpenShiftClusterAdminCredentialsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.redhatopenshift.outputs.ListOpenShiftClusterAdminCredentialsResult] =
      val argsBuilder = com.pulumi.azurenative.redhatopenshift.inputs.ListOpenShiftClusterAdminCredentialsArgs.builder
      com.pulumi.azurenative.redhatopenshift.RedhatopenshiftFunctions.listOpenShiftClusterAdminCredentials(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * The operation returns the admin kubeconfig.
     * 
     * Uses Azure REST API version 2023-11-22.
     * 
     * Other available API versions: 2022-09-04, 2023-04-01, 2023-07-01-preview, 2023-09-04, 2024-08-12-preview, 2025-07-25. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native redhatopenshift [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listOpenShiftClusterAdminCredentialsPlain(args: Endofunction[com.pulumi.azurenative.redhatopenshift.inputs.ListOpenShiftClusterAdminCredentialsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.redhatopenshift.outputs.ListOpenShiftClusterAdminCredentialsResult] =
      val argsBuilder = com.pulumi.azurenative.redhatopenshift.inputs.ListOpenShiftClusterAdminCredentialsPlainArgs.builder
      com.pulumi.azurenative.redhatopenshift.RedhatopenshiftFunctions.listOpenShiftClusterAdminCredentialsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * The operation returns the credentials.
     * 
     * Uses Azure REST API version 2023-11-22.
     * 
     * Other available API versions: 2022-09-04, 2023-04-01, 2023-07-01-preview, 2023-09-04, 2024-08-12-preview, 2025-07-25. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native redhatopenshift [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listOpenShiftClusterCredentials(args: Endofunction[com.pulumi.azurenative.redhatopenshift.inputs.ListOpenShiftClusterCredentialsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.redhatopenshift.outputs.ListOpenShiftClusterCredentialsResult] =
      val argsBuilder = com.pulumi.azurenative.redhatopenshift.inputs.ListOpenShiftClusterCredentialsArgs.builder
      com.pulumi.azurenative.redhatopenshift.RedhatopenshiftFunctions.listOpenShiftClusterCredentials(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * The operation returns the credentials.
     * 
     * Uses Azure REST API version 2023-11-22.
     * 
     * Other available API versions: 2022-09-04, 2023-04-01, 2023-07-01-preview, 2023-09-04, 2024-08-12-preview, 2025-07-25. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native redhatopenshift [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listOpenShiftClusterCredentialsPlain(args: Endofunction[com.pulumi.azurenative.redhatopenshift.inputs.ListOpenShiftClusterCredentialsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.redhatopenshift.outputs.ListOpenShiftClusterCredentialsResult] =
      val argsBuilder = com.pulumi.azurenative.redhatopenshift.inputs.ListOpenShiftClusterCredentialsPlainArgs.builder
      com.pulumi.azurenative.redhatopenshift.RedhatopenshiftFunctions.listOpenShiftClusterCredentialsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * Secret represents a secret.
   * 
   * Uses Azure REST API version 2023-11-22. In version 2.x of the Azure Native provider, it used API version 2022-09-04.
   * 
   * Other available API versions: 2022-09-04, 2023-04-01, 2023-07-01-preview, 2023-09-04. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native redhatopenshift [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Secret(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.redhatopenshift.SecretArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.redhatopenshift.SecretArgs.builder
    com.pulumi.azurenative.redhatopenshift.Secret(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * SyncIdentityProvider represents a SyncIdentityProvider
   * 
   * Uses Azure REST API version 2023-11-22. In version 2.x of the Azure Native provider, it used API version 2022-09-04.
   * 
   * Other available API versions: 2022-09-04, 2023-04-01, 2023-07-01-preview, 2023-09-04. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native redhatopenshift [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def SyncIdentityProvider(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.redhatopenshift.SyncIdentityProviderArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.redhatopenshift.SyncIdentityProviderArgs.builder
    com.pulumi.azurenative.redhatopenshift.SyncIdentityProvider(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * SyncSet represents a SyncSet for an Azure Red Hat OpenShift Cluster.
   * 
   * Uses Azure REST API version 2023-11-22. In version 2.x of the Azure Native provider, it used API version 2022-09-04.
   * 
   * Other available API versions: 2022-09-04, 2023-04-01, 2023-07-01-preview, 2023-09-04. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native redhatopenshift [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def SyncSet(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.redhatopenshift.SyncSetArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.redhatopenshift.SyncSetArgs.builder
    com.pulumi.azurenative.redhatopenshift.SyncSet(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
