package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object programenrollment:
  /**
   * An education program enrollment that groups Entra domains under a single sovereign/edu program scope.
   * 
   * Uses Azure REST API version 2026-03-01-preview.
   */
  inline def EduEnrollment(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.programenrollment.EduEnrollmentArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.programenrollment.EduEnrollmentArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.programenrollment.EduEnrollment(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object ProgramenrollmentFunctions:
    /**
     * Gets the specified edu enrollment.
     * 
     * Uses Azure REST API version 2026-03-01-preview.
     */
    inline def getEduEnrollment(args: Endofunction[com.pulumi.azurenative.programenrollment.inputs.GetEduEnrollmentArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.programenrollment.outputs.GetEduEnrollmentResult] =
      val argsBuilder = com.pulumi.azurenative.programenrollment.inputs.GetEduEnrollmentArgs.builder
      com.pulumi.azurenative.programenrollment.ProgramenrollmentFunctions.getEduEnrollment(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the specified edu enrollment.
     * 
     * Uses Azure REST API version 2026-03-01-preview.
     */
    inline def getEduEnrollmentPlain(args: Endofunction[com.pulumi.azurenative.programenrollment.inputs.GetEduEnrollmentPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.programenrollment.outputs.GetEduEnrollmentResult] =
      val argsBuilder = com.pulumi.azurenative.programenrollment.inputs.GetEduEnrollmentPlainArgs.builder
      com.pulumi.azurenative.programenrollment.ProgramenrollmentFunctions.getEduEnrollmentPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)
