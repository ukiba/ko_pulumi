package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object billingbenefits:
  object BillingbenefitsFunctions:
    /**
     * Get a conditional credit.
     * 
     * Uses Azure REST API version 2025-05-01-preview.
     * 
     * Other available API versions: 2025-12-01-preview, 2026-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native billingbenefits [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getConditionalCredit(args: Endofunction[com.pulumi.azurenative.billingbenefits.inputs.GetConditionalCreditArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.billingbenefits.outputs.GetConditionalCreditResult] =
      val argsBuilder = com.pulumi.azurenative.billingbenefits.inputs.GetConditionalCreditArgs.builder
      com.pulumi.azurenative.billingbenefits.BillingbenefitsFunctions.getConditionalCredit(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a conditional credit.
     * 
     * Uses Azure REST API version 2025-05-01-preview.
     * 
     * Other available API versions: 2025-12-01-preview, 2026-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native billingbenefits [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getConditionalCreditPlain(args: Endofunction[com.pulumi.azurenative.billingbenefits.inputs.GetConditionalCreditPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.billingbenefits.outputs.GetConditionalCreditResult] =
      val argsBuilder = com.pulumi.azurenative.billingbenefits.inputs.GetConditionalCreditPlainArgs.builder
      com.pulumi.azurenative.billingbenefits.BillingbenefitsFunctions.getConditionalCreditPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a credit.
     * 
     * Uses Azure REST API version 2025-05-01-preview.
     * 
     * Other available API versions: 2025-12-01-preview, 2026-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native billingbenefits [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getCredit(args: Endofunction[com.pulumi.azurenative.billingbenefits.inputs.GetCreditArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.billingbenefits.outputs.GetCreditResult] =
      val argsBuilder = com.pulumi.azurenative.billingbenefits.inputs.GetCreditArgs.builder
      com.pulumi.azurenative.billingbenefits.BillingbenefitsFunctions.getCredit(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a credit.
     * 
     * Uses Azure REST API version 2025-05-01-preview.
     * 
     * Other available API versions: 2025-12-01-preview, 2026-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native billingbenefits [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getCreditPlain(args: Endofunction[com.pulumi.azurenative.billingbenefits.inputs.GetCreditPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.billingbenefits.outputs.GetCreditResult] =
      val argsBuilder = com.pulumi.azurenative.billingbenefits.inputs.GetCreditPlainArgs.builder
      com.pulumi.azurenative.billingbenefits.BillingbenefitsFunctions.getCreditPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get discount at resource group level
     * 
     * Uses Azure REST API version 2024-11-01-preview.
     * 
     * Other available API versions: 2025-05-01-preview, 2025-12-01-preview, 2026-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native billingbenefits [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDiscount(args: Endofunction[com.pulumi.azurenative.billingbenefits.inputs.GetDiscountArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.billingbenefits.outputs.GetDiscountResult] =
      val argsBuilder = com.pulumi.azurenative.billingbenefits.inputs.GetDiscountArgs.builder
      com.pulumi.azurenative.billingbenefits.BillingbenefitsFunctions.getDiscount(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get discount at resource group level
     * 
     * Uses Azure REST API version 2024-11-01-preview.
     * 
     * Other available API versions: 2025-05-01-preview, 2025-12-01-preview, 2026-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native billingbenefits [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDiscountPlain(args: Endofunction[com.pulumi.azurenative.billingbenefits.inputs.GetDiscountPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.billingbenefits.outputs.GetDiscountResult] =
      val argsBuilder = com.pulumi.azurenative.billingbenefits.inputs.GetDiscountPlainArgs.builder
      com.pulumi.azurenative.billingbenefits.BillingbenefitsFunctions.getDiscountPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * This operation retrieves properties for free services.
     * 
     * Uses Azure REST API version 2025-12-01-preview.
     * 
     * Other available API versions: 2026-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native billingbenefits [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getFreeService(args: Endofunction[com.pulumi.azurenative.billingbenefits.inputs.GetFreeServiceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.billingbenefits.outputs.GetFreeServiceResult] =
      val argsBuilder = com.pulumi.azurenative.billingbenefits.inputs.GetFreeServiceArgs.builder
      com.pulumi.azurenative.billingbenefits.BillingbenefitsFunctions.getFreeService(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * This operation retrieves properties for free services.
     * 
     * Uses Azure REST API version 2025-12-01-preview.
     * 
     * Other available API versions: 2026-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native billingbenefits [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getFreeServicePlain(args: Endofunction[com.pulumi.azurenative.billingbenefits.inputs.GetFreeServicePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.billingbenefits.outputs.GetFreeServiceResult] =
      val argsBuilder = com.pulumi.azurenative.billingbenefits.inputs.GetFreeServicePlainArgs.builder
      com.pulumi.azurenative.billingbenefits.BillingbenefitsFunctions.getFreeServicePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a MACC.
     * 
     * Uses Azure REST API version 2025-05-01-preview.
     * 
     * Other available API versions: 2025-12-01-preview, 2026-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native billingbenefits [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getMacc(args: Endofunction[com.pulumi.azurenative.billingbenefits.inputs.GetMaccArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.billingbenefits.outputs.GetMaccResult] =
      val argsBuilder = com.pulumi.azurenative.billingbenefits.inputs.GetMaccArgs.builder
      com.pulumi.azurenative.billingbenefits.BillingbenefitsFunctions.getMacc(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a MACC.
     * 
     * Uses Azure REST API version 2025-05-01-preview.
     * 
     * Other available API versions: 2025-12-01-preview, 2026-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native billingbenefits [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getMaccPlain(args: Endofunction[com.pulumi.azurenative.billingbenefits.inputs.GetMaccPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.billingbenefits.outputs.GetMaccResult] =
      val argsBuilder = com.pulumi.azurenative.billingbenefits.inputs.GetMaccPlainArgs.builder
      com.pulumi.azurenative.billingbenefits.BillingbenefitsFunctions.getMaccPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a credit source.
     * 
     * Uses Azure REST API version 2025-05-01-preview.
     * 
     * Other available API versions: 2025-12-01-preview, 2026-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native billingbenefits [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSource(args: Endofunction[com.pulumi.azurenative.billingbenefits.inputs.GetSourceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.billingbenefits.outputs.GetSourceResult] =
      val argsBuilder = com.pulumi.azurenative.billingbenefits.inputs.GetSourceArgs.builder
      com.pulumi.azurenative.billingbenefits.BillingbenefitsFunctions.getSource(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a credit source.
     * 
     * Uses Azure REST API version 2025-05-01-preview.
     * 
     * Other available API versions: 2025-12-01-preview, 2026-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native billingbenefits [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSourcePlain(args: Endofunction[com.pulumi.azurenative.billingbenefits.inputs.GetSourcePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.billingbenefits.outputs.GetSourceResult] =
      val argsBuilder = com.pulumi.azurenative.billingbenefits.inputs.GetSourcePlainArgs.builder
      com.pulumi.azurenative.billingbenefits.BillingbenefitsFunctions.getSourcePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * Resource definition for Conditional Credits.
   * 
   * Uses Azure REST API version 2025-05-01-preview.
   * 
   * Other available API versions: 2025-12-01-preview, 2026-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native billingbenefits [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ConditionalCredit(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.billingbenefits.ConditionalCreditArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.billingbenefits.ConditionalCreditArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.billingbenefits.ConditionalCredit(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Credit resource definition
   * 
   * Uses Azure REST API version 2025-05-01-preview.
   * 
   * Other available API versions: 2025-12-01-preview, 2026-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native billingbenefits [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Credit(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.billingbenefits.CreditArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.billingbenefits.CreditArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.billingbenefits.Credit(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Resource definition for Discounts.
   * 
   * Uses Azure REST API version 2024-11-01-preview. In version 2.x of the Azure Native provider, it used API version 2024-11-01-preview.
   * 
   * Other available API versions: 2025-05-01-preview, 2025-12-01-preview, 2026-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native billingbenefits [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Discount(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.billingbenefits.DiscountArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.billingbenefits.DiscountArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.billingbenefits.Discount(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Free Services resource definition
   * 
   * Uses Azure REST API version 2025-12-01-preview.
   * 
   * Other available API versions: 2026-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native billingbenefits [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def FreeService(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.billingbenefits.FreeServiceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.billingbenefits.FreeServiceArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.billingbenefits.FreeService(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Microsoft Azure Consumption Commitment.
   * 
   * Uses Azure REST API version 2025-05-01-preview.
   * 
   * Other available API versions: 2025-12-01-preview, 2026-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native billingbenefits [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Macc(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.billingbenefits.MaccArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.billingbenefits.MaccArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.billingbenefits.Macc(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Credit source resource definition
   * 
   * Uses Azure REST API version 2025-05-01-preview.
   * 
   * Other available API versions: 2025-12-01-preview, 2026-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native billingbenefits [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Source(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.billingbenefits.SourceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.billingbenefits.SourceArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.billingbenefits.Source(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
