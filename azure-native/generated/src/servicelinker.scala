package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object servicelinker:
  /**
   * Linker of source and target resource
   * 
   * Uses Azure REST API version 2024-04-01. In version 2.x of the Azure Native provider, it used API version 2022-11-01-preview.
   * 
   * Other available API versions: 2022-11-01-preview, 2023-04-01-preview, 2024-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native servicelinker [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Connector(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.servicelinker.ConnectorArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.servicelinker.ConnectorArgs.builder
    com.pulumi.azurenative.servicelinker.Connector(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * a dryrun job resource
   * 
   * Uses Azure REST API version 2024-04-01. In version 2.x of the Azure Native provider, it used API version 2022-11-01-preview.
   * 
   * Other available API versions: 2022-11-01-preview, 2023-04-01-preview, 2024-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native servicelinker [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ConnectorDryrun(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.servicelinker.ConnectorDryrunArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.servicelinker.ConnectorDryrunArgs.builder
    com.pulumi.azurenative.servicelinker.ConnectorDryrun(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Linker of source and target resource
   * 
   * Uses Azure REST API version 2024-04-01. In version 2.x of the Azure Native provider, it used API version 2022-11-01-preview.
   * 
   * Other available API versions: 2022-11-01-preview, 2023-04-01-preview, 2024-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native servicelinker [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Linker(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.servicelinker.LinkerArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.servicelinker.LinkerArgs.builder
    com.pulumi.azurenative.servicelinker.Linker(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * a dryrun job resource
   * 
   * Uses Azure REST API version 2024-04-01. In version 2.x of the Azure Native provider, it used API version 2022-11-01-preview.
   * 
   * Other available API versions: 2022-11-01-preview, 2023-04-01-preview, 2024-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native servicelinker [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def LinkerDryrun(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.servicelinker.LinkerDryrunArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.servicelinker.LinkerDryrunArgs.builder
    com.pulumi.azurenative.servicelinker.LinkerDryrun(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object ServicelinkerFunctions:
    /**
     * Returns Connector resource for a given name.
     * 
     * Uses Azure REST API version 2024-04-01.
     * 
     * Other available API versions: 2022-11-01-preview, 2023-04-01-preview, 2024-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native servicelinker [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getConnector(args: Endofunction[com.pulumi.azurenative.servicelinker.inputs.GetConnectorArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.servicelinker.outputs.GetConnectorResult] =
      val argsBuilder = com.pulumi.azurenative.servicelinker.inputs.GetConnectorArgs.builder
      com.pulumi.azurenative.servicelinker.ServicelinkerFunctions.getConnector(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns Connector resource for a given name.
     * 
     * Uses Azure REST API version 2024-04-01.
     * 
     * Other available API versions: 2022-11-01-preview, 2023-04-01-preview, 2024-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native servicelinker [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getConnectorPlain(args: Endofunction[com.pulumi.azurenative.servicelinker.inputs.GetConnectorPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.servicelinker.outputs.GetConnectorResult] =
      val argsBuilder = com.pulumi.azurenative.servicelinker.inputs.GetConnectorPlainArgs.builder
      com.pulumi.azurenative.servicelinker.ServicelinkerFunctions.getConnectorPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * get a dryrun job
     * 
     * Uses Azure REST API version 2024-04-01.
     * 
     * Other available API versions: 2022-11-01-preview, 2023-04-01-preview, 2024-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native servicelinker [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getConnectorDryrun(args: Endofunction[com.pulumi.azurenative.servicelinker.inputs.GetConnectorDryrunArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.servicelinker.outputs.GetConnectorDryrunResult] =
      val argsBuilder = com.pulumi.azurenative.servicelinker.inputs.GetConnectorDryrunArgs.builder
      com.pulumi.azurenative.servicelinker.ServicelinkerFunctions.getConnectorDryrun(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * get a dryrun job
     * 
     * Uses Azure REST API version 2024-04-01.
     * 
     * Other available API versions: 2022-11-01-preview, 2023-04-01-preview, 2024-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native servicelinker [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getConnectorDryrunPlain(args: Endofunction[com.pulumi.azurenative.servicelinker.inputs.GetConnectorDryrunPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.servicelinker.outputs.GetConnectorDryrunResult] =
      val argsBuilder = com.pulumi.azurenative.servicelinker.inputs.GetConnectorDryrunPlainArgs.builder
      com.pulumi.azurenative.servicelinker.ServicelinkerFunctions.getConnectorDryrunPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Returns Linker resource for a given name.
     * 
     * Uses Azure REST API version 2024-04-01.
     * 
     * Other available API versions: 2022-11-01-preview, 2023-04-01-preview, 2024-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native servicelinker [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getLinker(args: Endofunction[com.pulumi.azurenative.servicelinker.inputs.GetLinkerArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.servicelinker.outputs.GetLinkerResult] =
      val argsBuilder = com.pulumi.azurenative.servicelinker.inputs.GetLinkerArgs.builder
      com.pulumi.azurenative.servicelinker.ServicelinkerFunctions.getLinker(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns Linker resource for a given name.
     * 
     * Uses Azure REST API version 2024-04-01.
     * 
     * Other available API versions: 2022-11-01-preview, 2023-04-01-preview, 2024-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native servicelinker [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getLinkerPlain(args: Endofunction[com.pulumi.azurenative.servicelinker.inputs.GetLinkerPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.servicelinker.outputs.GetLinkerResult] =
      val argsBuilder = com.pulumi.azurenative.servicelinker.inputs.GetLinkerPlainArgs.builder
      com.pulumi.azurenative.servicelinker.ServicelinkerFunctions.getLinkerPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * get a dryrun job
     * 
     * Uses Azure REST API version 2024-04-01.
     * 
     * Other available API versions: 2022-11-01-preview, 2023-04-01-preview, 2024-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native servicelinker [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getLinkerDryrun(args: Endofunction[com.pulumi.azurenative.servicelinker.inputs.GetLinkerDryrunArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.servicelinker.outputs.GetLinkerDryrunResult] =
      val argsBuilder = com.pulumi.azurenative.servicelinker.inputs.GetLinkerDryrunArgs.builder
      com.pulumi.azurenative.servicelinker.ServicelinkerFunctions.getLinkerDryrun(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * get a dryrun job
     * 
     * Uses Azure REST API version 2024-04-01.
     * 
     * Other available API versions: 2022-11-01-preview, 2023-04-01-preview, 2024-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native servicelinker [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getLinkerDryrunPlain(args: Endofunction[com.pulumi.azurenative.servicelinker.inputs.GetLinkerDryrunPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.servicelinker.outputs.GetLinkerDryrunResult] =
      val argsBuilder = com.pulumi.azurenative.servicelinker.inputs.GetLinkerDryrunPlainArgs.builder
      com.pulumi.azurenative.servicelinker.ServicelinkerFunctions.getLinkerDryrunPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * list source configurations for a Linker.
     * 
     * Uses Azure REST API version 2024-04-01.
     * 
     * Other available API versions: 2022-11-01-preview, 2023-04-01-preview, 2024-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native servicelinker [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listLinkerConfigurations(args: Endofunction[com.pulumi.azurenative.servicelinker.inputs.ListLinkerConfigurationsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.servicelinker.outputs.ListLinkerConfigurationsResult] =
      val argsBuilder = com.pulumi.azurenative.servicelinker.inputs.ListLinkerConfigurationsArgs.builder
      com.pulumi.azurenative.servicelinker.ServicelinkerFunctions.listLinkerConfigurations(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * list source configurations for a Linker.
     * 
     * Uses Azure REST API version 2024-04-01.
     * 
     * Other available API versions: 2022-11-01-preview, 2023-04-01-preview, 2024-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native servicelinker [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listLinkerConfigurationsPlain(args: Endofunction[com.pulumi.azurenative.servicelinker.inputs.ListLinkerConfigurationsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.servicelinker.outputs.ListLinkerConfigurationsResult] =
      val argsBuilder = com.pulumi.azurenative.servicelinker.inputs.ListLinkerConfigurationsPlainArgs.builder
      com.pulumi.azurenative.servicelinker.ServicelinkerFunctions.listLinkerConfigurationsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)
