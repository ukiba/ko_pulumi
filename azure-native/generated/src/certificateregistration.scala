package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object certificateregistration:
  /**
   * SSL certificate purchase order.
   * 
   * Uses Azure REST API version 2024-04-01. In version 2.x of the Azure Native provider, it used API version 2022-09-01.
   * 
   * Other available API versions: 2022-09-01, 2023-01-01, 2023-12-01, 2024-11-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native certificateregistration [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def AppServiceCertificateOrder(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.certificateregistration.AppServiceCertificateOrderArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.certificateregistration.AppServiceCertificateOrderArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.certificateregistration.AppServiceCertificateOrder(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Key Vault container ARM resource for a certificate that is purchased through Azure.
   * 
   * Uses Azure REST API version 2024-04-01. In version 2.x of the Azure Native provider, it used API version 2022-09-01.
   * 
   * Other available API versions: 2022-09-01, 2023-01-01, 2023-12-01, 2024-11-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native certificateregistration [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def AppServiceCertificateOrderCertificate(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.certificateregistration.AppServiceCertificateOrderCertificateArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.certificateregistration.AppServiceCertificateOrderCertificateArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.certificateregistration.AppServiceCertificateOrderCertificate(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object CertificateregistrationFunctions:
    /**
     * Description for Get a certificate order.
     * 
     * Uses Azure REST API version 2024-04-01.
     * 
     * Other available API versions: 2022-09-01, 2023-01-01, 2023-12-01, 2024-11-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native certificateregistration [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAppServiceCertificateOrder(args: Endofunction[com.pulumi.azurenative.certificateregistration.inputs.GetAppServiceCertificateOrderArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.certificateregistration.outputs.GetAppServiceCertificateOrderResult] =
      val argsBuilder = com.pulumi.azurenative.certificateregistration.inputs.GetAppServiceCertificateOrderArgs.builder
      com.pulumi.azurenative.certificateregistration.CertificateregistrationFunctions.getAppServiceCertificateOrder(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Description for Get a certificate order.
     * 
     * Uses Azure REST API version 2024-04-01.
     * 
     * Other available API versions: 2022-09-01, 2023-01-01, 2023-12-01, 2024-11-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native certificateregistration [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAppServiceCertificateOrderPlain(args: Endofunction[com.pulumi.azurenative.certificateregistration.inputs.GetAppServiceCertificateOrderPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.certificateregistration.outputs.GetAppServiceCertificateOrderResult] =
      val argsBuilder = com.pulumi.azurenative.certificateregistration.inputs.GetAppServiceCertificateOrderPlainArgs.builder
      com.pulumi.azurenative.certificateregistration.CertificateregistrationFunctions.getAppServiceCertificateOrderPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Description for Get the certificate associated with a certificate order.
     * 
     * Uses Azure REST API version 2024-04-01.
     * 
     * Other available API versions: 2022-09-01, 2023-01-01, 2023-12-01, 2024-11-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native certificateregistration [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAppServiceCertificateOrderCertificate(args: Endofunction[com.pulumi.azurenative.certificateregistration.inputs.GetAppServiceCertificateOrderCertificateArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.certificateregistration.outputs.GetAppServiceCertificateOrderCertificateResult] =
      val argsBuilder = com.pulumi.azurenative.certificateregistration.inputs.GetAppServiceCertificateOrderCertificateArgs.builder
      com.pulumi.azurenative.certificateregistration.CertificateregistrationFunctions.getAppServiceCertificateOrderCertificate(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Description for Get the certificate associated with a certificate order.
     * 
     * Uses Azure REST API version 2024-04-01.
     * 
     * Other available API versions: 2022-09-01, 2023-01-01, 2023-12-01, 2024-11-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native certificateregistration [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAppServiceCertificateOrderCertificatePlain(args: Endofunction[com.pulumi.azurenative.certificateregistration.inputs.GetAppServiceCertificateOrderCertificatePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.certificateregistration.outputs.GetAppServiceCertificateOrderCertificateResult] =
      val argsBuilder = com.pulumi.azurenative.certificateregistration.inputs.GetAppServiceCertificateOrderCertificatePlainArgs.builder
      com.pulumi.azurenative.certificateregistration.CertificateregistrationFunctions.getAppServiceCertificateOrderCertificatePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)
