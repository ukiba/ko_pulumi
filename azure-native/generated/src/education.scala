package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object education:
  object EducationFunctions:
    /**
     * Get the details for a specific lab associated with the provided billing account name, billing profile name, and invoice section name.
     * 
     * Uses Azure REST API version 2021-12-01-preview.
     */
    inline def getLab(args: Endofunction[com.pulumi.azurenative.education.inputs.GetLabArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.education.outputs.GetLabResult] =
      val argsBuilder = com.pulumi.azurenative.education.inputs.GetLabArgs.builder
      com.pulumi.azurenative.education.EducationFunctions.getLab(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the details for a specific lab associated with the provided billing account name, billing profile name, and invoice section name.
     * 
     * Uses Azure REST API version 2021-12-01-preview.
     */
    inline def getLabPlain(args: Endofunction[com.pulumi.azurenative.education.inputs.GetLabPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.education.outputs.GetLabResult] =
      val argsBuilder = com.pulumi.azurenative.education.inputs.GetLabPlainArgs.builder
      com.pulumi.azurenative.education.EducationFunctions.getLabPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the details for a specific student in the specified lab by student alias
     * 
     * Uses Azure REST API version 2021-12-01-preview.
     */
    inline def getStudent(args: Endofunction[com.pulumi.azurenative.education.inputs.GetStudentArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.education.outputs.GetStudentResult] =
      val argsBuilder = com.pulumi.azurenative.education.inputs.GetStudentArgs.builder
      com.pulumi.azurenative.education.EducationFunctions.getStudent(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the details for a specific student in the specified lab by student alias
     * 
     * Uses Azure REST API version 2021-12-01-preview.
     */
    inline def getStudentPlain(args: Endofunction[com.pulumi.azurenative.education.inputs.GetStudentPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.education.outputs.GetStudentResult] =
      val argsBuilder = com.pulumi.azurenative.education.inputs.GetStudentPlainArgs.builder
      com.pulumi.azurenative.education.EducationFunctions.getStudentPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * Lab details.
   * 
   * Uses Azure REST API version 2021-12-01-preview. In version 2.x of the Azure Native provider, it used API version 2021-12-01-preview.
   */
  inline def Lab(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.education.LabArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.education.LabArgs.builder
    com.pulumi.azurenative.education.Lab(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Student details.
   * 
   * Uses Azure REST API version 2021-12-01-preview. In version 2.x of the Azure Native provider, it used API version 2021-12-01-preview.
   */
  inline def Student(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.education.StudentArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.education.StudentArgs.builder
    com.pulumi.azurenative.education.Student(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
