package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object deviceprovisioningservices:
  object DeviceprovisioningservicesFunctions:
    /**
     * Get the certificate from the provisioning service.
     * 
     * Uses Azure REST API version 2023-03-01-preview.
     * 
     * Other available API versions: 2017-08-21-preview, 2017-11-15, 2018-01-22, 2020-01-01, 2020-03-01, 2020-09-01-preview, 2021-10-15, 2022-02-05, 2022-12-12, 2025-02-01-preview, 2026-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native deviceprovisioningservices [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDpsCertificate(args: Endofunction[com.pulumi.azurenative.deviceprovisioningservices.inputs.GetDpsCertificateArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.deviceprovisioningservices.outputs.GetDpsCertificateResult] =
      val argsBuilder = com.pulumi.azurenative.deviceprovisioningservices.inputs.GetDpsCertificateArgs.builder
      com.pulumi.azurenative.deviceprovisioningservices.DeviceprovisioningservicesFunctions.getDpsCertificate(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the certificate from the provisioning service.
     * 
     * Uses Azure REST API version 2023-03-01-preview.
     * 
     * Other available API versions: 2017-08-21-preview, 2017-11-15, 2018-01-22, 2020-01-01, 2020-03-01, 2020-09-01-preview, 2021-10-15, 2022-02-05, 2022-12-12, 2025-02-01-preview, 2026-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native deviceprovisioningservices [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDpsCertificatePlain(args: Endofunction[com.pulumi.azurenative.deviceprovisioningservices.inputs.GetDpsCertificatePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.deviceprovisioningservices.outputs.GetDpsCertificateResult] =
      val argsBuilder = com.pulumi.azurenative.deviceprovisioningservices.inputs.GetDpsCertificatePlainArgs.builder
      com.pulumi.azurenative.deviceprovisioningservices.DeviceprovisioningservicesFunctions.getDpsCertificatePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the metadata of the provisioning service without SAS keys.
     * 
     * Uses Azure REST API version 2023-03-01-preview.
     * 
     * Other available API versions: 2017-08-21-preview, 2017-11-15, 2018-01-22, 2020-01-01, 2020-03-01, 2020-09-01-preview, 2021-10-15, 2022-02-05, 2022-12-12, 2025-02-01-preview, 2026-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native deviceprovisioningservices [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getIotDpsResource(args: Endofunction[com.pulumi.azurenative.deviceprovisioningservices.inputs.GetIotDpsResourceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.deviceprovisioningservices.outputs.GetIotDpsResourceResult] =
      val argsBuilder = com.pulumi.azurenative.deviceprovisioningservices.inputs.GetIotDpsResourceArgs.builder
      com.pulumi.azurenative.deviceprovisioningservices.DeviceprovisioningservicesFunctions.getIotDpsResource(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the metadata of the provisioning service without SAS keys.
     * 
     * Uses Azure REST API version 2023-03-01-preview.
     * 
     * Other available API versions: 2017-08-21-preview, 2017-11-15, 2018-01-22, 2020-01-01, 2020-03-01, 2020-09-01-preview, 2021-10-15, 2022-02-05, 2022-12-12, 2025-02-01-preview, 2026-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native deviceprovisioningservices [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getIotDpsResourcePlain(args: Endofunction[com.pulumi.azurenative.deviceprovisioningservices.inputs.GetIotDpsResourcePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.deviceprovisioningservices.outputs.GetIotDpsResourceResult] =
      val argsBuilder = com.pulumi.azurenative.deviceprovisioningservices.inputs.GetIotDpsResourcePlainArgs.builder
      com.pulumi.azurenative.deviceprovisioningservices.DeviceprovisioningservicesFunctions.getIotDpsResourcePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get private endpoint connection properties
     * 
     * Uses Azure REST API version 2023-03-01-preview.
     * 
     * Other available API versions: 2020-03-01, 2020-09-01-preview, 2021-10-15, 2022-02-05, 2022-12-12, 2025-02-01-preview, 2026-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native deviceprovisioningservices [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getIotDpsResourcePrivateEndpointConnection(args: Endofunction[com.pulumi.azurenative.deviceprovisioningservices.inputs.GetIotDpsResourcePrivateEndpointConnectionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.deviceprovisioningservices.outputs.GetIotDpsResourcePrivateEndpointConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.deviceprovisioningservices.inputs.GetIotDpsResourcePrivateEndpointConnectionArgs.builder
      com.pulumi.azurenative.deviceprovisioningservices.DeviceprovisioningservicesFunctions.getIotDpsResourcePrivateEndpointConnection(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get private endpoint connection properties
     * 
     * Uses Azure REST API version 2023-03-01-preview.
     * 
     * Other available API versions: 2020-03-01, 2020-09-01-preview, 2021-10-15, 2022-02-05, 2022-12-12, 2025-02-01-preview, 2026-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native deviceprovisioningservices [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getIotDpsResourcePrivateEndpointConnectionPlain(args: Endofunction[com.pulumi.azurenative.deviceprovisioningservices.inputs.GetIotDpsResourcePrivateEndpointConnectionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.deviceprovisioningservices.outputs.GetIotDpsResourcePrivateEndpointConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.deviceprovisioningservices.inputs.GetIotDpsResourcePrivateEndpointConnectionPlainArgs.builder
      com.pulumi.azurenative.deviceprovisioningservices.DeviceprovisioningservicesFunctions.getIotDpsResourcePrivateEndpointConnectionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * List the primary and secondary keys for a provisioning service.
     * 
     * Uses Azure REST API version 2023-03-01-preview.
     * 
     * Other available API versions: 2017-08-21-preview, 2017-11-15, 2018-01-22, 2020-01-01, 2020-03-01, 2020-09-01-preview, 2021-10-15, 2022-02-05, 2022-12-12, 2025-02-01-preview, 2026-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native deviceprovisioningservices [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listIotDpsResourceKeys(args: Endofunction[com.pulumi.azurenative.deviceprovisioningservices.inputs.ListIotDpsResourceKeysArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.deviceprovisioningservices.outputs.ListIotDpsResourceKeysResult] =
      val argsBuilder = com.pulumi.azurenative.deviceprovisioningservices.inputs.ListIotDpsResourceKeysArgs.builder
      com.pulumi.azurenative.deviceprovisioningservices.DeviceprovisioningservicesFunctions.listIotDpsResourceKeys(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * List the primary and secondary keys for a provisioning service.
     * 
     * Uses Azure REST API version 2023-03-01-preview.
     * 
     * Other available API versions: 2017-08-21-preview, 2017-11-15, 2018-01-22, 2020-01-01, 2020-03-01, 2020-09-01-preview, 2021-10-15, 2022-02-05, 2022-12-12, 2025-02-01-preview, 2026-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native deviceprovisioningservices [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listIotDpsResourceKeysPlain(args: Endofunction[com.pulumi.azurenative.deviceprovisioningservices.inputs.ListIotDpsResourceKeysPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.deviceprovisioningservices.outputs.ListIotDpsResourceKeysResult] =
      val argsBuilder = com.pulumi.azurenative.deviceprovisioningservices.inputs.ListIotDpsResourceKeysPlainArgs.builder
      com.pulumi.azurenative.deviceprovisioningservices.DeviceprovisioningservicesFunctions.listIotDpsResourceKeysPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * List primary and secondary keys for a specific key name
     * 
     * Uses Azure REST API version 2023-03-01-preview.
     * 
     * Other available API versions: 2017-08-21-preview, 2017-11-15, 2018-01-22, 2020-01-01, 2020-03-01, 2020-09-01-preview, 2021-10-15, 2022-02-05, 2022-12-12, 2025-02-01-preview, 2026-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native deviceprovisioningservices [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listIotDpsResourceKeysForKeyName(args: Endofunction[com.pulumi.azurenative.deviceprovisioningservices.inputs.ListIotDpsResourceKeysForKeyNameArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.deviceprovisioningservices.outputs.ListIotDpsResourceKeysForKeyNameResult] =
      val argsBuilder = com.pulumi.azurenative.deviceprovisioningservices.inputs.ListIotDpsResourceKeysForKeyNameArgs.builder
      com.pulumi.azurenative.deviceprovisioningservices.DeviceprovisioningservicesFunctions.listIotDpsResourceKeysForKeyName(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * List primary and secondary keys for a specific key name
     * 
     * Uses Azure REST API version 2023-03-01-preview.
     * 
     * Other available API versions: 2017-08-21-preview, 2017-11-15, 2018-01-22, 2020-01-01, 2020-03-01, 2020-09-01-preview, 2021-10-15, 2022-02-05, 2022-12-12, 2025-02-01-preview, 2026-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native deviceprovisioningservices [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listIotDpsResourceKeysForKeyNamePlain(args: Endofunction[com.pulumi.azurenative.deviceprovisioningservices.inputs.ListIotDpsResourceKeysForKeyNamePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.deviceprovisioningservices.outputs.ListIotDpsResourceKeysForKeyNameResult] =
      val argsBuilder = com.pulumi.azurenative.deviceprovisioningservices.inputs.ListIotDpsResourceKeysForKeyNamePlainArgs.builder
      com.pulumi.azurenative.deviceprovisioningservices.DeviceprovisioningservicesFunctions.listIotDpsResourceKeysForKeyNamePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * The X509 Certificate.
   * 
   * Uses Azure REST API version 2023-03-01-preview.
   * 
   * Other available API versions: 2017-08-21-preview, 2017-11-15, 2018-01-22, 2020-01-01, 2020-03-01, 2020-09-01-preview, 2021-10-15, 2022-02-05, 2022-12-12, 2025-02-01-preview, 2026-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native deviceprovisioningservices [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def DpsCertificate(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.deviceprovisioningservices.DpsCertificateArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.deviceprovisioningservices.DpsCertificateArgs.builder
    com.pulumi.azurenative.deviceprovisioningservices.DpsCertificate(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The description of the provisioning service.
   * 
   * Uses Azure REST API version 2023-03-01-preview.
   * 
   * Other available API versions: 2017-08-21-preview, 2017-11-15, 2018-01-22, 2020-01-01, 2020-03-01, 2020-09-01-preview, 2021-10-15, 2022-02-05, 2022-12-12, 2025-02-01-preview, 2026-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native deviceprovisioningservices [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def IotDpsResource(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.deviceprovisioningservices.IotDpsResourceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.deviceprovisioningservices.IotDpsResourceArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.deviceprovisioningservices.IotDpsResource(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The private endpoint connection of a provisioning service
   * 
   * Uses Azure REST API version 2023-03-01-preview.
   * 
   * Other available API versions: 2020-03-01, 2020-09-01-preview, 2021-10-15, 2022-02-05, 2022-12-12, 2025-02-01-preview, 2026-03-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native deviceprovisioningservices [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def IotDpsResourcePrivateEndpointConnection(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.deviceprovisioningservices.IotDpsResourcePrivateEndpointConnectionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.deviceprovisioningservices.IotDpsResourcePrivateEndpointConnectionArgs.builder
    com.pulumi.azurenative.deviceprovisioningservices.IotDpsResourcePrivateEndpointConnection(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
