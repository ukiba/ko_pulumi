package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object migrate:
  /**
   * ARM model of AKS Assessment.
   * 
   * Uses Azure REST API version 2024-01-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-04-01-preview.
   * 
   * Other available API versions: 2023-04-01-preview, 2023-05-01-preview, 2023-09-09-preview, 2024-01-15, 2024-03-03-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native migrate [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def AksAssessmentOperation(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.migrate.AksAssessmentOperationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.migrate.AksAssessmentOperationArgs.builder
    com.pulumi.azurenative.migrate.AksAssessmentOperation(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * An assessment created for a group in the Migration project.
   * 
   * Uses Azure REST API version 2019-10-01. In version 2.x of the Azure Native provider, it used API version 2019-10-01.
   */
  inline def Assessment(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.migrate.AssessmentArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.migrate.AssessmentArgs.builder
    com.pulumi.azurenative.migrate.Assessment(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * An Assessment project site resource.
   * 
   * Uses Azure REST API version 2024-01-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-03-15.
   * 
   * Other available API versions: 2023-03-15, 2023-04-01-preview, 2023-05-01-preview, 2023-09-09-preview, 2024-01-15, 2024-03-03-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native migrate [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def AssessmentProjectsOperation(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.migrate.AssessmentProjectsOperationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.migrate.AssessmentProjectsOperationArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.migrate.AssessmentProjectsOperation(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Machine assessment resource.
   * 
   * Uses Azure REST API version 2024-01-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-04-01-preview.
   * 
   * Other available API versions: 2023-03-15, 2023-04-01-preview, 2023-05-01-preview, 2023-09-09-preview, 2024-01-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native migrate [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def AssessmentsOperation(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.migrate.AssessmentsOperationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.migrate.AssessmentsOperationArgs.builder
    com.pulumi.azurenative.migrate.AssessmentsOperation(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * AVS assessment resource.
   * 
   * Uses Azure REST API version 2024-01-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-03-15.
   * 
   * Other available API versions: 2023-03-15, 2023-04-01-preview, 2023-05-01-preview, 2023-09-09-preview, 2024-01-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native migrate [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def AvsAssessmentsOperation(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.migrate.AvsAssessmentsOperationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.migrate.AvsAssessmentsOperationArgs.builder
    com.pulumi.azurenative.migrate.AvsAssessmentsOperation(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * AVS assessment V2 resource.
   * 
   * Uses Azure REST API version 2024-03-03-preview.
   */
  inline def AvsAssessmentsV2Operation(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.migrate.AvsAssessmentsV2OperationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.migrate.AvsAssessmentsV2OperationArgs.builder
    com.pulumi.azurenative.migrate.AvsAssessmentsV2Operation(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Business case resource.
   * 
   * Uses Azure REST API version 2024-01-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-04-01-preview.
   * 
   * Other available API versions: 2023-04-01-preview, 2023-05-01-preview, 2023-09-09-preview, 2024-03-03-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native migrate [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def BusinessCaseOperation(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.migrate.BusinessCaseOperationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.migrate.BusinessCaseOperationArgs.builder
    com.pulumi.azurenative.migrate.BusinessCaseOperation(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Compound assessment resource.
   * 
   * Uses Azure REST API version 2024-03-03-preview.
   */
  inline def CompoundAssessmentOperation(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.migrate.CompoundAssessmentOperationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.migrate.CompoundAssessmentOperationArgs.builder
    com.pulumi.azurenative.migrate.CompoundAssessmentOperation(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A group created in a Migration project.
   * 
   * Uses Azure REST API version 2019-10-01. In version 2.x of the Azure Native provider, it used API version 2019-10-01.
   */
  inline def Group(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.migrate.GroupArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.migrate.GroupArgs.builder
    com.pulumi.azurenative.migrate.Group(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Group resource.
   * 
   * Uses Azure REST API version 2024-01-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-03-15.
   * 
   * Other available API versions: 2023-03-15, 2023-04-01-preview, 2023-05-01-preview, 2023-09-09-preview, 2024-01-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native migrate [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def GroupsOperation(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.migrate.GroupsOperationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.migrate.GroupsOperationArgs.builder
    com.pulumi.azurenative.migrate.GroupsOperation(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Heterogeneous assessment resource.
   * 
   * Uses Azure REST API version 2024-03-03-preview.
   */
  inline def HeterogeneousAssessmentOperation(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.migrate.HeterogeneousAssessmentOperationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.migrate.HeterogeneousAssessmentOperationArgs.builder
    com.pulumi.azurenative.migrate.HeterogeneousAssessmentOperation(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /** Uses Azure REST API version 2019-10-01. In version 2.x of the Azure Native provider, it used API version 2019-10-01. */
  inline def HyperVCollector(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.migrate.HyperVCollectorArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.migrate.HyperVCollectorArgs.builder
    com.pulumi.azurenative.migrate.HyperVCollector(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Hyper-V collector resource.
   * 
   * Uses Azure REST API version 2024-01-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-03-15.
   * 
   * Other available API versions: 2023-03-15, 2023-04-01-preview, 2023-05-01-preview, 2023-09-09-preview, 2024-01-15, 2024-03-03-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native migrate [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def HypervCollectorsOperation(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.migrate.HypervCollectorsOperationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.migrate.HypervCollectorsOperationArgs.builder
    com.pulumi.azurenative.migrate.HypervCollectorsOperation(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /** Uses Azure REST API version 2019-10-01. In version 2.x of the Azure Native provider, it used API version 2019-10-01. */
  inline def ImportCollector(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.migrate.ImportCollectorArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.migrate.ImportCollectorArgs.builder
    com.pulumi.azurenative.migrate.ImportCollector(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Import collector resource.
   * 
   * Uses Azure REST API version 2024-01-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-03-15.
   * 
   * Other available API versions: 2023-03-15, 2023-04-01-preview, 2023-05-01-preview, 2023-09-09-preview, 2024-01-15, 2024-03-03-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native migrate [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ImportCollectorsOperation(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.migrate.ImportCollectorsOperationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.migrate.ImportCollectorsOperationArgs.builder
    com.pulumi.azurenative.migrate.ImportCollectorsOperation(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Import SQL Collector REST resource.
   * 
   * Uses Azure REST API version 2024-03-03-preview.
   */
  inline def ImportSqlCollectorOperation(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.migrate.ImportSqlCollectorOperationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.migrate.ImportSqlCollectorOperationArgs.builder
    com.pulumi.azurenative.migrate.ImportSqlCollectorOperation(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Machine assessment V2 resource.
   * 
   * Uses Azure REST API version 2024-03-03-preview.
   */
  inline def MachineAssessmentsV2Operation(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.migrate.MachineAssessmentsV2OperationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.migrate.MachineAssessmentsV2OperationArgs.builder
    com.pulumi.azurenative.migrate.MachineAssessmentsV2Operation(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * MigrateAgent model.
   * 
   * Uses Azure REST API version 2022-05-01-preview. In version 2.x of the Azure Native provider, it used API version 2022-05-01-preview.
   */
  inline def MigrateAgent(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.migrate.MigrateAgentArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.migrate.MigrateAgentArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.migrate.MigrateAgent(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object MigrateFunctions:
    /**
     * Get a AKSAssessment
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-04-01-preview, 2023-05-01-preview, 2023-09-09-preview, 2024-01-15, 2024-03-03-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native migrate [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAksAssessmentOperation(args: Endofunction[com.pulumi.azurenative.migrate.inputs.GetAksAssessmentOperationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.migrate.outputs.GetAksAssessmentOperationResult] =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.GetAksAssessmentOperationArgs.builder
      com.pulumi.azurenative.migrate.MigrateFunctions.getAksAssessmentOperation(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a AKSAssessment
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-04-01-preview, 2023-05-01-preview, 2023-09-09-preview, 2024-01-15, 2024-03-03-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native migrate [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAksAssessmentOperationPlain(args: Endofunction[com.pulumi.azurenative.migrate.inputs.GetAksAssessmentOperationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.migrate.outputs.GetAksAssessmentOperationResult] =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.GetAksAssessmentOperationPlainArgs.builder
      com.pulumi.azurenative.migrate.MigrateFunctions.getAksAssessmentOperationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get an existing assessment with the specified name. Returns a json object of type &#39;assessment&#39; as specified in Models section.
     * 
     * Uses Azure REST API version 2019-10-01.
     */
    inline def getAssessment(args: Endofunction[com.pulumi.azurenative.migrate.inputs.GetAssessmentArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.migrate.outputs.GetAssessmentResult] =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.GetAssessmentArgs.builder
      com.pulumi.azurenative.migrate.MigrateFunctions.getAssessment(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get an existing assessment with the specified name. Returns a json object of type &#39;assessment&#39; as specified in Models section.
     * 
     * Uses Azure REST API version 2019-10-01.
     */
    inline def getAssessmentPlain(args: Endofunction[com.pulumi.azurenative.migrate.inputs.GetAssessmentPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.migrate.outputs.GetAssessmentResult] =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.GetAssessmentPlainArgs.builder
      com.pulumi.azurenative.migrate.MigrateFunctions.getAssessmentPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a AssessmentProject
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-03-15, 2023-04-01-preview, 2023-05-01-preview, 2023-09-09-preview, 2024-01-15, 2024-03-03-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native migrate [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAssessmentProjectsOperation(args: Endofunction[com.pulumi.azurenative.migrate.inputs.GetAssessmentProjectsOperationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.migrate.outputs.GetAssessmentProjectsOperationResult] =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.GetAssessmentProjectsOperationArgs.builder
      com.pulumi.azurenative.migrate.MigrateFunctions.getAssessmentProjectsOperation(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a AssessmentProject
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-03-15, 2023-04-01-preview, 2023-05-01-preview, 2023-09-09-preview, 2024-01-15, 2024-03-03-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native migrate [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAssessmentProjectsOperationPlain(args: Endofunction[com.pulumi.azurenative.migrate.inputs.GetAssessmentProjectsOperationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.migrate.outputs.GetAssessmentProjectsOperationResult] =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.GetAssessmentProjectsOperationPlainArgs.builder
      com.pulumi.azurenative.migrate.MigrateFunctions.getAssessmentProjectsOperationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a Assessment
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-03-15, 2023-04-01-preview, 2023-05-01-preview, 2023-09-09-preview, 2024-01-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native migrate [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAssessmentsOperation(args: Endofunction[com.pulumi.azurenative.migrate.inputs.GetAssessmentsOperationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.migrate.outputs.GetAssessmentsOperationResult] =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.GetAssessmentsOperationArgs.builder
      com.pulumi.azurenative.migrate.MigrateFunctions.getAssessmentsOperation(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Assessment
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-03-15, 2023-04-01-preview, 2023-05-01-preview, 2023-09-09-preview, 2024-01-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native migrate [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAssessmentsOperationPlain(args: Endofunction[com.pulumi.azurenative.migrate.inputs.GetAssessmentsOperationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.migrate.outputs.GetAssessmentsOperationResult] =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.GetAssessmentsOperationPlainArgs.builder
      com.pulumi.azurenative.migrate.MigrateFunctions.getAssessmentsOperationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a AvsAssessment
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-03-15, 2023-04-01-preview, 2023-05-01-preview, 2023-09-09-preview, 2024-01-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native migrate [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAvsAssessmentsOperation(args: Endofunction[com.pulumi.azurenative.migrate.inputs.GetAvsAssessmentsOperationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.migrate.outputs.GetAvsAssessmentsOperationResult] =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.GetAvsAssessmentsOperationArgs.builder
      com.pulumi.azurenative.migrate.MigrateFunctions.getAvsAssessmentsOperation(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a AvsAssessment
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-03-15, 2023-04-01-preview, 2023-05-01-preview, 2023-09-09-preview, 2024-01-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native migrate [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAvsAssessmentsOperationPlain(args: Endofunction[com.pulumi.azurenative.migrate.inputs.GetAvsAssessmentsOperationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.migrate.outputs.GetAvsAssessmentsOperationResult] =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.GetAvsAssessmentsOperationPlainArgs.builder
      com.pulumi.azurenative.migrate.MigrateFunctions.getAvsAssessmentsOperationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a AvsAssessmentV2
     * 
     * Uses Azure REST API version 2024-03-03-preview.
     */
    inline def getAvsAssessmentsV2Operation(args: Endofunction[com.pulumi.azurenative.migrate.inputs.GetAvsAssessmentsV2OperationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.migrate.outputs.GetAvsAssessmentsV2OperationResult] =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.GetAvsAssessmentsV2OperationArgs.builder
      com.pulumi.azurenative.migrate.MigrateFunctions.getAvsAssessmentsV2Operation(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a AvsAssessmentV2
     * 
     * Uses Azure REST API version 2024-03-03-preview.
     */
    inline def getAvsAssessmentsV2OperationPlain(args: Endofunction[com.pulumi.azurenative.migrate.inputs.GetAvsAssessmentsV2OperationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.migrate.outputs.GetAvsAssessmentsV2OperationResult] =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.GetAvsAssessmentsV2OperationPlainArgs.builder
      com.pulumi.azurenative.migrate.MigrateFunctions.getAvsAssessmentsV2OperationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a BusinessCase
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-04-01-preview, 2023-05-01-preview, 2023-09-09-preview, 2024-03-03-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native migrate [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getBusinessCaseOperation(args: Endofunction[com.pulumi.azurenative.migrate.inputs.GetBusinessCaseOperationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.migrate.outputs.GetBusinessCaseOperationResult] =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.GetBusinessCaseOperationArgs.builder
      com.pulumi.azurenative.migrate.MigrateFunctions.getBusinessCaseOperation(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a BusinessCase
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-04-01-preview, 2023-05-01-preview, 2023-09-09-preview, 2024-03-03-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native migrate [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getBusinessCaseOperationPlain(args: Endofunction[com.pulumi.azurenative.migrate.inputs.GetBusinessCaseOperationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.migrate.outputs.GetBusinessCaseOperationResult] =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.GetBusinessCaseOperationPlainArgs.builder
      com.pulumi.azurenative.migrate.MigrateFunctions.getBusinessCaseOperationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the URL for downloading the business case in a report format.
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-04-01-preview, 2023-05-01-preview, 2023-09-09-preview, 2024-03-03-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native migrate [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getBusinessCaseOperationReportDownloadUrl(args: Endofunction[com.pulumi.azurenative.migrate.inputs.GetBusinessCaseOperationReportDownloadUrlArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.migrate.outputs.GetBusinessCaseOperationReportDownloadUrlResult] =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.GetBusinessCaseOperationReportDownloadUrlArgs.builder
      com.pulumi.azurenative.migrate.MigrateFunctions.getBusinessCaseOperationReportDownloadUrl(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the URL for downloading the business case in a report format.
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-04-01-preview, 2023-05-01-preview, 2023-09-09-preview, 2024-03-03-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native migrate [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getBusinessCaseOperationReportDownloadUrlPlain(args: Endofunction[com.pulumi.azurenative.migrate.inputs.GetBusinessCaseOperationReportDownloadUrlPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.migrate.outputs.GetBusinessCaseOperationReportDownloadUrlResult] =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.GetBusinessCaseOperationReportDownloadUrlPlainArgs.builder
      com.pulumi.azurenative.migrate.MigrateFunctions.getBusinessCaseOperationReportDownloadUrlPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a CompoundAssessment
     * 
     * Uses Azure REST API version 2024-03-03-preview.
     */
    inline def getCompoundAssessmentOperation(args: Endofunction[com.pulumi.azurenative.migrate.inputs.GetCompoundAssessmentOperationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.migrate.outputs.GetCompoundAssessmentOperationResult] =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.GetCompoundAssessmentOperationArgs.builder
      com.pulumi.azurenative.migrate.MigrateFunctions.getCompoundAssessmentOperation(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a CompoundAssessment
     * 
     * Uses Azure REST API version 2024-03-03-preview.
     */
    inline def getCompoundAssessmentOperationPlain(args: Endofunction[com.pulumi.azurenative.migrate.inputs.GetCompoundAssessmentOperationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.migrate.outputs.GetCompoundAssessmentOperationResult] =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.GetCompoundAssessmentOperationPlainArgs.builder
      com.pulumi.azurenative.migrate.MigrateFunctions.getCompoundAssessmentOperationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get information related to a specific group in the project. Returns a json object of type &#39;group&#39; as specified in the models section.
     * 
     * Uses Azure REST API version 2019-10-01.
     */
    inline def getGroup(args: Endofunction[com.pulumi.azurenative.migrate.inputs.GetGroupArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.migrate.outputs.GetGroupResult] =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.GetGroupArgs.builder
      com.pulumi.azurenative.migrate.MigrateFunctions.getGroup(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get information related to a specific group in the project. Returns a json object of type &#39;group&#39; as specified in the models section.
     * 
     * Uses Azure REST API version 2019-10-01.
     */
    inline def getGroupPlain(args: Endofunction[com.pulumi.azurenative.migrate.inputs.GetGroupPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.migrate.outputs.GetGroupResult] =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.GetGroupPlainArgs.builder
      com.pulumi.azurenative.migrate.MigrateFunctions.getGroupPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a Group
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-03-15, 2023-04-01-preview, 2023-05-01-preview, 2023-09-09-preview, 2024-01-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native migrate [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getGroupsOperation(args: Endofunction[com.pulumi.azurenative.migrate.inputs.GetGroupsOperationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.migrate.outputs.GetGroupsOperationResult] =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.GetGroupsOperationArgs.builder
      com.pulumi.azurenative.migrate.MigrateFunctions.getGroupsOperation(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Group
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-03-15, 2023-04-01-preview, 2023-05-01-preview, 2023-09-09-preview, 2024-01-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native migrate [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getGroupsOperationPlain(args: Endofunction[com.pulumi.azurenative.migrate.inputs.GetGroupsOperationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.migrate.outputs.GetGroupsOperationResult] =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.GetGroupsOperationPlainArgs.builder
      com.pulumi.azurenative.migrate.MigrateFunctions.getGroupsOperationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a HeterogeneousAssessment
     * 
     * Uses Azure REST API version 2024-03-03-preview.
     */
    inline def getHeterogeneousAssessmentOperation(args: Endofunction[com.pulumi.azurenative.migrate.inputs.GetHeterogeneousAssessmentOperationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.migrate.outputs.GetHeterogeneousAssessmentOperationResult] =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.GetHeterogeneousAssessmentOperationArgs.builder
      com.pulumi.azurenative.migrate.MigrateFunctions.getHeterogeneousAssessmentOperation(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a HeterogeneousAssessment
     * 
     * Uses Azure REST API version 2024-03-03-preview.
     */
    inline def getHeterogeneousAssessmentOperationPlain(args: Endofunction[com.pulumi.azurenative.migrate.inputs.GetHeterogeneousAssessmentOperationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.migrate.outputs.GetHeterogeneousAssessmentOperationResult] =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.GetHeterogeneousAssessmentOperationPlainArgs.builder
      com.pulumi.azurenative.migrate.MigrateFunctions.getHeterogeneousAssessmentOperationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a Hyper-V collector.
     * 
     * Uses Azure REST API version 2019-10-01.
     */
    inline def getHyperVCollector(args: Endofunction[com.pulumi.azurenative.migrate.inputs.GetHyperVCollectorArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.migrate.outputs.GetHyperVCollectorResult] =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.GetHyperVCollectorArgs.builder
      com.pulumi.azurenative.migrate.MigrateFunctions.getHyperVCollector(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Hyper-V collector.
     * 
     * Uses Azure REST API version 2019-10-01.
     */
    inline def getHyperVCollectorPlain(args: Endofunction[com.pulumi.azurenative.migrate.inputs.GetHyperVCollectorPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.migrate.outputs.GetHyperVCollectorResult] =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.GetHyperVCollectorPlainArgs.builder
      com.pulumi.azurenative.migrate.MigrateFunctions.getHyperVCollectorPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a HypervCollector
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-03-15, 2023-04-01-preview, 2023-05-01-preview, 2023-09-09-preview, 2024-01-15, 2024-03-03-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native migrate [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getHypervCollectorsOperation(args: Endofunction[com.pulumi.azurenative.migrate.inputs.GetHypervCollectorsOperationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.migrate.outputs.GetHypervCollectorsOperationResult] =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.GetHypervCollectorsOperationArgs.builder
      com.pulumi.azurenative.migrate.MigrateFunctions.getHypervCollectorsOperation(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a HypervCollector
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-03-15, 2023-04-01-preview, 2023-05-01-preview, 2023-09-09-preview, 2024-01-15, 2024-03-03-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native migrate [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getHypervCollectorsOperationPlain(args: Endofunction[com.pulumi.azurenative.migrate.inputs.GetHypervCollectorsOperationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.migrate.outputs.GetHypervCollectorsOperationResult] =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.GetHypervCollectorsOperationPlainArgs.builder
      com.pulumi.azurenative.migrate.MigrateFunctions.getHypervCollectorsOperationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a Import collector.
     * 
     * Uses Azure REST API version 2019-10-01.
     */
    inline def getImportCollector(args: Endofunction[com.pulumi.azurenative.migrate.inputs.GetImportCollectorArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.migrate.outputs.GetImportCollectorResult] =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.GetImportCollectorArgs.builder
      com.pulumi.azurenative.migrate.MigrateFunctions.getImportCollector(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Import collector.
     * 
     * Uses Azure REST API version 2019-10-01.
     */
    inline def getImportCollectorPlain(args: Endofunction[com.pulumi.azurenative.migrate.inputs.GetImportCollectorPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.migrate.outputs.GetImportCollectorResult] =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.GetImportCollectorPlainArgs.builder
      com.pulumi.azurenative.migrate.MigrateFunctions.getImportCollectorPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a ImportCollector
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-03-15, 2023-04-01-preview, 2023-05-01-preview, 2023-09-09-preview, 2024-01-15, 2024-03-03-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native migrate [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getImportCollectorsOperation(args: Endofunction[com.pulumi.azurenative.migrate.inputs.GetImportCollectorsOperationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.migrate.outputs.GetImportCollectorsOperationResult] =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.GetImportCollectorsOperationArgs.builder
      com.pulumi.azurenative.migrate.MigrateFunctions.getImportCollectorsOperation(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a ImportCollector
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-03-15, 2023-04-01-preview, 2023-05-01-preview, 2023-09-09-preview, 2024-01-15, 2024-03-03-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native migrate [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getImportCollectorsOperationPlain(args: Endofunction[com.pulumi.azurenative.migrate.inputs.GetImportCollectorsOperationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.migrate.outputs.GetImportCollectorsOperationResult] =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.GetImportCollectorsOperationPlainArgs.builder
      com.pulumi.azurenative.migrate.MigrateFunctions.getImportCollectorsOperationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a ImportSqlCollector
     * 
     * Uses Azure REST API version 2024-03-03-preview.
     */
    inline def getImportSqlCollectorOperation(args: Endofunction[com.pulumi.azurenative.migrate.inputs.GetImportSqlCollectorOperationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.migrate.outputs.GetImportSqlCollectorOperationResult] =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.GetImportSqlCollectorOperationArgs.builder
      com.pulumi.azurenative.migrate.MigrateFunctions.getImportSqlCollectorOperation(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a ImportSqlCollector
     * 
     * Uses Azure REST API version 2024-03-03-preview.
     */
    inline def getImportSqlCollectorOperationPlain(args: Endofunction[com.pulumi.azurenative.migrate.inputs.GetImportSqlCollectorOperationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.migrate.outputs.GetImportSqlCollectorOperationResult] =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.GetImportSqlCollectorOperationPlainArgs.builder
      com.pulumi.azurenative.migrate.MigrateFunctions.getImportSqlCollectorOperationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a MachineAssessmentV2
     * 
     * Uses Azure REST API version 2024-03-03-preview.
     */
    inline def getMachineAssessmentsV2Operation(args: Endofunction[com.pulumi.azurenative.migrate.inputs.GetMachineAssessmentsV2OperationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.migrate.outputs.GetMachineAssessmentsV2OperationResult] =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.GetMachineAssessmentsV2OperationArgs.builder
      com.pulumi.azurenative.migrate.MigrateFunctions.getMachineAssessmentsV2Operation(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a MachineAssessmentV2
     * 
     * Uses Azure REST API version 2024-03-03-preview.
     */
    inline def getMachineAssessmentsV2OperationPlain(args: Endofunction[com.pulumi.azurenative.migrate.inputs.GetMachineAssessmentsV2OperationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.migrate.outputs.GetMachineAssessmentsV2OperationResult] =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.GetMachineAssessmentsV2OperationPlainArgs.builder
      com.pulumi.azurenative.migrate.MigrateFunctions.getMachineAssessmentsV2OperationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the details of the modernizeProject agent.
     * 
     * Uses Azure REST API version 2022-05-01-preview.
     */
    inline def getMigrateAgent(args: Endofunction[com.pulumi.azurenative.migrate.inputs.GetMigrateAgentArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.migrate.outputs.GetMigrateAgentResult] =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.GetMigrateAgentArgs.builder
      com.pulumi.azurenative.migrate.MigrateFunctions.getMigrateAgent(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the details of the modernizeProject agent.
     * 
     * Uses Azure REST API version 2022-05-01-preview.
     */
    inline def getMigrateAgentPlain(args: Endofunction[com.pulumi.azurenative.migrate.inputs.GetMigrateAgentPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.migrate.outputs.GetMigrateAgentResult] =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.GetMigrateAgentPlainArgs.builder
      com.pulumi.azurenative.migrate.MigrateFunctions.getMigrateAgentPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Migrate Project REST Resource.
     * 
     * Uses Azure REST API version 2018-09-01-preview.
     */
    inline def getMigrateProject(args: Endofunction[com.pulumi.azurenative.migrate.inputs.GetMigrateProjectArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.migrate.outputs.GetMigrateProjectResult] =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.GetMigrateProjectArgs.builder
      com.pulumi.azurenative.migrate.MigrateFunctions.getMigrateProject(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Migrate Project REST Resource.
     * 
     * Uses Azure REST API version 2018-09-01-preview.
     */
    inline def getMigrateProjectPlain(args: Endofunction[com.pulumi.azurenative.migrate.inputs.GetMigrateProjectPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.migrate.outputs.GetMigrateProjectResult] =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.GetMigrateProjectPlainArgs.builder
      com.pulumi.azurenative.migrate.MigrateFunctions.getMigrateProjectPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get information related to a specific migrate project. Returns a json object of type &#39;migrateProject&#39; as specified in the models section.
     * 
     * Uses Azure REST API version 2020-05-01.
     * 
     * Other available API versions: 2023-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native migrate [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getMigrateProjectsControllerMigrateProject(args: Endofunction[com.pulumi.azurenative.migrate.inputs.GetMigrateProjectsControllerMigrateProjectArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.migrate.outputs.GetMigrateProjectsControllerMigrateProjectResult] =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.GetMigrateProjectsControllerMigrateProjectArgs.builder
      com.pulumi.azurenative.migrate.MigrateFunctions.getMigrateProjectsControllerMigrateProject(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get information related to a specific migrate project. Returns a json object of type &#39;migrateProject&#39; as specified in the models section.
     * 
     * Uses Azure REST API version 2020-05-01.
     * 
     * Other available API versions: 2023-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native migrate [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getMigrateProjectsControllerMigrateProjectPlain(args: Endofunction[com.pulumi.azurenative.migrate.inputs.GetMigrateProjectsControllerMigrateProjectPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.migrate.outputs.GetMigrateProjectsControllerMigrateProjectResult] =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.GetMigrateProjectsControllerMigrateProjectPlainArgs.builder
      com.pulumi.azurenative.migrate.MigrateFunctions.getMigrateProjectsControllerMigrateProjectPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a MigrationEntity
     * 
     * Uses Azure REST API version 2025-03-30-preview.
     * 
     * Other available API versions: 2025-12-01-preview, 2026-02-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native migrate [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getMigrationEntity(args: Endofunction[com.pulumi.azurenative.migrate.inputs.GetMigrationEntityArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.migrate.outputs.GetMigrationEntityResult] =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.GetMigrationEntityArgs.builder
      com.pulumi.azurenative.migrate.MigrateFunctions.getMigrationEntity(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a MigrationEntity
     * 
     * Uses Azure REST API version 2025-03-30-preview.
     * 
     * Other available API versions: 2025-12-01-preview, 2026-02-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native migrate [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getMigrationEntityPlain(args: Endofunction[com.pulumi.azurenative.migrate.inputs.GetMigrationEntityPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.migrate.outputs.GetMigrationEntityResult] =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.GetMigrationEntityPlainArgs.builder
      com.pulumi.azurenative.migrate.MigrateFunctions.getMigrationEntityPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a MigrationEntityGroup
     * 
     * Uses Azure REST API version 2025-03-30-preview.
     * 
     * Other available API versions: 2025-12-01-preview, 2026-02-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native migrate [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getMigrationEntityGroup(args: Endofunction[com.pulumi.azurenative.migrate.inputs.GetMigrationEntityGroupArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.migrate.outputs.GetMigrationEntityGroupResult] =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.GetMigrationEntityGroupArgs.builder
      com.pulumi.azurenative.migrate.MigrateFunctions.getMigrationEntityGroup(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a MigrationEntityGroup
     * 
     * Uses Azure REST API version 2025-03-30-preview.
     * 
     * Other available API versions: 2025-12-01-preview, 2026-02-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native migrate [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getMigrationEntityGroupPlain(args: Endofunction[com.pulumi.azurenative.migrate.inputs.GetMigrationEntityGroupPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.migrate.outputs.GetMigrationEntityGroupResult] =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.GetMigrationEntityGroupPlainArgs.builder
      com.pulumi.azurenative.migrate.MigrateFunctions.getMigrationEntityGroupPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the details of the modernize project.
     * 
     * Uses Azure REST API version 2022-05-01-preview.
     */
    inline def getModernizeProject(args: Endofunction[com.pulumi.azurenative.migrate.inputs.GetModernizeProjectArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.migrate.outputs.GetModernizeProjectResult] =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.GetModernizeProjectArgs.builder
      com.pulumi.azurenative.migrate.MigrateFunctions.getModernizeProject(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the details of the modernize project.
     * 
     * Uses Azure REST API version 2022-05-01-preview.
     */
    inline def getModernizeProjectPlain(args: Endofunction[com.pulumi.azurenative.migrate.inputs.GetModernizeProjectPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.migrate.outputs.GetModernizeProjectResult] =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.GetModernizeProjectPlainArgs.builder
      com.pulumi.azurenative.migrate.MigrateFunctions.getModernizeProjectPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the move collection.
     * 
     * Uses Azure REST API version 2023-08-01.
     * 
     * Other available API versions: 2019-10-01-preview, 2021-01-01, 2021-08-01, 2022-08-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native migrate [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getMoveCollection(args: Endofunction[com.pulumi.azurenative.migrate.inputs.GetMoveCollectionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.migrate.outputs.GetMoveCollectionResult] =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.GetMoveCollectionArgs.builder
      com.pulumi.azurenative.migrate.MigrateFunctions.getMoveCollection(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the move collection.
     * 
     * Uses Azure REST API version 2023-08-01.
     * 
     * Other available API versions: 2019-10-01-preview, 2021-01-01, 2021-08-01, 2022-08-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native migrate [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getMoveCollectionPlain(args: Endofunction[com.pulumi.azurenative.migrate.inputs.GetMoveCollectionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.migrate.outputs.GetMoveCollectionResult] =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.GetMoveCollectionPlainArgs.builder
      com.pulumi.azurenative.migrate.MigrateFunctions.getMoveCollectionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the Move Resource.
     * 
     * Uses Azure REST API version 2023-08-01.
     * 
     * Other available API versions: 2019-10-01-preview, 2021-01-01, 2021-08-01, 2022-08-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native migrate [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getMoveResource(args: Endofunction[com.pulumi.azurenative.migrate.inputs.GetMoveResourceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.migrate.outputs.GetMoveResourceResult] =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.GetMoveResourceArgs.builder
      com.pulumi.azurenative.migrate.MigrateFunctions.getMoveResource(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the Move Resource.
     * 
     * Uses Azure REST API version 2023-08-01.
     * 
     * Other available API versions: 2019-10-01-preview, 2021-01-01, 2021-08-01, 2022-08-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native migrate [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getMoveResourcePlain(args: Endofunction[com.pulumi.azurenative.migrate.inputs.GetMoveResourcePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.migrate.outputs.GetMoveResourceResult] =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.GetMoveResourcePlainArgs.builder
      com.pulumi.azurenative.migrate.MigrateFunctions.getMoveResourcePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get information related to a specific private endpoint connection in the project. Returns a json object of type &#39;privateEndpointConnections&#39; as specified in the models section.
     * 
     * Uses Azure REST API version 2019-10-01.
     */
    inline def getPrivateEndpointConnection(args: Endofunction[com.pulumi.azurenative.migrate.inputs.GetPrivateEndpointConnectionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.migrate.outputs.GetPrivateEndpointConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.GetPrivateEndpointConnectionArgs.builder
      com.pulumi.azurenative.migrate.MigrateFunctions.getPrivateEndpointConnection(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get information related to a specific private endpoint connection in the project. Returns a json object of type &#39;privateEndpointConnections&#39; as specified in the models section.
     * 
     * Uses Azure REST API version 2019-10-01.
     */
    inline def getPrivateEndpointConnectionPlain(args: Endofunction[com.pulumi.azurenative.migrate.inputs.GetPrivateEndpointConnectionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.migrate.outputs.GetPrivateEndpointConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.GetPrivateEndpointConnectionPlainArgs.builder
      com.pulumi.azurenative.migrate.MigrateFunctions.getPrivateEndpointConnectionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the private endpoint with the specified name.
     * 
     * Uses Azure REST API version 2020-05-01.
     * 
     * Other available API versions: 2023-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native migrate [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPrivateEndpointConnectionControllerPrivateEndpointConnection(args: Endofunction[com.pulumi.azurenative.migrate.inputs.GetPrivateEndpointConnectionControllerPrivateEndpointConnectionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.migrate.outputs.GetPrivateEndpointConnectionControllerPrivateEndpointConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.GetPrivateEndpointConnectionControllerPrivateEndpointConnectionArgs.builder
      com.pulumi.azurenative.migrate.MigrateFunctions.getPrivateEndpointConnectionControllerPrivateEndpointConnection(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the private endpoint with the specified name.
     * 
     * Uses Azure REST API version 2020-05-01.
     * 
     * Other available API versions: 2023-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native migrate [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPrivateEndpointConnectionControllerPrivateEndpointConnectionPlain(args: Endofunction[com.pulumi.azurenative.migrate.inputs.GetPrivateEndpointConnectionControllerPrivateEndpointConnectionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.migrate.outputs.GetPrivateEndpointConnectionControllerPrivateEndpointConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.GetPrivateEndpointConnectionControllerPrivateEndpointConnectionPlainArgs.builder
      com.pulumi.azurenative.migrate.MigrateFunctions.getPrivateEndpointConnectionControllerPrivateEndpointConnectionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a PrivateEndpointConnection
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-03-15, 2023-04-01-preview, 2023-05-01-preview, 2023-09-09-preview, 2024-01-15, 2024-03-03-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native migrate [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPrivateEndpointConnectionOperation(args: Endofunction[com.pulumi.azurenative.migrate.inputs.GetPrivateEndpointConnectionOperationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.migrate.outputs.GetPrivateEndpointConnectionOperationResult] =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.GetPrivateEndpointConnectionOperationArgs.builder
      com.pulumi.azurenative.migrate.MigrateFunctions.getPrivateEndpointConnectionOperation(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a PrivateEndpointConnection
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-03-15, 2023-04-01-preview, 2023-05-01-preview, 2023-09-09-preview, 2024-01-15, 2024-03-03-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native migrate [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPrivateEndpointConnectionOperationPlain(args: Endofunction[com.pulumi.azurenative.migrate.inputs.GetPrivateEndpointConnectionOperationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.migrate.outputs.GetPrivateEndpointConnectionOperationResult] =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.GetPrivateEndpointConnectionOperationPlainArgs.builder
      com.pulumi.azurenative.migrate.MigrateFunctions.getPrivateEndpointConnectionOperationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the project with the specified name.
     * 
     * Uses Azure REST API version 2019-10-01.
     */
    inline def getProject(args: Endofunction[com.pulumi.azurenative.migrate.inputs.GetProjectArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.migrate.outputs.GetProjectResult] =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.GetProjectArgs.builder
      com.pulumi.azurenative.migrate.MigrateFunctions.getProject(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the project with the specified name.
     * 
     * Uses Azure REST API version 2019-10-01.
     */
    inline def getProjectPlain(args: Endofunction[com.pulumi.azurenative.migrate.inputs.GetProjectPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.migrate.outputs.GetProjectResult] =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.GetProjectPlainArgs.builder
      com.pulumi.azurenative.migrate.MigrateFunctions.getProjectPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a Server collector.
     * 
     * Uses Azure REST API version 2019-10-01.
     */
    inline def getServerCollector(args: Endofunction[com.pulumi.azurenative.migrate.inputs.GetServerCollectorArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.migrate.outputs.GetServerCollectorResult] =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.GetServerCollectorArgs.builder
      com.pulumi.azurenative.migrate.MigrateFunctions.getServerCollector(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Server collector.
     * 
     * Uses Azure REST API version 2019-10-01.
     */
    inline def getServerCollectorPlain(args: Endofunction[com.pulumi.azurenative.migrate.inputs.GetServerCollectorPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.migrate.outputs.GetServerCollectorResult] =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.GetServerCollectorPlainArgs.builder
      com.pulumi.azurenative.migrate.MigrateFunctions.getServerCollectorPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a ServerCollector
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-03-15, 2023-04-01-preview, 2023-05-01-preview, 2023-09-09-preview, 2024-01-15, 2024-03-03-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native migrate [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getServerCollectorsOperation(args: Endofunction[com.pulumi.azurenative.migrate.inputs.GetServerCollectorsOperationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.migrate.outputs.GetServerCollectorsOperationResult] =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.GetServerCollectorsOperationArgs.builder
      com.pulumi.azurenative.migrate.MigrateFunctions.getServerCollectorsOperation(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a ServerCollector
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-03-15, 2023-04-01-preview, 2023-05-01-preview, 2023-09-09-preview, 2024-01-15, 2024-03-03-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native migrate [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getServerCollectorsOperationPlain(args: Endofunction[com.pulumi.azurenative.migrate.inputs.GetServerCollectorsOperationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.migrate.outputs.GetServerCollectorsOperationResult] =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.GetServerCollectorsOperationPlainArgs.builder
      com.pulumi.azurenative.migrate.MigrateFunctions.getServerCollectorsOperationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Solution REST Resource.
     * 
     * Uses Azure REST API version 2018-09-01-preview.
     */
    inline def getSolution(args: Endofunction[com.pulumi.azurenative.migrate.inputs.GetSolutionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.migrate.outputs.GetSolutionResult] =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.GetSolutionArgs.builder
      com.pulumi.azurenative.migrate.MigrateFunctions.getSolution(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Solution REST Resource.
     * 
     * Uses Azure REST API version 2018-09-01-preview.
     */
    inline def getSolutionPlain(args: Endofunction[com.pulumi.azurenative.migrate.inputs.GetSolutionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.migrate.outputs.GetSolutionResult] =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.GetSolutionPlainArgs.builder
      com.pulumi.azurenative.migrate.MigrateFunctions.getSolutionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Class representing the config for the solution in the migrate project.
     * 
     * Uses Azure REST API version 2018-09-01-preview.
     */
    inline def getSolutionConfig(args: Endofunction[com.pulumi.azurenative.migrate.inputs.GetSolutionConfigArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.migrate.outputs.GetSolutionConfigResult] =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.GetSolutionConfigArgs.builder
      com.pulumi.azurenative.migrate.MigrateFunctions.getSolutionConfig(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Class representing the config for the solution in the migrate project.
     * 
     * Uses Azure REST API version 2018-09-01-preview.
     */
    inline def getSolutionConfigPlain(args: Endofunction[com.pulumi.azurenative.migrate.inputs.GetSolutionConfigPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.migrate.outputs.GetSolutionConfigResult] =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.GetSolutionConfigPlainArgs.builder
      com.pulumi.azurenative.migrate.MigrateFunctions.getSolutionConfigPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a SqlAssessmentV2
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-03-15, 2023-04-01-preview, 2023-05-01-preview, 2023-09-09-preview, 2024-01-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native migrate [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSqlAssessmentV2Operation(args: Endofunction[com.pulumi.azurenative.migrate.inputs.GetSqlAssessmentV2OperationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.migrate.outputs.GetSqlAssessmentV2OperationResult] =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.GetSqlAssessmentV2OperationArgs.builder
      com.pulumi.azurenative.migrate.MigrateFunctions.getSqlAssessmentV2Operation(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a SqlAssessmentV2
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-03-15, 2023-04-01-preview, 2023-05-01-preview, 2023-09-09-preview, 2024-01-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native migrate [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSqlAssessmentV2OperationPlain(args: Endofunction[com.pulumi.azurenative.migrate.inputs.GetSqlAssessmentV2OperationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.migrate.outputs.GetSqlAssessmentV2OperationResult] =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.GetSqlAssessmentV2OperationPlainArgs.builder
      com.pulumi.azurenative.migrate.MigrateFunctions.getSqlAssessmentV2OperationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a SqlAssessmentV3
     * 
     * Uses Azure REST API version 2024-03-03-preview.
     */
    inline def getSqlAssessmentV3Operation(args: Endofunction[com.pulumi.azurenative.migrate.inputs.GetSqlAssessmentV3OperationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.migrate.outputs.GetSqlAssessmentV3OperationResult] =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.GetSqlAssessmentV3OperationArgs.builder
      com.pulumi.azurenative.migrate.MigrateFunctions.getSqlAssessmentV3Operation(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a SqlAssessmentV3
     * 
     * Uses Azure REST API version 2024-03-03-preview.
     */
    inline def getSqlAssessmentV3OperationPlain(args: Endofunction[com.pulumi.azurenative.migrate.inputs.GetSqlAssessmentV3OperationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.migrate.outputs.GetSqlAssessmentV3OperationResult] =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.GetSqlAssessmentV3OperationPlainArgs.builder
      com.pulumi.azurenative.migrate.MigrateFunctions.getSqlAssessmentV3OperationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a SqlCollector
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-03-15, 2023-04-01-preview, 2023-05-01-preview, 2023-09-09-preview, 2024-01-15, 2024-03-03-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native migrate [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSqlCollectorOperation(args: Endofunction[com.pulumi.azurenative.migrate.inputs.GetSqlCollectorOperationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.migrate.outputs.GetSqlCollectorOperationResult] =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.GetSqlCollectorOperationArgs.builder
      com.pulumi.azurenative.migrate.MigrateFunctions.getSqlCollectorOperation(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a SqlCollector
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-03-15, 2023-04-01-preview, 2023-05-01-preview, 2023-09-09-preview, 2024-01-15, 2024-03-03-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native migrate [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSqlCollectorOperationPlain(args: Endofunction[com.pulumi.azurenative.migrate.inputs.GetSqlCollectorOperationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.migrate.outputs.GetSqlCollectorOperationResult] =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.GetSqlCollectorOperationPlainArgs.builder
      com.pulumi.azurenative.migrate.MigrateFunctions.getSqlCollectorOperationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a Task
     * 
     * Uses Azure REST API version 2025-03-30-preview.
     * 
     * Other available API versions: 2025-12-01-preview, 2026-02-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native migrate [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getTask(args: Endofunction[com.pulumi.azurenative.migrate.inputs.GetTaskArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.migrate.outputs.GetTaskResult] =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.GetTaskArgs.builder
      com.pulumi.azurenative.migrate.MigrateFunctions.getTask(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Task
     * 
     * Uses Azure REST API version 2025-03-30-preview.
     * 
     * Other available API versions: 2025-12-01-preview, 2026-02-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native migrate [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getTaskPlain(args: Endofunction[com.pulumi.azurenative.migrate.inputs.GetTaskPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.migrate.outputs.GetTaskResult] =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.GetTaskPlainArgs.builder
      com.pulumi.azurenative.migrate.MigrateFunctions.getTaskPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a VMware collector.
     * 
     * Uses Azure REST API version 2019-10-01.
     */
    inline def getVMwareCollector(args: Endofunction[com.pulumi.azurenative.migrate.inputs.GetVMwareCollectorArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.migrate.outputs.GetVMwareCollectorResult] =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.GetVMwareCollectorArgs.builder
      com.pulumi.azurenative.migrate.MigrateFunctions.getVMwareCollector(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a VMware collector.
     * 
     * Uses Azure REST API version 2019-10-01.
     */
    inline def getVMwareCollectorPlain(args: Endofunction[com.pulumi.azurenative.migrate.inputs.GetVMwareCollectorPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.migrate.outputs.GetVMwareCollectorResult] =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.GetVMwareCollectorPlainArgs.builder
      com.pulumi.azurenative.migrate.MigrateFunctions.getVMwareCollectorPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a VmwareCollector
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-03-15, 2023-04-01-preview, 2023-05-01-preview, 2023-09-09-preview, 2024-01-15, 2024-03-03-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native migrate [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getVmwareCollectorsOperation(args: Endofunction[com.pulumi.azurenative.migrate.inputs.GetVmwareCollectorsOperationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.migrate.outputs.GetVmwareCollectorsOperationResult] =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.GetVmwareCollectorsOperationArgs.builder
      com.pulumi.azurenative.migrate.MigrateFunctions.getVmwareCollectorsOperation(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a VmwareCollector
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-03-15, 2023-04-01-preview, 2023-05-01-preview, 2023-09-09-preview, 2024-01-15, 2024-03-03-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native migrate [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getVmwareCollectorsOperationPlain(args: Endofunction[com.pulumi.azurenative.migrate.inputs.GetVmwareCollectorsOperationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.migrate.outputs.GetVmwareCollectorsOperationResult] =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.GetVmwareCollectorsOperationPlainArgs.builder
      com.pulumi.azurenative.migrate.MigrateFunctions.getVmwareCollectorsOperationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a Wave
     * 
     * Uses Azure REST API version 2025-03-30-preview.
     * 
     * Other available API versions: 2025-12-01-preview, 2026-02-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native migrate [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWave(args: Endofunction[com.pulumi.azurenative.migrate.inputs.GetWaveArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.migrate.outputs.GetWaveResult] =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.GetWaveArgs.builder
      com.pulumi.azurenative.migrate.MigrateFunctions.getWave(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Wave
     * 
     * Uses Azure REST API version 2025-03-30-preview.
     * 
     * Other available API versions: 2025-12-01-preview, 2026-02-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native migrate [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWavePlain(args: Endofunction[com.pulumi.azurenative.migrate.inputs.GetWavePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.migrate.outputs.GetWaveResult] =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.GetWavePlainArgs.builder
      com.pulumi.azurenative.migrate.MigrateFunctions.getWavePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a WebAppAssessmentV2
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-04-01-preview, 2023-05-01-preview, 2023-09-09-preview, 2024-01-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native migrate [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWebAppAssessmentV2Operation(args: Endofunction[com.pulumi.azurenative.migrate.inputs.GetWebAppAssessmentV2OperationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.migrate.outputs.GetWebAppAssessmentV2OperationResult] =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.GetWebAppAssessmentV2OperationArgs.builder
      com.pulumi.azurenative.migrate.MigrateFunctions.getWebAppAssessmentV2Operation(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a WebAppAssessmentV2
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-04-01-preview, 2023-05-01-preview, 2023-09-09-preview, 2024-01-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native migrate [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWebAppAssessmentV2OperationPlain(args: Endofunction[com.pulumi.azurenative.migrate.inputs.GetWebAppAssessmentV2OperationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.migrate.outputs.GetWebAppAssessmentV2OperationResult] =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.GetWebAppAssessmentV2OperationPlainArgs.builder
      com.pulumi.azurenative.migrate.MigrateFunctions.getWebAppAssessmentV2OperationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a WebAppAssessmentV3
     * 
     * Uses Azure REST API version 2024-03-03-preview.
     */
    inline def getWebAppAssessmentV3Operation(args: Endofunction[com.pulumi.azurenative.migrate.inputs.GetWebAppAssessmentV3OperationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.migrate.outputs.GetWebAppAssessmentV3OperationResult] =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.GetWebAppAssessmentV3OperationArgs.builder
      com.pulumi.azurenative.migrate.MigrateFunctions.getWebAppAssessmentV3Operation(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a WebAppAssessmentV3
     * 
     * Uses Azure REST API version 2024-03-03-preview.
     */
    inline def getWebAppAssessmentV3OperationPlain(args: Endofunction[com.pulumi.azurenative.migrate.inputs.GetWebAppAssessmentV3OperationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.migrate.outputs.GetWebAppAssessmentV3OperationResult] =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.GetWebAppAssessmentV3OperationPlainArgs.builder
      com.pulumi.azurenative.migrate.MigrateFunctions.getWebAppAssessmentV3OperationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a WebAppCollector
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-04-01-preview, 2023-05-01-preview, 2023-09-09-preview, 2024-01-15, 2024-03-03-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native migrate [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWebAppCollectorOperation(args: Endofunction[com.pulumi.azurenative.migrate.inputs.GetWebAppCollectorOperationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.migrate.outputs.GetWebAppCollectorOperationResult] =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.GetWebAppCollectorOperationArgs.builder
      com.pulumi.azurenative.migrate.MigrateFunctions.getWebAppCollectorOperation(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a WebAppCollector
     * 
     * Uses Azure REST API version 2024-01-01-preview.
     * 
     * Other available API versions: 2023-04-01-preview, 2023-05-01-preview, 2023-09-09-preview, 2024-01-15, 2024-03-03-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native migrate [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWebAppCollectorOperationPlain(args: Endofunction[com.pulumi.azurenative.migrate.inputs.GetWebAppCollectorOperationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.migrate.outputs.GetWebAppCollectorOperationResult] =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.GetWebAppCollectorOperationPlainArgs.builder
      com.pulumi.azurenative.migrate.MigrateFunctions.getWebAppCollectorOperationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the details of the workload deployment.
     * 
     * Uses Azure REST API version 2022-05-01-preview.
     */
    inline def getWorkloadDeployment(args: Endofunction[com.pulumi.azurenative.migrate.inputs.GetWorkloadDeploymentArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.migrate.outputs.GetWorkloadDeploymentResult] =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.GetWorkloadDeploymentArgs.builder
      com.pulumi.azurenative.migrate.MigrateFunctions.getWorkloadDeployment(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the details of the workload deployment.
     * 
     * Uses Azure REST API version 2022-05-01-preview.
     */
    inline def getWorkloadDeploymentPlain(args: Endofunction[com.pulumi.azurenative.migrate.inputs.GetWorkloadDeploymentPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.migrate.outputs.GetWorkloadDeploymentResult] =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.GetWorkloadDeploymentPlainArgs.builder
      com.pulumi.azurenative.migrate.MigrateFunctions.getWorkloadDeploymentPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the secrets of the workload deployment.
     * 
     * Uses Azure REST API version 2022-05-01-preview.
     */
    inline def getWorkloadDeploymentSecretConfigurations(args: Endofunction[com.pulumi.azurenative.migrate.inputs.GetWorkloadDeploymentSecretConfigurationsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.migrate.outputs.GetWorkloadDeploymentSecretConfigurationsResult] =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.GetWorkloadDeploymentSecretConfigurationsArgs.builder
      com.pulumi.azurenative.migrate.MigrateFunctions.getWorkloadDeploymentSecretConfigurations(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the secrets of the workload deployment.
     * 
     * Uses Azure REST API version 2022-05-01-preview.
     */
    inline def getWorkloadDeploymentSecretConfigurationsPlain(args: Endofunction[com.pulumi.azurenative.migrate.inputs.GetWorkloadDeploymentSecretConfigurationsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.migrate.outputs.GetWorkloadDeploymentSecretConfigurationsResult] =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.GetWorkloadDeploymentSecretConfigurationsPlainArgs.builder
      com.pulumi.azurenative.migrate.MigrateFunctions.getWorkloadDeploymentSecretConfigurationsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the details of the workload instance.
     * 
     * Uses Azure REST API version 2022-05-01-preview.
     */
    inline def getWorkloadInstance(args: Endofunction[com.pulumi.azurenative.migrate.inputs.GetWorkloadInstanceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.migrate.outputs.GetWorkloadInstanceResult] =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.GetWorkloadInstanceArgs.builder
      com.pulumi.azurenative.migrate.MigrateFunctions.getWorkloadInstance(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the details of the workload instance.
     * 
     * Uses Azure REST API version 2022-05-01-preview.
     */
    inline def getWorkloadInstancePlain(args: Endofunction[com.pulumi.azurenative.migrate.inputs.GetWorkloadInstancePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.migrate.outputs.GetWorkloadInstanceResult] =
      val argsBuilder = com.pulumi.azurenative.migrate.inputs.GetWorkloadInstancePlainArgs.builder
      com.pulumi.azurenative.migrate.MigrateFunctions.getWorkloadInstancePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * Migrate Project REST Resource.
   * 
   * Uses Azure REST API version 2018-09-01-preview. In version 2.x of the Azure Native provider, it used API version 2018-09-01-preview.
   */
  inline def MigrateProject(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.migrate.MigrateProjectArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.migrate.MigrateProjectArgs.builder
    com.pulumi.azurenative.migrate.MigrateProject(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Migrate project.
   * 
   * Uses Azure REST API version 2020-05-01. In version 2.x of the Azure Native provider, it used API version 2020-05-01.
   * 
   * Other available API versions: 2023-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native migrate [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def MigrateProjectsControllerMigrateProject(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.migrate.MigrateProjectsControllerMigrateProjectArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.migrate.MigrateProjectsControllerMigrateProjectArgs.builder
    com.pulumi.azurenative.migrate.MigrateProjectsControllerMigrateProject(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Migration Entity resource.
   * 
   * Uses Azure REST API version 2025-03-30-preview.
   * 
   * Other available API versions: 2025-12-01-preview, 2026-02-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native migrate [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def MigrationEntity(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.migrate.MigrationEntityArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.migrate.MigrationEntityArgs.builder
    com.pulumi.azurenative.migrate.MigrationEntity(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Migration Entity Group resource.
   * 
   * Uses Azure REST API version 2025-03-30-preview.
   * 
   * Other available API versions: 2025-12-01-preview, 2026-02-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native migrate [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def MigrationEntityGroup(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.migrate.MigrationEntityGroupArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.migrate.MigrationEntityGroupArgs.builder
    com.pulumi.azurenative.migrate.MigrationEntityGroup(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * ModernizeProject model.
   * 
   * Uses Azure REST API version 2022-05-01-preview. In version 2.x of the Azure Native provider, it used API version 2022-05-01-preview.
   */
  inline def ModernizeProject(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.migrate.ModernizeProjectArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.migrate.ModernizeProjectArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.migrate.ModernizeProject(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Define the move collection.
   * 
   * Uses Azure REST API version 2023-08-01. In version 2.x of the Azure Native provider, it used API version 2022-08-01.
   * 
   * Other available API versions: 2019-10-01-preview, 2021-01-01, 2021-08-01, 2022-08-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native migrate [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def MoveCollection(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.migrate.MoveCollectionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.migrate.MoveCollectionArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.migrate.MoveCollection(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Defines the move resource.
   * 
   * Uses Azure REST API version 2023-08-01. In version 2.x of the Azure Native provider, it used API version 2022-08-01.
   * 
   * Other available API versions: 2019-10-01-preview, 2021-01-01, 2021-08-01, 2022-08-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native migrate [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def MoveResource(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.migrate.MoveResourceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.migrate.MoveResourceArgs.builder
    com.pulumi.azurenative.migrate.MoveResource(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A private endpoint connection for a project.
   * 
   * Uses Azure REST API version 2019-10-01. In version 2.x of the Azure Native provider, it used API version 2019-10-01.
   */
  inline def PrivateEndpointConnection(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.migrate.PrivateEndpointConnectionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.migrate.PrivateEndpointConnectionArgs.builder
    com.pulumi.azurenative.migrate.PrivateEndpointConnection(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * REST model used to encapsulate the user visible state of a PrivateEndpoint.
   * 
   * Uses Azure REST API version 2020-05-01. In version 2.x of the Azure Native provider, it used API version 2020-05-01.
   * 
   * Other available API versions: 2023-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native migrate [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def PrivateEndpointConnectionControllerPrivateEndpointConnection(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.migrate.PrivateEndpointConnectionControllerPrivateEndpointConnectionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.migrate.PrivateEndpointConnectionControllerPrivateEndpointConnectionArgs.builder
    com.pulumi.azurenative.migrate.PrivateEndpointConnectionControllerPrivateEndpointConnection(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Private endpoint connection resource.
   * 
   * Uses Azure REST API version 2024-01-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-03-15.
   * 
   * Other available API versions: 2023-03-15, 2023-04-01-preview, 2023-05-01-preview, 2023-09-09-preview, 2024-01-15, 2024-03-03-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native migrate [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def PrivateEndpointConnectionOperation(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.migrate.PrivateEndpointConnectionOperationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.migrate.PrivateEndpointConnectionOperationArgs.builder
    com.pulumi.azurenative.migrate.PrivateEndpointConnectionOperation(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Azure Migrate Project.
   * 
   * Uses Azure REST API version 2019-10-01. In version 2.x of the Azure Native provider, it used API version 2019-10-01.
   */
  inline def Project(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.migrate.ProjectArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.migrate.ProjectArgs.builder
    com.pulumi.azurenative.migrate.Project(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /** Uses Azure REST API version 2019-10-01. In version 2.x of the Azure Native provider, it used API version 2019-10-01. */
  inline def ServerCollector(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.migrate.ServerCollectorArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.migrate.ServerCollectorArgs.builder
    com.pulumi.azurenative.migrate.ServerCollector(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Physical server collector resource.
   * 
   * Uses Azure REST API version 2024-01-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-03-15.
   * 
   * Other available API versions: 2023-03-15, 2023-04-01-preview, 2023-05-01-preview, 2023-09-09-preview, 2024-01-15, 2024-03-03-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native migrate [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ServerCollectorsOperation(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.migrate.ServerCollectorsOperationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.migrate.ServerCollectorsOperationArgs.builder
    com.pulumi.azurenative.migrate.ServerCollectorsOperation(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Solution REST Resource.
   * 
   * Uses Azure REST API version 2018-09-01-preview. In version 2.x of the Azure Native provider, it used API version 2018-09-01-preview.
   */
  inline def Solution(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.migrate.SolutionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.migrate.SolutionArgs.builder
    com.pulumi.azurenative.migrate.Solution(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * SQL Assessment REST resource.
   * 
   * Uses Azure REST API version 2024-01-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-03-15.
   * 
   * Other available API versions: 2023-03-15, 2023-04-01-preview, 2023-05-01-preview, 2023-09-09-preview, 2024-01-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native migrate [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def SqlAssessmentV2Operation(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.migrate.SqlAssessmentV2OperationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.migrate.SqlAssessmentV2OperationArgs.builder
    com.pulumi.azurenative.migrate.SqlAssessmentV2Operation(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * SQL Assessment REST resource.
   * 
   * Uses Azure REST API version 2024-03-03-preview.
   */
  inline def SqlAssessmentV3Operation(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.migrate.SqlAssessmentV3OperationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.migrate.SqlAssessmentV3OperationArgs.builder
    com.pulumi.azurenative.migrate.SqlAssessmentV3Operation(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The SQL collector REST object.
   * 
   * Uses Azure REST API version 2024-01-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-03-15.
   * 
   * Other available API versions: 2023-03-15, 2023-04-01-preview, 2023-05-01-preview, 2023-09-09-preview, 2024-01-15, 2024-03-03-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native migrate [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def SqlCollectorOperation(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.migrate.SqlCollectorOperationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.migrate.SqlCollectorOperationArgs.builder
    com.pulumi.azurenative.migrate.SqlCollectorOperation(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Tasks resource.
   * 
   * Uses Azure REST API version 2025-03-30-preview.
   * 
   * Other available API versions: 2025-12-01-preview, 2026-02-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native migrate [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Task(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.migrate.TaskArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.migrate.TaskArgs.builder
    com.pulumi.azurenative.migrate.Task(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /** Uses Azure REST API version 2019-10-01. In version 2.x of the Azure Native provider, it used API version 2019-10-01. */
  inline def VMwareCollector(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.migrate.VMwareCollectorArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.migrate.VMwareCollectorArgs.builder
    com.pulumi.azurenative.migrate.VMwareCollector(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * VMware collector resource.
   * 
   * Uses Azure REST API version 2024-01-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-03-15.
   * 
   * Other available API versions: 2023-03-15, 2023-04-01-preview, 2023-05-01-preview, 2023-09-09-preview, 2024-01-15, 2024-03-03-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native migrate [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def VmwareCollectorsOperation(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.migrate.VmwareCollectorsOperationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.migrate.VmwareCollectorsOperationArgs.builder
    com.pulumi.azurenative.migrate.VmwareCollectorsOperation(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Migration Wave resource.
   * 
   * Uses Azure REST API version 2025-03-30-preview.
   * 
   * Other available API versions: 2025-12-01-preview, 2026-02-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native migrate [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Wave(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.migrate.WaveArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.migrate.WaveArgs.builder
    com.pulumi.azurenative.migrate.Wave(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Web app Assessment REST resource.
   * 
   * Uses Azure REST API version 2024-01-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-04-01-preview.
   * 
   * Other available API versions: 2023-04-01-preview, 2023-05-01-preview, 2023-09-09-preview, 2024-01-15. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native migrate [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def WebAppAssessmentV2Operation(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.migrate.WebAppAssessmentV2OperationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.migrate.WebAppAssessmentV2OperationArgs.builder
    com.pulumi.azurenative.migrate.WebAppAssessmentV2Operation(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * WebApp assessment resource.
   * 
   * Uses Azure REST API version 2024-03-03-preview.
   */
  inline def WebAppAssessmentV3Operation(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.migrate.WebAppAssessmentV3OperationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.migrate.WebAppAssessmentV3OperationArgs.builder
    com.pulumi.azurenative.migrate.WebAppAssessmentV3Operation(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The web app collector REST object.
   * 
   * Uses Azure REST API version 2024-01-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-04-01-preview.
   * 
   * Other available API versions: 2023-04-01-preview, 2023-05-01-preview, 2023-09-09-preview, 2024-01-15, 2024-03-03-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native migrate [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def WebAppCollectorOperation(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.migrate.WebAppCollectorOperationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.migrate.WebAppCollectorOperationArgs.builder
    com.pulumi.azurenative.migrate.WebAppCollectorOperation(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Workload deployment model.
   * 
   * Uses Azure REST API version 2022-05-01-preview. In version 2.x of the Azure Native provider, it used API version 2022-05-01-preview.
   */
  inline def WorkloadDeployment(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.migrate.WorkloadDeploymentArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.migrate.WorkloadDeploymentArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.migrate.WorkloadDeployment(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Workload instance model.
   * 
   * Uses Azure REST API version 2022-05-01-preview. In version 2.x of the Azure Native provider, it used API version 2022-05-01-preview.
   */
  inline def WorkloadInstance(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.migrate.WorkloadInstanceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.migrate.WorkloadInstanceArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.migrate.WorkloadInstance(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
