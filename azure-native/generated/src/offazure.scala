package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object offazure:
  /**
   * Site REST Resource.
   * 
   * Uses Azure REST API version 2020-07-07. In version 2.x of the Azure Native provider, it used API version 2020-07-07.
   */
  inline def HyperVSite(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.offazure.HyperVSiteArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.offazure.HyperVSiteArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.offazure.HyperVSite(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A cluster resource belonging to a site resource.
   * 
   * Uses Azure REST API version 2023-10-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-06-06.
   * 
   * Other available API versions: 2023-06-06, 2024-05-01-preview, 2024-07-01-preview, 2024-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native offazure [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def HypervClusterControllerCluster(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.offazure.HypervClusterControllerClusterArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.offazure.HypervClusterControllerClusterArgs.builder
    com.pulumi.azurenative.offazure.HypervClusterControllerCluster(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A host resource belonging to a site resource.
   * 
   * Uses Azure REST API version 2023-10-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-06-06.
   * 
   * Other available API versions: 2023-06-06, 2024-05-01-preview, 2024-07-01-preview, 2024-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native offazure [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def HypervHostController(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.offazure.HypervHostControllerArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.offazure.HypervHostControllerArgs.builder
    com.pulumi.azurenative.offazure.HypervHostController(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A HyperV SiteResource
   * 
   * Uses Azure REST API version 2023-10-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-06-06.
   * 
   * Other available API versions: 2023-06-06, 2024-05-01-preview, 2024-07-01-preview, 2024-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native offazure [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def HypervSitesController(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.offazure.HypervSitesControllerArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.offazure.HypervSitesControllerArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.offazure.HypervSitesController(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A ImportSite
   * 
   * Uses Azure REST API version 2023-10-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-06-06.
   * 
   * Other available API versions: 2023-06-06, 2024-05-01-preview, 2024-07-01-preview, 2024-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native offazure [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ImportSitesController(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.offazure.ImportSitesControllerArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.offazure.ImportSitesControllerArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.offazure.ImportSitesController(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A MasterSite
   * 
   * Uses Azure REST API version 2023-10-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-06-06.
   * 
   * Other available API versions: 2023-06-06, 2024-05-01-preview, 2024-07-01-preview, 2024-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native offazure [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def MasterSitesController(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.offazure.MasterSitesControllerArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.offazure.MasterSitesControllerArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.offazure.MasterSitesController(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object OffazureFunctions:
    /**
     * Site REST Resource.
     * 
     * Uses Azure REST API version 2020-07-07.
     */
    inline def getHyperVSite(args: Endofunction[com.pulumi.azurenative.offazure.inputs.GetHyperVSiteArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.offazure.outputs.GetHyperVSiteResult] =
      val argsBuilder = com.pulumi.azurenative.offazure.inputs.GetHyperVSiteArgs.builder
      com.pulumi.azurenative.offazure.OffazureFunctions.getHyperVSite(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Site REST Resource.
     * 
     * Uses Azure REST API version 2020-07-07.
     */
    inline def getHyperVSitePlain(args: Endofunction[com.pulumi.azurenative.offazure.inputs.GetHyperVSitePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.offazure.outputs.GetHyperVSiteResult] =
      val argsBuilder = com.pulumi.azurenative.offazure.inputs.GetHyperVSitePlainArgs.builder
      com.pulumi.azurenative.offazure.OffazureFunctions.getHyperVSitePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Method to get a Hyper-V cluster.
     * 
     * Uses Azure REST API version 2023-10-01-preview.
     * 
     * Other available API versions: 2023-06-06, 2024-05-01-preview, 2024-07-01-preview, 2024-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native offazure [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getHypervClusterControllerCluster(args: Endofunction[com.pulumi.azurenative.offazure.inputs.GetHypervClusterControllerClusterArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.offazure.outputs.GetHypervClusterControllerClusterResult] =
      val argsBuilder = com.pulumi.azurenative.offazure.inputs.GetHypervClusterControllerClusterArgs.builder
      com.pulumi.azurenative.offazure.OffazureFunctions.getHypervClusterControllerCluster(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Method to get a Hyper-V cluster.
     * 
     * Uses Azure REST API version 2023-10-01-preview.
     * 
     * Other available API versions: 2023-06-06, 2024-05-01-preview, 2024-07-01-preview, 2024-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native offazure [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getHypervClusterControllerClusterPlain(args: Endofunction[com.pulumi.azurenative.offazure.inputs.GetHypervClusterControllerClusterPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.offazure.outputs.GetHypervClusterControllerClusterResult] =
      val argsBuilder = com.pulumi.azurenative.offazure.inputs.GetHypervClusterControllerClusterPlainArgs.builder
      com.pulumi.azurenative.offazure.OffazureFunctions.getHypervClusterControllerClusterPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a HypervHost
     * 
     * Uses Azure REST API version 2023-10-01-preview.
     * 
     * Other available API versions: 2023-06-06, 2024-05-01-preview, 2024-07-01-preview, 2024-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native offazure [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getHypervHostController(args: Endofunction[com.pulumi.azurenative.offazure.inputs.GetHypervHostControllerArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.offazure.outputs.GetHypervHostControllerResult] =
      val argsBuilder = com.pulumi.azurenative.offazure.inputs.GetHypervHostControllerArgs.builder
      com.pulumi.azurenative.offazure.OffazureFunctions.getHypervHostController(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a HypervHost
     * 
     * Uses Azure REST API version 2023-10-01-preview.
     * 
     * Other available API versions: 2023-06-06, 2024-05-01-preview, 2024-07-01-preview, 2024-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native offazure [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getHypervHostControllerPlain(args: Endofunction[com.pulumi.azurenative.offazure.inputs.GetHypervHostControllerPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.offazure.outputs.GetHypervHostControllerResult] =
      val argsBuilder = com.pulumi.azurenative.offazure.inputs.GetHypervHostControllerPlainArgs.builder
      com.pulumi.azurenative.offazure.OffazureFunctions.getHypervHostControllerPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a HypervSite
     * 
     * Uses Azure REST API version 2023-10-01-preview.
     * 
     * Other available API versions: 2023-06-06, 2024-05-01-preview, 2024-07-01-preview, 2024-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native offazure [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getHypervSitesController(args: Endofunction[com.pulumi.azurenative.offazure.inputs.GetHypervSitesControllerArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.offazure.outputs.GetHypervSitesControllerResult] =
      val argsBuilder = com.pulumi.azurenative.offazure.inputs.GetHypervSitesControllerArgs.builder
      com.pulumi.azurenative.offazure.OffazureFunctions.getHypervSitesController(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a HypervSite
     * 
     * Uses Azure REST API version 2023-10-01-preview.
     * 
     * Other available API versions: 2023-06-06, 2024-05-01-preview, 2024-07-01-preview, 2024-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native offazure [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getHypervSitesControllerPlain(args: Endofunction[com.pulumi.azurenative.offazure.inputs.GetHypervSitesControllerPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.offazure.outputs.GetHypervSitesControllerResult] =
      val argsBuilder = com.pulumi.azurenative.offazure.inputs.GetHypervSitesControllerPlainArgs.builder
      com.pulumi.azurenative.offazure.OffazureFunctions.getHypervSitesControllerPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a ImportSite
     * 
     * Uses Azure REST API version 2023-10-01-preview.
     * 
     * Other available API versions: 2023-06-06, 2024-05-01-preview, 2024-07-01-preview, 2024-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native offazure [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getImportSitesController(args: Endofunction[com.pulumi.azurenative.offazure.inputs.GetImportSitesControllerArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.offazure.outputs.GetImportSitesControllerResult] =
      val argsBuilder = com.pulumi.azurenative.offazure.inputs.GetImportSitesControllerArgs.builder
      com.pulumi.azurenative.offazure.OffazureFunctions.getImportSitesController(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a ImportSite
     * 
     * Uses Azure REST API version 2023-10-01-preview.
     * 
     * Other available API versions: 2023-06-06, 2024-05-01-preview, 2024-07-01-preview, 2024-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native offazure [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getImportSitesControllerPlain(args: Endofunction[com.pulumi.azurenative.offazure.inputs.GetImportSitesControllerPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.offazure.outputs.GetImportSitesControllerResult] =
      val argsBuilder = com.pulumi.azurenative.offazure.inputs.GetImportSitesControllerPlainArgs.builder
      com.pulumi.azurenative.offazure.OffazureFunctions.getImportSitesControllerPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a MasterSite
     * 
     * Uses Azure REST API version 2023-10-01-preview.
     * 
     * Other available API versions: 2023-06-06, 2024-05-01-preview, 2024-07-01-preview, 2024-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native offazure [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getMasterSitesController(args: Endofunction[com.pulumi.azurenative.offazure.inputs.GetMasterSitesControllerArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.offazure.outputs.GetMasterSitesControllerResult] =
      val argsBuilder = com.pulumi.azurenative.offazure.inputs.GetMasterSitesControllerArgs.builder
      com.pulumi.azurenative.offazure.OffazureFunctions.getMasterSitesController(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a MasterSite
     * 
     * Uses Azure REST API version 2023-10-01-preview.
     * 
     * Other available API versions: 2023-06-06, 2024-05-01-preview, 2024-07-01-preview, 2024-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native offazure [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getMasterSitesControllerPlain(args: Endofunction[com.pulumi.azurenative.offazure.inputs.GetMasterSitesControllerPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.offazure.outputs.GetMasterSitesControllerResult] =
      val argsBuilder = com.pulumi.azurenative.offazure.inputs.GetMasterSitesControllerPlainArgs.builder
      com.pulumi.azurenative.offazure.OffazureFunctions.getMasterSitesControllerPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * REST model used to encapsulate the user visible state of a PrivateEndpoint.
     * 
     * Uses Azure REST API version 2020-07-07.
     */
    inline def getPrivateEndpointConnection(args: Endofunction[com.pulumi.azurenative.offazure.inputs.GetPrivateEndpointConnectionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.offazure.outputs.GetPrivateEndpointConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.offazure.inputs.GetPrivateEndpointConnectionArgs.builder
      com.pulumi.azurenative.offazure.OffazureFunctions.getPrivateEndpointConnection(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * REST model used to encapsulate the user visible state of a PrivateEndpoint.
     * 
     * Uses Azure REST API version 2020-07-07.
     */
    inline def getPrivateEndpointConnectionPlain(args: Endofunction[com.pulumi.azurenative.offazure.inputs.GetPrivateEndpointConnectionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.offazure.outputs.GetPrivateEndpointConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.offazure.inputs.GetPrivateEndpointConnectionPlainArgs.builder
      com.pulumi.azurenative.offazure.OffazureFunctions.getPrivateEndpointConnectionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the private link resource.
     * 
     * Uses Azure REST API version 2023-10-01-preview.
     * 
     * Other available API versions: 2023-06-06, 2024-05-01-preview, 2024-07-01-preview, 2024-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native offazure [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPrivateEndpointConnectionController(args: Endofunction[com.pulumi.azurenative.offazure.inputs.GetPrivateEndpointConnectionControllerArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.offazure.outputs.GetPrivateEndpointConnectionControllerResult] =
      val argsBuilder = com.pulumi.azurenative.offazure.inputs.GetPrivateEndpointConnectionControllerArgs.builder
      com.pulumi.azurenative.offazure.OffazureFunctions.getPrivateEndpointConnectionController(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the private link resource.
     * 
     * Uses Azure REST API version 2023-10-01-preview.
     * 
     * Other available API versions: 2023-06-06, 2024-05-01-preview, 2024-07-01-preview, 2024-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native offazure [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPrivateEndpointConnectionControllerPlain(args: Endofunction[com.pulumi.azurenative.offazure.inputs.GetPrivateEndpointConnectionControllerPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.offazure.outputs.GetPrivateEndpointConnectionControllerResult] =
      val argsBuilder = com.pulumi.azurenative.offazure.inputs.GetPrivateEndpointConnectionControllerPlainArgs.builder
      com.pulumi.azurenative.offazure.OffazureFunctions.getPrivateEndpointConnectionControllerPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a ServerSiteResource
     * 
     * Uses Azure REST API version 2023-10-01-preview.
     * 
     * Other available API versions: 2023-06-06, 2024-05-01-preview, 2024-07-01-preview, 2024-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native offazure [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getServerSitesController(args: Endofunction[com.pulumi.azurenative.offazure.inputs.GetServerSitesControllerArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.offazure.outputs.GetServerSitesControllerResult] =
      val argsBuilder = com.pulumi.azurenative.offazure.inputs.GetServerSitesControllerArgs.builder
      com.pulumi.azurenative.offazure.OffazureFunctions.getServerSitesController(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a ServerSiteResource
     * 
     * Uses Azure REST API version 2023-10-01-preview.
     * 
     * Other available API versions: 2023-06-06, 2024-05-01-preview, 2024-07-01-preview, 2024-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native offazure [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getServerSitesControllerPlain(args: Endofunction[com.pulumi.azurenative.offazure.inputs.GetServerSitesControllerPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.offazure.outputs.GetServerSitesControllerResult] =
      val argsBuilder = com.pulumi.azurenative.offazure.inputs.GetServerSitesControllerPlainArgs.builder
      com.pulumi.azurenative.offazure.OffazureFunctions.getServerSitesControllerPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Site REST Resource.
     * 
     * Uses Azure REST API version 2020-07-07.
     */
    inline def getSite(args: Endofunction[com.pulumi.azurenative.offazure.inputs.GetSiteArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.offazure.outputs.GetSiteResult] =
      val argsBuilder = com.pulumi.azurenative.offazure.inputs.GetSiteArgs.builder
      com.pulumi.azurenative.offazure.OffazureFunctions.getSite(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Site REST Resource.
     * 
     * Uses Azure REST API version 2020-07-07.
     */
    inline def getSitePlain(args: Endofunction[com.pulumi.azurenative.offazure.inputs.GetSitePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.offazure.outputs.GetSiteResult] =
      val argsBuilder = com.pulumi.azurenative.offazure.inputs.GetSitePlainArgs.builder
      com.pulumi.azurenative.offazure.OffazureFunctions.getSitePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a VmwareSite
     * 
     * Uses Azure REST API version 2023-10-01-preview.
     * 
     * Other available API versions: 2023-06-06, 2024-05-01-preview, 2024-07-01-preview, 2024-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native offazure [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSitesController(args: Endofunction[com.pulumi.azurenative.offazure.inputs.GetSitesControllerArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.offazure.outputs.GetSitesControllerResult] =
      val argsBuilder = com.pulumi.azurenative.offazure.inputs.GetSitesControllerArgs.builder
      com.pulumi.azurenative.offazure.OffazureFunctions.getSitesController(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a VmwareSite
     * 
     * Uses Azure REST API version 2023-10-01-preview.
     * 
     * Other available API versions: 2023-06-06, 2024-05-01-preview, 2024-07-01-preview, 2024-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native offazure [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSitesControllerPlain(args: Endofunction[com.pulumi.azurenative.offazure.inputs.GetSitesControllerPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.offazure.outputs.GetSitesControllerResult] =
      val argsBuilder = com.pulumi.azurenative.offazure.inputs.GetSitesControllerPlainArgs.builder
      com.pulumi.azurenative.offazure.OffazureFunctions.getSitesControllerPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a SqlDiscoverySiteDataSource
     * 
     * Uses Azure REST API version 2023-10-01-preview.
     * 
     * Other available API versions: 2023-06-06, 2024-05-01-preview, 2024-07-01-preview, 2024-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native offazure [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSqlDiscoverySiteDataSourceController(args: Endofunction[com.pulumi.azurenative.offazure.inputs.GetSqlDiscoverySiteDataSourceControllerArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.offazure.outputs.GetSqlDiscoverySiteDataSourceControllerResult] =
      val argsBuilder = com.pulumi.azurenative.offazure.inputs.GetSqlDiscoverySiteDataSourceControllerArgs.builder
      com.pulumi.azurenative.offazure.OffazureFunctions.getSqlDiscoverySiteDataSourceController(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a SqlDiscoverySiteDataSource
     * 
     * Uses Azure REST API version 2023-10-01-preview.
     * 
     * Other available API versions: 2023-06-06, 2024-05-01-preview, 2024-07-01-preview, 2024-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native offazure [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSqlDiscoverySiteDataSourceControllerPlain(args: Endofunction[com.pulumi.azurenative.offazure.inputs.GetSqlDiscoverySiteDataSourceControllerPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.offazure.outputs.GetSqlDiscoverySiteDataSourceControllerResult] =
      val argsBuilder = com.pulumi.azurenative.offazure.inputs.GetSqlDiscoverySiteDataSourceControllerPlainArgs.builder
      com.pulumi.azurenative.offazure.OffazureFunctions.getSqlDiscoverySiteDataSourceControllerPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Method to get a site.
     * 
     * Uses Azure REST API version 2023-10-01-preview.
     * 
     * Other available API versions: 2023-06-06, 2024-05-01-preview, 2024-07-01-preview, 2024-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native offazure [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSqlSitesController(args: Endofunction[com.pulumi.azurenative.offazure.inputs.GetSqlSitesControllerArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.offazure.outputs.GetSqlSitesControllerResult] =
      val argsBuilder = com.pulumi.azurenative.offazure.inputs.GetSqlSitesControllerArgs.builder
      com.pulumi.azurenative.offazure.OffazureFunctions.getSqlSitesController(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Method to get a site.
     * 
     * Uses Azure REST API version 2023-10-01-preview.
     * 
     * Other available API versions: 2023-06-06, 2024-05-01-preview, 2024-07-01-preview, 2024-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native offazure [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSqlSitesControllerPlain(args: Endofunction[com.pulumi.azurenative.offazure.inputs.GetSqlSitesControllerPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.offazure.outputs.GetSqlSitesControllerResult] =
      val argsBuilder = com.pulumi.azurenative.offazure.inputs.GetSqlSitesControllerPlainArgs.builder
      com.pulumi.azurenative.offazure.OffazureFunctions.getSqlSitesControllerPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a Vcenter
     * 
     * Uses Azure REST API version 2023-10-01-preview.
     * 
     * Other available API versions: 2023-06-06, 2024-05-01-preview, 2024-07-01-preview, 2024-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native offazure [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getVcenterController(args: Endofunction[com.pulumi.azurenative.offazure.inputs.GetVcenterControllerArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.offazure.outputs.GetVcenterControllerResult] =
      val argsBuilder = com.pulumi.azurenative.offazure.inputs.GetVcenterControllerArgs.builder
      com.pulumi.azurenative.offazure.OffazureFunctions.getVcenterController(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Vcenter
     * 
     * Uses Azure REST API version 2023-10-01-preview.
     * 
     * Other available API versions: 2023-06-06, 2024-05-01-preview, 2024-07-01-preview, 2024-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native offazure [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getVcenterControllerPlain(args: Endofunction[com.pulumi.azurenative.offazure.inputs.GetVcenterControllerPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.offazure.outputs.GetVcenterControllerResult] =
      val argsBuilder = com.pulumi.azurenative.offazure.inputs.GetVcenterControllerPlainArgs.builder
      com.pulumi.azurenative.offazure.OffazureFunctions.getVcenterControllerPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Method to get a Web app data source in site.
     * 
     * Uses Azure REST API version 2023-10-01-preview.
     * 
     * Other available API versions: 2023-06-06, 2024-05-01-preview, 2024-07-01-preview, 2024-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native offazure [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWebAppDiscoverySiteDataSourcesController(args: Endofunction[com.pulumi.azurenative.offazure.inputs.GetWebAppDiscoverySiteDataSourcesControllerArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.offazure.outputs.GetWebAppDiscoverySiteDataSourcesControllerResult] =
      val argsBuilder = com.pulumi.azurenative.offazure.inputs.GetWebAppDiscoverySiteDataSourcesControllerArgs.builder
      com.pulumi.azurenative.offazure.OffazureFunctions.getWebAppDiscoverySiteDataSourcesController(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Method to get a Web app data source in site.
     * 
     * Uses Azure REST API version 2023-10-01-preview.
     * 
     * Other available API versions: 2023-06-06, 2024-05-01-preview, 2024-07-01-preview, 2024-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native offazure [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWebAppDiscoverySiteDataSourcesControllerPlain(args: Endofunction[com.pulumi.azurenative.offazure.inputs.GetWebAppDiscoverySiteDataSourcesControllerPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.offazure.outputs.GetWebAppDiscoverySiteDataSourcesControllerResult] =
      val argsBuilder = com.pulumi.azurenative.offazure.inputs.GetWebAppDiscoverySiteDataSourcesControllerPlainArgs.builder
      com.pulumi.azurenative.offazure.OffazureFunctions.getWebAppDiscoverySiteDataSourcesControllerPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Method to get a site.
     * 
     * Uses Azure REST API version 2023-10-01-preview.
     * 
     * Other available API versions: 2023-06-06, 2024-05-01-preview, 2024-07-01-preview, 2024-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native offazure [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWebAppSitesController(args: Endofunction[com.pulumi.azurenative.offazure.inputs.GetWebAppSitesControllerArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.offazure.outputs.GetWebAppSitesControllerResult] =
      val argsBuilder = com.pulumi.azurenative.offazure.inputs.GetWebAppSitesControllerArgs.builder
      com.pulumi.azurenative.offazure.OffazureFunctions.getWebAppSitesController(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Method to get a site.
     * 
     * Uses Azure REST API version 2023-10-01-preview.
     * 
     * Other available API versions: 2023-06-06, 2024-05-01-preview, 2024-07-01-preview, 2024-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native offazure [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWebAppSitesControllerPlain(args: Endofunction[com.pulumi.azurenative.offazure.inputs.GetWebAppSitesControllerPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.offazure.outputs.GetWebAppSitesControllerResult] =
      val argsBuilder = com.pulumi.azurenative.offazure.inputs.GetWebAppSitesControllerPlainArgs.builder
      com.pulumi.azurenative.offazure.OffazureFunctions.getWebAppSitesControllerPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Method to get site health summary.
     * 
     * Uses Azure REST API version 2023-10-01-preview.
     * 
     * Other available API versions: 2023-06-06, 2024-05-01-preview, 2024-07-01-preview, 2024-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native offazure [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listHypervSitesControllerHealthSummary(args: Endofunction[com.pulumi.azurenative.offazure.inputs.ListHypervSitesControllerHealthSummaryArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.offazure.outputs.ListHypervSitesControllerHealthSummaryResult] =
      val argsBuilder = com.pulumi.azurenative.offazure.inputs.ListHypervSitesControllerHealthSummaryArgs.builder
      com.pulumi.azurenative.offazure.OffazureFunctions.listHypervSitesControllerHealthSummary(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Method to get site health summary.
     * 
     * Uses Azure REST API version 2023-10-01-preview.
     * 
     * Other available API versions: 2023-06-06, 2024-05-01-preview, 2024-07-01-preview, 2024-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native offazure [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listHypervSitesControllerHealthSummaryPlain(args: Endofunction[com.pulumi.azurenative.offazure.inputs.ListHypervSitesControllerHealthSummaryPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.offazure.outputs.ListHypervSitesControllerHealthSummaryResult] =
      val argsBuilder = com.pulumi.azurenative.offazure.inputs.ListHypervSitesControllerHealthSummaryPlainArgs.builder
      com.pulumi.azurenative.offazure.OffazureFunctions.listHypervSitesControllerHealthSummaryPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Method to get site health summary.
     * 
     * Uses Azure REST API version 2023-10-01-preview.
     * 
     * Other available API versions: 2023-06-06, 2024-05-01-preview, 2024-07-01-preview, 2024-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native offazure [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listServerSitesControllerHealthSummary(args: Endofunction[com.pulumi.azurenative.offazure.inputs.ListServerSitesControllerHealthSummaryArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.offazure.outputs.ListServerSitesControllerHealthSummaryResult] =
      val argsBuilder = com.pulumi.azurenative.offazure.inputs.ListServerSitesControllerHealthSummaryArgs.builder
      com.pulumi.azurenative.offazure.OffazureFunctions.listServerSitesControllerHealthSummary(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Method to get site health summary.
     * 
     * Uses Azure REST API version 2023-10-01-preview.
     * 
     * Other available API versions: 2023-06-06, 2024-05-01-preview, 2024-07-01-preview, 2024-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native offazure [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listServerSitesControllerHealthSummaryPlain(args: Endofunction[com.pulumi.azurenative.offazure.inputs.ListServerSitesControllerHealthSummaryPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.offazure.outputs.ListServerSitesControllerHealthSummaryResult] =
      val argsBuilder = com.pulumi.azurenative.offazure.inputs.ListServerSitesControllerHealthSummaryPlainArgs.builder
      com.pulumi.azurenative.offazure.OffazureFunctions.listServerSitesControllerHealthSummaryPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Method to get site health summary.
     * 
     * Uses Azure REST API version 2023-10-01-preview.
     * 
     * Other available API versions: 2023-06-06, 2024-05-01-preview, 2024-07-01-preview, 2024-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native offazure [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listSitesControllerHealthSummary(args: Endofunction[com.pulumi.azurenative.offazure.inputs.ListSitesControllerHealthSummaryArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.offazure.outputs.ListSitesControllerHealthSummaryResult] =
      val argsBuilder = com.pulumi.azurenative.offazure.inputs.ListSitesControllerHealthSummaryArgs.builder
      com.pulumi.azurenative.offazure.OffazureFunctions.listSitesControllerHealthSummary(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Method to get site health summary.
     * 
     * Uses Azure REST API version 2023-10-01-preview.
     * 
     * Other available API versions: 2023-06-06, 2024-05-01-preview, 2024-07-01-preview, 2024-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native offazure [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listSitesControllerHealthSummaryPlain(args: Endofunction[com.pulumi.azurenative.offazure.inputs.ListSitesControllerHealthSummaryPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.offazure.outputs.ListSitesControllerHealthSummaryResult] =
      val argsBuilder = com.pulumi.azurenative.offazure.inputs.ListSitesControllerHealthSummaryPlainArgs.builder
      com.pulumi.azurenative.offazure.OffazureFunctions.listSitesControllerHealthSummaryPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * REST model used to encapsulate the user visible state of a PrivateEndpoint.
   * 
   * Uses Azure REST API version 2020-07-07. In version 2.x of the Azure Native provider, it used API version 2020-07-07.
   */
  inline def PrivateEndpointConnection(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.offazure.PrivateEndpointConnectionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.offazure.PrivateEndpointConnectionArgs.builder
    com.pulumi.azurenative.offazure.PrivateEndpointConnection(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * REST model used to encapsulate Private Link properties for tracked resources.
   * 
   * Uses Azure REST API version 2023-10-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-06-06.
   * 
   * Other available API versions: 2023-06-06, 2024-05-01-preview, 2024-07-01-preview, 2024-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native offazure [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def PrivateEndpointConnectionController(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.offazure.PrivateEndpointConnectionControllerArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.offazure.PrivateEndpointConnectionControllerArgs.builder
    com.pulumi.azurenative.offazure.PrivateEndpointConnectionController(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A ServerSiteResource
   * 
   * Uses Azure REST API version 2023-10-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-06-06.
   * 
   * Other available API versions: 2023-06-06, 2024-05-01-preview, 2024-07-01-preview, 2024-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native offazure [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ServerSitesController(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.offazure.ServerSitesControllerArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.offazure.ServerSitesControllerArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.offazure.ServerSitesController(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Site REST Resource.
   * 
   * Uses Azure REST API version 2020-07-07. In version 2.x of the Azure Native provider, it used API version 2020-07-07.
   */
  inline def Site(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.offazure.SiteArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.offazure.SiteArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.offazure.Site(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A VmwareSite
   * 
   * Uses Azure REST API version 2023-10-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-06-06.
   * 
   * Other available API versions: 2023-06-06, 2024-05-01-preview, 2024-07-01-preview, 2024-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native offazure [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def SitesController(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.offazure.SitesControllerArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.offazure.SitesControllerArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.offazure.SitesController(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A SQL discovery site data source resource.
   * 
   * Uses Azure REST API version 2023-10-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-06-06.
   * 
   * Other available API versions: 2023-06-06, 2024-05-01-preview, 2024-07-01-preview, 2024-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native offazure [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def SqlDiscoverySiteDataSourceController(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.offazure.SqlDiscoverySiteDataSourceControllerArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.offazure.SqlDiscoverySiteDataSourceControllerArgs.builder
    com.pulumi.azurenative.offazure.SqlDiscoverySiteDataSourceController(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * SQL site web model.
   * 
   * Uses Azure REST API version 2023-10-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-06-06.
   * 
   * Other available API versions: 2023-06-06, 2024-05-01-preview, 2024-07-01-preview, 2024-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native offazure [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def SqlSitesController(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.offazure.SqlSitesControllerArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.offazure.SqlSitesControllerArgs.builder
    com.pulumi.azurenative.offazure.SqlSitesController(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A vcenter resource belonging to a site resource.
   * 
   * Uses Azure REST API version 2023-10-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-06-06.
   * 
   * Other available API versions: 2023-06-06, 2024-05-01-preview, 2024-07-01-preview, 2024-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native offazure [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def VcenterController(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.offazure.VcenterControllerArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.offazure.VcenterControllerArgs.builder
    com.pulumi.azurenative.offazure.VcenterController(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Web app data source web model.
   * 
   * Uses Azure REST API version 2023-10-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-06-06.
   * 
   * Other available API versions: 2023-06-06, 2024-05-01-preview, 2024-07-01-preview, 2024-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native offazure [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def WebAppDiscoverySiteDataSourcesController(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.offazure.WebAppDiscoverySiteDataSourcesControllerArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.offazure.WebAppDiscoverySiteDataSourcesControllerArgs.builder
    com.pulumi.azurenative.offazure.WebAppDiscoverySiteDataSourcesController(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * WebApp site web model.
   * 
   * Uses Azure REST API version 2023-10-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-06-06.
   * 
   * Other available API versions: 2023-06-06, 2024-05-01-preview, 2024-07-01-preview, 2024-12-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native offazure [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def WebAppSitesController(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.offazure.WebAppSitesControllerArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.offazure.WebAppSitesControllerArgs.builder
    com.pulumi.azurenative.offazure.WebAppSitesController(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
