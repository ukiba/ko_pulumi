package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object resourceconnector:
  /**
   * Appliances definition.
   * 
   * Uses Azure REST API version 2022-10-27. In version 2.x of the Azure Native provider, it used API version 2022-10-27.
   * 
   * Other available API versions: 2022-04-15-preview, 2025-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native resourceconnector [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Appliance(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.resourceconnector.ApplianceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.resourceconnector.ApplianceArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.resourceconnector.Appliance(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object ResourceconnectorFunctions:
    /**
     * Gets the details of an Appliance with a specified resource group and name.
     * 
     * Uses Azure REST API version 2022-10-27.
     * 
     * Other available API versions: 2022-04-15-preview, 2025-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native resourceconnector [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAppliance(args: Endofunction[com.pulumi.azurenative.resourceconnector.inputs.GetApplianceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.resourceconnector.outputs.GetApplianceResult] =
      val argsBuilder = com.pulumi.azurenative.resourceconnector.inputs.GetApplianceArgs.builder
      com.pulumi.azurenative.resourceconnector.ResourceconnectorFunctions.getAppliance(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the details of an Appliance with a specified resource group and name.
     * 
     * Uses Azure REST API version 2022-10-27.
     * 
     * Other available API versions: 2022-04-15-preview, 2025-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native resourceconnector [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAppliancePlain(args: Endofunction[com.pulumi.azurenative.resourceconnector.inputs.GetAppliancePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.resourceconnector.outputs.GetApplianceResult] =
      val argsBuilder = com.pulumi.azurenative.resourceconnector.inputs.GetAppliancePlainArgs.builder
      com.pulumi.azurenative.resourceconnector.ResourceconnectorFunctions.getAppliancePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Returns the cluster customer user credentials for the dedicated appliance.
     * 
     * Uses Azure REST API version 2022-04-15-preview.
     */
    inline def listApplianceClusterCustomerUserCredential(args: Endofunction[com.pulumi.azurenative.resourceconnector.inputs.ListApplianceClusterCustomerUserCredentialArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.resourceconnector.outputs.ListApplianceClusterCustomerUserCredentialResult] =
      val argsBuilder = com.pulumi.azurenative.resourceconnector.inputs.ListApplianceClusterCustomerUserCredentialArgs.builder
      com.pulumi.azurenative.resourceconnector.ResourceconnectorFunctions.listApplianceClusterCustomerUserCredential(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns the cluster customer user credentials for the dedicated appliance.
     * 
     * Uses Azure REST API version 2022-04-15-preview.
     */
    inline def listApplianceClusterCustomerUserCredentialPlain(args: Endofunction[com.pulumi.azurenative.resourceconnector.inputs.ListApplianceClusterCustomerUserCredentialPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.resourceconnector.outputs.ListApplianceClusterCustomerUserCredentialResult] =
      val argsBuilder = com.pulumi.azurenative.resourceconnector.inputs.ListApplianceClusterCustomerUserCredentialPlainArgs.builder
      com.pulumi.azurenative.resourceconnector.ResourceconnectorFunctions.listApplianceClusterCustomerUserCredentialPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Returns the cluster user credentials for the dedicated appliance.
     * 
     * Uses Azure REST API version 2022-10-27.
     * 
     * Other available API versions: 2022-04-15-preview, 2025-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native resourceconnector [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listApplianceClusterUserCredential(args: Endofunction[com.pulumi.azurenative.resourceconnector.inputs.ListApplianceClusterUserCredentialArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.resourceconnector.outputs.ListApplianceClusterUserCredentialResult] =
      val argsBuilder = com.pulumi.azurenative.resourceconnector.inputs.ListApplianceClusterUserCredentialArgs.builder
      com.pulumi.azurenative.resourceconnector.ResourceconnectorFunctions.listApplianceClusterUserCredential(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns the cluster user credentials for the dedicated appliance.
     * 
     * Uses Azure REST API version 2022-10-27.
     * 
     * Other available API versions: 2022-04-15-preview, 2025-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native resourceconnector [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listApplianceClusterUserCredentialPlain(args: Endofunction[com.pulumi.azurenative.resourceconnector.inputs.ListApplianceClusterUserCredentialPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.resourceconnector.outputs.ListApplianceClusterUserCredentialResult] =
      val argsBuilder = com.pulumi.azurenative.resourceconnector.inputs.ListApplianceClusterUserCredentialPlainArgs.builder
      com.pulumi.azurenative.resourceconnector.ResourceconnectorFunctions.listApplianceClusterUserCredentialPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Returns the cluster customer credentials for the dedicated appliance.
     * 
     * Uses Azure REST API version 2022-10-27.
     * 
     * Other available API versions: 2025-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native resourceconnector [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listApplianceKeys(args: Endofunction[com.pulumi.azurenative.resourceconnector.inputs.ListApplianceKeysArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.resourceconnector.outputs.ListApplianceKeysResult] =
      val argsBuilder = com.pulumi.azurenative.resourceconnector.inputs.ListApplianceKeysArgs.builder
      com.pulumi.azurenative.resourceconnector.ResourceconnectorFunctions.listApplianceKeys(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns the cluster customer credentials for the dedicated appliance.
     * 
     * Uses Azure REST API version 2022-10-27.
     * 
     * Other available API versions: 2025-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native resourceconnector [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listApplianceKeysPlain(args: Endofunction[com.pulumi.azurenative.resourceconnector.inputs.ListApplianceKeysPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.resourceconnector.outputs.ListApplianceKeysResult] =
      val argsBuilder = com.pulumi.azurenative.resourceconnector.inputs.ListApplianceKeysPlainArgs.builder
      com.pulumi.azurenative.resourceconnector.ResourceconnectorFunctions.listApplianceKeysPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)
