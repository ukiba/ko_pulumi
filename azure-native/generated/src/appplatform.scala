package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object appplatform:
  /**
   * API portal resource
   * 
   * Uses Azure REST API version 2024-01-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-05-01-preview.
   * 
   * Other available API versions: 2023-05-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01, 2024-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native appplatform [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ApiPortal(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.appplatform.ApiPortalArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.appplatform.ApiPortalArgs.builder
    com.pulumi.azurenative.appplatform.ApiPortal(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Custom domain of the API portal
   * 
   * Uses Azure REST API version 2024-01-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-05-01-preview.
   * 
   * Other available API versions: 2023-05-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01, 2024-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native appplatform [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ApiPortalCustomDomain(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.appplatform.ApiPortalCustomDomainArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.appplatform.ApiPortalCustomDomainArgs.builder
    com.pulumi.azurenative.appplatform.ApiPortalCustomDomain(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * APM Resource object
   * 
   * Uses Azure REST API version 2024-01-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-05-01-preview.
   * 
   * Other available API versions: 2023-05-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01, 2024-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native appplatform [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Apm(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.appplatform.ApmArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.appplatform.ApmArgs.builder
    com.pulumi.azurenative.appplatform.Apm(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * App resource payload
   * 
   * Uses Azure REST API version 2024-01-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-05-01-preview.
   * 
   * Other available API versions: 2023-05-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01, 2024-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native appplatform [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   * ## Import
   * 
   * An existing resource can be imported using its type token, name, and identifier, e.g.
   * 
   * ```sh
   * \$ pulumi import azure-native:appplatform:App myapp /subscriptions/{subscriptionId}/resourceGroups/{resourceGroupName}/providers/Microsoft.AppPlatform/Spring/{serviceName}/apps/{appName}
   * ```
   */
  inline def App(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.appplatform.AppArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.appplatform.AppArgs.builder
    com.pulumi.azurenative.appplatform.App(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Application accelerator resource
   * 
   * Uses Azure REST API version 2024-01-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-05-01-preview.
   * 
   * Other available API versions: 2023-05-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01, 2024-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native appplatform [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ApplicationAccelerator(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.appplatform.ApplicationAcceleratorArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.appplatform.ApplicationAcceleratorArgs.builder
    com.pulumi.azurenative.appplatform.ApplicationAccelerator(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Application Live View resource
   * 
   * Uses Azure REST API version 2024-01-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-05-01-preview.
   * 
   * Other available API versions: 2023-05-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01, 2024-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native appplatform [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ApplicationLiveView(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.appplatform.ApplicationLiveViewArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.appplatform.ApplicationLiveViewArgs.builder
    com.pulumi.azurenative.appplatform.ApplicationLiveView(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object AppplatformFunctions:
    /**
     * Get the API portal and its properties.
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-05-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01, 2024-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native appplatform [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getApiPortal(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.GetApiPortalArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.appplatform.outputs.GetApiPortalResult] =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.GetApiPortalArgs.builder
      com.pulumi.azurenative.appplatform.AppplatformFunctions.getApiPortal(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the API portal and its properties.
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-05-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01, 2024-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native appplatform [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getApiPortalPlain(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.GetApiPortalPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.appplatform.outputs.GetApiPortalResult] =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.GetApiPortalPlainArgs.builder
      com.pulumi.azurenative.appplatform.AppplatformFunctions.getApiPortalPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the API portal custom domain.
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-05-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01, 2024-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native appplatform [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getApiPortalCustomDomain(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.GetApiPortalCustomDomainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.appplatform.outputs.GetApiPortalCustomDomainResult] =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.GetApiPortalCustomDomainArgs.builder
      com.pulumi.azurenative.appplatform.AppplatformFunctions.getApiPortalCustomDomain(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the API portal custom domain.
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-05-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01, 2024-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native appplatform [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getApiPortalCustomDomainPlain(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.GetApiPortalCustomDomainPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.appplatform.outputs.GetApiPortalCustomDomainResult] =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.GetApiPortalCustomDomainPlainArgs.builder
      com.pulumi.azurenative.appplatform.AppplatformFunctions.getApiPortalCustomDomainPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the APM by name.
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-05-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01, 2024-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native appplatform [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getApm(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.GetApmArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.appplatform.outputs.GetApmResult] =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.GetApmArgs.builder
      com.pulumi.azurenative.appplatform.AppplatformFunctions.getApm(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the APM by name.
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-05-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01, 2024-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native appplatform [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getApmPlain(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.GetApmPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.appplatform.outputs.GetApmResult] =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.GetApmPlainArgs.builder
      com.pulumi.azurenative.appplatform.AppplatformFunctions.getApmPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get an App and its properties.
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-05-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01, 2024-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native appplatform [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getApp(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.GetAppArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.appplatform.outputs.GetAppResult] =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.GetAppArgs.builder
      com.pulumi.azurenative.appplatform.AppplatformFunctions.getApp(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get an App and its properties.
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-05-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01, 2024-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native appplatform [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAppPlain(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.GetAppPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.appplatform.outputs.GetAppResult] =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.GetAppPlainArgs.builder
      com.pulumi.azurenative.appplatform.AppplatformFunctions.getAppPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get an resource upload URL for an App, which may be artifacts or source archive.
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-05-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01, 2024-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native appplatform [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAppResourceUploadUrl(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.GetAppResourceUploadUrlArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.appplatform.outputs.GetAppResourceUploadUrlResult] =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.GetAppResourceUploadUrlArgs.builder
      com.pulumi.azurenative.appplatform.AppplatformFunctions.getAppResourceUploadUrl(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get an resource upload URL for an App, which may be artifacts or source archive.
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-05-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01, 2024-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native appplatform [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAppResourceUploadUrlPlain(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.GetAppResourceUploadUrlPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.appplatform.outputs.GetAppResourceUploadUrlResult] =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.GetAppResourceUploadUrlPlainArgs.builder
      com.pulumi.azurenative.appplatform.AppplatformFunctions.getAppResourceUploadUrlPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the application accelerator.
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-05-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01, 2024-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native appplatform [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getApplicationAccelerator(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.GetApplicationAcceleratorArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.appplatform.outputs.GetApplicationAcceleratorResult] =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.GetApplicationAcceleratorArgs.builder
      com.pulumi.azurenative.appplatform.AppplatformFunctions.getApplicationAccelerator(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the application accelerator.
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-05-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01, 2024-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native appplatform [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getApplicationAcceleratorPlain(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.GetApplicationAcceleratorPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.appplatform.outputs.GetApplicationAcceleratorResult] =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.GetApplicationAcceleratorPlainArgs.builder
      com.pulumi.azurenative.appplatform.AppplatformFunctions.getApplicationAcceleratorPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the Application Live  and its properties.
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-05-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01, 2024-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native appplatform [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getApplicationLiveView(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.GetApplicationLiveViewArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.appplatform.outputs.GetApplicationLiveViewResult] =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.GetApplicationLiveViewArgs.builder
      com.pulumi.azurenative.appplatform.AppplatformFunctions.getApplicationLiveView(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the Application Live  and its properties.
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-05-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01, 2024-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native appplatform [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getApplicationLiveViewPlain(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.GetApplicationLiveViewPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.appplatform.outputs.GetApplicationLiveViewResult] =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.GetApplicationLiveViewPlainArgs.builder
      com.pulumi.azurenative.appplatform.AppplatformFunctions.getApplicationLiveViewPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a Binding and its properties.
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-05-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01, 2024-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native appplatform [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getBinding(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.GetBindingArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.appplatform.outputs.GetBindingResult] =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.GetBindingArgs.builder
      com.pulumi.azurenative.appplatform.AppplatformFunctions.getBinding(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Binding and its properties.
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-05-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01, 2024-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native appplatform [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getBindingPlain(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.GetBindingPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.appplatform.outputs.GetBindingResult] =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.GetBindingPlainArgs.builder
      com.pulumi.azurenative.appplatform.AppplatformFunctions.getBindingPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get build service agent pool.
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-05-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01, 2024-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native appplatform [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getBuildServiceAgentPool(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.GetBuildServiceAgentPoolArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.appplatform.outputs.GetBuildServiceAgentPoolResult] =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.GetBuildServiceAgentPoolArgs.builder
      com.pulumi.azurenative.appplatform.AppplatformFunctions.getBuildServiceAgentPool(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get build service agent pool.
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-05-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01, 2024-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native appplatform [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getBuildServiceAgentPoolPlain(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.GetBuildServiceAgentPoolPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.appplatform.outputs.GetBuildServiceAgentPoolResult] =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.GetBuildServiceAgentPoolPlainArgs.builder
      com.pulumi.azurenative.appplatform.AppplatformFunctions.getBuildServiceAgentPoolPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a KPack build.
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-05-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01, 2024-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native appplatform [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getBuildServiceBuild(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.GetBuildServiceBuildArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.appplatform.outputs.GetBuildServiceBuildResult] =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.GetBuildServiceBuildArgs.builder
      com.pulumi.azurenative.appplatform.AppplatformFunctions.getBuildServiceBuild(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a KPack build.
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-05-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01, 2024-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native appplatform [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getBuildServiceBuildPlain(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.GetBuildServiceBuildPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.appplatform.outputs.GetBuildServiceBuildResult] =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.GetBuildServiceBuildPlainArgs.builder
      com.pulumi.azurenative.appplatform.AppplatformFunctions.getBuildServiceBuildPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a KPack build result log download URL.
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-05-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01, 2024-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native appplatform [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getBuildServiceBuildResultLog(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.GetBuildServiceBuildResultLogArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.appplatform.outputs.GetBuildServiceBuildResultLogResult] =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.GetBuildServiceBuildResultLogArgs.builder
      com.pulumi.azurenative.appplatform.AppplatformFunctions.getBuildServiceBuildResultLog(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a KPack build result log download URL.
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-05-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01, 2024-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native appplatform [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getBuildServiceBuildResultLogPlain(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.GetBuildServiceBuildResultLogPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.appplatform.outputs.GetBuildServiceBuildResultLogResult] =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.GetBuildServiceBuildResultLogPlainArgs.builder
      com.pulumi.azurenative.appplatform.AppplatformFunctions.getBuildServiceBuildResultLogPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a KPack builder.
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-05-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01, 2024-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native appplatform [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getBuildServiceBuilder(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.GetBuildServiceBuilderArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.appplatform.outputs.GetBuildServiceBuilderResult] =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.GetBuildServiceBuilderArgs.builder
      com.pulumi.azurenative.appplatform.AppplatformFunctions.getBuildServiceBuilder(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a KPack builder.
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-05-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01, 2024-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native appplatform [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getBuildServiceBuilderPlain(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.GetBuildServiceBuilderPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.appplatform.outputs.GetBuildServiceBuilderResult] =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.GetBuildServiceBuilderPlainArgs.builder
      com.pulumi.azurenative.appplatform.AppplatformFunctions.getBuildServiceBuilderPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get an resource upload URL for build service, which may be artifacts or source archive.
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-05-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01, 2024-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native appplatform [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getBuildServiceResourceUploadUrl(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.GetBuildServiceResourceUploadUrlArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.appplatform.outputs.GetBuildServiceResourceUploadUrlResult] =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.GetBuildServiceResourceUploadUrlArgs.builder
      com.pulumi.azurenative.appplatform.AppplatformFunctions.getBuildServiceResourceUploadUrl(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get an resource upload URL for build service, which may be artifacts or source archive.
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-05-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01, 2024-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native appplatform [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getBuildServiceResourceUploadUrlPlain(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.GetBuildServiceResourceUploadUrlPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.appplatform.outputs.GetBuildServiceResourceUploadUrlResult] =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.GetBuildServiceResourceUploadUrlPlainArgs.builder
      com.pulumi.azurenative.appplatform.AppplatformFunctions.getBuildServiceResourceUploadUrlPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a buildpack binding by name.
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-05-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01, 2024-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native appplatform [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getBuildpackBinding(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.GetBuildpackBindingArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.appplatform.outputs.GetBuildpackBindingResult] =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.GetBuildpackBindingArgs.builder
      com.pulumi.azurenative.appplatform.AppplatformFunctions.getBuildpackBinding(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a buildpack binding by name.
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-05-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01, 2024-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native appplatform [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getBuildpackBindingPlain(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.GetBuildpackBindingPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.appplatform.outputs.GetBuildpackBindingResult] =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.GetBuildpackBindingPlainArgs.builder
      com.pulumi.azurenative.appplatform.AppplatformFunctions.getBuildpackBindingPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the certificate resource.
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-05-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01, 2024-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native appplatform [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getCertificate(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.GetCertificateArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.appplatform.outputs.GetCertificateResult] =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.GetCertificateArgs.builder
      com.pulumi.azurenative.appplatform.AppplatformFunctions.getCertificate(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the certificate resource.
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-05-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01, 2024-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native appplatform [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getCertificatePlain(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.GetCertificatePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.appplatform.outputs.GetCertificateResult] =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.GetCertificatePlainArgs.builder
      com.pulumi.azurenative.appplatform.AppplatformFunctions.getCertificatePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the config server and its properties.
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-05-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01, 2024-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native appplatform [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getConfigServer(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.GetConfigServerArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.appplatform.outputs.GetConfigServerResult] =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.GetConfigServerArgs.builder
      com.pulumi.azurenative.appplatform.AppplatformFunctions.getConfigServer(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the config server and its properties.
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-05-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01, 2024-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native appplatform [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getConfigServerPlain(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.GetConfigServerPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.appplatform.outputs.GetConfigServerResult] =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.GetConfigServerPlainArgs.builder
      com.pulumi.azurenative.appplatform.AppplatformFunctions.getConfigServerPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the Application Configuration Service and its properties.
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-05-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01, 2024-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native appplatform [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getConfigurationService(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.GetConfigurationServiceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.appplatform.outputs.GetConfigurationServiceResult] =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.GetConfigurationServiceArgs.builder
      com.pulumi.azurenative.appplatform.AppplatformFunctions.getConfigurationService(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the Application Configuration Service and its properties.
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-05-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01, 2024-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native appplatform [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getConfigurationServicePlain(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.GetConfigurationServicePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.appplatform.outputs.GetConfigurationServiceResult] =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.GetConfigurationServicePlainArgs.builder
      com.pulumi.azurenative.appplatform.AppplatformFunctions.getConfigurationServicePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the container registries resource.
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-05-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01, 2024-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native appplatform [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getContainerRegistry(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.GetContainerRegistryArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.appplatform.outputs.GetContainerRegistryResult] =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.GetContainerRegistryArgs.builder
      com.pulumi.azurenative.appplatform.AppplatformFunctions.getContainerRegistry(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the container registries resource.
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-05-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01, 2024-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native appplatform [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getContainerRegistryPlain(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.GetContainerRegistryPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.appplatform.outputs.GetContainerRegistryResult] =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.GetContainerRegistryPlainArgs.builder
      com.pulumi.azurenative.appplatform.AppplatformFunctions.getContainerRegistryPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the custom domain of one lifecycle application.
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-05-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01, 2024-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native appplatform [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getCustomDomain(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.GetCustomDomainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.appplatform.outputs.GetCustomDomainResult] =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.GetCustomDomainArgs.builder
      com.pulumi.azurenative.appplatform.AppplatformFunctions.getCustomDomain(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the custom domain of one lifecycle application.
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-05-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01, 2024-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native appplatform [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getCustomDomainPlain(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.GetCustomDomainPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.appplatform.outputs.GetCustomDomainResult] =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.GetCustomDomainPlainArgs.builder
      com.pulumi.azurenative.appplatform.AppplatformFunctions.getCustomDomainPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the customized accelerator.
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-05-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01, 2024-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native appplatform [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getCustomizedAccelerator(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.GetCustomizedAcceleratorArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.appplatform.outputs.GetCustomizedAcceleratorResult] =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.GetCustomizedAcceleratorArgs.builder
      com.pulumi.azurenative.appplatform.AppplatformFunctions.getCustomizedAccelerator(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the customized accelerator.
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-05-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01, 2024-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native appplatform [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getCustomizedAcceleratorPlain(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.GetCustomizedAcceleratorPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.appplatform.outputs.GetCustomizedAcceleratorResult] =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.GetCustomizedAcceleratorPlainArgs.builder
      com.pulumi.azurenative.appplatform.AppplatformFunctions.getCustomizedAcceleratorPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a Deployment and its properties.
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-05-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01, 2024-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native appplatform [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDeployment(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.GetDeploymentArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.appplatform.outputs.GetDeploymentResult] =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.GetDeploymentArgs.builder
      com.pulumi.azurenative.appplatform.AppplatformFunctions.getDeployment(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Deployment and its properties.
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-05-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01, 2024-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native appplatform [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDeploymentPlain(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.GetDeploymentPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.appplatform.outputs.GetDeploymentResult] =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.GetDeploymentPlainArgs.builder
      com.pulumi.azurenative.appplatform.AppplatformFunctions.getDeploymentPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get deployment log file URL
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-05-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01, 2024-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native appplatform [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDeploymentLogFileUrl(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.GetDeploymentLogFileUrlArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.appplatform.outputs.GetDeploymentLogFileUrlResult] =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.GetDeploymentLogFileUrlArgs.builder
      com.pulumi.azurenative.appplatform.AppplatformFunctions.getDeploymentLogFileUrl(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get deployment log file URL
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-05-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01, 2024-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native appplatform [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDeploymentLogFileUrlPlain(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.GetDeploymentLogFileUrlPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.appplatform.outputs.GetDeploymentLogFileUrlResult] =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.GetDeploymentLogFileUrlPlainArgs.builder
      com.pulumi.azurenative.appplatform.AppplatformFunctions.getDeploymentLogFileUrlPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get remote debugging config.
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-05-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01, 2024-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native appplatform [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDeploymentRemoteDebuggingConfig(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.GetDeploymentRemoteDebuggingConfigArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.appplatform.outputs.GetDeploymentRemoteDebuggingConfigResult] =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.GetDeploymentRemoteDebuggingConfigArgs.builder
      com.pulumi.azurenative.appplatform.AppplatformFunctions.getDeploymentRemoteDebuggingConfig(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get remote debugging config.
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-05-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01, 2024-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native appplatform [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDeploymentRemoteDebuggingConfigPlain(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.GetDeploymentRemoteDebuggingConfigPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.appplatform.outputs.GetDeploymentRemoteDebuggingConfigResult] =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.GetDeploymentRemoteDebuggingConfigPlainArgs.builder
      com.pulumi.azurenative.appplatform.AppplatformFunctions.getDeploymentRemoteDebuggingConfigPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the Application Live  and its properties.
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-05-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01, 2024-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native appplatform [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDevToolPortal(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.GetDevToolPortalArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.appplatform.outputs.GetDevToolPortalResult] =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.GetDevToolPortalArgs.builder
      com.pulumi.azurenative.appplatform.AppplatformFunctions.getDevToolPortal(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the Application Live  and its properties.
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-05-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01, 2024-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native appplatform [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDevToolPortalPlain(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.GetDevToolPortalPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.appplatform.outputs.GetDevToolPortalResult] =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.GetDevToolPortalPlainArgs.builder
      com.pulumi.azurenative.appplatform.AppplatformFunctions.getDevToolPortalPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the Spring Cloud Gateway and its properties.
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-05-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01, 2024-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native appplatform [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getGateway(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.GetGatewayArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.appplatform.outputs.GetGatewayResult] =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.GetGatewayArgs.builder
      com.pulumi.azurenative.appplatform.AppplatformFunctions.getGateway(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the Spring Cloud Gateway and its properties.
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-05-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01, 2024-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native appplatform [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getGatewayPlain(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.GetGatewayPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.appplatform.outputs.GetGatewayResult] =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.GetGatewayPlainArgs.builder
      com.pulumi.azurenative.appplatform.AppplatformFunctions.getGatewayPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the Spring Cloud Gateway custom domain.
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-05-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01, 2024-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native appplatform [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getGatewayCustomDomain(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.GetGatewayCustomDomainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.appplatform.outputs.GetGatewayCustomDomainResult] =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.GetGatewayCustomDomainArgs.builder
      com.pulumi.azurenative.appplatform.AppplatformFunctions.getGatewayCustomDomain(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the Spring Cloud Gateway custom domain.
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-05-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01, 2024-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native appplatform [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getGatewayCustomDomainPlain(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.GetGatewayCustomDomainPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.appplatform.outputs.GetGatewayCustomDomainResult] =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.GetGatewayCustomDomainPlainArgs.builder
      com.pulumi.azurenative.appplatform.AppplatformFunctions.getGatewayCustomDomainPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the Spring Cloud Gateway route configs.
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-05-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01, 2024-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native appplatform [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getGatewayRouteConfig(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.GetGatewayRouteConfigArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.appplatform.outputs.GetGatewayRouteConfigResult] =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.GetGatewayRouteConfigArgs.builder
      com.pulumi.azurenative.appplatform.AppplatformFunctions.getGatewayRouteConfig(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the Spring Cloud Gateway route configs.
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-05-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01, 2024-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native appplatform [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getGatewayRouteConfigPlain(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.GetGatewayRouteConfigPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.appplatform.outputs.GetGatewayRouteConfigResult] =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.GetGatewayRouteConfigPlainArgs.builder
      com.pulumi.azurenative.appplatform.AppplatformFunctions.getGatewayRouteConfigPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a Job and its properties.
     * 
     * Uses Azure REST API version 2024-05-01-preview.
     */
    inline def getJob(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.GetJobArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.appplatform.outputs.GetJobResult] =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.GetJobArgs.builder
      com.pulumi.azurenative.appplatform.AppplatformFunctions.getJob(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Job and its properties.
     * 
     * Uses Azure REST API version 2024-05-01-preview.
     */
    inline def getJobPlain(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.GetJobPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.appplatform.outputs.GetJobResult] =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.GetJobPlainArgs.builder
      com.pulumi.azurenative.appplatform.AppplatformFunctions.getJobPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the Monitoring Setting and its properties.
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-05-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01, 2024-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native appplatform [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getMonitoringSetting(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.GetMonitoringSettingArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.appplatform.outputs.GetMonitoringSettingResult] =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.GetMonitoringSettingArgs.builder
      com.pulumi.azurenative.appplatform.AppplatformFunctions.getMonitoringSetting(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the Monitoring Setting and its properties.
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-05-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01, 2024-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native appplatform [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getMonitoringSettingPlain(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.GetMonitoringSettingPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.appplatform.outputs.GetMonitoringSettingResult] =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.GetMonitoringSettingPlainArgs.builder
      com.pulumi.azurenative.appplatform.AppplatformFunctions.getMonitoringSettingPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a Service and its properties.
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-05-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01, 2024-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native appplatform [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getService(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.GetServiceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.appplatform.outputs.GetServiceResult] =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.GetServiceArgs.builder
      com.pulumi.azurenative.appplatform.AppplatformFunctions.getService(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Service and its properties.
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-05-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01, 2024-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native appplatform [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getServicePlain(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.GetServicePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.appplatform.outputs.GetServiceResult] =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.GetServicePlainArgs.builder
      com.pulumi.azurenative.appplatform.AppplatformFunctions.getServicePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the Service Registry and its properties.
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-05-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01, 2024-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native appplatform [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getServiceRegistry(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.GetServiceRegistryArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.appplatform.outputs.GetServiceRegistryResult] =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.GetServiceRegistryArgs.builder
      com.pulumi.azurenative.appplatform.AppplatformFunctions.getServiceRegistry(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the Service Registry and its properties.
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-05-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01, 2024-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native appplatform [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getServiceRegistryPlain(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.GetServiceRegistryPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.appplatform.outputs.GetServiceRegistryResult] =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.GetServiceRegistryPlainArgs.builder
      com.pulumi.azurenative.appplatform.AppplatformFunctions.getServiceRegistryPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the storage resource.
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-05-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01, 2024-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native appplatform [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getStorage(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.GetStorageArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.appplatform.outputs.GetStorageResult] =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.GetStorageArgs.builder
      com.pulumi.azurenative.appplatform.AppplatformFunctions.getStorage(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the storage resource.
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-05-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01, 2024-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native appplatform [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getStoragePlain(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.GetStoragePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.appplatform.outputs.GetStorageResult] =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.GetStoragePlainArgs.builder
      com.pulumi.azurenative.appplatform.AppplatformFunctions.getStoragePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * List keys of APM sensitive properties.
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-05-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01, 2024-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native appplatform [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listApmSecretKeys(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.ListApmSecretKeysArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.appplatform.outputs.ListApmSecretKeysResult] =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.ListApmSecretKeysArgs.builder
      com.pulumi.azurenative.appplatform.AppplatformFunctions.listApmSecretKeys(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * List keys of APM sensitive properties.
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-05-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01, 2024-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native appplatform [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listApmSecretKeysPlain(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.ListApmSecretKeysPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.appplatform.outputs.ListApmSecretKeysResult] =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.ListApmSecretKeysPlainArgs.builder
      com.pulumi.azurenative.appplatform.AppplatformFunctions.listApmSecretKeysPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * List deployments that are using the builder.
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-05-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01, 2024-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native appplatform [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listBuildServiceBuilderDeployments(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.ListBuildServiceBuilderDeploymentsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.appplatform.outputs.ListBuildServiceBuilderDeploymentsResult] =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.ListBuildServiceBuilderDeploymentsArgs.builder
      com.pulumi.azurenative.appplatform.AppplatformFunctions.listBuildServiceBuilderDeployments(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * List deployments that are using the builder.
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-05-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01, 2024-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native appplatform [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listBuildServiceBuilderDeploymentsPlain(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.ListBuildServiceBuilderDeploymentsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.appplatform.outputs.ListBuildServiceBuilderDeploymentsResult] =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.ListBuildServiceBuilderDeploymentsPlainArgs.builder
      com.pulumi.azurenative.appplatform.AppplatformFunctions.listBuildServiceBuilderDeploymentsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * List sensitive environment variables of the Job.
     * 
     * Uses Azure REST API version 2024-05-01-preview.
     */
    inline def listJobEnvSecrets(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.ListJobEnvSecretsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.appplatform.outputs.ListJobEnvSecretsResult] =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.ListJobEnvSecretsArgs.builder
      com.pulumi.azurenative.appplatform.AppplatformFunctions.listJobEnvSecrets(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * List sensitive environment variables of the Job.
     * 
     * Uses Azure REST API version 2024-05-01-preview.
     */
    inline def listJobEnvSecretsPlain(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.ListJobEnvSecretsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.appplatform.outputs.ListJobEnvSecretsResult] =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.ListJobEnvSecretsPlainArgs.builder
      com.pulumi.azurenative.appplatform.AppplatformFunctions.listJobEnvSecretsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * List sensitive environment variables of Job execution.
     * 
     * Uses Azure REST API version 2024-05-01-preview.
     */
    inline def listJobExecutionEnvSecrets(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.ListJobExecutionEnvSecretsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.appplatform.outputs.ListJobExecutionEnvSecretsResult] =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.ListJobExecutionEnvSecretsArgs.builder
      com.pulumi.azurenative.appplatform.AppplatformFunctions.listJobExecutionEnvSecrets(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * List sensitive environment variables of Job execution.
     * 
     * Uses Azure REST API version 2024-05-01-preview.
     */
    inline def listJobExecutionEnvSecretsPlain(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.ListJobExecutionEnvSecretsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.appplatform.outputs.ListJobExecutionEnvSecretsResult] =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.ListJobExecutionEnvSecretsPlainArgs.builder
      com.pulumi.azurenative.appplatform.AppplatformFunctions.listJobExecutionEnvSecretsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * List globally enabled APMs for a Service.
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-05-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01, 2024-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native appplatform [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listServiceGloballyEnabledApms(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.ListServiceGloballyEnabledApmsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.appplatform.outputs.ListServiceGloballyEnabledApmsResult] =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.ListServiceGloballyEnabledApmsArgs.builder
      com.pulumi.azurenative.appplatform.AppplatformFunctions.listServiceGloballyEnabledApms(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * List globally enabled APMs for a Service.
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-05-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01, 2024-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native appplatform [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listServiceGloballyEnabledApmsPlain(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.ListServiceGloballyEnabledApmsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.appplatform.outputs.ListServiceGloballyEnabledApmsResult] =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.ListServiceGloballyEnabledApmsPlainArgs.builder
      com.pulumi.azurenative.appplatform.AppplatformFunctions.listServiceGloballyEnabledApmsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * List test keys for a Service.
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-05-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01, 2024-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native appplatform [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listServiceTestKeys(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.ListServiceTestKeysArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.appplatform.outputs.ListServiceTestKeysResult] =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.ListServiceTestKeysArgs.builder
      com.pulumi.azurenative.appplatform.AppplatformFunctions.listServiceTestKeys(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * List test keys for a Service.
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-05-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01, 2024-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native appplatform [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listServiceTestKeysPlain(args: Endofunction[com.pulumi.azurenative.appplatform.inputs.ListServiceTestKeysPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.appplatform.outputs.ListServiceTestKeysResult] =
      val argsBuilder = com.pulumi.azurenative.appplatform.inputs.ListServiceTestKeysPlainArgs.builder
      com.pulumi.azurenative.appplatform.AppplatformFunctions.listServiceTestKeysPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * Binding resource payload
   * 
   * Uses Azure REST API version 2024-01-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-05-01-preview.
   * 
   * Other available API versions: 2023-05-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01, 2024-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native appplatform [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Binding(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.appplatform.BindingArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.appplatform.BindingArgs.builder
    com.pulumi.azurenative.appplatform.Binding(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The build service agent pool resource
   * 
   * Uses Azure REST API version 2024-01-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-05-01-preview.
   * 
   * Other available API versions: 2023-05-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01, 2024-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native appplatform [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def BuildServiceAgentPool(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.appplatform.BuildServiceAgentPoolArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.appplatform.BuildServiceAgentPoolArgs.builder
    com.pulumi.azurenative.appplatform.BuildServiceAgentPool(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Build resource payload
   * 
   * Uses Azure REST API version 2024-01-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-05-01-preview.
   * 
   * Other available API versions: 2023-05-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01, 2024-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native appplatform [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def BuildServiceBuild(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.appplatform.BuildServiceBuildArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.appplatform.BuildServiceBuildArgs.builder
    com.pulumi.azurenative.appplatform.BuildServiceBuild(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * KPack Builder resource
   * 
   * Uses Azure REST API version 2024-01-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-05-01-preview.
   * 
   * Other available API versions: 2023-05-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01, 2024-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native appplatform [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def BuildServiceBuilder(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.appplatform.BuildServiceBuilderArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.appplatform.BuildServiceBuilderArgs.builder
    com.pulumi.azurenative.appplatform.BuildServiceBuilder(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Buildpack Binding Resource object
   * 
   * Uses Azure REST API version 2024-01-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-05-01-preview.
   * 
   * Other available API versions: 2023-05-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01, 2024-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native appplatform [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def BuildpackBinding(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.appplatform.BuildpackBindingArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.appplatform.BuildpackBindingArgs.builder
    com.pulumi.azurenative.appplatform.BuildpackBinding(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Certificate resource payload.
   * 
   * Uses Azure REST API version 2024-01-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-05-01-preview.
   * 
   * Other available API versions: 2023-05-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01, 2024-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native appplatform [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Certificate(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.appplatform.CertificateArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.appplatform.CertificateArgs.builder
    com.pulumi.azurenative.appplatform.Certificate(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Config Server resource
   * 
   * Uses Azure REST API version 2024-01-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-05-01-preview.
   * 
   * Other available API versions: 2023-05-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01, 2024-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native appplatform [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ConfigServer(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.appplatform.ConfigServerArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.appplatform.ConfigServerArgs.builder
    com.pulumi.azurenative.appplatform.ConfigServer(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Application Configuration Service resource
   * 
   * Uses Azure REST API version 2024-01-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-05-01-preview.
   * 
   * Other available API versions: 2023-05-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01, 2024-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native appplatform [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ConfigurationService(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.appplatform.ConfigurationServiceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.appplatform.ConfigurationServiceArgs.builder
    com.pulumi.azurenative.appplatform.ConfigurationService(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Container registry resource payload.
   * 
   * Uses Azure REST API version 2024-01-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-05-01-preview.
   * 
   * Other available API versions: 2023-05-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01, 2024-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native appplatform [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ContainerRegistry(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.appplatform.ContainerRegistryArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.appplatform.ContainerRegistryArgs.builder
    com.pulumi.azurenative.appplatform.ContainerRegistry(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Custom domain resource payload.
   * 
   * Uses Azure REST API version 2024-01-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-05-01-preview.
   * 
   * Other available API versions: 2023-05-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01, 2024-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native appplatform [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def CustomDomain(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.appplatform.CustomDomainArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.appplatform.CustomDomainArgs.builder
    com.pulumi.azurenative.appplatform.CustomDomain(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Customized accelerator resource
   * 
   * Uses Azure REST API version 2024-01-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-05-01-preview.
   * 
   * Other available API versions: 2023-05-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01, 2024-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native appplatform [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def CustomizedAccelerator(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.appplatform.CustomizedAcceleratorArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.appplatform.CustomizedAcceleratorArgs.builder
    com.pulumi.azurenative.appplatform.CustomizedAccelerator(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Deployment resource payload
   * 
   * Uses Azure REST API version 2024-01-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-05-01-preview.
   * 
   * Other available API versions: 2023-05-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01, 2024-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native appplatform [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Deployment(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.appplatform.DeploymentArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.appplatform.DeploymentArgs.builder
    com.pulumi.azurenative.appplatform.Deployment(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Dev Tool Portal resource
   * 
   * Uses Azure REST API version 2024-01-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-05-01-preview.
   * 
   * Other available API versions: 2023-05-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01, 2024-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native appplatform [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def DevToolPortal(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.appplatform.DevToolPortalArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.appplatform.DevToolPortalArgs.builder
    com.pulumi.azurenative.appplatform.DevToolPortal(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Spring Cloud Gateway resource
   * 
   * Uses Azure REST API version 2024-01-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-05-01-preview.
   * 
   * Other available API versions: 2023-05-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01, 2024-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native appplatform [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Gateway(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.appplatform.GatewayArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.appplatform.GatewayArgs.builder
    com.pulumi.azurenative.appplatform.Gateway(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Custom domain of the Spring Cloud Gateway
   * 
   * Uses Azure REST API version 2024-01-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-05-01-preview.
   * 
   * Other available API versions: 2023-05-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01, 2024-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native appplatform [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def GatewayCustomDomain(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.appplatform.GatewayCustomDomainArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.appplatform.GatewayCustomDomainArgs.builder
    com.pulumi.azurenative.appplatform.GatewayCustomDomain(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Spring Cloud Gateway route config resource
   * 
   * Uses Azure REST API version 2024-01-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-05-01-preview.
   * 
   * Other available API versions: 2023-05-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01, 2024-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native appplatform [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def GatewayRouteConfig(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.appplatform.GatewayRouteConfigArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.appplatform.GatewayRouteConfigArgs.builder
    com.pulumi.azurenative.appplatform.GatewayRouteConfig(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Job resource payload
   * 
   * Uses Azure REST API version 2024-05-01-preview. In version 2.x of the Azure Native provider, it used API version 2024-05-01-preview.
   */
  inline def Job(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.appplatform.JobArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.appplatform.JobArgs.builder
    com.pulumi.azurenative.appplatform.Job(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Monitoring Setting resource
   * 
   * Uses Azure REST API version 2024-01-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-05-01-preview.
   * 
   * Other available API versions: 2023-05-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01, 2024-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native appplatform [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def MonitoringSetting(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.appplatform.MonitoringSettingArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.appplatform.MonitoringSettingArgs.builder
    com.pulumi.azurenative.appplatform.MonitoringSetting(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Service resource
   * 
   * Uses Azure REST API version 2024-01-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-05-01-preview.
   * 
   * Other available API versions: 2023-05-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01, 2024-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native appplatform [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Service(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.appplatform.ServiceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.appplatform.ServiceArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.appplatform.Service(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Service Registry resource
   * 
   * Uses Azure REST API version 2024-01-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-05-01-preview.
   * 
   * Other available API versions: 2023-05-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01, 2024-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native appplatform [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ServiceRegistry(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.appplatform.ServiceRegistryArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.appplatform.ServiceRegistryArgs.builder
    com.pulumi.azurenative.appplatform.ServiceRegistry(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Storage resource payload.
   * 
   * Uses Azure REST API version 2024-01-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-05-01-preview.
   * 
   * Other available API versions: 2023-05-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01, 2024-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native appplatform [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Storage(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.appplatform.StorageArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.appplatform.StorageArgs.builder
    com.pulumi.azurenative.appplatform.Storage(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
