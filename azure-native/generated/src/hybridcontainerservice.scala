package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object hybridcontainerservice:
  /**
   * Defines the hybridIdentityMetadata.
   * 
   * Uses Azure REST API version 2024-01-01.
   * 
   * Other available API versions: 2023-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native hybridcontainerservice [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ClusterInstanceHybridIdentityMetadatum(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.hybridcontainerservice.ClusterInstanceHybridIdentityMetadatumArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.hybridcontainerservice.ClusterInstanceHybridIdentityMetadatumArgs.builder
    com.pulumi.azurenative.hybridcontainerservice.ClusterInstanceHybridIdentityMetadatum(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object HybridcontainerserviceFunctions:
    /**
     * Get the hybrid identity metadata proxy resource.
     * 
     * Uses Azure REST API version 2024-01-01.
     * 
     * Other available API versions: 2023-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native hybridcontainerservice [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getClusterInstanceHybridIdentityMetadatum(args: Endofunction[com.pulumi.azurenative.hybridcontainerservice.inputs.GetClusterInstanceHybridIdentityMetadatumArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.hybridcontainerservice.outputs.GetClusterInstanceHybridIdentityMetadatumResult] =
      val argsBuilder = com.pulumi.azurenative.hybridcontainerservice.inputs.GetClusterInstanceHybridIdentityMetadatumArgs.builder
      com.pulumi.azurenative.hybridcontainerservice.HybridcontainerserviceFunctions.getClusterInstanceHybridIdentityMetadatum(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the hybrid identity metadata proxy resource.
     * 
     * Uses Azure REST API version 2024-01-01.
     * 
     * Other available API versions: 2023-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native hybridcontainerservice [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getClusterInstanceHybridIdentityMetadatumPlain(args: Endofunction[com.pulumi.azurenative.hybridcontainerservice.inputs.GetClusterInstanceHybridIdentityMetadatumPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.hybridcontainerservice.outputs.GetClusterInstanceHybridIdentityMetadatumResult] =
      val argsBuilder = com.pulumi.azurenative.hybridcontainerservice.inputs.GetClusterInstanceHybridIdentityMetadatumPlainArgs.builder
      com.pulumi.azurenative.hybridcontainerservice.HybridcontainerserviceFunctions.getClusterInstanceHybridIdentityMetadatumPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the specified virtual network resource
     * 
     * Uses Azure REST API version 2024-01-01.
     * 
     * Other available API versions: 2023-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native hybridcontainerservice [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getVirtualNetworkRetrieve(args: Endofunction[com.pulumi.azurenative.hybridcontainerservice.inputs.GetVirtualNetworkRetrieveArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.hybridcontainerservice.outputs.GetVirtualNetworkRetrieveResult] =
      val argsBuilder = com.pulumi.azurenative.hybridcontainerservice.inputs.GetVirtualNetworkRetrieveArgs.builder
      com.pulumi.azurenative.hybridcontainerservice.HybridcontainerserviceFunctions.getVirtualNetworkRetrieve(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the specified virtual network resource
     * 
     * Uses Azure REST API version 2024-01-01.
     * 
     * Other available API versions: 2023-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native hybridcontainerservice [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getVirtualNetworkRetrievePlain(args: Endofunction[com.pulumi.azurenative.hybridcontainerservice.inputs.GetVirtualNetworkRetrievePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.hybridcontainerservice.outputs.GetVirtualNetworkRetrieveResult] =
      val argsBuilder = com.pulumi.azurenative.hybridcontainerservice.inputs.GetVirtualNetworkRetrievePlainArgs.builder
      com.pulumi.azurenative.hybridcontainerservice.HybridcontainerserviceFunctions.getVirtualNetworkRetrievePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Lists the admin credentials of the provisioned cluster (can only be used within private network)
     * 
     * Uses Azure REST API version 2024-01-01.
     * 
     * Other available API versions: 2023-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native hybridcontainerservice [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listProvisionedClusterInstanceAdminKubeconfig(args: Endofunction[com.pulumi.azurenative.hybridcontainerservice.inputs.ListProvisionedClusterInstanceAdminKubeconfigArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.hybridcontainerservice.outputs.ListProvisionedClusterInstanceAdminKubeconfigResult] =
      val argsBuilder = com.pulumi.azurenative.hybridcontainerservice.inputs.ListProvisionedClusterInstanceAdminKubeconfigArgs.builder
      com.pulumi.azurenative.hybridcontainerservice.HybridcontainerserviceFunctions.listProvisionedClusterInstanceAdminKubeconfig(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Lists the admin credentials of the provisioned cluster (can only be used within private network)
     * 
     * Uses Azure REST API version 2024-01-01.
     * 
     * Other available API versions: 2023-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native hybridcontainerservice [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listProvisionedClusterInstanceAdminKubeconfigPlain(args: Endofunction[com.pulumi.azurenative.hybridcontainerservice.inputs.ListProvisionedClusterInstanceAdminKubeconfigPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.hybridcontainerservice.outputs.ListProvisionedClusterInstanceAdminKubeconfigResult] =
      val argsBuilder = com.pulumi.azurenative.hybridcontainerservice.inputs.ListProvisionedClusterInstanceAdminKubeconfigPlainArgs.builder
      com.pulumi.azurenative.hybridcontainerservice.HybridcontainerserviceFunctions.listProvisionedClusterInstanceAdminKubeconfigPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Lists the user credentials of the provisioned cluster (can only be used within private network)
     * 
     * Uses Azure REST API version 2024-01-01.
     * 
     * Other available API versions: 2023-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native hybridcontainerservice [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listProvisionedClusterInstanceUserKubeconfig(args: Endofunction[com.pulumi.azurenative.hybridcontainerservice.inputs.ListProvisionedClusterInstanceUserKubeconfigArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.hybridcontainerservice.outputs.ListProvisionedClusterInstanceUserKubeconfigResult] =
      val argsBuilder = com.pulumi.azurenative.hybridcontainerservice.inputs.ListProvisionedClusterInstanceUserKubeconfigArgs.builder
      com.pulumi.azurenative.hybridcontainerservice.HybridcontainerserviceFunctions.listProvisionedClusterInstanceUserKubeconfig(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Lists the user credentials of the provisioned cluster (can only be used within private network)
     * 
     * Uses Azure REST API version 2024-01-01.
     * 
     * Other available API versions: 2023-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native hybridcontainerservice [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listProvisionedClusterInstanceUserKubeconfigPlain(args: Endofunction[com.pulumi.azurenative.hybridcontainerservice.inputs.ListProvisionedClusterInstanceUserKubeconfigPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.hybridcontainerservice.outputs.ListProvisionedClusterInstanceUserKubeconfigResult] =
      val argsBuilder = com.pulumi.azurenative.hybridcontainerservice.inputs.ListProvisionedClusterInstanceUserKubeconfigPlainArgs.builder
      com.pulumi.azurenative.hybridcontainerservice.HybridcontainerserviceFunctions.listProvisionedClusterInstanceUserKubeconfigPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * The Virtual Network resource definition.
   * 
   * Uses Azure REST API version 2024-01-01.
   * 
   * Other available API versions: 2023-11-15-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native hybridcontainerservice [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def VirtualNetworkRetrieve(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.hybridcontainerservice.VirtualNetworkRetrieveArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.hybridcontainerservice.VirtualNetworkRetrieveArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.hybridcontainerservice.VirtualNetworkRetrieve(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
