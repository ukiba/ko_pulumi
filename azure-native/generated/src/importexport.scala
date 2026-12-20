package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object importexport:
  object ImportexportFunctions:
    /**
     * Gets information about an existing job.
     * 
     * Uses Azure REST API version 2021-01-01.
     */
    inline def getJob(args: Endofunction[com.pulumi.azurenative.importexport.inputs.GetJobArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.importexport.outputs.GetJobResult] =
      val argsBuilder = com.pulumi.azurenative.importexport.inputs.GetJobArgs.builder
      com.pulumi.azurenative.importexport.ImportexportFunctions.getJob(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets information about an existing job.
     * 
     * Uses Azure REST API version 2021-01-01.
     */
    inline def getJobPlain(args: Endofunction[com.pulumi.azurenative.importexport.inputs.GetJobPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.importexport.outputs.GetJobResult] =
      val argsBuilder = com.pulumi.azurenative.importexport.inputs.GetJobPlainArgs.builder
      com.pulumi.azurenative.importexport.ImportexportFunctions.getJobPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Returns the BitLocker Keys for all drives in the specified job.
     * 
     * Uses Azure REST API version 2021-01-01.
     */
    inline def listBitLockerKey(args: Endofunction[com.pulumi.azurenative.importexport.inputs.ListBitLockerKeyArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.importexport.outputs.ListBitLockerKeyResult] =
      val argsBuilder = com.pulumi.azurenative.importexport.inputs.ListBitLockerKeyArgs.builder
      com.pulumi.azurenative.importexport.ImportexportFunctions.listBitLockerKey(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns the BitLocker Keys for all drives in the specified job.
     * 
     * Uses Azure REST API version 2021-01-01.
     */
    inline def listBitLockerKeyPlain(args: Endofunction[com.pulumi.azurenative.importexport.inputs.ListBitLockerKeyPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.importexport.outputs.ListBitLockerKeyResult] =
      val argsBuilder = com.pulumi.azurenative.importexport.inputs.ListBitLockerKeyPlainArgs.builder
      com.pulumi.azurenative.importexport.ImportexportFunctions.listBitLockerKeyPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * Contains the job information.
   * 
   * Uses Azure REST API version 2021-01-01. In version 2.x of the Azure Native provider, it used API version 2021-01-01.
   */
  inline def Job(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.importexport.JobArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.importexport.JobArgs.builder
    com.pulumi.azurenative.importexport.Job(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
