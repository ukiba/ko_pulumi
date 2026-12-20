package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object databox:
  object DataboxFunctions:
    /**
     * Gets information about the specified job.
     * 
     * Uses Azure REST API version 2024-03-01-preview.
     * 
     * Other available API versions: 2022-12-01, 2023-03-01, 2023-12-01, 2024-02-01-preview, 2025-02-01, 2025-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native databox [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getJob(args: Endofunction[com.pulumi.azurenative.databox.inputs.GetJobArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.databox.outputs.GetJobResult] =
      val argsBuilder = com.pulumi.azurenative.databox.inputs.GetJobArgs.builder
      com.pulumi.azurenative.databox.DataboxFunctions.getJob(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets information about the specified job.
     * 
     * Uses Azure REST API version 2024-03-01-preview.
     * 
     * Other available API versions: 2022-12-01, 2023-03-01, 2023-12-01, 2024-02-01-preview, 2025-02-01, 2025-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native databox [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getJobPlain(args: Endofunction[com.pulumi.azurenative.databox.inputs.GetJobPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.databox.outputs.GetJobResult] =
      val argsBuilder = com.pulumi.azurenative.databox.inputs.GetJobPlainArgs.builder
      com.pulumi.azurenative.databox.DataboxFunctions.getJobPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * This method gets the unencrypted secrets related to the job.
     * 
     * Uses Azure REST API version 2024-03-01-preview.
     * 
     * Other available API versions: 2022-12-01, 2023-03-01, 2023-12-01, 2024-02-01-preview, 2025-02-01, 2025-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native databox [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listJobCredentials(args: Endofunction[com.pulumi.azurenative.databox.inputs.ListJobCredentialsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.databox.outputs.ListJobCredentialsResult] =
      val argsBuilder = com.pulumi.azurenative.databox.inputs.ListJobCredentialsArgs.builder
      com.pulumi.azurenative.databox.DataboxFunctions.listJobCredentials(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * This method gets the unencrypted secrets related to the job.
     * 
     * Uses Azure REST API version 2024-03-01-preview.
     * 
     * Other available API versions: 2022-12-01, 2023-03-01, 2023-12-01, 2024-02-01-preview, 2025-02-01, 2025-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native databox [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listJobCredentialsPlain(args: Endofunction[com.pulumi.azurenative.databox.inputs.ListJobCredentialsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.databox.outputs.ListJobCredentialsResult] =
      val argsBuilder = com.pulumi.azurenative.databox.inputs.ListJobCredentialsPlainArgs.builder
      com.pulumi.azurenative.databox.DataboxFunctions.listJobCredentialsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * Job Resource.
   * 
   * Uses Azure REST API version 2024-03-01-preview. In version 2.x of the Azure Native provider, it used API version 2022-12-01.
   * 
   * Other available API versions: 2022-12-01, 2023-03-01, 2023-12-01, 2024-02-01-preview, 2025-02-01, 2025-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native databox [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Job(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.databox.JobArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.databox.JobArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.databox.Job(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
