package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object azuredatatransfer:
  object AzuredatatransferFunctions:
    /**
     * Gets connection resource.
     * 
     * Uses Azure REST API version 2024-09-27.
     * 
     * Other available API versions: 2023-10-11-preview, 2024-01-25, 2024-05-07, 2024-09-11, 2025-03-01-preview, 2025-04-11-preview, 2025-05-21, 2025-05-30-preview, 2025-10-10-preview, 2026-02-06-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azuredatatransfer [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getConnection(args: Endofunction[com.pulumi.azurenative.azuredatatransfer.inputs.GetConnectionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.azuredatatransfer.outputs.GetConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.azuredatatransfer.inputs.GetConnectionArgs.builder
      com.pulumi.azurenative.azuredatatransfer.AzuredatatransferFunctions.getConnection(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets connection resource.
     * 
     * Uses Azure REST API version 2024-09-27.
     * 
     * Other available API versions: 2023-10-11-preview, 2024-01-25, 2024-05-07, 2024-09-11, 2025-03-01-preview, 2025-04-11-preview, 2025-05-21, 2025-05-30-preview, 2025-10-10-preview, 2026-02-06-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azuredatatransfer [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getConnectionPlain(args: Endofunction[com.pulumi.azurenative.azuredatatransfer.inputs.GetConnectionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.azuredatatransfer.outputs.GetConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.azuredatatransfer.inputs.GetConnectionPlainArgs.builder
      com.pulumi.azurenative.azuredatatransfer.AzuredatatransferFunctions.getConnectionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets flow resource.
     * 
     * Uses Azure REST API version 2024-09-27.
     * 
     * Other available API versions: 2023-10-11-preview, 2024-01-25, 2024-05-07, 2024-09-11, 2025-03-01-preview, 2025-04-11-preview, 2025-05-21, 2025-05-30-preview, 2025-10-10-preview, 2026-02-06-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azuredatatransfer [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getFlow(args: Endofunction[com.pulumi.azurenative.azuredatatransfer.inputs.GetFlowArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.azuredatatransfer.outputs.GetFlowResult] =
      val argsBuilder = com.pulumi.azurenative.azuredatatransfer.inputs.GetFlowArgs.builder
      com.pulumi.azurenative.azuredatatransfer.AzuredatatransferFunctions.getFlow(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets flow resource.
     * 
     * Uses Azure REST API version 2024-09-27.
     * 
     * Other available API versions: 2023-10-11-preview, 2024-01-25, 2024-05-07, 2024-09-11, 2025-03-01-preview, 2025-04-11-preview, 2025-05-21, 2025-05-30-preview, 2025-10-10-preview, 2026-02-06-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azuredatatransfer [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getFlowPlain(args: Endofunction[com.pulumi.azurenative.azuredatatransfer.inputs.GetFlowPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.azuredatatransfer.outputs.GetFlowResult] =
      val argsBuilder = com.pulumi.azurenative.azuredatatransfer.inputs.GetFlowPlainArgs.builder
      com.pulumi.azurenative.azuredatatransfer.AzuredatatransferFunctions.getFlowPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the destination endpoint ports for the specified flow and stream ID.
     * 
     * Uses Azure REST API version 2024-09-27.
     * 
     * Other available API versions: 2025-03-01-preview, 2025-04-11-preview, 2025-05-21, 2025-05-30-preview, 2025-10-10-preview, 2026-02-06-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azuredatatransfer [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getFlowDestinationEndpointPorts(args: Endofunction[com.pulumi.azurenative.azuredatatransfer.inputs.GetFlowDestinationEndpointPortsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.azuredatatransfer.outputs.GetFlowDestinationEndpointPortsResult] =
      val argsBuilder = com.pulumi.azurenative.azuredatatransfer.inputs.GetFlowDestinationEndpointPortsArgs.builder
      com.pulumi.azurenative.azuredatatransfer.AzuredatatransferFunctions.getFlowDestinationEndpointPorts(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the destination endpoint ports for the specified flow and stream ID.
     * 
     * Uses Azure REST API version 2024-09-27.
     * 
     * Other available API versions: 2025-03-01-preview, 2025-04-11-preview, 2025-05-21, 2025-05-30-preview, 2025-10-10-preview, 2026-02-06-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azuredatatransfer [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getFlowDestinationEndpointPortsPlain(args: Endofunction[com.pulumi.azurenative.azuredatatransfer.inputs.GetFlowDestinationEndpointPortsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.azuredatatransfer.outputs.GetFlowDestinationEndpointPortsResult] =
      val argsBuilder = com.pulumi.azurenative.azuredatatransfer.inputs.GetFlowDestinationEndpointPortsPlainArgs.builder
      com.pulumi.azurenative.azuredatatransfer.AzuredatatransferFunctions.getFlowDestinationEndpointPortsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the destination endpoints for the specified flow and stream ID.
     * 
     * Uses Azure REST API version 2024-09-27.
     * 
     * Other available API versions: 2025-03-01-preview, 2025-04-11-preview, 2025-05-21, 2025-05-30-preview, 2025-10-10-preview, 2026-02-06-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azuredatatransfer [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getFlowDestinationEndpoints(args: Endofunction[com.pulumi.azurenative.azuredatatransfer.inputs.GetFlowDestinationEndpointsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.azuredatatransfer.outputs.GetFlowDestinationEndpointsResult] =
      val argsBuilder = com.pulumi.azurenative.azuredatatransfer.inputs.GetFlowDestinationEndpointsArgs.builder
      com.pulumi.azurenative.azuredatatransfer.AzuredatatransferFunctions.getFlowDestinationEndpoints(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the destination endpoints for the specified flow and stream ID.
     * 
     * Uses Azure REST API version 2024-09-27.
     * 
     * Other available API versions: 2025-03-01-preview, 2025-04-11-preview, 2025-05-21, 2025-05-30-preview, 2025-10-10-preview, 2026-02-06-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azuredatatransfer [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getFlowDestinationEndpointsPlain(args: Endofunction[com.pulumi.azurenative.azuredatatransfer.inputs.GetFlowDestinationEndpointsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.azuredatatransfer.outputs.GetFlowDestinationEndpointsResult] =
      val argsBuilder = com.pulumi.azurenative.azuredatatransfer.inputs.GetFlowDestinationEndpointsPlainArgs.builder
      com.pulumi.azurenative.azuredatatransfer.AzuredatatransferFunctions.getFlowDestinationEndpointsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Retrieves the specified FlowProfile resource.
     * 
     * Uses Azure REST API version 2025-05-30-preview.
     * 
     * Other available API versions: 2025-10-10-preview, 2026-02-06-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azuredatatransfer [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getFlowProfile(args: Endofunction[com.pulumi.azurenative.azuredatatransfer.inputs.GetFlowProfileArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.azuredatatransfer.outputs.GetFlowProfileResult] =
      val argsBuilder = com.pulumi.azurenative.azuredatatransfer.inputs.GetFlowProfileArgs.builder
      com.pulumi.azurenative.azuredatatransfer.AzuredatatransferFunctions.getFlowProfile(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Retrieves the specified FlowProfile resource.
     * 
     * Uses Azure REST API version 2025-05-30-preview.
     * 
     * Other available API versions: 2025-10-10-preview, 2026-02-06-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azuredatatransfer [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getFlowProfilePlain(args: Endofunction[com.pulumi.azurenative.azuredatatransfer.inputs.GetFlowProfilePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.azuredatatransfer.outputs.GetFlowProfileResult] =
      val argsBuilder = com.pulumi.azurenative.azuredatatransfer.inputs.GetFlowProfilePlainArgs.builder
      com.pulumi.azurenative.azuredatatransfer.AzuredatatransferFunctions.getFlowProfilePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the source addresses for the specified flow.
     * 
     * Uses Azure REST API version 2024-09-27.
     * 
     * Other available API versions: 2025-03-01-preview, 2025-04-11-preview, 2025-05-21, 2025-05-30-preview, 2025-10-10-preview, 2026-02-06-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azuredatatransfer [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getFlowSourceAddresses(args: Endofunction[com.pulumi.azurenative.azuredatatransfer.inputs.GetFlowSourceAddressesArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.azuredatatransfer.outputs.GetFlowSourceAddressesResult] =
      val argsBuilder = com.pulumi.azurenative.azuredatatransfer.inputs.GetFlowSourceAddressesArgs.builder
      com.pulumi.azurenative.azuredatatransfer.AzuredatatransferFunctions.getFlowSourceAddresses(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the source addresses for the specified flow.
     * 
     * Uses Azure REST API version 2024-09-27.
     * 
     * Other available API versions: 2025-03-01-preview, 2025-04-11-preview, 2025-05-21, 2025-05-30-preview, 2025-10-10-preview, 2026-02-06-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azuredatatransfer [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getFlowSourceAddressesPlain(args: Endofunction[com.pulumi.azurenative.azuredatatransfer.inputs.GetFlowSourceAddressesPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.azuredatatransfer.outputs.GetFlowSourceAddressesResult] =
      val argsBuilder = com.pulumi.azurenative.azuredatatransfer.inputs.GetFlowSourceAddressesPlainArgs.builder
      com.pulumi.azurenative.azuredatatransfer.AzuredatatransferFunctions.getFlowSourceAddressesPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the connection string for the specified flow.
     * 
     * Uses Azure REST API version 2024-09-27.
     * 
     * Other available API versions: 2025-03-01-preview, 2025-04-11-preview, 2025-05-21, 2025-05-30-preview, 2025-10-10-preview, 2026-02-06-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azuredatatransfer [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getFlowStreamConnectionString(args: Endofunction[com.pulumi.azurenative.azuredatatransfer.inputs.GetFlowStreamConnectionStringArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.azuredatatransfer.outputs.GetFlowStreamConnectionStringResult] =
      val argsBuilder = com.pulumi.azurenative.azuredatatransfer.inputs.GetFlowStreamConnectionStringArgs.builder
      com.pulumi.azurenative.azuredatatransfer.AzuredatatransferFunctions.getFlowStreamConnectionString(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the connection string for the specified flow.
     * 
     * Uses Azure REST API version 2024-09-27.
     * 
     * Other available API versions: 2025-03-01-preview, 2025-04-11-preview, 2025-05-21, 2025-05-30-preview, 2025-10-10-preview, 2026-02-06-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azuredatatransfer [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getFlowStreamConnectionStringPlain(args: Endofunction[com.pulumi.azurenative.azuredatatransfer.inputs.GetFlowStreamConnectionStringPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.azuredatatransfer.outputs.GetFlowStreamConnectionStringResult] =
      val argsBuilder = com.pulumi.azurenative.azuredatatransfer.inputs.GetFlowStreamConnectionStringPlainArgs.builder
      com.pulumi.azurenative.azuredatatransfer.AzuredatatransferFunctions.getFlowStreamConnectionStringPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets pipeline resource.
     * 
     * Uses Azure REST API version 2024-09-27.
     * 
     * Other available API versions: 2023-10-11-preview, 2024-01-25, 2024-05-07, 2024-09-11, 2025-03-01-preview, 2025-04-11-preview, 2025-05-21, 2025-05-30-preview, 2025-10-10-preview, 2026-02-06-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azuredatatransfer [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPipeline(args: Endofunction[com.pulumi.azurenative.azuredatatransfer.inputs.GetPipelineArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.azuredatatransfer.outputs.GetPipelineResult] =
      val argsBuilder = com.pulumi.azurenative.azuredatatransfer.inputs.GetPipelineArgs.builder
      com.pulumi.azurenative.azuredatatransfer.AzuredatatransferFunctions.getPipeline(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets pipeline resource.
     * 
     * Uses Azure REST API version 2024-09-27.
     * 
     * Other available API versions: 2023-10-11-preview, 2024-01-25, 2024-05-07, 2024-09-11, 2025-03-01-preview, 2025-04-11-preview, 2025-05-21, 2025-05-30-preview, 2025-10-10-preview, 2026-02-06-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azuredatatransfer [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPipelinePlain(args: Endofunction[com.pulumi.azurenative.azuredatatransfer.inputs.GetPipelinePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.azuredatatransfer.outputs.GetPipelineResult] =
      val argsBuilder = com.pulumi.azurenative.azuredatatransfer.inputs.GetPipelinePlainArgs.builder
      com.pulumi.azurenative.azuredatatransfer.AzuredatatransferFunctions.getPipelinePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Lists approved schemas for Azure Data Transfer.
     * 
     * Uses Azure REST API version 2024-09-27.
     * 
     * Other available API versions: 2023-10-11-preview, 2024-01-25, 2024-05-07, 2024-09-11, 2025-03-01-preview, 2025-04-11-preview, 2025-05-21, 2025-05-30-preview, 2025-10-10-preview, 2026-02-06-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azuredatatransfer [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listAzureDataTransferApprovedSchemas(args: Endofunction[com.pulumi.azurenative.azuredatatransfer.inputs.ListAzureDataTransferApprovedSchemasArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.azuredatatransfer.outputs.ListAzureDataTransferApprovedSchemasResult] =
      val argsBuilder = com.pulumi.azurenative.azuredatatransfer.inputs.ListAzureDataTransferApprovedSchemasArgs.builder
      com.pulumi.azurenative.azuredatatransfer.AzuredatatransferFunctions.listAzureDataTransferApprovedSchemas(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Lists approved schemas for Azure Data Transfer.
     * 
     * Uses Azure REST API version 2024-09-27.
     * 
     * Other available API versions: 2023-10-11-preview, 2024-01-25, 2024-05-07, 2024-09-11, 2025-03-01-preview, 2025-04-11-preview, 2025-05-21, 2025-05-30-preview, 2025-10-10-preview, 2026-02-06-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azuredatatransfer [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listAzureDataTransferApprovedSchemasPlain(args: Endofunction[com.pulumi.azurenative.azuredatatransfer.inputs.ListAzureDataTransferApprovedSchemasPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.azuredatatransfer.outputs.ListAzureDataTransferApprovedSchemasResult] =
      val argsBuilder = com.pulumi.azurenative.azuredatatransfer.inputs.ListAzureDataTransferApprovedSchemasPlainArgs.builder
      com.pulumi.azurenative.azuredatatransfer.AzuredatatransferFunctions.listAzureDataTransferApprovedSchemasPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Retrieves a list of FlowProfile resources associated with a specified pipeline.
     * 
     * Uses Azure REST API version 2025-05-30-preview.
     * 
     * Other available API versions: 2025-10-10-preview, 2026-02-06-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azuredatatransfer [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listAzureDataTransferFlowProfiles(args: Endofunction[com.pulumi.azurenative.azuredatatransfer.inputs.ListAzureDataTransferFlowProfilesArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.azuredatatransfer.outputs.ListAzureDataTransferFlowProfilesResult] =
      val argsBuilder = com.pulumi.azurenative.azuredatatransfer.inputs.ListAzureDataTransferFlowProfilesArgs.builder
      com.pulumi.azurenative.azuredatatransfer.AzuredatatransferFunctions.listAzureDataTransferFlowProfiles(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Retrieves a list of FlowProfile resources associated with a specified pipeline.
     * 
     * Uses Azure REST API version 2025-05-30-preview.
     * 
     * Other available API versions: 2025-10-10-preview, 2026-02-06-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azuredatatransfer [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listAzureDataTransferFlowProfilesPlain(args: Endofunction[com.pulumi.azurenative.azuredatatransfer.inputs.ListAzureDataTransferFlowProfilesPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.azuredatatransfer.outputs.ListAzureDataTransferFlowProfilesResult] =
      val argsBuilder = com.pulumi.azurenative.azuredatatransfer.inputs.ListAzureDataTransferFlowProfilesPlainArgs.builder
      com.pulumi.azurenative.azuredatatransfer.AzuredatatransferFunctions.listAzureDataTransferFlowProfilesPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Lists all Flows associated with the specified Pipeline.
     * 
     * Uses Azure REST API version 2025-05-21.
     * 
     * Other available API versions: 2025-04-11-preview, 2025-05-30-preview, 2025-10-10-preview, 2026-02-06-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azuredatatransfer [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listListFlowsByPipeline(args: Endofunction[com.pulumi.azurenative.azuredatatransfer.inputs.ListListFlowsByPipelineArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.azuredatatransfer.outputs.ListListFlowsByPipelineResult] =
      val argsBuilder = com.pulumi.azurenative.azuredatatransfer.inputs.ListListFlowsByPipelineArgs.builder
      com.pulumi.azurenative.azuredatatransfer.AzuredatatransferFunctions.listListFlowsByPipeline(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Lists all Flows associated with the specified Pipeline.
     * 
     * Uses Azure REST API version 2025-05-21.
     * 
     * Other available API versions: 2025-04-11-preview, 2025-05-30-preview, 2025-10-10-preview, 2026-02-06-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azuredatatransfer [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listListFlowsByPipelinePlain(args: Endofunction[com.pulumi.azurenative.azuredatatransfer.inputs.ListListFlowsByPipelinePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.azuredatatransfer.outputs.ListListFlowsByPipelineResult] =
      val argsBuilder = com.pulumi.azurenative.azuredatatransfer.inputs.ListListFlowsByPipelinePlainArgs.builder
      com.pulumi.azurenative.azuredatatransfer.AzuredatatransferFunctions.listListFlowsByPipelinePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Lists all pending connections for a connection.
     * 
     * Uses Azure REST API version 2024-09-27.
     * 
     * Other available API versions: 2023-10-11-preview, 2024-01-25, 2024-05-07, 2024-09-11, 2025-03-01-preview, 2025-04-11-preview, 2025-05-21, 2025-05-30-preview, 2025-10-10-preview, 2026-02-06-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azuredatatransfer [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listListPendingConnection(args: Endofunction[com.pulumi.azurenative.azuredatatransfer.inputs.ListListPendingConnectionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.azuredatatransfer.outputs.ListListPendingConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.azuredatatransfer.inputs.ListListPendingConnectionArgs.builder
      com.pulumi.azurenative.azuredatatransfer.AzuredatatransferFunctions.listListPendingConnection(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Lists all pending connections for a connection.
     * 
     * Uses Azure REST API version 2024-09-27.
     * 
     * Other available API versions: 2023-10-11-preview, 2024-01-25, 2024-05-07, 2024-09-11, 2025-03-01-preview, 2025-04-11-preview, 2025-05-21, 2025-05-30-preview, 2025-10-10-preview, 2026-02-06-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azuredatatransfer [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listListPendingConnectionPlain(args: Endofunction[com.pulumi.azurenative.azuredatatransfer.inputs.ListListPendingConnectionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.azuredatatransfer.outputs.ListListPendingConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.azuredatatransfer.inputs.ListListPendingConnectionPlainArgs.builder
      com.pulumi.azurenative.azuredatatransfer.AzuredatatransferFunctions.listListPendingConnectionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Lists all pending flows for a connection.
     * 
     * Uses Azure REST API version 2024-09-27.
     * 
     * Other available API versions: 2023-10-11-preview, 2024-01-25, 2024-05-07, 2024-09-11, 2025-03-01-preview, 2025-04-11-preview, 2025-05-21, 2025-05-30-preview, 2025-10-10-preview, 2026-02-06-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azuredatatransfer [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listListPendingFlow(args: Endofunction[com.pulumi.azurenative.azuredatatransfer.inputs.ListListPendingFlowArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.azuredatatransfer.outputs.ListListPendingFlowResult] =
      val argsBuilder = com.pulumi.azurenative.azuredatatransfer.inputs.ListListPendingFlowArgs.builder
      com.pulumi.azurenative.azuredatatransfer.AzuredatatransferFunctions.listListPendingFlow(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Lists all pending flows for a connection.
     * 
     * Uses Azure REST API version 2024-09-27.
     * 
     * Other available API versions: 2023-10-11-preview, 2024-01-25, 2024-05-07, 2024-09-11, 2025-03-01-preview, 2025-04-11-preview, 2025-05-21, 2025-05-30-preview, 2025-10-10-preview, 2026-02-06-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azuredatatransfer [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listListPendingFlowPlain(args: Endofunction[com.pulumi.azurenative.azuredatatransfer.inputs.ListListPendingFlowPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.azuredatatransfer.outputs.ListListPendingFlowResult] =
      val argsBuilder = com.pulumi.azurenative.azuredatatransfer.inputs.ListListPendingFlowPlainArgs.builder
      com.pulumi.azurenative.azuredatatransfer.AzuredatatransferFunctions.listListPendingFlowPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Lists the schemas for the specified connection in a pipeline.
     * 
     * Uses Azure REST API version 2024-09-27.
     * 
     * Other available API versions: 2023-10-11-preview, 2024-01-25, 2024-05-07, 2024-09-11, 2025-03-01-preview, 2025-04-11-preview, 2025-05-21, 2025-05-30-preview, 2025-10-10-preview, 2026-02-06-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azuredatatransfer [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listListSchema(args: Endofunction[com.pulumi.azurenative.azuredatatransfer.inputs.ListListSchemaArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.azuredatatransfer.outputs.ListListSchemaResult] =
      val argsBuilder = com.pulumi.azurenative.azuredatatransfer.inputs.ListListSchemaArgs.builder
      com.pulumi.azurenative.azuredatatransfer.AzuredatatransferFunctions.listListSchema(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Lists the schemas for the specified connection in a pipeline.
     * 
     * Uses Azure REST API version 2024-09-27.
     * 
     * Other available API versions: 2023-10-11-preview, 2024-01-25, 2024-05-07, 2024-09-11, 2025-03-01-preview, 2025-04-11-preview, 2025-05-21, 2025-05-30-preview, 2025-10-10-preview, 2026-02-06-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azuredatatransfer [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listListSchemaPlain(args: Endofunction[com.pulumi.azurenative.azuredatatransfer.inputs.ListListSchemaPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.azuredatatransfer.outputs.ListListSchemaResult] =
      val argsBuilder = com.pulumi.azurenative.azuredatatransfer.inputs.ListListSchemaPlainArgs.builder
      com.pulumi.azurenative.azuredatatransfer.AzuredatatransferFunctions.listListSchemaPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * The connection resource definition.
   * 
   * Uses Azure REST API version 2024-09-27. In version 2.x of the Azure Native provider, it used API version 2023-10-11-preview.
   * 
   * Other available API versions: 2023-10-11-preview, 2024-01-25, 2024-05-07, 2024-09-11, 2025-03-01-preview, 2025-04-11-preview, 2025-05-21, 2025-05-30-preview, 2025-10-10-preview, 2026-02-06-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azuredatatransfer [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Connection(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.azuredatatransfer.ConnectionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.azuredatatransfer.ConnectionArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.azuredatatransfer.Connection(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The flow resource definition.
   * 
   * Uses Azure REST API version 2024-09-27. In version 2.x of the Azure Native provider, it used API version 2023-10-11-preview.
   * 
   * Other available API versions: 2023-10-11-preview, 2024-01-25, 2024-05-07, 2024-09-11, 2025-03-01-preview, 2025-04-11-preview, 2025-05-21, 2025-05-30-preview, 2025-10-10-preview, 2026-02-06-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azuredatatransfer [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Flow(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.azuredatatransfer.FlowArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.azuredatatransfer.FlowArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.azuredatatransfer.Flow(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Represents a FlowProfile Azure resource, which defines a data replication scenario with a specific data classification and a set of configurable policy rules.
   * 
   * Uses Azure REST API version 2025-05-30-preview.
   * 
   * Other available API versions: 2025-10-10-preview, 2026-02-06-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azuredatatransfer [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def FlowProfile(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.azuredatatransfer.FlowProfileArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.azuredatatransfer.FlowProfileArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.azuredatatransfer.FlowProfile(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The pipeline resource definition.
   * 
   * Uses Azure REST API version 2024-09-27. In version 2.x of the Azure Native provider, it used API version 2023-10-11-preview.
   * 
   * Other available API versions: 2023-10-11-preview, 2024-01-25, 2024-05-07, 2024-09-11, 2025-03-01-preview, 2025-04-11-preview, 2025-05-21, 2025-05-30-preview, 2025-10-10-preview, 2026-02-06-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native azuredatatransfer [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Pipeline(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.azuredatatransfer.PipelineArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.azuredatatransfer.PipelineArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.azuredatatransfer.Pipeline(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
