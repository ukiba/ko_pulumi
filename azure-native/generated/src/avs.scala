package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object avs:
  /**
   * An addon resource
   * 
   * Uses Azure REST API version 2023-09-01. In version 2.x of the Azure Native provider, it used API version 2022-05-01.
   * 
   * Other available API versions: 2022-05-01, 2023-03-01, 2024-09-01, 2025-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native avs [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Addon(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.avs.AddonArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.avs.AddonArgs.builder
    com.pulumi.azurenative.avs.Addon(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * ExpressRoute Circuit Authorization
   * 
   * Uses Azure REST API version 2023-09-01. In version 2.x of the Azure Native provider, it used API version 2022-05-01.
   * 
   * Other available API versions: 2022-05-01, 2023-03-01, 2024-09-01, 2025-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native avs [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Authorization(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.avs.AuthorizationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.avs.AuthorizationArgs.builder
    com.pulumi.azurenative.avs.Authorization(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object AvsFunctions:
    /**
     * Get a Addon
     * 
     * Uses Azure REST API version 2023-09-01.
     * 
     * Other available API versions: 2022-05-01, 2023-03-01, 2024-09-01, 2025-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native avs [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAddon(args: Endofunction[com.pulumi.azurenative.avs.inputs.GetAddonArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.avs.outputs.GetAddonResult] =
      val argsBuilder = com.pulumi.azurenative.avs.inputs.GetAddonArgs.builder
      com.pulumi.azurenative.avs.AvsFunctions.getAddon(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Addon
     * 
     * Uses Azure REST API version 2023-09-01.
     * 
     * Other available API versions: 2022-05-01, 2023-03-01, 2024-09-01, 2025-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native avs [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAddonPlain(args: Endofunction[com.pulumi.azurenative.avs.inputs.GetAddonPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.avs.outputs.GetAddonResult] =
      val argsBuilder = com.pulumi.azurenative.avs.inputs.GetAddonPlainArgs.builder
      com.pulumi.azurenative.avs.AvsFunctions.getAddonPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a ExpressRouteAuthorization
     * 
     * Uses Azure REST API version 2023-09-01.
     * 
     * Other available API versions: 2022-05-01, 2023-03-01, 2024-09-01, 2025-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native avs [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAuthorization(args: Endofunction[com.pulumi.azurenative.avs.inputs.GetAuthorizationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.avs.outputs.GetAuthorizationResult] =
      val argsBuilder = com.pulumi.azurenative.avs.inputs.GetAuthorizationArgs.builder
      com.pulumi.azurenative.avs.AvsFunctions.getAuthorization(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a ExpressRouteAuthorization
     * 
     * Uses Azure REST API version 2023-09-01.
     * 
     * Other available API versions: 2022-05-01, 2023-03-01, 2024-09-01, 2025-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native avs [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAuthorizationPlain(args: Endofunction[com.pulumi.azurenative.avs.inputs.GetAuthorizationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.avs.outputs.GetAuthorizationResult] =
      val argsBuilder = com.pulumi.azurenative.avs.inputs.GetAuthorizationPlainArgs.builder
      com.pulumi.azurenative.avs.AvsFunctions.getAuthorizationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a CloudLink
     * 
     * Uses Azure REST API version 2023-09-01.
     * 
     * Other available API versions: 2022-05-01, 2023-03-01, 2024-09-01, 2025-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native avs [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getCloudLink(args: Endofunction[com.pulumi.azurenative.avs.inputs.GetCloudLinkArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.avs.outputs.GetCloudLinkResult] =
      val argsBuilder = com.pulumi.azurenative.avs.inputs.GetCloudLinkArgs.builder
      com.pulumi.azurenative.avs.AvsFunctions.getCloudLink(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a CloudLink
     * 
     * Uses Azure REST API version 2023-09-01.
     * 
     * Other available API versions: 2022-05-01, 2023-03-01, 2024-09-01, 2025-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native avs [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getCloudLinkPlain(args: Endofunction[com.pulumi.azurenative.avs.inputs.GetCloudLinkPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.avs.outputs.GetCloudLinkResult] =
      val argsBuilder = com.pulumi.azurenative.avs.inputs.GetCloudLinkPlainArgs.builder
      com.pulumi.azurenative.avs.AvsFunctions.getCloudLinkPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a Cluster
     * 
     * Uses Azure REST API version 2023-09-01.
     * 
     * Other available API versions: 2022-05-01, 2023-03-01, 2024-09-01, 2025-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native avs [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getCluster(args: Endofunction[com.pulumi.azurenative.avs.inputs.GetClusterArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.avs.outputs.GetClusterResult] =
      val argsBuilder = com.pulumi.azurenative.avs.inputs.GetClusterArgs.builder
      com.pulumi.azurenative.avs.AvsFunctions.getCluster(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Cluster
     * 
     * Uses Azure REST API version 2023-09-01.
     * 
     * Other available API versions: 2022-05-01, 2023-03-01, 2024-09-01, 2025-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native avs [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getClusterPlain(args: Endofunction[com.pulumi.azurenative.avs.inputs.GetClusterPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.avs.outputs.GetClusterResult] =
      val argsBuilder = com.pulumi.azurenative.avs.inputs.GetClusterPlainArgs.builder
      com.pulumi.azurenative.avs.AvsFunctions.getClusterPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a Datastore
     * 
     * Uses Azure REST API version 2023-09-01.
     * 
     * Other available API versions: 2022-05-01, 2023-03-01, 2024-09-01, 2025-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native avs [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDatastore(args: Endofunction[com.pulumi.azurenative.avs.inputs.GetDatastoreArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.avs.outputs.GetDatastoreResult] =
      val argsBuilder = com.pulumi.azurenative.avs.inputs.GetDatastoreArgs.builder
      com.pulumi.azurenative.avs.AvsFunctions.getDatastore(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Datastore
     * 
     * Uses Azure REST API version 2023-09-01.
     * 
     * Other available API versions: 2022-05-01, 2023-03-01, 2024-09-01, 2025-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native avs [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDatastorePlain(args: Endofunction[com.pulumi.azurenative.avs.inputs.GetDatastorePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.avs.outputs.GetDatastoreResult] =
      val argsBuilder = com.pulumi.azurenative.avs.inputs.GetDatastorePlainArgs.builder
      com.pulumi.azurenative.avs.AvsFunctions.getDatastorePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a GlobalReachConnection
     * 
     * Uses Azure REST API version 2023-09-01.
     * 
     * Other available API versions: 2022-05-01, 2023-03-01, 2024-09-01, 2025-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native avs [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getGlobalReachConnection(args: Endofunction[com.pulumi.azurenative.avs.inputs.GetGlobalReachConnectionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.avs.outputs.GetGlobalReachConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.avs.inputs.GetGlobalReachConnectionArgs.builder
      com.pulumi.azurenative.avs.AvsFunctions.getGlobalReachConnection(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a GlobalReachConnection
     * 
     * Uses Azure REST API version 2023-09-01.
     * 
     * Other available API versions: 2022-05-01, 2023-03-01, 2024-09-01, 2025-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native avs [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getGlobalReachConnectionPlain(args: Endofunction[com.pulumi.azurenative.avs.inputs.GetGlobalReachConnectionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.avs.outputs.GetGlobalReachConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.avs.inputs.GetGlobalReachConnectionPlainArgs.builder
      com.pulumi.azurenative.avs.AvsFunctions.getGlobalReachConnectionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a HcxEnterpriseSite
     * 
     * Uses Azure REST API version 2023-09-01.
     * 
     * Other available API versions: 2022-05-01, 2023-03-01, 2024-09-01, 2025-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native avs [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getHcxEnterpriseSite(args: Endofunction[com.pulumi.azurenative.avs.inputs.GetHcxEnterpriseSiteArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.avs.outputs.GetHcxEnterpriseSiteResult] =
      val argsBuilder = com.pulumi.azurenative.avs.inputs.GetHcxEnterpriseSiteArgs.builder
      com.pulumi.azurenative.avs.AvsFunctions.getHcxEnterpriseSite(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a HcxEnterpriseSite
     * 
     * Uses Azure REST API version 2023-09-01.
     * 
     * Other available API versions: 2022-05-01, 2023-03-01, 2024-09-01, 2025-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native avs [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getHcxEnterpriseSitePlain(args: Endofunction[com.pulumi.azurenative.avs.inputs.GetHcxEnterpriseSitePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.avs.outputs.GetHcxEnterpriseSiteResult] =
      val argsBuilder = com.pulumi.azurenative.avs.inputs.GetHcxEnterpriseSitePlainArgs.builder
      com.pulumi.azurenative.avs.AvsFunctions.getHcxEnterpriseSitePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a IscsiPath
     * 
     * Uses Azure REST API version 2023-09-01.
     * 
     * Other available API versions: 2024-09-01, 2025-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native avs [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getIscsiPath(args: Endofunction[com.pulumi.azurenative.avs.inputs.GetIscsiPathArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.avs.outputs.GetIscsiPathResult] =
      val argsBuilder = com.pulumi.azurenative.avs.inputs.GetIscsiPathArgs.builder
      com.pulumi.azurenative.avs.AvsFunctions.getIscsiPath(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a IscsiPath
     * 
     * Uses Azure REST API version 2023-09-01.
     * 
     * Other available API versions: 2024-09-01, 2025-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native avs [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getIscsiPathPlain(args: Endofunction[com.pulumi.azurenative.avs.inputs.GetIscsiPathPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.avs.outputs.GetIscsiPathResult] =
      val argsBuilder = com.pulumi.azurenative.avs.inputs.GetIscsiPathPlainArgs.builder
      com.pulumi.azurenative.avs.AvsFunctions.getIscsiPathPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Just like ArmResourceActionSync, but with no request body.
     * 
     * Uses Azure REST API version 2025-09-01.
     */
    inline def getLicense(args: Endofunction[com.pulumi.azurenative.avs.inputs.GetLicenseArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.avs.outputs.GetLicenseResult] =
      val argsBuilder = com.pulumi.azurenative.avs.inputs.GetLicenseArgs.builder
      com.pulumi.azurenative.avs.AvsFunctions.getLicense(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Just like ArmResourceActionSync, but with no request body.
     * 
     * Uses Azure REST API version 2025-09-01.
     */
    inline def getLicensePlain(args: Endofunction[com.pulumi.azurenative.avs.inputs.GetLicensePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.avs.outputs.GetLicenseResult] =
      val argsBuilder = com.pulumi.azurenative.avs.inputs.GetLicensePlainArgs.builder
      com.pulumi.azurenative.avs.AvsFunctions.getLicensePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a PlacementPolicy
     * 
     * Uses Azure REST API version 2023-09-01.
     * 
     * Other available API versions: 2022-05-01, 2023-03-01, 2024-09-01, 2025-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native avs [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPlacementPolicy(args: Endofunction[com.pulumi.azurenative.avs.inputs.GetPlacementPolicyArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.avs.outputs.GetPlacementPolicyResult] =
      val argsBuilder = com.pulumi.azurenative.avs.inputs.GetPlacementPolicyArgs.builder
      com.pulumi.azurenative.avs.AvsFunctions.getPlacementPolicy(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a PlacementPolicy
     * 
     * Uses Azure REST API version 2023-09-01.
     * 
     * Other available API versions: 2022-05-01, 2023-03-01, 2024-09-01, 2025-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native avs [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPlacementPolicyPlain(args: Endofunction[com.pulumi.azurenative.avs.inputs.GetPlacementPolicyPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.avs.outputs.GetPlacementPolicyResult] =
      val argsBuilder = com.pulumi.azurenative.avs.inputs.GetPlacementPolicyPlainArgs.builder
      com.pulumi.azurenative.avs.AvsFunctions.getPlacementPolicyPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a PrivateCloud
     * 
     * Uses Azure REST API version 2023-09-01.
     * 
     * Other available API versions: 2022-05-01, 2023-03-01, 2024-09-01, 2025-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native avs [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPrivateCloud(args: Endofunction[com.pulumi.azurenative.avs.inputs.GetPrivateCloudArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.avs.outputs.GetPrivateCloudResult] =
      val argsBuilder = com.pulumi.azurenative.avs.inputs.GetPrivateCloudArgs.builder
      com.pulumi.azurenative.avs.AvsFunctions.getPrivateCloud(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a PrivateCloud
     * 
     * Uses Azure REST API version 2023-09-01.
     * 
     * Other available API versions: 2022-05-01, 2023-03-01, 2024-09-01, 2025-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native avs [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPrivateCloudPlain(args: Endofunction[com.pulumi.azurenative.avs.inputs.GetPrivateCloudPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.avs.outputs.GetPrivateCloudResult] =
      val argsBuilder = com.pulumi.azurenative.avs.inputs.GetPrivateCloudPlainArgs.builder
      com.pulumi.azurenative.avs.AvsFunctions.getPrivateCloudPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the license for the private cloud
     * 
     * Uses Azure REST API version 2025-09-01.
     */
    inline def getPrivateCloudVcfLicense(args: Endofunction[com.pulumi.azurenative.avs.inputs.GetPrivateCloudVcfLicenseArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.avs.outputs.GetPrivateCloudVcfLicenseResult] =
      val argsBuilder = com.pulumi.azurenative.avs.inputs.GetPrivateCloudVcfLicenseArgs.builder
      com.pulumi.azurenative.avs.AvsFunctions.getPrivateCloudVcfLicense(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the license for the private cloud
     * 
     * Uses Azure REST API version 2025-09-01.
     */
    inline def getPrivateCloudVcfLicensePlain(args: Endofunction[com.pulumi.azurenative.avs.inputs.GetPrivateCloudVcfLicensePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.avs.outputs.GetPrivateCloudVcfLicenseResult] =
      val argsBuilder = com.pulumi.azurenative.avs.inputs.GetPrivateCloudVcfLicensePlainArgs.builder
      com.pulumi.azurenative.avs.AvsFunctions.getPrivateCloudVcfLicensePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a PureStoragePolicy
     * 
     * Uses Azure REST API version 2024-09-01.
     * 
     * Other available API versions: 2025-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native avs [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPureStoragePolicy(args: Endofunction[com.pulumi.azurenative.avs.inputs.GetPureStoragePolicyArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.avs.outputs.GetPureStoragePolicyResult] =
      val argsBuilder = com.pulumi.azurenative.avs.inputs.GetPureStoragePolicyArgs.builder
      com.pulumi.azurenative.avs.AvsFunctions.getPureStoragePolicy(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a PureStoragePolicy
     * 
     * Uses Azure REST API version 2024-09-01.
     * 
     * Other available API versions: 2025-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native avs [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPureStoragePolicyPlain(args: Endofunction[com.pulumi.azurenative.avs.inputs.GetPureStoragePolicyPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.avs.outputs.GetPureStoragePolicyResult] =
      val argsBuilder = com.pulumi.azurenative.avs.inputs.GetPureStoragePolicyPlainArgs.builder
      com.pulumi.azurenative.avs.AvsFunctions.getPureStoragePolicyPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a ScriptExecution
     * 
     * Uses Azure REST API version 2023-09-01.
     * 
     * Other available API versions: 2022-05-01, 2023-03-01, 2024-09-01, 2025-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native avs [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getScriptExecution(args: Endofunction[com.pulumi.azurenative.avs.inputs.GetScriptExecutionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.avs.outputs.GetScriptExecutionResult] =
      val argsBuilder = com.pulumi.azurenative.avs.inputs.GetScriptExecutionArgs.builder
      com.pulumi.azurenative.avs.AvsFunctions.getScriptExecution(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a ScriptExecution
     * 
     * Uses Azure REST API version 2023-09-01.
     * 
     * Other available API versions: 2022-05-01, 2023-03-01, 2024-09-01, 2025-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native avs [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getScriptExecutionPlain(args: Endofunction[com.pulumi.azurenative.avs.inputs.GetScriptExecutionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.avs.outputs.GetScriptExecutionResult] =
      val argsBuilder = com.pulumi.azurenative.avs.inputs.GetScriptExecutionPlainArgs.builder
      com.pulumi.azurenative.avs.AvsFunctions.getScriptExecutionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Return the logs for a script execution resource
     * 
     * Uses Azure REST API version 2023-09-01.
     * 
     * Other available API versions: 2022-05-01, 2023-03-01, 2024-09-01, 2025-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native avs [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getScriptExecutionLogs(args: Endofunction[com.pulumi.azurenative.avs.inputs.GetScriptExecutionLogsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.avs.outputs.GetScriptExecutionLogsResult] =
      val argsBuilder = com.pulumi.azurenative.avs.inputs.GetScriptExecutionLogsArgs.builder
      com.pulumi.azurenative.avs.AvsFunctions.getScriptExecutionLogs(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Return the logs for a script execution resource
     * 
     * Uses Azure REST API version 2023-09-01.
     * 
     * Other available API versions: 2022-05-01, 2023-03-01, 2024-09-01, 2025-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native avs [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getScriptExecutionLogsPlain(args: Endofunction[com.pulumi.azurenative.avs.inputs.GetScriptExecutionLogsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.avs.outputs.GetScriptExecutionLogsResult] =
      val argsBuilder = com.pulumi.azurenative.avs.inputs.GetScriptExecutionLogsPlainArgs.builder
      com.pulumi.azurenative.avs.AvsFunctions.getScriptExecutionLogsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a WorkloadNetworkDhcp
     * 
     * Uses Azure REST API version 2023-09-01.
     * 
     * Other available API versions: 2022-05-01, 2023-03-01, 2024-09-01, 2025-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native avs [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkloadNetworkDhcp(args: Endofunction[com.pulumi.azurenative.avs.inputs.GetWorkloadNetworkDhcpArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.avs.outputs.GetWorkloadNetworkDhcpResult] =
      val argsBuilder = com.pulumi.azurenative.avs.inputs.GetWorkloadNetworkDhcpArgs.builder
      com.pulumi.azurenative.avs.AvsFunctions.getWorkloadNetworkDhcp(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a WorkloadNetworkDhcp
     * 
     * Uses Azure REST API version 2023-09-01.
     * 
     * Other available API versions: 2022-05-01, 2023-03-01, 2024-09-01, 2025-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native avs [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkloadNetworkDhcpPlain(args: Endofunction[com.pulumi.azurenative.avs.inputs.GetWorkloadNetworkDhcpPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.avs.outputs.GetWorkloadNetworkDhcpResult] =
      val argsBuilder = com.pulumi.azurenative.avs.inputs.GetWorkloadNetworkDhcpPlainArgs.builder
      com.pulumi.azurenative.avs.AvsFunctions.getWorkloadNetworkDhcpPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a WorkloadNetworkDnsService
     * 
     * Uses Azure REST API version 2023-09-01.
     * 
     * Other available API versions: 2022-05-01, 2023-03-01, 2024-09-01, 2025-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native avs [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkloadNetworkDnsService(args: Endofunction[com.pulumi.azurenative.avs.inputs.GetWorkloadNetworkDnsServiceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.avs.outputs.GetWorkloadNetworkDnsServiceResult] =
      val argsBuilder = com.pulumi.azurenative.avs.inputs.GetWorkloadNetworkDnsServiceArgs.builder
      com.pulumi.azurenative.avs.AvsFunctions.getWorkloadNetworkDnsService(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a WorkloadNetworkDnsService
     * 
     * Uses Azure REST API version 2023-09-01.
     * 
     * Other available API versions: 2022-05-01, 2023-03-01, 2024-09-01, 2025-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native avs [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkloadNetworkDnsServicePlain(args: Endofunction[com.pulumi.azurenative.avs.inputs.GetWorkloadNetworkDnsServicePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.avs.outputs.GetWorkloadNetworkDnsServiceResult] =
      val argsBuilder = com.pulumi.azurenative.avs.inputs.GetWorkloadNetworkDnsServicePlainArgs.builder
      com.pulumi.azurenative.avs.AvsFunctions.getWorkloadNetworkDnsServicePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a WorkloadNetworkDnsZone
     * 
     * Uses Azure REST API version 2023-09-01.
     * 
     * Other available API versions: 2022-05-01, 2023-03-01, 2024-09-01, 2025-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native avs [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkloadNetworkDnsZone(args: Endofunction[com.pulumi.azurenative.avs.inputs.GetWorkloadNetworkDnsZoneArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.avs.outputs.GetWorkloadNetworkDnsZoneResult] =
      val argsBuilder = com.pulumi.azurenative.avs.inputs.GetWorkloadNetworkDnsZoneArgs.builder
      com.pulumi.azurenative.avs.AvsFunctions.getWorkloadNetworkDnsZone(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a WorkloadNetworkDnsZone
     * 
     * Uses Azure REST API version 2023-09-01.
     * 
     * Other available API versions: 2022-05-01, 2023-03-01, 2024-09-01, 2025-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native avs [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkloadNetworkDnsZonePlain(args: Endofunction[com.pulumi.azurenative.avs.inputs.GetWorkloadNetworkDnsZonePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.avs.outputs.GetWorkloadNetworkDnsZoneResult] =
      val argsBuilder = com.pulumi.azurenative.avs.inputs.GetWorkloadNetworkDnsZonePlainArgs.builder
      com.pulumi.azurenative.avs.AvsFunctions.getWorkloadNetworkDnsZonePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a WorkloadNetworkPortMirroring
     * 
     * Uses Azure REST API version 2023-09-01.
     * 
     * Other available API versions: 2022-05-01, 2023-03-01, 2024-09-01, 2025-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native avs [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkloadNetworkPortMirroring(args: Endofunction[com.pulumi.azurenative.avs.inputs.GetWorkloadNetworkPortMirroringArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.avs.outputs.GetWorkloadNetworkPortMirroringResult] =
      val argsBuilder = com.pulumi.azurenative.avs.inputs.GetWorkloadNetworkPortMirroringArgs.builder
      com.pulumi.azurenative.avs.AvsFunctions.getWorkloadNetworkPortMirroring(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a WorkloadNetworkPortMirroring
     * 
     * Uses Azure REST API version 2023-09-01.
     * 
     * Other available API versions: 2022-05-01, 2023-03-01, 2024-09-01, 2025-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native avs [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkloadNetworkPortMirroringPlain(args: Endofunction[com.pulumi.azurenative.avs.inputs.GetWorkloadNetworkPortMirroringPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.avs.outputs.GetWorkloadNetworkPortMirroringResult] =
      val argsBuilder = com.pulumi.azurenative.avs.inputs.GetWorkloadNetworkPortMirroringPlainArgs.builder
      com.pulumi.azurenative.avs.AvsFunctions.getWorkloadNetworkPortMirroringPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a WorkloadNetworkPublicIP
     * 
     * Uses Azure REST API version 2023-09-01.
     * 
     * Other available API versions: 2022-05-01, 2023-03-01, 2024-09-01, 2025-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native avs [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkloadNetworkPublicIP(args: Endofunction[com.pulumi.azurenative.avs.inputs.GetWorkloadNetworkPublicIPArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.avs.outputs.GetWorkloadNetworkPublicIPResult] =
      val argsBuilder = com.pulumi.azurenative.avs.inputs.GetWorkloadNetworkPublicIPArgs.builder
      com.pulumi.azurenative.avs.AvsFunctions.getWorkloadNetworkPublicIP(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a WorkloadNetworkPublicIP
     * 
     * Uses Azure REST API version 2023-09-01.
     * 
     * Other available API versions: 2022-05-01, 2023-03-01, 2024-09-01, 2025-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native avs [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkloadNetworkPublicIPPlain(args: Endofunction[com.pulumi.azurenative.avs.inputs.GetWorkloadNetworkPublicIPPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.avs.outputs.GetWorkloadNetworkPublicIPResult] =
      val argsBuilder = com.pulumi.azurenative.avs.inputs.GetWorkloadNetworkPublicIPPlainArgs.builder
      com.pulumi.azurenative.avs.AvsFunctions.getWorkloadNetworkPublicIPPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a WorkloadNetworkSegment
     * 
     * Uses Azure REST API version 2023-09-01.
     * 
     * Other available API versions: 2022-05-01, 2023-03-01, 2024-09-01, 2025-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native avs [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkloadNetworkSegment(args: Endofunction[com.pulumi.azurenative.avs.inputs.GetWorkloadNetworkSegmentArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.avs.outputs.GetWorkloadNetworkSegmentResult] =
      val argsBuilder = com.pulumi.azurenative.avs.inputs.GetWorkloadNetworkSegmentArgs.builder
      com.pulumi.azurenative.avs.AvsFunctions.getWorkloadNetworkSegment(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a WorkloadNetworkSegment
     * 
     * Uses Azure REST API version 2023-09-01.
     * 
     * Other available API versions: 2022-05-01, 2023-03-01, 2024-09-01, 2025-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native avs [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkloadNetworkSegmentPlain(args: Endofunction[com.pulumi.azurenative.avs.inputs.GetWorkloadNetworkSegmentPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.avs.outputs.GetWorkloadNetworkSegmentResult] =
      val argsBuilder = com.pulumi.azurenative.avs.inputs.GetWorkloadNetworkSegmentPlainArgs.builder
      com.pulumi.azurenative.avs.AvsFunctions.getWorkloadNetworkSegmentPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a WorkloadNetworkVMGroup
     * 
     * Uses Azure REST API version 2023-09-01.
     * 
     * Other available API versions: 2022-05-01, 2023-03-01, 2024-09-01, 2025-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native avs [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkloadNetworkVMGroup(args: Endofunction[com.pulumi.azurenative.avs.inputs.GetWorkloadNetworkVMGroupArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.avs.outputs.GetWorkloadNetworkVMGroupResult] =
      val argsBuilder = com.pulumi.azurenative.avs.inputs.GetWorkloadNetworkVMGroupArgs.builder
      com.pulumi.azurenative.avs.AvsFunctions.getWorkloadNetworkVMGroup(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a WorkloadNetworkVMGroup
     * 
     * Uses Azure REST API version 2023-09-01.
     * 
     * Other available API versions: 2022-05-01, 2023-03-01, 2024-09-01, 2025-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native avs [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkloadNetworkVMGroupPlain(args: Endofunction[com.pulumi.azurenative.avs.inputs.GetWorkloadNetworkVMGroupPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.avs.outputs.GetWorkloadNetworkVMGroupResult] =
      val argsBuilder = com.pulumi.azurenative.avs.inputs.GetWorkloadNetworkVMGroupPlainArgs.builder
      com.pulumi.azurenative.avs.AvsFunctions.getWorkloadNetworkVMGroupPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * List hosts by zone in a cluster
     * 
     * Uses Azure REST API version 2023-09-01.
     * 
     * Other available API versions: 2022-05-01, 2023-03-01, 2024-09-01, 2025-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native avs [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listClusterZones(args: Endofunction[com.pulumi.azurenative.avs.inputs.ListClusterZonesArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.avs.outputs.ListClusterZonesResult] =
      val argsBuilder = com.pulumi.azurenative.avs.inputs.ListClusterZonesArgs.builder
      com.pulumi.azurenative.avs.AvsFunctions.listClusterZones(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * List hosts by zone in a cluster
     * 
     * Uses Azure REST API version 2023-09-01.
     * 
     * Other available API versions: 2022-05-01, 2023-03-01, 2024-09-01, 2025-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native avs [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listClusterZonesPlain(args: Endofunction[com.pulumi.azurenative.avs.inputs.ListClusterZonesPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.avs.outputs.ListClusterZonesResult] =
      val argsBuilder = com.pulumi.azurenative.avs.inputs.ListClusterZonesPlainArgs.builder
      com.pulumi.azurenative.avs.AvsFunctions.listClusterZonesPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * List the admin credentials for the private cloud
     * 
     * Uses Azure REST API version 2023-09-01.
     * 
     * Other available API versions: 2022-05-01, 2023-03-01, 2024-09-01, 2025-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native avs [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listPrivateCloudAdminCredentials(args: Endofunction[com.pulumi.azurenative.avs.inputs.ListPrivateCloudAdminCredentialsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.avs.outputs.ListPrivateCloudAdminCredentialsResult] =
      val argsBuilder = com.pulumi.azurenative.avs.inputs.ListPrivateCloudAdminCredentialsArgs.builder
      com.pulumi.azurenative.avs.AvsFunctions.listPrivateCloudAdminCredentials(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * List the admin credentials for the private cloud
     * 
     * Uses Azure REST API version 2023-09-01.
     * 
     * Other available API versions: 2022-05-01, 2023-03-01, 2024-09-01, 2025-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native avs [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listPrivateCloudAdminCredentialsPlain(args: Endofunction[com.pulumi.azurenative.avs.inputs.ListPrivateCloudAdminCredentialsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.avs.outputs.ListPrivateCloudAdminCredentialsResult] =
      val argsBuilder = com.pulumi.azurenative.avs.inputs.ListPrivateCloudAdminCredentialsPlainArgs.builder
      com.pulumi.azurenative.avs.AvsFunctions.listPrivateCloudAdminCredentialsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * A cloud link resource
   * 
   * Uses Azure REST API version 2023-09-01. In version 2.x of the Azure Native provider, it used API version 2022-05-01.
   * 
   * Other available API versions: 2022-05-01, 2023-03-01, 2024-09-01, 2025-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native avs [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def CloudLink(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.avs.CloudLinkArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.avs.CloudLinkArgs.builder
    com.pulumi.azurenative.avs.CloudLink(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A cluster resource
   * 
   * Uses Azure REST API version 2023-09-01. In version 2.x of the Azure Native provider, it used API version 2022-05-01.
   * 
   * Other available API versions: 2022-05-01, 2023-03-01, 2024-09-01, 2025-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native avs [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Cluster(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.avs.ClusterArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.avs.ClusterArgs.builder
    com.pulumi.azurenative.avs.Cluster(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A datastore resource
   * 
   * Uses Azure REST API version 2023-09-01. In version 2.x of the Azure Native provider, it used API version 2022-05-01.
   * 
   * Other available API versions: 2022-05-01, 2023-03-01, 2024-09-01, 2025-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native avs [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Datastore(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.avs.DatastoreArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.avs.DatastoreArgs.builder
    com.pulumi.azurenative.avs.Datastore(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A global reach connection resource
   * 
   * Uses Azure REST API version 2023-09-01. In version 2.x of the Azure Native provider, it used API version 2022-05-01.
   * 
   * Other available API versions: 2022-05-01, 2023-03-01, 2024-09-01, 2025-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native avs [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def GlobalReachConnection(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.avs.GlobalReachConnectionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.avs.GlobalReachConnectionArgs.builder
    com.pulumi.azurenative.avs.GlobalReachConnection(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * An HCX Enterprise Site resource
   * 
   * Uses Azure REST API version 2023-09-01. In version 2.x of the Azure Native provider, it used API version 2022-05-01.
   * 
   * Other available API versions: 2022-05-01, 2023-03-01, 2024-09-01, 2025-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native avs [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def HcxEnterpriseSite(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.avs.HcxEnterpriseSiteArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.avs.HcxEnterpriseSiteArgs.builder
    com.pulumi.azurenative.avs.HcxEnterpriseSite(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * An iSCSI path resource
   * 
   * Uses Azure REST API version 2023-09-01. In version 2.x of the Azure Native provider, it used API version 2023-09-01.
   * 
   * Other available API versions: 2024-09-01, 2025-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native avs [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def IscsiPath(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.avs.IscsiPathArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.avs.IscsiPathArgs.builder
    com.pulumi.azurenative.avs.IscsiPath(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A license resource
   * 
   * Uses Azure REST API version 2025-09-01.
   */
  inline def License(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.avs.LicenseArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.avs.LicenseArgs.builder
    com.pulumi.azurenative.avs.License(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A vSphere Distributed Resource Scheduler (DRS) placement policy
   * 
   * Uses Azure REST API version 2023-09-01. In version 2.x of the Azure Native provider, it used API version 2022-05-01.
   * 
   * Other available API versions: 2022-05-01, 2023-03-01, 2024-09-01, 2025-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native avs [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def PlacementPolicy(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.avs.PlacementPolicyArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.avs.PlacementPolicyArgs.builder
    com.pulumi.azurenative.avs.PlacementPolicy(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A private cloud resource
   * 
   * Uses Azure REST API version 2023-09-01. In version 2.x of the Azure Native provider, it used API version 2022-05-01.
   * 
   * Other available API versions: 2022-05-01, 2023-03-01, 2024-09-01, 2025-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native avs [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def PrivateCloud(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.avs.PrivateCloudArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.avs.PrivateCloudArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.avs.PrivateCloud(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * An instance describing a Pure Storage Policy Based Management policy
   * 
   * Uses Azure REST API version 2024-09-01.
   * 
   * Other available API versions: 2025-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native avs [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def PureStoragePolicy(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.avs.PureStoragePolicyArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.avs.PureStoragePolicyArgs.builder
    com.pulumi.azurenative.avs.PureStoragePolicy(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * An instance of a script executed by a user - custom or AVS
   * 
   * Uses Azure REST API version 2023-09-01. In version 2.x of the Azure Native provider, it used API version 2022-05-01.
   * 
   * Other available API versions: 2022-05-01, 2023-03-01, 2024-09-01, 2025-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native avs [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ScriptExecution(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.avs.ScriptExecutionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.avs.ScriptExecutionArgs.builder
    com.pulumi.azurenative.avs.ScriptExecution(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * NSX DHCP
   * 
   * Uses Azure REST API version 2023-09-01. In version 2.x of the Azure Native provider, it used API version 2022-05-01.
   * 
   * Other available API versions: 2022-05-01, 2023-03-01, 2024-09-01, 2025-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native avs [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def WorkloadNetworkDhcp(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.avs.WorkloadNetworkDhcpArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.avs.WorkloadNetworkDhcpArgs.builder
    com.pulumi.azurenative.avs.WorkloadNetworkDhcp(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * NSX DNS Service
   * 
   * Uses Azure REST API version 2023-09-01. In version 2.x of the Azure Native provider, it used API version 2022-05-01.
   * 
   * Other available API versions: 2022-05-01, 2023-03-01, 2024-09-01, 2025-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native avs [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def WorkloadNetworkDnsService(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.avs.WorkloadNetworkDnsServiceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.avs.WorkloadNetworkDnsServiceArgs.builder
    com.pulumi.azurenative.avs.WorkloadNetworkDnsService(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * NSX DNS Zone
   * 
   * Uses Azure REST API version 2023-09-01. In version 2.x of the Azure Native provider, it used API version 2022-05-01.
   * 
   * Other available API versions: 2022-05-01, 2023-03-01, 2024-09-01, 2025-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native avs [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def WorkloadNetworkDnsZone(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.avs.WorkloadNetworkDnsZoneArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.avs.WorkloadNetworkDnsZoneArgs.builder
    com.pulumi.azurenative.avs.WorkloadNetworkDnsZone(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * NSX Port Mirroring
   * 
   * Uses Azure REST API version 2023-09-01. In version 2.x of the Azure Native provider, it used API version 2022-05-01.
   * 
   * Other available API versions: 2022-05-01, 2023-03-01, 2024-09-01, 2025-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native avs [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def WorkloadNetworkPortMirroring(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.avs.WorkloadNetworkPortMirroringArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.avs.WorkloadNetworkPortMirroringArgs.builder
    com.pulumi.azurenative.avs.WorkloadNetworkPortMirroring(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * NSX Public IP Block
   * 
   * Uses Azure REST API version 2023-09-01. In version 2.x of the Azure Native provider, it used API version 2022-05-01.
   * 
   * Other available API versions: 2022-05-01, 2023-03-01, 2024-09-01, 2025-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native avs [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def WorkloadNetworkPublicIP(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.avs.WorkloadNetworkPublicIPArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.avs.WorkloadNetworkPublicIPArgs.builder
    com.pulumi.azurenative.avs.WorkloadNetworkPublicIP(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * NSX Segment
   * 
   * Uses Azure REST API version 2023-09-01. In version 2.x of the Azure Native provider, it used API version 2022-05-01.
   * 
   * Other available API versions: 2022-05-01, 2023-03-01, 2024-09-01, 2025-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native avs [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def WorkloadNetworkSegment(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.avs.WorkloadNetworkSegmentArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.avs.WorkloadNetworkSegmentArgs.builder
    com.pulumi.azurenative.avs.WorkloadNetworkSegment(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * NSX VM Group
   * 
   * Uses Azure REST API version 2023-09-01. In version 2.x of the Azure Native provider, it used API version 2022-05-01.
   * 
   * Other available API versions: 2022-05-01, 2023-03-01, 2024-09-01, 2025-09-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native avs [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def WorkloadNetworkVMGroup(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.avs.WorkloadNetworkVMGroupArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.avs.WorkloadNetworkVMGroupArgs.builder
    com.pulumi.azurenative.avs.WorkloadNetworkVMGroup(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
