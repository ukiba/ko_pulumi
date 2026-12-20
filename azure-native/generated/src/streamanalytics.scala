package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object streamanalytics:
  /**
   * A Stream Analytics Cluster object
   * 
   * Uses Azure REST API version 2020-03-01. In version 2.x of the Azure Native provider, it used API version 2020-03-01.
   */
  inline def Cluster(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.streamanalytics.ClusterArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.streamanalytics.ClusterArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.streamanalytics.Cluster(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A function object, containing all information associated with the named function. All functions are contained under a streaming job.
   * 
   * Uses Azure REST API version 2020-03-01. In version 2.x of the Azure Native provider, it used API version 2020-03-01.
   * 
   * Other available API versions: 2021-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native streamanalytics [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Function(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.streamanalytics.FunctionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.streamanalytics.FunctionArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    com.pulumi.azurenative.streamanalytics.Function(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * An input object, containing all information associated with the named input. All inputs are contained under a streaming job.
   * 
   * Uses Azure REST API version 2020-03-01. In version 2.x of the Azure Native provider, it used API version 2020-03-01.
   * 
   * Other available API versions: 2021-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native streamanalytics [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Input(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.streamanalytics.InputArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.streamanalytics.InputArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    com.pulumi.azurenative.streamanalytics.Input(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * An output object, containing all information associated with the named output. All outputs are contained under a streaming job.
   * 
   * Uses Azure REST API version 2020-03-01. In version 2.x of the Azure Native provider, it used API version 2020-03-01.
   * 
   * Other available API versions: 2021-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native streamanalytics [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Output(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.streamanalytics.OutputArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.streamanalytics.OutputArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    com.pulumi.azurenative.streamanalytics.Output(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Complete information about the private endpoint.
   * 
   * Uses Azure REST API version 2020-03-01. In version 2.x of the Azure Native provider, it used API version 2020-03-01.
   */
  inline def PrivateEndpoint(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.streamanalytics.PrivateEndpointArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.streamanalytics.PrivateEndpointArgs.builder
    com.pulumi.azurenative.streamanalytics.PrivateEndpoint(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object StreamanalyticsFunctions:
    /**
     * Gets information about the specified cluster.
     * 
     * Uses Azure REST API version 2020-03-01.
     */
    inline def getCluster(args: Endofunction[com.pulumi.azurenative.streamanalytics.inputs.GetClusterArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.streamanalytics.outputs.GetClusterResult] =
      val argsBuilder = com.pulumi.azurenative.streamanalytics.inputs.GetClusterArgs.builder
      com.pulumi.azurenative.streamanalytics.StreamanalyticsFunctions.getCluster(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets information about the specified cluster.
     * 
     * Uses Azure REST API version 2020-03-01.
     */
    inline def getClusterPlain(args: Endofunction[com.pulumi.azurenative.streamanalytics.inputs.GetClusterPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.streamanalytics.outputs.GetClusterResult] =
      val argsBuilder = com.pulumi.azurenative.streamanalytics.inputs.GetClusterPlainArgs.builder
      com.pulumi.azurenative.streamanalytics.StreamanalyticsFunctions.getClusterPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets details about the specified function.
     * 
     * Uses Azure REST API version 2020-03-01.
     * 
     * Other available API versions: 2021-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native streamanalytics [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getFunction(args: Endofunction[com.pulumi.azurenative.streamanalytics.inputs.GetFunctionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.streamanalytics.outputs.GetFunctionResult] =
      val argsBuilder = com.pulumi.azurenative.streamanalytics.inputs.GetFunctionArgs.builder
      com.pulumi.azurenative.streamanalytics.StreamanalyticsFunctions.getFunction(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets details about the specified function.
     * 
     * Uses Azure REST API version 2020-03-01.
     * 
     * Other available API versions: 2021-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native streamanalytics [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getFunctionPlain(args: Endofunction[com.pulumi.azurenative.streamanalytics.inputs.GetFunctionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.streamanalytics.outputs.GetFunctionResult] =
      val argsBuilder = com.pulumi.azurenative.streamanalytics.inputs.GetFunctionPlainArgs.builder
      com.pulumi.azurenative.streamanalytics.StreamanalyticsFunctions.getFunctionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets details about the specified input.
     * 
     * Uses Azure REST API version 2020-03-01.
     * 
     * Other available API versions: 2021-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native streamanalytics [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getInput(args: Endofunction[com.pulumi.azurenative.streamanalytics.inputs.GetInputArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.streamanalytics.outputs.GetInputResult] =
      val argsBuilder = com.pulumi.azurenative.streamanalytics.inputs.GetInputArgs.builder
      com.pulumi.azurenative.streamanalytics.StreamanalyticsFunctions.getInput(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets details about the specified input.
     * 
     * Uses Azure REST API version 2020-03-01.
     * 
     * Other available API versions: 2021-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native streamanalytics [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getInputPlain(args: Endofunction[com.pulumi.azurenative.streamanalytics.inputs.GetInputPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.streamanalytics.outputs.GetInputResult] =
      val argsBuilder = com.pulumi.azurenative.streamanalytics.inputs.GetInputPlainArgs.builder
      com.pulumi.azurenative.streamanalytics.StreamanalyticsFunctions.getInputPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets details about the specified output.
     * 
     * Uses Azure REST API version 2020-03-01.
     * 
     * Other available API versions: 2021-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native streamanalytics [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getOutput(args: Endofunction[com.pulumi.azurenative.streamanalytics.inputs.GetOutputArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.streamanalytics.outputs.GetOutputResult] =
      val argsBuilder = com.pulumi.azurenative.streamanalytics.inputs.GetOutputArgs.builder
      com.pulumi.azurenative.streamanalytics.StreamanalyticsFunctions.getOutput(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets details about the specified output.
     * 
     * Uses Azure REST API version 2020-03-01.
     * 
     * Other available API versions: 2021-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native streamanalytics [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getOutputPlain(args: Endofunction[com.pulumi.azurenative.streamanalytics.inputs.GetOutputPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.streamanalytics.outputs.GetOutputResult] =
      val argsBuilder = com.pulumi.azurenative.streamanalytics.inputs.GetOutputPlainArgs.builder
      com.pulumi.azurenative.streamanalytics.StreamanalyticsFunctions.getOutputPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets information about the specified Private Endpoint.
     * 
     * Uses Azure REST API version 2020-03-01.
     */
    inline def getPrivateEndpoint(args: Endofunction[com.pulumi.azurenative.streamanalytics.inputs.GetPrivateEndpointArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.streamanalytics.outputs.GetPrivateEndpointResult] =
      val argsBuilder = com.pulumi.azurenative.streamanalytics.inputs.GetPrivateEndpointArgs.builder
      com.pulumi.azurenative.streamanalytics.StreamanalyticsFunctions.getPrivateEndpoint(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets information about the specified Private Endpoint.
     * 
     * Uses Azure REST API version 2020-03-01.
     */
    inline def getPrivateEndpointPlain(args: Endofunction[com.pulumi.azurenative.streamanalytics.inputs.GetPrivateEndpointPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.streamanalytics.outputs.GetPrivateEndpointResult] =
      val argsBuilder = com.pulumi.azurenative.streamanalytics.inputs.GetPrivateEndpointPlainArgs.builder
      com.pulumi.azurenative.streamanalytics.StreamanalyticsFunctions.getPrivateEndpointPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets details about the specified streaming job.
     * 
     * Uses Azure REST API version 2020-03-01.
     * 
     * Other available API versions: 2021-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native streamanalytics [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getStreamingJob(args: Endofunction[com.pulumi.azurenative.streamanalytics.inputs.GetStreamingJobArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.streamanalytics.outputs.GetStreamingJobResult] =
      val argsBuilder = com.pulumi.azurenative.streamanalytics.inputs.GetStreamingJobArgs.builder
      com.pulumi.azurenative.streamanalytics.StreamanalyticsFunctions.getStreamingJob(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets details about the specified streaming job.
     * 
     * Uses Azure REST API version 2020-03-01.
     * 
     * Other available API versions: 2021-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native streamanalytics [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getStreamingJobPlain(args: Endofunction[com.pulumi.azurenative.streamanalytics.inputs.GetStreamingJobPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.streamanalytics.outputs.GetStreamingJobResult] =
      val argsBuilder = com.pulumi.azurenative.streamanalytics.inputs.GetStreamingJobPlainArgs.builder
      com.pulumi.azurenative.streamanalytics.StreamanalyticsFunctions.getStreamingJobPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Lists all of the streaming jobs in the given cluster.
     * 
     * Uses Azure REST API version 2020-03-01.
     */
    inline def listClusterStreamingJobs(args: Endofunction[com.pulumi.azurenative.streamanalytics.inputs.ListClusterStreamingJobsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.streamanalytics.outputs.ListClusterStreamingJobsResult] =
      val argsBuilder = com.pulumi.azurenative.streamanalytics.inputs.ListClusterStreamingJobsArgs.builder
      com.pulumi.azurenative.streamanalytics.StreamanalyticsFunctions.listClusterStreamingJobs(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Lists all of the streaming jobs in the given cluster.
     * 
     * Uses Azure REST API version 2020-03-01.
     */
    inline def listClusterStreamingJobsPlain(args: Endofunction[com.pulumi.azurenative.streamanalytics.inputs.ListClusterStreamingJobsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.streamanalytics.outputs.ListClusterStreamingJobsResult] =
      val argsBuilder = com.pulumi.azurenative.streamanalytics.inputs.ListClusterStreamingJobsPlainArgs.builder
      com.pulumi.azurenative.streamanalytics.StreamanalyticsFunctions.listClusterStreamingJobsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * A streaming job object, containing all information associated with the named streaming job.
   * 
   * Uses Azure REST API version 2020-03-01. In version 2.x of the Azure Native provider, it used API version 2020-03-01.
   * 
   * Other available API versions: 2021-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native streamanalytics [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def StreamingJob(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.streamanalytics.StreamingJobArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.streamanalytics.StreamingJobArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.streamanalytics.StreamingJob(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
