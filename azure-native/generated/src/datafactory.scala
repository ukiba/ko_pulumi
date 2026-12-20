package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object datafactory:
  /**
   * Change data capture resource type.
   * 
   * Uses Azure REST API version 2018-06-01. In version 2.x of the Azure Native provider, it used API version 2018-06-01.
   */
  inline def ChangeDataCapture(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.datafactory.ChangeDataCaptureArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.datafactory.ChangeDataCaptureArgs.builder
    com.pulumi.azurenative.datafactory.ChangeDataCapture(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Credential resource type.
   * 
   * Uses Azure REST API version 2018-06-01. In version 2.x of the Azure Native provider, it used API version 2018-06-01.
   */
  inline def CredentialOperation(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.datafactory.CredentialOperationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.datafactory.CredentialOperationArgs.builder
    com.pulumi.azurenative.datafactory.CredentialOperation(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Data flow resource type.
   * 
   * Uses Azure REST API version 2018-06-01. In version 2.x of the Azure Native provider, it used API version 2018-06-01.
   */
  inline def DataFlow(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.datafactory.DataFlowArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.datafactory.DataFlowArgs.builder
    com.pulumi.azurenative.datafactory.DataFlow(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object DatafactoryFunctions:
    /**
     * Gets a change data capture.
     * 
     * Uses Azure REST API version 2018-06-01.
     */
    inline def getChangeDataCapture(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.GetChangeDataCaptureArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.datafactory.outputs.GetChangeDataCaptureResult] =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.GetChangeDataCaptureArgs.builder
      com.pulumi.azurenative.datafactory.DatafactoryFunctions.getChangeDataCapture(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a change data capture.
     * 
     * Uses Azure REST API version 2018-06-01.
     */
    inline def getChangeDataCapturePlain(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.GetChangeDataCapturePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.datafactory.outputs.GetChangeDataCaptureResult] =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.GetChangeDataCapturePlainArgs.builder
      com.pulumi.azurenative.datafactory.DatafactoryFunctions.getChangeDataCapturePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a credential.
     * 
     * Uses Azure REST API version 2018-06-01.
     */
    inline def getCredentialOperation(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.GetCredentialOperationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.datafactory.outputs.GetCredentialOperationResult] =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.GetCredentialOperationArgs.builder
      com.pulumi.azurenative.datafactory.DatafactoryFunctions.getCredentialOperation(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a credential.
     * 
     * Uses Azure REST API version 2018-06-01.
     */
    inline def getCredentialOperationPlain(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.GetCredentialOperationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.datafactory.outputs.GetCredentialOperationResult] =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.GetCredentialOperationPlainArgs.builder
      com.pulumi.azurenative.datafactory.DatafactoryFunctions.getCredentialOperationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a data flow.
     * 
     * Uses Azure REST API version 2018-06-01.
     */
    inline def getDataFlow(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.GetDataFlowArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.datafactory.outputs.GetDataFlowResult] =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.GetDataFlowArgs.builder
      com.pulumi.azurenative.datafactory.DatafactoryFunctions.getDataFlow(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a data flow.
     * 
     * Uses Azure REST API version 2018-06-01.
     */
    inline def getDataFlowPlain(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.GetDataFlowPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.datafactory.outputs.GetDataFlowResult] =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.GetDataFlowPlainArgs.builder
      com.pulumi.azurenative.datafactory.DatafactoryFunctions.getDataFlowPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a dataset.
     * 
     * Uses Azure REST API version 2018-06-01.
     */
    inline def getDataset(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.GetDatasetArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.datafactory.outputs.GetDatasetResult] =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.GetDatasetArgs.builder
      com.pulumi.azurenative.datafactory.DatafactoryFunctions.getDataset(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a dataset.
     * 
     * Uses Azure REST API version 2018-06-01.
     */
    inline def getDatasetPlain(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.GetDatasetPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.datafactory.outputs.GetDatasetResult] =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.GetDatasetPlainArgs.builder
      com.pulumi.azurenative.datafactory.DatafactoryFunctions.getDatasetPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get exposure control feature for specific location.
     * 
     * Uses Azure REST API version 2018-06-01.
     */
    inline def getExposureControlFeatureValue(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.GetExposureControlFeatureValueArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.datafactory.outputs.GetExposureControlFeatureValueResult] =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.GetExposureControlFeatureValueArgs.builder
      com.pulumi.azurenative.datafactory.DatafactoryFunctions.getExposureControlFeatureValue(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get exposure control feature for specific location.
     * 
     * Uses Azure REST API version 2018-06-01.
     */
    inline def getExposureControlFeatureValuePlain(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.GetExposureControlFeatureValuePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.datafactory.outputs.GetExposureControlFeatureValueResult] =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.GetExposureControlFeatureValuePlainArgs.builder
      com.pulumi.azurenative.datafactory.DatafactoryFunctions.getExposureControlFeatureValuePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get exposure control feature for specific factory.
     * 
     * Uses Azure REST API version 2018-06-01.
     */
    inline def getExposureControlFeatureValueByFactory(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.GetExposureControlFeatureValueByFactoryArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.datafactory.outputs.GetExposureControlFeatureValueByFactoryResult] =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.GetExposureControlFeatureValueByFactoryArgs.builder
      com.pulumi.azurenative.datafactory.DatafactoryFunctions.getExposureControlFeatureValueByFactory(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get exposure control feature for specific factory.
     * 
     * Uses Azure REST API version 2018-06-01.
     */
    inline def getExposureControlFeatureValueByFactoryPlain(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.GetExposureControlFeatureValueByFactoryPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.datafactory.outputs.GetExposureControlFeatureValueByFactoryResult] =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.GetExposureControlFeatureValueByFactoryPlainArgs.builder
      com.pulumi.azurenative.datafactory.DatafactoryFunctions.getExposureControlFeatureValueByFactoryPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a factory.
     * 
     * Uses Azure REST API version 2018-06-01.
     */
    inline def getFactory(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.GetFactoryArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.datafactory.outputs.GetFactoryResult] =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.GetFactoryArgs.builder
      com.pulumi.azurenative.datafactory.DatafactoryFunctions.getFactory(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a factory.
     * 
     * Uses Azure REST API version 2018-06-01.
     */
    inline def getFactoryPlain(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.GetFactoryPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.datafactory.outputs.GetFactoryResult] =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.GetFactoryPlainArgs.builder
      com.pulumi.azurenative.datafactory.DatafactoryFunctions.getFactoryPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get Data Plane access.
     * 
     * Uses Azure REST API version 2018-06-01.
     */
    inline def getFactoryDataPlaneAccess(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.GetFactoryDataPlaneAccessArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.datafactory.outputs.GetFactoryDataPlaneAccessResult] =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.GetFactoryDataPlaneAccessArgs.builder
      com.pulumi.azurenative.datafactory.DatafactoryFunctions.getFactoryDataPlaneAccess(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get Data Plane access.
     * 
     * Uses Azure REST API version 2018-06-01.
     */
    inline def getFactoryDataPlaneAccessPlain(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.GetFactoryDataPlaneAccessPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.datafactory.outputs.GetFactoryDataPlaneAccessResult] =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.GetFactoryDataPlaneAccessPlainArgs.builder
      com.pulumi.azurenative.datafactory.DatafactoryFunctions.getFactoryDataPlaneAccessPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get GitHub Access Token.
     * 
     * Uses Azure REST API version 2018-06-01.
     */
    inline def getFactoryGitHubAccessToken(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.GetFactoryGitHubAccessTokenArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.datafactory.outputs.GetFactoryGitHubAccessTokenResult] =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.GetFactoryGitHubAccessTokenArgs.builder
      com.pulumi.azurenative.datafactory.DatafactoryFunctions.getFactoryGitHubAccessToken(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get GitHub Access Token.
     * 
     * Uses Azure REST API version 2018-06-01.
     */
    inline def getFactoryGitHubAccessTokenPlain(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.GetFactoryGitHubAccessTokenPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.datafactory.outputs.GetFactoryGitHubAccessTokenResult] =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.GetFactoryGitHubAccessTokenPlainArgs.builder
      com.pulumi.azurenative.datafactory.DatafactoryFunctions.getFactoryGitHubAccessTokenPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a Global parameter
     * 
     * Uses Azure REST API version 2018-06-01.
     */
    inline def getGlobalParameter(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.GetGlobalParameterArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.datafactory.outputs.GetGlobalParameterResult] =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.GetGlobalParameterArgs.builder
      com.pulumi.azurenative.datafactory.DatafactoryFunctions.getGlobalParameter(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a Global parameter
     * 
     * Uses Azure REST API version 2018-06-01.
     */
    inline def getGlobalParameterPlain(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.GetGlobalParameterPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.datafactory.outputs.GetGlobalParameterResult] =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.GetGlobalParameterPlainArgs.builder
      com.pulumi.azurenative.datafactory.DatafactoryFunctions.getGlobalParameterPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets an integration runtime.
     * 
     * Uses Azure REST API version 2018-06-01.
     */
    inline def getIntegrationRuntime(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.GetIntegrationRuntimeArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.datafactory.outputs.GetIntegrationRuntimeResult] =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.GetIntegrationRuntimeArgs.builder
      com.pulumi.azurenative.datafactory.DatafactoryFunctions.getIntegrationRuntime(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets an integration runtime.
     * 
     * Uses Azure REST API version 2018-06-01.
     */
    inline def getIntegrationRuntimePlain(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.GetIntegrationRuntimePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.datafactory.outputs.GetIntegrationRuntimeResult] =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.GetIntegrationRuntimePlainArgs.builder
      com.pulumi.azurenative.datafactory.DatafactoryFunctions.getIntegrationRuntimePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the on-premises integration runtime connection information for encrypting the on-premises data source credentials.
     * 
     * Uses Azure REST API version 2018-06-01.
     */
    inline def getIntegrationRuntimeConnectionInfo(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.GetIntegrationRuntimeConnectionInfoArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.datafactory.outputs.GetIntegrationRuntimeConnectionInfoResult] =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.GetIntegrationRuntimeConnectionInfoArgs.builder
      com.pulumi.azurenative.datafactory.DatafactoryFunctions.getIntegrationRuntimeConnectionInfo(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the on-premises integration runtime connection information for encrypting the on-premises data source credentials.
     * 
     * Uses Azure REST API version 2018-06-01.
     */
    inline def getIntegrationRuntimeConnectionInfoPlain(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.GetIntegrationRuntimeConnectionInfoPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.datafactory.outputs.GetIntegrationRuntimeConnectionInfoResult] =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.GetIntegrationRuntimeConnectionInfoPlainArgs.builder
      com.pulumi.azurenative.datafactory.DatafactoryFunctions.getIntegrationRuntimeConnectionInfoPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a SSIS integration runtime object metadata by specified path. The return is pageable metadata list.
     * 
     * Uses Azure REST API version 2018-06-01.
     */
    inline def getIntegrationRuntimeObjectMetadatum(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.GetIntegrationRuntimeObjectMetadatumArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.datafactory.outputs.GetIntegrationRuntimeObjectMetadatumResult] =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.GetIntegrationRuntimeObjectMetadatumArgs.builder
      com.pulumi.azurenative.datafactory.DatafactoryFunctions.getIntegrationRuntimeObjectMetadatum(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a SSIS integration runtime object metadata by specified path. The return is pageable metadata list.
     * 
     * Uses Azure REST API version 2018-06-01.
     */
    inline def getIntegrationRuntimeObjectMetadatumPlain(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.GetIntegrationRuntimeObjectMetadatumPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.datafactory.outputs.GetIntegrationRuntimeObjectMetadatumResult] =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.GetIntegrationRuntimeObjectMetadatumPlainArgs.builder
      com.pulumi.azurenative.datafactory.DatafactoryFunctions.getIntegrationRuntimeObjectMetadatumPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets detailed status information for an integration runtime.
     * 
     * Uses Azure REST API version 2018-06-01.
     */
    inline def getIntegrationRuntimeStatus(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.GetIntegrationRuntimeStatusArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.datafactory.outputs.GetIntegrationRuntimeStatusResult] =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.GetIntegrationRuntimeStatusArgs.builder
      com.pulumi.azurenative.datafactory.DatafactoryFunctions.getIntegrationRuntimeStatus(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets detailed status information for an integration runtime.
     * 
     * Uses Azure REST API version 2018-06-01.
     */
    inline def getIntegrationRuntimeStatusPlain(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.GetIntegrationRuntimeStatusPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.datafactory.outputs.GetIntegrationRuntimeStatusResult] =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.GetIntegrationRuntimeStatusPlainArgs.builder
      com.pulumi.azurenative.datafactory.DatafactoryFunctions.getIntegrationRuntimeStatusPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a linked service.
     * 
     * Uses Azure REST API version 2018-06-01.
     */
    inline def getLinkedService(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.GetLinkedServiceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.datafactory.outputs.GetLinkedServiceResult] =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.GetLinkedServiceArgs.builder
      com.pulumi.azurenative.datafactory.DatafactoryFunctions.getLinkedService(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a linked service.
     * 
     * Uses Azure REST API version 2018-06-01.
     */
    inline def getLinkedServicePlain(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.GetLinkedServicePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.datafactory.outputs.GetLinkedServiceResult] =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.GetLinkedServicePlainArgs.builder
      com.pulumi.azurenative.datafactory.DatafactoryFunctions.getLinkedServicePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a managed private endpoint.
     * 
     * Uses Azure REST API version 2018-06-01.
     */
    inline def getManagedPrivateEndpoint(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.GetManagedPrivateEndpointArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.datafactory.outputs.GetManagedPrivateEndpointResult] =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.GetManagedPrivateEndpointArgs.builder
      com.pulumi.azurenative.datafactory.DatafactoryFunctions.getManagedPrivateEndpoint(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a managed private endpoint.
     * 
     * Uses Azure REST API version 2018-06-01.
     */
    inline def getManagedPrivateEndpointPlain(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.GetManagedPrivateEndpointPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.datafactory.outputs.GetManagedPrivateEndpointResult] =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.GetManagedPrivateEndpointPlainArgs.builder
      com.pulumi.azurenative.datafactory.DatafactoryFunctions.getManagedPrivateEndpointPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a pipeline.
     * 
     * Uses Azure REST API version 2018-06-01.
     */
    inline def getPipeline(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.GetPipelineArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.datafactory.outputs.GetPipelineResult] =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.GetPipelineArgs.builder
      com.pulumi.azurenative.datafactory.DatafactoryFunctions.getPipeline(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a pipeline.
     * 
     * Uses Azure REST API version 2018-06-01.
     */
    inline def getPipelinePlain(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.GetPipelinePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.datafactory.outputs.GetPipelineResult] =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.GetPipelinePlainArgs.builder
      com.pulumi.azurenative.datafactory.DatafactoryFunctions.getPipelinePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a private endpoint connection
     * 
     * Uses Azure REST API version 2018-06-01.
     */
    inline def getPrivateEndpointConnection(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.GetPrivateEndpointConnectionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.datafactory.outputs.GetPrivateEndpointConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.GetPrivateEndpointConnectionArgs.builder
      com.pulumi.azurenative.datafactory.DatafactoryFunctions.getPrivateEndpointConnection(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a private endpoint connection
     * 
     * Uses Azure REST API version 2018-06-01.
     */
    inline def getPrivateEndpointConnectionPlain(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.GetPrivateEndpointConnectionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.datafactory.outputs.GetPrivateEndpointConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.GetPrivateEndpointConnectionPlainArgs.builder
      com.pulumi.azurenative.datafactory.DatafactoryFunctions.getPrivateEndpointConnectionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a trigger.
     * 
     * Uses Azure REST API version 2018-06-01.
     */
    inline def getTrigger(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.GetTriggerArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.datafactory.outputs.GetTriggerResult] =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.GetTriggerArgs.builder
      com.pulumi.azurenative.datafactory.DatafactoryFunctions.getTrigger(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a trigger.
     * 
     * Uses Azure REST API version 2018-06-01.
     */
    inline def getTriggerPlain(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.GetTriggerPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.datafactory.outputs.GetTriggerResult] =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.GetTriggerPlainArgs.builder
      com.pulumi.azurenative.datafactory.DatafactoryFunctions.getTriggerPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a trigger&#39;s event subscription status.
     * 
     * Uses Azure REST API version 2018-06-01.
     */
    inline def getTriggerEventSubscriptionStatus(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.GetTriggerEventSubscriptionStatusArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.datafactory.outputs.GetTriggerEventSubscriptionStatusResult] =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.GetTriggerEventSubscriptionStatusArgs.builder
      com.pulumi.azurenative.datafactory.DatafactoryFunctions.getTriggerEventSubscriptionStatus(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a trigger&#39;s event subscription status.
     * 
     * Uses Azure REST API version 2018-06-01.
     */
    inline def getTriggerEventSubscriptionStatusPlain(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.GetTriggerEventSubscriptionStatusPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.datafactory.outputs.GetTriggerEventSubscriptionStatusResult] =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.GetTriggerEventSubscriptionStatusPlainArgs.builder
      com.pulumi.azurenative.datafactory.DatafactoryFunctions.getTriggerEventSubscriptionStatusPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Retrieves the authentication keys for an integration runtime.
     * 
     * Uses Azure REST API version 2018-06-01.
     */
    inline def listIntegrationRuntimeAuthKeys(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.ListIntegrationRuntimeAuthKeysArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.datafactory.outputs.ListIntegrationRuntimeAuthKeysResult] =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.ListIntegrationRuntimeAuthKeysArgs.builder
      com.pulumi.azurenative.datafactory.DatafactoryFunctions.listIntegrationRuntimeAuthKeys(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Retrieves the authentication keys for an integration runtime.
     * 
     * Uses Azure REST API version 2018-06-01.
     */
    inline def listIntegrationRuntimeAuthKeysPlain(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.ListIntegrationRuntimeAuthKeysPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.datafactory.outputs.ListIntegrationRuntimeAuthKeysResult] =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.ListIntegrationRuntimeAuthKeysPlainArgs.builder
      com.pulumi.azurenative.datafactory.DatafactoryFunctions.listIntegrationRuntimeAuthKeysPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * Dataset resource type.
   * 
   * Uses Azure REST API version 2018-06-01. In version 2.x of the Azure Native provider, it used API version 2018-06-01.
   */
  inline def Dataset(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.datafactory.DatasetArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.datafactory.DatasetArgs.builder
    com.pulumi.azurenative.datafactory.Dataset(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Factory resource type.
   * 
   * Uses Azure REST API version 2018-06-01. In version 2.x of the Azure Native provider, it used API version 2018-06-01.
   */
  inline def Factory(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.datafactory.FactoryArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.datafactory.FactoryArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.datafactory.Factory(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Global parameters resource type.
   * 
   * Uses Azure REST API version 2018-06-01. In version 2.x of the Azure Native provider, it used API version 2018-06-01.
   */
  inline def GlobalParameter(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.datafactory.GlobalParameterArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.datafactory.GlobalParameterArgs.builder
    com.pulumi.azurenative.datafactory.GlobalParameter(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Integration runtime resource type.
   * 
   * Uses Azure REST API version 2018-06-01. In version 2.x of the Azure Native provider, it used API version 2018-06-01.
   */
  inline def IntegrationRuntime(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.datafactory.IntegrationRuntimeArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.datafactory.IntegrationRuntimeArgs.builder
    com.pulumi.azurenative.datafactory.IntegrationRuntime(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Linked service resource type.
   * 
   * Uses Azure REST API version 2018-06-01. In version 2.x of the Azure Native provider, it used API version 2018-06-01.
   */
  inline def LinkedService(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.datafactory.LinkedServiceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.datafactory.LinkedServiceArgs.builder
    com.pulumi.azurenative.datafactory.LinkedService(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Managed private endpoint resource type.
   * 
   * Uses Azure REST API version 2018-06-01. In version 2.x of the Azure Native provider, it used API version 2018-06-01.
   */
  inline def ManagedPrivateEndpoint(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.datafactory.ManagedPrivateEndpointArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.datafactory.ManagedPrivateEndpointArgs.builder
    com.pulumi.azurenative.datafactory.ManagedPrivateEndpoint(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Pipeline resource type.
   * 
   * Uses Azure REST API version 2018-06-01. In version 2.x of the Azure Native provider, it used API version 2018-06-01.
   */
  inline def Pipeline(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.datafactory.PipelineArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.datafactory.PipelineArgs.builder
    com.pulumi.azurenative.datafactory.Pipeline(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Private Endpoint Connection ARM resource.
   * 
   * Uses Azure REST API version 2018-06-01. In version 2.x of the Azure Native provider, it used API version 2018-06-01.
   */
  inline def PrivateEndpointConnection(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.datafactory.PrivateEndpointConnectionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.datafactory.PrivateEndpointConnectionArgs.builder
    com.pulumi.azurenative.datafactory.PrivateEndpointConnection(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Trigger resource type.
   * 
   * Uses Azure REST API version 2018-06-01. In version 2.x of the Azure Native provider, it used API version 2018-06-01.
   */
  inline def Trigger(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.datafactory.TriggerArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.datafactory.TriggerArgs.builder
    com.pulumi.azurenative.datafactory.Trigger(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
