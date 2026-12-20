package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object servicefabric:
  /**
   * The managed cluster resource
   * 
   * Uses Azure REST API version 2024-04-01. In version 2.x of the Azure Native provider, it used API version 2023-03-01-preview.
   * 
   * Other available API versions: 2023-03-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01-preview, 2024-02-01-preview, 2024-06-01-preview, 2024-09-01-preview, 2024-11-01-preview, 2025-03-01-preview, 2025-06-01-preview, 2025-10-01-preview, 2026-02-01, 2026-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native servicefabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ManagedCluster(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.servicefabric.ManagedClusterArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.servicefabric.ManagedClusterArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.servicefabric.ManagedCluster(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The application resource.
   * 
   * Uses Azure REST API version 2024-04-01. In version 2.x of the Azure Native provider, it used API version 2023-03-01-preview.
   * 
   * Other available API versions: 2023-03-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01-preview, 2024-02-01-preview, 2024-06-01-preview, 2024-09-01-preview, 2024-11-01-preview, 2025-03-01-preview, 2025-06-01-preview, 2025-10-01-preview, 2026-02-01, 2026-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native servicefabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ManagedClusterApplication(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.servicefabric.ManagedClusterApplicationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.servicefabric.ManagedClusterApplicationArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.servicefabric.ManagedClusterApplication(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The application type name resource
   * 
   * Uses Azure REST API version 2024-04-01. In version 2.x of the Azure Native provider, it used API version 2023-03-01-preview.
   * 
   * Other available API versions: 2023-03-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01-preview, 2024-02-01-preview, 2024-06-01-preview, 2024-09-01-preview, 2024-11-01-preview, 2025-03-01-preview, 2025-06-01-preview, 2025-10-01-preview, 2026-02-01, 2026-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native servicefabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ManagedClusterApplicationType(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.servicefabric.ManagedClusterApplicationTypeArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.servicefabric.ManagedClusterApplicationTypeArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.servicefabric.ManagedClusterApplicationType(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * An application type version resource for the specified application type name resource.
   * 
   * Uses Azure REST API version 2024-04-01. In version 2.x of the Azure Native provider, it used API version 2023-03-01-preview.
   * 
   * Other available API versions: 2023-03-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01-preview, 2024-02-01-preview, 2024-06-01-preview, 2024-09-01-preview, 2024-11-01-preview, 2025-03-01-preview, 2025-06-01-preview, 2025-10-01-preview, 2026-02-01, 2026-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native servicefabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ManagedClusterApplicationTypeVersion(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.servicefabric.ManagedClusterApplicationTypeVersionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.servicefabric.ManagedClusterApplicationTypeVersionArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.servicefabric.ManagedClusterApplicationTypeVersion(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The service resource.
   * 
   * Uses Azure REST API version 2024-04-01. In version 2.x of the Azure Native provider, it used API version 2023-03-01-preview.
   * 
   * Other available API versions: 2023-03-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01-preview, 2024-02-01-preview, 2024-06-01-preview, 2024-09-01-preview, 2024-11-01-preview, 2025-03-01-preview, 2025-06-01-preview, 2025-10-01-preview, 2026-02-01, 2026-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native servicefabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ManagedClusterService(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.servicefabric.ManagedClusterServiceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.servicefabric.ManagedClusterServiceArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.servicefabric.ManagedClusterService(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Describes a node type in the cluster, each node type represents sub set of nodes in the cluster.
   * 
   * Uses Azure REST API version 2024-04-01. In version 2.x of the Azure Native provider, it used API version 2023-03-01-preview.
   * 
   * Other available API versions: 2023-03-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01-preview, 2024-02-01-preview, 2024-06-01-preview, 2024-09-01-preview, 2024-11-01-preview, 2025-03-01-preview, 2025-06-01-preview, 2025-10-01-preview, 2026-02-01, 2026-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native servicefabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def NodeType(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.servicefabric.NodeTypeArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.servicefabric.NodeTypeArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.servicefabric.NodeType(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object ServicefabricFunctions:
    /**
     * Action to get Az Resiliency Status of all the Base resources constituting Service Fabric Managed Clusters.
     * 
     * Uses Azure REST API version 2024-04-01.
     * 
     * Other available API versions: 2023-03-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01-preview, 2024-02-01-preview, 2024-06-01-preview, 2024-09-01-preview, 2024-11-01-preview, 2025-03-01-preview, 2025-06-01-preview, 2025-10-01-preview, 2026-02-01, 2026-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native servicefabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getManagedAzResiliencyStatus(args: Endofunction[com.pulumi.azurenative.servicefabric.inputs.GetManagedAzResiliencyStatusArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.servicefabric.outputs.GetManagedAzResiliencyStatusResult] =
      val argsBuilder = com.pulumi.azurenative.servicefabric.inputs.GetManagedAzResiliencyStatusArgs.builder
      com.pulumi.azurenative.servicefabric.ServicefabricFunctions.getManagedAzResiliencyStatus(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Action to get Az Resiliency Status of all the Base resources constituting Service Fabric Managed Clusters.
     * 
     * Uses Azure REST API version 2024-04-01.
     * 
     * Other available API versions: 2023-03-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01-preview, 2024-02-01-preview, 2024-06-01-preview, 2024-09-01-preview, 2024-11-01-preview, 2025-03-01-preview, 2025-06-01-preview, 2025-10-01-preview, 2026-02-01, 2026-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native servicefabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getManagedAzResiliencyStatusPlain(args: Endofunction[com.pulumi.azurenative.servicefabric.inputs.GetManagedAzResiliencyStatusPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.servicefabric.outputs.GetManagedAzResiliencyStatusResult] =
      val argsBuilder = com.pulumi.azurenative.servicefabric.inputs.GetManagedAzResiliencyStatusPlainArgs.builder
      com.pulumi.azurenative.servicefabric.ServicefabricFunctions.getManagedAzResiliencyStatusPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a Service Fabric managed cluster resource created or in the process of being created in the specified resource group.
     * 
     * Uses Azure REST API version 2024-04-01.
     * 
     * Other available API versions: 2023-03-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01-preview, 2024-02-01-preview, 2024-06-01-preview, 2024-09-01-preview, 2024-11-01-preview, 2025-03-01-preview, 2025-06-01-preview, 2025-10-01-preview, 2026-02-01, 2026-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native servicefabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getManagedCluster(args: Endofunction[com.pulumi.azurenative.servicefabric.inputs.GetManagedClusterArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.servicefabric.outputs.GetManagedClusterResult] =
      val argsBuilder = com.pulumi.azurenative.servicefabric.inputs.GetManagedClusterArgs.builder
      com.pulumi.azurenative.servicefabric.ServicefabricFunctions.getManagedCluster(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Service Fabric managed cluster resource created or in the process of being created in the specified resource group.
     * 
     * Uses Azure REST API version 2024-04-01.
     * 
     * Other available API versions: 2023-03-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01-preview, 2024-02-01-preview, 2024-06-01-preview, 2024-09-01-preview, 2024-11-01-preview, 2025-03-01-preview, 2025-06-01-preview, 2025-10-01-preview, 2026-02-01, 2026-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native servicefabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getManagedClusterPlain(args: Endofunction[com.pulumi.azurenative.servicefabric.inputs.GetManagedClusterPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.servicefabric.outputs.GetManagedClusterResult] =
      val argsBuilder = com.pulumi.azurenative.servicefabric.inputs.GetManagedClusterPlainArgs.builder
      com.pulumi.azurenative.servicefabric.ServicefabricFunctions.getManagedClusterPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a Service Fabric managed application resource created or in the process of being created in the Service Fabric cluster resource.
     * 
     * Uses Azure REST API version 2024-04-01.
     * 
     * Other available API versions: 2023-03-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01-preview, 2024-02-01-preview, 2024-06-01-preview, 2024-09-01-preview, 2024-11-01-preview, 2025-03-01-preview, 2025-06-01-preview, 2025-10-01-preview, 2026-02-01, 2026-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native servicefabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getManagedClusterApplication(args: Endofunction[com.pulumi.azurenative.servicefabric.inputs.GetManagedClusterApplicationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.servicefabric.outputs.GetManagedClusterApplicationResult] =
      val argsBuilder = com.pulumi.azurenative.servicefabric.inputs.GetManagedClusterApplicationArgs.builder
      com.pulumi.azurenative.servicefabric.ServicefabricFunctions.getManagedClusterApplication(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Service Fabric managed application resource created or in the process of being created in the Service Fabric cluster resource.
     * 
     * Uses Azure REST API version 2024-04-01.
     * 
     * Other available API versions: 2023-03-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01-preview, 2024-02-01-preview, 2024-06-01-preview, 2024-09-01-preview, 2024-11-01-preview, 2025-03-01-preview, 2025-06-01-preview, 2025-10-01-preview, 2026-02-01, 2026-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native servicefabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getManagedClusterApplicationPlain(args: Endofunction[com.pulumi.azurenative.servicefabric.inputs.GetManagedClusterApplicationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.servicefabric.outputs.GetManagedClusterApplicationResult] =
      val argsBuilder = com.pulumi.azurenative.servicefabric.inputs.GetManagedClusterApplicationPlainArgs.builder
      com.pulumi.azurenative.servicefabric.ServicefabricFunctions.getManagedClusterApplicationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a Service Fabric application type name resource created or in the process of being created in the Service Fabric managed cluster resource.
     * 
     * Uses Azure REST API version 2024-04-01.
     * 
     * Other available API versions: 2023-03-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01-preview, 2024-02-01-preview, 2024-06-01-preview, 2024-09-01-preview, 2024-11-01-preview, 2025-03-01-preview, 2025-06-01-preview, 2025-10-01-preview, 2026-02-01, 2026-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native servicefabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getManagedClusterApplicationType(args: Endofunction[com.pulumi.azurenative.servicefabric.inputs.GetManagedClusterApplicationTypeArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.servicefabric.outputs.GetManagedClusterApplicationTypeResult] =
      val argsBuilder = com.pulumi.azurenative.servicefabric.inputs.GetManagedClusterApplicationTypeArgs.builder
      com.pulumi.azurenative.servicefabric.ServicefabricFunctions.getManagedClusterApplicationType(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Service Fabric application type name resource created or in the process of being created in the Service Fabric managed cluster resource.
     * 
     * Uses Azure REST API version 2024-04-01.
     * 
     * Other available API versions: 2023-03-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01-preview, 2024-02-01-preview, 2024-06-01-preview, 2024-09-01-preview, 2024-11-01-preview, 2025-03-01-preview, 2025-06-01-preview, 2025-10-01-preview, 2026-02-01, 2026-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native servicefabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getManagedClusterApplicationTypePlain(args: Endofunction[com.pulumi.azurenative.servicefabric.inputs.GetManagedClusterApplicationTypePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.servicefabric.outputs.GetManagedClusterApplicationTypeResult] =
      val argsBuilder = com.pulumi.azurenative.servicefabric.inputs.GetManagedClusterApplicationTypePlainArgs.builder
      com.pulumi.azurenative.servicefabric.ServicefabricFunctions.getManagedClusterApplicationTypePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a Service Fabric managed application type version resource created or in the process of being created in the Service Fabric managed application type name resource.
     * 
     * Uses Azure REST API version 2024-04-01.
     * 
     * Other available API versions: 2023-03-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01-preview, 2024-02-01-preview, 2024-06-01-preview, 2024-09-01-preview, 2024-11-01-preview, 2025-03-01-preview, 2025-06-01-preview, 2025-10-01-preview, 2026-02-01, 2026-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native servicefabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getManagedClusterApplicationTypeVersion(args: Endofunction[com.pulumi.azurenative.servicefabric.inputs.GetManagedClusterApplicationTypeVersionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.servicefabric.outputs.GetManagedClusterApplicationTypeVersionResult] =
      val argsBuilder = com.pulumi.azurenative.servicefabric.inputs.GetManagedClusterApplicationTypeVersionArgs.builder
      com.pulumi.azurenative.servicefabric.ServicefabricFunctions.getManagedClusterApplicationTypeVersion(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Service Fabric managed application type version resource created or in the process of being created in the Service Fabric managed application type name resource.
     * 
     * Uses Azure REST API version 2024-04-01.
     * 
     * Other available API versions: 2023-03-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01-preview, 2024-02-01-preview, 2024-06-01-preview, 2024-09-01-preview, 2024-11-01-preview, 2025-03-01-preview, 2025-06-01-preview, 2025-10-01-preview, 2026-02-01, 2026-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native servicefabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getManagedClusterApplicationTypeVersionPlain(args: Endofunction[com.pulumi.azurenative.servicefabric.inputs.GetManagedClusterApplicationTypeVersionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.servicefabric.outputs.GetManagedClusterApplicationTypeVersionResult] =
      val argsBuilder = com.pulumi.azurenative.servicefabric.inputs.GetManagedClusterApplicationTypeVersionPlainArgs.builder
      com.pulumi.azurenative.servicefabric.ServicefabricFunctions.getManagedClusterApplicationTypeVersionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a fault simulation by the simulationId.
     * 
     * Uses Azure REST API version 2024-11-01-preview.
     * 
     * Other available API versions: 2025-03-01-preview, 2025-06-01-preview, 2025-10-01-preview, 2026-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native servicefabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getManagedClusterFaultSimulation(args: Endofunction[com.pulumi.azurenative.servicefabric.inputs.GetManagedClusterFaultSimulationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.servicefabric.outputs.GetManagedClusterFaultSimulationResult] =
      val argsBuilder = com.pulumi.azurenative.servicefabric.inputs.GetManagedClusterFaultSimulationArgs.builder
      com.pulumi.azurenative.servicefabric.ServicefabricFunctions.getManagedClusterFaultSimulation(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a fault simulation by the simulationId.
     * 
     * Uses Azure REST API version 2024-11-01-preview.
     * 
     * Other available API versions: 2025-03-01-preview, 2025-06-01-preview, 2025-10-01-preview, 2026-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native servicefabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getManagedClusterFaultSimulationPlain(args: Endofunction[com.pulumi.azurenative.servicefabric.inputs.GetManagedClusterFaultSimulationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.servicefabric.outputs.GetManagedClusterFaultSimulationResult] =
      val argsBuilder = com.pulumi.azurenative.servicefabric.inputs.GetManagedClusterFaultSimulationPlainArgs.builder
      com.pulumi.azurenative.servicefabric.ServicefabricFunctions.getManagedClusterFaultSimulationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a Service Fabric service resource created or in the process of being created in the Service Fabric managed application resource.
     * 
     * Uses Azure REST API version 2024-04-01.
     * 
     * Other available API versions: 2023-03-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01-preview, 2024-02-01-preview, 2024-06-01-preview, 2024-09-01-preview, 2024-11-01-preview, 2025-03-01-preview, 2025-06-01-preview, 2025-10-01-preview, 2026-02-01, 2026-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native servicefabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getManagedClusterService(args: Endofunction[com.pulumi.azurenative.servicefabric.inputs.GetManagedClusterServiceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.servicefabric.outputs.GetManagedClusterServiceResult] =
      val argsBuilder = com.pulumi.azurenative.servicefabric.inputs.GetManagedClusterServiceArgs.builder
      com.pulumi.azurenative.servicefabric.ServicefabricFunctions.getManagedClusterService(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Service Fabric service resource created or in the process of being created in the Service Fabric managed application resource.
     * 
     * Uses Azure REST API version 2024-04-01.
     * 
     * Other available API versions: 2023-03-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01-preview, 2024-02-01-preview, 2024-06-01-preview, 2024-09-01-preview, 2024-11-01-preview, 2025-03-01-preview, 2025-06-01-preview, 2025-10-01-preview, 2026-02-01, 2026-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native servicefabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getManagedClusterServicePlain(args: Endofunction[com.pulumi.azurenative.servicefabric.inputs.GetManagedClusterServicePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.servicefabric.outputs.GetManagedClusterServiceResult] =
      val argsBuilder = com.pulumi.azurenative.servicefabric.inputs.GetManagedClusterServicePlainArgs.builder
      com.pulumi.azurenative.servicefabric.ServicefabricFunctions.getManagedClusterServicePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Action to get Maintenance Window Status of the Service Fabric Managed Clusters.
     * 
     * Uses Azure REST API version 2024-04-01.
     * 
     * Other available API versions: 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01-preview, 2024-02-01-preview, 2024-06-01-preview, 2024-09-01-preview, 2024-11-01-preview, 2025-03-01-preview, 2025-06-01-preview, 2025-10-01-preview, 2026-02-01, 2026-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native servicefabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getManagedMaintenanceWindowStatus(args: Endofunction[com.pulumi.azurenative.servicefabric.inputs.GetManagedMaintenanceWindowStatusArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.servicefabric.outputs.GetManagedMaintenanceWindowStatusResult] =
      val argsBuilder = com.pulumi.azurenative.servicefabric.inputs.GetManagedMaintenanceWindowStatusArgs.builder
      com.pulumi.azurenative.servicefabric.ServicefabricFunctions.getManagedMaintenanceWindowStatus(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Action to get Maintenance Window Status of the Service Fabric Managed Clusters.
     * 
     * Uses Azure REST API version 2024-04-01.
     * 
     * Other available API versions: 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01-preview, 2024-02-01-preview, 2024-06-01-preview, 2024-09-01-preview, 2024-11-01-preview, 2025-03-01-preview, 2025-06-01-preview, 2025-10-01-preview, 2026-02-01, 2026-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native servicefabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getManagedMaintenanceWindowStatusPlain(args: Endofunction[com.pulumi.azurenative.servicefabric.inputs.GetManagedMaintenanceWindowStatusPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.servicefabric.outputs.GetManagedMaintenanceWindowStatusResult] =
      val argsBuilder = com.pulumi.azurenative.servicefabric.inputs.GetManagedMaintenanceWindowStatusPlainArgs.builder
      com.pulumi.azurenative.servicefabric.ServicefabricFunctions.getManagedMaintenanceWindowStatusPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a Service Fabric node type of a given managed cluster.
     * 
     * Uses Azure REST API version 2024-04-01.
     * 
     * Other available API versions: 2023-03-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01-preview, 2024-02-01-preview, 2024-06-01-preview, 2024-09-01-preview, 2024-11-01-preview, 2025-03-01-preview, 2025-06-01-preview, 2025-10-01-preview, 2026-02-01, 2026-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native servicefabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNodeType(args: Endofunction[com.pulumi.azurenative.servicefabric.inputs.GetNodeTypeArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.servicefabric.outputs.GetNodeTypeResult] =
      val argsBuilder = com.pulumi.azurenative.servicefabric.inputs.GetNodeTypeArgs.builder
      com.pulumi.azurenative.servicefabric.ServicefabricFunctions.getNodeType(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Service Fabric node type of a given managed cluster.
     * 
     * Uses Azure REST API version 2024-04-01.
     * 
     * Other available API versions: 2023-03-01-preview, 2023-07-01-preview, 2023-09-01-preview, 2023-11-01-preview, 2023-12-01-preview, 2024-02-01-preview, 2024-06-01-preview, 2024-09-01-preview, 2024-11-01-preview, 2025-03-01-preview, 2025-06-01-preview, 2025-10-01-preview, 2026-02-01, 2026-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native servicefabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNodeTypePlain(args: Endofunction[com.pulumi.azurenative.servicefabric.inputs.GetNodeTypePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.servicefabric.outputs.GetNodeTypeResult] =
      val argsBuilder = com.pulumi.azurenative.servicefabric.inputs.GetNodeTypePlainArgs.builder
      com.pulumi.azurenative.servicefabric.ServicefabricFunctions.getNodeTypePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a fault simulation by the simulationId.
     * 
     * Uses Azure REST API version 2024-11-01-preview.
     * 
     * Other available API versions: 2025-03-01-preview, 2025-06-01-preview, 2025-10-01-preview, 2026-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native servicefabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNodeTypeFaultSimulation(args: Endofunction[com.pulumi.azurenative.servicefabric.inputs.GetNodeTypeFaultSimulationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.servicefabric.outputs.GetNodeTypeFaultSimulationResult] =
      val argsBuilder = com.pulumi.azurenative.servicefabric.inputs.GetNodeTypeFaultSimulationArgs.builder
      com.pulumi.azurenative.servicefabric.ServicefabricFunctions.getNodeTypeFaultSimulation(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a fault simulation by the simulationId.
     * 
     * Uses Azure REST API version 2024-11-01-preview.
     * 
     * Other available API versions: 2025-03-01-preview, 2025-06-01-preview, 2025-10-01-preview, 2026-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native servicefabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getNodeTypeFaultSimulationPlain(args: Endofunction[com.pulumi.azurenative.servicefabric.inputs.GetNodeTypeFaultSimulationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.servicefabric.outputs.GetNodeTypeFaultSimulationResult] =
      val argsBuilder = com.pulumi.azurenative.servicefabric.inputs.GetNodeTypeFaultSimulationPlainArgs.builder
      com.pulumi.azurenative.servicefabric.ServicefabricFunctions.getNodeTypeFaultSimulationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the list of recent fault simulations for the cluster.
     * 
     * Uses Azure REST API version 2024-11-01-preview.
     * 
     * Other available API versions: 2025-03-01-preview, 2025-06-01-preview, 2025-10-01-preview, 2026-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native servicefabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listManagedClusterFaultSimulation(args: Endofunction[com.pulumi.azurenative.servicefabric.inputs.ListManagedClusterFaultSimulationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.servicefabric.outputs.ListManagedClusterFaultSimulationResult] =
      val argsBuilder = com.pulumi.azurenative.servicefabric.inputs.ListManagedClusterFaultSimulationArgs.builder
      com.pulumi.azurenative.servicefabric.ServicefabricFunctions.listManagedClusterFaultSimulation(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the list of recent fault simulations for the cluster.
     * 
     * Uses Azure REST API version 2024-11-01-preview.
     * 
     * Other available API versions: 2025-03-01-preview, 2025-06-01-preview, 2025-10-01-preview, 2026-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native servicefabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listManagedClusterFaultSimulationPlain(args: Endofunction[com.pulumi.azurenative.servicefabric.inputs.ListManagedClusterFaultSimulationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.servicefabric.outputs.ListManagedClusterFaultSimulationResult] =
      val argsBuilder = com.pulumi.azurenative.servicefabric.inputs.ListManagedClusterFaultSimulationPlainArgs.builder
      com.pulumi.azurenative.servicefabric.ServicefabricFunctions.listManagedClusterFaultSimulationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the list of recent fault simulations for the node type.
     * 
     * Uses Azure REST API version 2024-11-01-preview.
     * 
     * Other available API versions: 2025-03-01-preview, 2025-06-01-preview, 2025-10-01-preview, 2026-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native servicefabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listNodeTypeFaultSimulation(args: Endofunction[com.pulumi.azurenative.servicefabric.inputs.ListNodeTypeFaultSimulationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.servicefabric.outputs.ListNodeTypeFaultSimulationResult] =
      val argsBuilder = com.pulumi.azurenative.servicefabric.inputs.ListNodeTypeFaultSimulationArgs.builder
      com.pulumi.azurenative.servicefabric.ServicefabricFunctions.listNodeTypeFaultSimulation(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the list of recent fault simulations for the node type.
     * 
     * Uses Azure REST API version 2024-11-01-preview.
     * 
     * Other available API versions: 2025-03-01-preview, 2025-06-01-preview, 2025-10-01-preview, 2026-05-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native servicefabric [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listNodeTypeFaultSimulationPlain(args: Endofunction[com.pulumi.azurenative.servicefabric.inputs.ListNodeTypeFaultSimulationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.servicefabric.outputs.ListNodeTypeFaultSimulationResult] =
      val argsBuilder = com.pulumi.azurenative.servicefabric.inputs.ListNodeTypeFaultSimulationPlainArgs.builder
      com.pulumi.azurenative.servicefabric.ServicefabricFunctions.listNodeTypeFaultSimulationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)
