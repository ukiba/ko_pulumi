package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object billingtrust:
  /**
   * A billing trust assessment. An assessment runs a set of rules to evaluate trust attributes of a billing account. The assessment is a singleton per parent resource and is always named &#39;default&#39;. Re-issuing PUT with the same `assessmentType` is idempotent; changing `assessmentType` after the assessment exists is not supported.
   * 
   * Uses Azure REST API version 2026-03-17-preview.
   */
  inline def Assessment(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.billingtrust.AssessmentArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.billingtrust.AssessmentArgs.builder
    com.pulumi.azurenative.billingtrust.Assessment(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object BillingtrustFunctions:
    /**
     * Get a Assessment
     * 
     * Uses Azure REST API version 2026-03-17-preview.
     */
    inline def getAssessment(args: Endofunction[com.pulumi.azurenative.billingtrust.inputs.GetAssessmentArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.billingtrust.outputs.GetAssessmentResult] =
      val argsBuilder = com.pulumi.azurenative.billingtrust.inputs.GetAssessmentArgs.builder
      com.pulumi.azurenative.billingtrust.BillingtrustFunctions.getAssessment(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Assessment
     * 
     * Uses Azure REST API version 2026-03-17-preview.
     */
    inline def getAssessmentPlain(args: Endofunction[com.pulumi.azurenative.billingtrust.inputs.GetAssessmentPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.billingtrust.outputs.GetAssessmentResult] =
      val argsBuilder = com.pulumi.azurenative.billingtrust.inputs.GetAssessmentPlainArgs.builder
      com.pulumi.azurenative.billingtrust.BillingtrustFunctions.getAssessmentPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Request a time-bound, principal-bound upload token for supplemental document uploads.
     * 
     * Uses Azure REST API version 2026-03-17-preview.
     */
    inline def listAssessmentUploadToken(args: Endofunction[com.pulumi.azurenative.billingtrust.inputs.ListAssessmentUploadTokenArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.billingtrust.outputs.ListAssessmentUploadTokenResult] =
      val argsBuilder = com.pulumi.azurenative.billingtrust.inputs.ListAssessmentUploadTokenArgs.builder
      com.pulumi.azurenative.billingtrust.BillingtrustFunctions.listAssessmentUploadToken(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Request a time-bound, principal-bound upload token for supplemental document uploads.
     * 
     * Uses Azure REST API version 2026-03-17-preview.
     */
    inline def listAssessmentUploadTokenPlain(args: Endofunction[com.pulumi.azurenative.billingtrust.inputs.ListAssessmentUploadTokenPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.billingtrust.outputs.ListAssessmentUploadTokenResult] =
      val argsBuilder = com.pulumi.azurenative.billingtrust.inputs.ListAssessmentUploadTokenPlainArgs.builder
      com.pulumi.azurenative.billingtrust.BillingtrustFunctions.listAssessmentUploadTokenPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)
