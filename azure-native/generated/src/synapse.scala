package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object synapse:
  /**
   * A Big Data pool
   * 
   * Uses Azure REST API version 2021-06-01. In version 2.x of the Azure Native provider, it used API version 2021-06-01.
   * 
   * Other available API versions: 2021-04-01-preview, 2021-05-01, 2021-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native synapse [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def BigDataPool(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.synapse.BigDataPoolArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.synapse.BigDataPoolArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.synapse.BigDataPool(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Class representing a database principal assignment.
   * 
   * Uses Azure REST API version 2021-04-01-preview. In version 2.x of the Azure Native provider, it used API version 2021-04-01-preview.
   */
  inline def DatabasePrincipalAssignment(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.synapse.DatabasePrincipalAssignmentArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.synapse.DatabasePrincipalAssignmentArgs.builder
    com.pulumi.azurenative.synapse.DatabasePrincipalAssignment(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Class representing an Event Grid data connection.
   * 
   * Uses Azure REST API version 2021-06-01-preview. In version 2.x of the Azure Native provider, it used API version 2021-06-01-preview.
   */
  inline def EventGridDataConnection(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.synapse.EventGridDataConnectionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.synapse.EventGridDataConnectionArgs.builder
    com.pulumi.azurenative.synapse.EventGridDataConnection(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Class representing an event hub data connection.
   * 
   * Uses Azure REST API version 2021-06-01-preview. In version 2.x of the Azure Native provider, it used API version 2021-06-01-preview.
   */
  inline def EventHubDataConnection(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.synapse.EventHubDataConnectionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.synapse.EventHubDataConnectionArgs.builder
    com.pulumi.azurenative.synapse.EventHubDataConnection(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Integration runtime resource type.
   * 
   * Uses Azure REST API version 2021-06-01. In version 2.x of the Azure Native provider, it used API version 2021-06-01.
   * 
   * Other available API versions: 2021-04-01-preview, 2021-05-01, 2021-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native synapse [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def IntegrationRuntime(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.synapse.IntegrationRuntimeArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.synapse.IntegrationRuntimeArgs.builder
    com.pulumi.azurenative.synapse.IntegrationRuntime(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Class representing an iot hub data connection.
   * 
   * Uses Azure REST API version 2021-06-01-preview. In version 2.x of the Azure Native provider, it used API version 2021-06-01-preview.
   */
  inline def IotHubDataConnection(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.synapse.IotHubDataConnectionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.synapse.IotHubDataConnectionArgs.builder
    com.pulumi.azurenative.synapse.IotHubDataConnection(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * IP firewall rule
   * 
   * Uses Azure REST API version 2021-06-01. In version 2.x of the Azure Native provider, it used API version 2021-06-01.
   * 
   * Other available API versions: 2021-04-01-preview, 2021-05-01, 2021-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native synapse [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def IpFirewallRule(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.synapse.IpFirewallRuleArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.synapse.IpFirewallRuleArgs.builder
    com.pulumi.azurenative.synapse.IpFirewallRule(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A workspace key
   * 
   * Uses Azure REST API version 2021-06-01. In version 2.x of the Azure Native provider, it used API version 2021-06-01.
   * 
   * Other available API versions: 2021-04-01-preview, 2021-05-01, 2021-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native synapse [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Key(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.synapse.KeyArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.synapse.KeyArgs.builder
    com.pulumi.azurenative.synapse.Key(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Class representing a Kusto kusto pool.
   * 
   * Uses Azure REST API version 2021-06-01-preview. In version 2.x of the Azure Native provider, it used API version 2021-06-01-preview.
   * 
   * Other available API versions: 2021-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native synapse [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def KustoPool(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.synapse.KustoPoolArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.synapse.KustoPoolArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.synapse.KustoPool(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Class representing an attached database configuration.
   * 
   * Uses Azure REST API version 2021-06-01-preview. In version 2.x of the Azure Native provider, it used API version 2021-06-01-preview.
   */
  inline def KustoPoolAttachedDatabaseConfiguration(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.synapse.KustoPoolAttachedDatabaseConfigurationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.synapse.KustoPoolAttachedDatabaseConfigurationArgs.builder
    com.pulumi.azurenative.synapse.KustoPoolAttachedDatabaseConfiguration(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Class representing a database principal assignment.
   * 
   * Uses Azure REST API version 2021-06-01-preview. In version 2.x of the Azure Native provider, it used API version 2021-06-01-preview.
   */
  inline def KustoPoolDatabasePrincipalAssignment(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.synapse.KustoPoolDatabasePrincipalAssignmentArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.synapse.KustoPoolDatabasePrincipalAssignmentArgs.builder
    com.pulumi.azurenative.synapse.KustoPoolDatabasePrincipalAssignment(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Class representing a cluster principal assignment.
   * 
   * Uses Azure REST API version 2021-06-01-preview. In version 2.x of the Azure Native provider, it used API version 2021-06-01-preview.
   * 
   * Other available API versions: 2021-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native synapse [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def KustoPoolPrincipalAssignment(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.synapse.KustoPoolPrincipalAssignmentArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.synapse.KustoPoolPrincipalAssignmentArgs.builder
    com.pulumi.azurenative.synapse.KustoPoolPrincipalAssignment(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A private endpoint connection
   * 
   * Uses Azure REST API version 2021-06-01. In version 2.x of the Azure Native provider, it used API version 2021-06-01.
   * 
   * Other available API versions: 2021-04-01-preview, 2021-05-01, 2021-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native synapse [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def PrivateEndpointConnection(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.synapse.PrivateEndpointConnectionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.synapse.PrivateEndpointConnectionArgs.builder
    com.pulumi.azurenative.synapse.PrivateEndpointConnection(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A privateLinkHub
   * 
   * Uses Azure REST API version 2021-06-01. In version 2.x of the Azure Native provider, it used API version 2021-06-01.
   * 
   * Other available API versions: 2021-04-01-preview, 2021-05-01, 2021-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native synapse [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def PrivateLinkHub(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.synapse.PrivateLinkHubArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.synapse.PrivateLinkHubArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.synapse.PrivateLinkHub(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Class representing a read only following database.
   * 
   * Uses Azure REST API version 2021-06-01-preview. In version 2.x of the Azure Native provider, it used API version 2021-06-01-preview.
   */
  inline def ReadOnlyFollowingDatabase(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.synapse.ReadOnlyFollowingDatabaseArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.synapse.ReadOnlyFollowingDatabaseArgs.builder
    com.pulumi.azurenative.synapse.ReadOnlyFollowingDatabase(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Class representing a read write database.
   * 
   * Uses Azure REST API version 2021-06-01-preview. In version 2.x of the Azure Native provider, it used API version 2021-06-01-preview.
   */
  inline def ReadWriteDatabase(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.synapse.ReadWriteDatabaseArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.synapse.ReadWriteDatabaseArgs.builder
    com.pulumi.azurenative.synapse.ReadWriteDatabase(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A SQL Analytics pool
   * 
   * Uses Azure REST API version 2021-06-01. In version 2.x of the Azure Native provider, it used API version 2021-06-01.
   * 
   * Other available API versions: 2021-04-01-preview, 2021-05-01, 2021-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native synapse [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def SqlPool(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.synapse.SqlPoolArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.synapse.SqlPoolArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.synapse.SqlPool(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A sensitivity label.
   * 
   * Uses Azure REST API version 2021-06-01. In version 2.x of the Azure Native provider, it used API version 2021-06-01.
   * 
   * Other available API versions: 2021-04-01-preview, 2021-05-01, 2021-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native synapse [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def SqlPoolSensitivityLabel(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.synapse.SqlPoolSensitivityLabelArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.synapse.SqlPoolSensitivityLabelArgs.builder
    com.pulumi.azurenative.synapse.SqlPoolSensitivityLabel(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Represents a Sql pool transparent data encryption configuration.
   * 
   * Uses Azure REST API version 2021-06-01. In version 2.x of the Azure Native provider, it used API version 2021-06-01.
   * 
   * Other available API versions: 2021-04-01-preview, 2021-05-01, 2021-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native synapse [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def SqlPoolTransparentDataEncryption(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.synapse.SqlPoolTransparentDataEncryptionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.synapse.SqlPoolTransparentDataEncryptionArgs.builder
    com.pulumi.azurenative.synapse.SqlPoolTransparentDataEncryption(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Sql pool vulnerability assessment.
   * 
   * Uses Azure REST API version 2021-06-01. In version 2.x of the Azure Native provider, it used API version 2021-06-01.
   * 
   * Other available API versions: 2021-04-01-preview, 2021-05-01, 2021-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native synapse [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def SqlPoolVulnerabilityAssessment(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.synapse.SqlPoolVulnerabilityAssessmentArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.synapse.SqlPoolVulnerabilityAssessmentArgs.builder
    com.pulumi.azurenative.synapse.SqlPoolVulnerabilityAssessment(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Sql pool vulnerability assessment rule baseline.
   * 
   * Uses Azure REST API version 2021-06-01. In version 2.x of the Azure Native provider, it used API version 2021-06-01.
   * 
   * Other available API versions: 2021-04-01-preview, 2021-05-01, 2021-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native synapse [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def SqlPoolVulnerabilityAssessmentRuleBaseline(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.synapse.SqlPoolVulnerabilityAssessmentRuleBaselineArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.synapse.SqlPoolVulnerabilityAssessmentRuleBaselineArgs.builder
    com.pulumi.azurenative.synapse.SqlPoolVulnerabilityAssessmentRuleBaseline(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Workload classifier operations for a data warehouse
   * 
   * Uses Azure REST API version 2021-06-01. In version 2.x of the Azure Native provider, it used API version 2021-06-01.
   * 
   * Other available API versions: 2021-04-01-preview, 2021-05-01, 2021-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native synapse [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def SqlPoolWorkloadClassifier(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.synapse.SqlPoolWorkloadClassifierArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.synapse.SqlPoolWorkloadClassifierArgs.builder
    com.pulumi.azurenative.synapse.SqlPoolWorkloadClassifier(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Workload group operations for a sql pool
   * 
   * Uses Azure REST API version 2021-06-01. In version 2.x of the Azure Native provider, it used API version 2021-06-01.
   * 
   * Other available API versions: 2021-04-01-preview, 2021-05-01, 2021-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native synapse [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def SqlPoolWorkloadGroup(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.synapse.SqlPoolWorkloadGroupArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.synapse.SqlPoolWorkloadGroupArgs.builder
    com.pulumi.azurenative.synapse.SqlPoolWorkloadGroup(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object SynapseFunctions:
    /**
     * Get a Big Data pool.
     * 
     * Uses Azure REST API version 2021-06-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-05-01, 2021-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native synapse [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getBigDataPool(args: Endofunction[com.pulumi.azurenative.synapse.inputs.GetBigDataPoolArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.synapse.outputs.GetBigDataPoolResult] =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.GetBigDataPoolArgs.builder
      com.pulumi.azurenative.synapse.SynapseFunctions.getBigDataPool(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Big Data pool.
     * 
     * Uses Azure REST API version 2021-06-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-05-01, 2021-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native synapse [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getBigDataPoolPlain(args: Endofunction[com.pulumi.azurenative.synapse.inputs.GetBigDataPoolPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.synapse.outputs.GetBigDataPoolResult] =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.GetBigDataPoolPlainArgs.builder
      com.pulumi.azurenative.synapse.SynapseFunctions.getBigDataPoolPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a Kusto pool database principalAssignment.
     * 
     * Uses Azure REST API version 2021-04-01-preview.
     */
    inline def getDatabasePrincipalAssignment(args: Endofunction[com.pulumi.azurenative.synapse.inputs.GetDatabasePrincipalAssignmentArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.synapse.outputs.GetDatabasePrincipalAssignmentResult] =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.GetDatabasePrincipalAssignmentArgs.builder
      com.pulumi.azurenative.synapse.SynapseFunctions.getDatabasePrincipalAssignment(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a Kusto pool database principalAssignment.
     * 
     * Uses Azure REST API version 2021-04-01-preview.
     */
    inline def getDatabasePrincipalAssignmentPlain(args: Endofunction[com.pulumi.azurenative.synapse.inputs.GetDatabasePrincipalAssignmentPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.synapse.outputs.GetDatabasePrincipalAssignmentResult] =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.GetDatabasePrincipalAssignmentPlainArgs.builder
      com.pulumi.azurenative.synapse.SynapseFunctions.getDatabasePrincipalAssignmentPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Returns a data connection.
     * 
     * Uses Azure REST API version 2021-06-01-preview.
     */
    inline def getEventGridDataConnection(args: Endofunction[com.pulumi.azurenative.synapse.inputs.GetEventGridDataConnectionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.synapse.outputs.GetEventGridDataConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.GetEventGridDataConnectionArgs.builder
      com.pulumi.azurenative.synapse.SynapseFunctions.getEventGridDataConnection(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns a data connection.
     * 
     * Uses Azure REST API version 2021-06-01-preview.
     */
    inline def getEventGridDataConnectionPlain(args: Endofunction[com.pulumi.azurenative.synapse.inputs.GetEventGridDataConnectionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.synapse.outputs.GetEventGridDataConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.GetEventGridDataConnectionPlainArgs.builder
      com.pulumi.azurenative.synapse.SynapseFunctions.getEventGridDataConnectionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Returns a data connection.
     * 
     * Uses Azure REST API version 2021-06-01-preview.
     */
    inline def getEventHubDataConnection(args: Endofunction[com.pulumi.azurenative.synapse.inputs.GetEventHubDataConnectionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.synapse.outputs.GetEventHubDataConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.GetEventHubDataConnectionArgs.builder
      com.pulumi.azurenative.synapse.SynapseFunctions.getEventHubDataConnection(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns a data connection.
     * 
     * Uses Azure REST API version 2021-06-01-preview.
     */
    inline def getEventHubDataConnectionPlain(args: Endofunction[com.pulumi.azurenative.synapse.inputs.GetEventHubDataConnectionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.synapse.outputs.GetEventHubDataConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.GetEventHubDataConnectionPlainArgs.builder
      com.pulumi.azurenative.synapse.SynapseFunctions.getEventHubDataConnectionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get an integration runtime
     * 
     * Uses Azure REST API version 2021-06-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-05-01, 2021-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native synapse [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getIntegrationRuntime(args: Endofunction[com.pulumi.azurenative.synapse.inputs.GetIntegrationRuntimeArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.synapse.outputs.GetIntegrationRuntimeResult] =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.GetIntegrationRuntimeArgs.builder
      com.pulumi.azurenative.synapse.SynapseFunctions.getIntegrationRuntime(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get an integration runtime
     * 
     * Uses Azure REST API version 2021-06-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-05-01, 2021-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native synapse [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getIntegrationRuntimePlain(args: Endofunction[com.pulumi.azurenative.synapse.inputs.GetIntegrationRuntimePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.synapse.outputs.GetIntegrationRuntimeResult] =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.GetIntegrationRuntimePlainArgs.builder
      com.pulumi.azurenative.synapse.SynapseFunctions.getIntegrationRuntimePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get connection info for an integration runtime
     * 
     * Uses Azure REST API version 2021-06-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-05-01, 2021-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native synapse [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getIntegrationRuntimeConnectionInfo(args: Endofunction[com.pulumi.azurenative.synapse.inputs.GetIntegrationRuntimeConnectionInfoArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.synapse.outputs.GetIntegrationRuntimeConnectionInfoResult] =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.GetIntegrationRuntimeConnectionInfoArgs.builder
      com.pulumi.azurenative.synapse.SynapseFunctions.getIntegrationRuntimeConnectionInfo(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get connection info for an integration runtime
     * 
     * Uses Azure REST API version 2021-06-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-05-01, 2021-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native synapse [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getIntegrationRuntimeConnectionInfoPlain(args: Endofunction[com.pulumi.azurenative.synapse.inputs.GetIntegrationRuntimeConnectionInfoPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.synapse.outputs.GetIntegrationRuntimeConnectionInfoResult] =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.GetIntegrationRuntimeConnectionInfoPlainArgs.builder
      com.pulumi.azurenative.synapse.SynapseFunctions.getIntegrationRuntimeConnectionInfoPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get object metadata from an integration runtime
     * 
     * Uses Azure REST API version 2021-06-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-05-01, 2021-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native synapse [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getIntegrationRuntimeObjectMetadatum(args: Endofunction[com.pulumi.azurenative.synapse.inputs.GetIntegrationRuntimeObjectMetadatumArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.synapse.outputs.GetIntegrationRuntimeObjectMetadatumResult] =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.GetIntegrationRuntimeObjectMetadatumArgs.builder
      com.pulumi.azurenative.synapse.SynapseFunctions.getIntegrationRuntimeObjectMetadatum(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get object metadata from an integration runtime
     * 
     * Uses Azure REST API version 2021-06-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-05-01, 2021-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native synapse [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getIntegrationRuntimeObjectMetadatumPlain(args: Endofunction[com.pulumi.azurenative.synapse.inputs.GetIntegrationRuntimeObjectMetadatumPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.synapse.outputs.GetIntegrationRuntimeObjectMetadatumResult] =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.GetIntegrationRuntimeObjectMetadatumPlainArgs.builder
      com.pulumi.azurenative.synapse.SynapseFunctions.getIntegrationRuntimeObjectMetadatumPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the integration runtime status
     * 
     * Uses Azure REST API version 2021-06-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-05-01, 2021-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native synapse [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getIntegrationRuntimeStatus(args: Endofunction[com.pulumi.azurenative.synapse.inputs.GetIntegrationRuntimeStatusArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.synapse.outputs.GetIntegrationRuntimeStatusResult] =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.GetIntegrationRuntimeStatusArgs.builder
      com.pulumi.azurenative.synapse.SynapseFunctions.getIntegrationRuntimeStatus(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the integration runtime status
     * 
     * Uses Azure REST API version 2021-06-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-05-01, 2021-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native synapse [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getIntegrationRuntimeStatusPlain(args: Endofunction[com.pulumi.azurenative.synapse.inputs.GetIntegrationRuntimeStatusPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.synapse.outputs.GetIntegrationRuntimeStatusResult] =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.GetIntegrationRuntimeStatusPlainArgs.builder
      com.pulumi.azurenative.synapse.SynapseFunctions.getIntegrationRuntimeStatusPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Returns a data connection.
     * 
     * Uses Azure REST API version 2021-06-01-preview.
     */
    inline def getIotHubDataConnection(args: Endofunction[com.pulumi.azurenative.synapse.inputs.GetIotHubDataConnectionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.synapse.outputs.GetIotHubDataConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.GetIotHubDataConnectionArgs.builder
      com.pulumi.azurenative.synapse.SynapseFunctions.getIotHubDataConnection(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns a data connection.
     * 
     * Uses Azure REST API version 2021-06-01-preview.
     */
    inline def getIotHubDataConnectionPlain(args: Endofunction[com.pulumi.azurenative.synapse.inputs.GetIotHubDataConnectionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.synapse.outputs.GetIotHubDataConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.GetIotHubDataConnectionPlainArgs.builder
      com.pulumi.azurenative.synapse.SynapseFunctions.getIotHubDataConnectionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a firewall rule
     * 
     * Uses Azure REST API version 2021-06-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-05-01, 2021-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native synapse [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getIpFirewallRule(args: Endofunction[com.pulumi.azurenative.synapse.inputs.GetIpFirewallRuleArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.synapse.outputs.GetIpFirewallRuleResult] =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.GetIpFirewallRuleArgs.builder
      com.pulumi.azurenative.synapse.SynapseFunctions.getIpFirewallRule(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a firewall rule
     * 
     * Uses Azure REST API version 2021-06-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-05-01, 2021-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native synapse [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getIpFirewallRulePlain(args: Endofunction[com.pulumi.azurenative.synapse.inputs.GetIpFirewallRulePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.synapse.outputs.GetIpFirewallRuleResult] =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.GetIpFirewallRulePlainArgs.builder
      com.pulumi.azurenative.synapse.SynapseFunctions.getIpFirewallRulePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a workspace key
     * 
     * Uses Azure REST API version 2021-06-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-05-01, 2021-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native synapse [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getKey(args: Endofunction[com.pulumi.azurenative.synapse.inputs.GetKeyArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.synapse.outputs.GetKeyResult] =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.GetKeyArgs.builder
      com.pulumi.azurenative.synapse.SynapseFunctions.getKey(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a workspace key
     * 
     * Uses Azure REST API version 2021-06-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-05-01, 2021-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native synapse [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getKeyPlain(args: Endofunction[com.pulumi.azurenative.synapse.inputs.GetKeyPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.synapse.outputs.GetKeyResult] =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.GetKeyPlainArgs.builder
      com.pulumi.azurenative.synapse.SynapseFunctions.getKeyPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a Kusto pool.
     * 
     * Uses Azure REST API version 2021-06-01-preview.
     * 
     * Other available API versions: 2021-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native synapse [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getKustoPool(args: Endofunction[com.pulumi.azurenative.synapse.inputs.GetKustoPoolArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.synapse.outputs.GetKustoPoolResult] =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.GetKustoPoolArgs.builder
      com.pulumi.azurenative.synapse.SynapseFunctions.getKustoPool(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a Kusto pool.
     * 
     * Uses Azure REST API version 2021-06-01-preview.
     * 
     * Other available API versions: 2021-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native synapse [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getKustoPoolPlain(args: Endofunction[com.pulumi.azurenative.synapse.inputs.GetKustoPoolPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.synapse.outputs.GetKustoPoolResult] =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.GetKustoPoolPlainArgs.builder
      com.pulumi.azurenative.synapse.SynapseFunctions.getKustoPoolPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Returns an attached database configuration.
     * 
     * Uses Azure REST API version 2021-06-01-preview.
     */
    inline def getKustoPoolAttachedDatabaseConfiguration(args: Endofunction[com.pulumi.azurenative.synapse.inputs.GetKustoPoolAttachedDatabaseConfigurationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.synapse.outputs.GetKustoPoolAttachedDatabaseConfigurationResult] =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.GetKustoPoolAttachedDatabaseConfigurationArgs.builder
      com.pulumi.azurenative.synapse.SynapseFunctions.getKustoPoolAttachedDatabaseConfiguration(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns an attached database configuration.
     * 
     * Uses Azure REST API version 2021-06-01-preview.
     */
    inline def getKustoPoolAttachedDatabaseConfigurationPlain(args: Endofunction[com.pulumi.azurenative.synapse.inputs.GetKustoPoolAttachedDatabaseConfigurationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.synapse.outputs.GetKustoPoolAttachedDatabaseConfigurationResult] =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.GetKustoPoolAttachedDatabaseConfigurationPlainArgs.builder
      com.pulumi.azurenative.synapse.SynapseFunctions.getKustoPoolAttachedDatabaseConfigurationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a Kusto pool database principalAssignment.
     * 
     * Uses Azure REST API version 2021-06-01-preview.
     */
    inline def getKustoPoolDatabasePrincipalAssignment(args: Endofunction[com.pulumi.azurenative.synapse.inputs.GetKustoPoolDatabasePrincipalAssignmentArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.synapse.outputs.GetKustoPoolDatabasePrincipalAssignmentResult] =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.GetKustoPoolDatabasePrincipalAssignmentArgs.builder
      com.pulumi.azurenative.synapse.SynapseFunctions.getKustoPoolDatabasePrincipalAssignment(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a Kusto pool database principalAssignment.
     * 
     * Uses Azure REST API version 2021-06-01-preview.
     */
    inline def getKustoPoolDatabasePrincipalAssignmentPlain(args: Endofunction[com.pulumi.azurenative.synapse.inputs.GetKustoPoolDatabasePrincipalAssignmentPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.synapse.outputs.GetKustoPoolDatabasePrincipalAssignmentResult] =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.GetKustoPoolDatabasePrincipalAssignmentPlainArgs.builder
      com.pulumi.azurenative.synapse.SynapseFunctions.getKustoPoolDatabasePrincipalAssignmentPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a Kusto pool principalAssignment.
     * 
     * Uses Azure REST API version 2021-06-01-preview.
     * 
     * Other available API versions: 2021-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native synapse [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getKustoPoolPrincipalAssignment(args: Endofunction[com.pulumi.azurenative.synapse.inputs.GetKustoPoolPrincipalAssignmentArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.synapse.outputs.GetKustoPoolPrincipalAssignmentResult] =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.GetKustoPoolPrincipalAssignmentArgs.builder
      com.pulumi.azurenative.synapse.SynapseFunctions.getKustoPoolPrincipalAssignment(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a Kusto pool principalAssignment.
     * 
     * Uses Azure REST API version 2021-06-01-preview.
     * 
     * Other available API versions: 2021-04-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native synapse [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getKustoPoolPrincipalAssignmentPlain(args: Endofunction[com.pulumi.azurenative.synapse.inputs.GetKustoPoolPrincipalAssignmentPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.synapse.outputs.GetKustoPoolPrincipalAssignmentResult] =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.GetKustoPoolPrincipalAssignmentPlainArgs.builder
      com.pulumi.azurenative.synapse.SynapseFunctions.getKustoPoolPrincipalAssignmentPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a private endpoint connection.
     * 
     * Uses Azure REST API version 2021-06-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-05-01, 2021-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native synapse [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPrivateEndpointConnection(args: Endofunction[com.pulumi.azurenative.synapse.inputs.GetPrivateEndpointConnectionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.synapse.outputs.GetPrivateEndpointConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.GetPrivateEndpointConnectionArgs.builder
      com.pulumi.azurenative.synapse.SynapseFunctions.getPrivateEndpointConnection(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a private endpoint connection.
     * 
     * Uses Azure REST API version 2021-06-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-05-01, 2021-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native synapse [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPrivateEndpointConnectionPlain(args: Endofunction[com.pulumi.azurenative.synapse.inputs.GetPrivateEndpointConnectionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.synapse.outputs.GetPrivateEndpointConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.GetPrivateEndpointConnectionPlainArgs.builder
      com.pulumi.azurenative.synapse.SynapseFunctions.getPrivateEndpointConnectionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a privateLinkHub
     * 
     * Uses Azure REST API version 2021-06-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-05-01, 2021-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native synapse [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPrivateLinkHub(args: Endofunction[com.pulumi.azurenative.synapse.inputs.GetPrivateLinkHubArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.synapse.outputs.GetPrivateLinkHubResult] =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.GetPrivateLinkHubArgs.builder
      com.pulumi.azurenative.synapse.SynapseFunctions.getPrivateLinkHub(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a privateLinkHub
     * 
     * Uses Azure REST API version 2021-06-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-05-01, 2021-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native synapse [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPrivateLinkHubPlain(args: Endofunction[com.pulumi.azurenative.synapse.inputs.GetPrivateLinkHubPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.synapse.outputs.GetPrivateLinkHubResult] =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.GetPrivateLinkHubPlainArgs.builder
      com.pulumi.azurenative.synapse.SynapseFunctions.getPrivateLinkHubPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Returns a database.
     * 
     * Uses Azure REST API version 2021-06-01-preview.
     */
    inline def getReadOnlyFollowingDatabase(args: Endofunction[com.pulumi.azurenative.synapse.inputs.GetReadOnlyFollowingDatabaseArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.synapse.outputs.GetReadOnlyFollowingDatabaseResult] =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.GetReadOnlyFollowingDatabaseArgs.builder
      com.pulumi.azurenative.synapse.SynapseFunctions.getReadOnlyFollowingDatabase(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns a database.
     * 
     * Uses Azure REST API version 2021-06-01-preview.
     */
    inline def getReadOnlyFollowingDatabasePlain(args: Endofunction[com.pulumi.azurenative.synapse.inputs.GetReadOnlyFollowingDatabasePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.synapse.outputs.GetReadOnlyFollowingDatabaseResult] =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.GetReadOnlyFollowingDatabasePlainArgs.builder
      com.pulumi.azurenative.synapse.SynapseFunctions.getReadOnlyFollowingDatabasePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Returns a database.
     * 
     * Uses Azure REST API version 2021-06-01-preview.
     */
    inline def getReadWriteDatabase(args: Endofunction[com.pulumi.azurenative.synapse.inputs.GetReadWriteDatabaseArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.synapse.outputs.GetReadWriteDatabaseResult] =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.GetReadWriteDatabaseArgs.builder
      com.pulumi.azurenative.synapse.SynapseFunctions.getReadWriteDatabase(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns a database.
     * 
     * Uses Azure REST API version 2021-06-01-preview.
     */
    inline def getReadWriteDatabasePlain(args: Endofunction[com.pulumi.azurenative.synapse.inputs.GetReadWriteDatabasePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.synapse.outputs.GetReadWriteDatabaseResult] =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.GetReadWriteDatabasePlainArgs.builder
      com.pulumi.azurenative.synapse.SynapseFunctions.getReadWriteDatabasePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get SQL pool properties
     * 
     * Uses Azure REST API version 2021-06-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-05-01, 2021-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native synapse [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSqlPool(args: Endofunction[com.pulumi.azurenative.synapse.inputs.GetSqlPoolArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.synapse.outputs.GetSqlPoolResult] =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.GetSqlPoolArgs.builder
      com.pulumi.azurenative.synapse.SynapseFunctions.getSqlPool(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get SQL pool properties
     * 
     * Uses Azure REST API version 2021-06-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-05-01, 2021-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native synapse [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSqlPoolPlain(args: Endofunction[com.pulumi.azurenative.synapse.inputs.GetSqlPoolPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.synapse.outputs.GetSqlPoolResult] =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.GetSqlPoolPlainArgs.builder
      com.pulumi.azurenative.synapse.SynapseFunctions.getSqlPoolPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the sensitivity label of a given column
     * 
     * Uses Azure REST API version 2021-06-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-05-01, 2021-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native synapse [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSqlPoolSensitivityLabel(args: Endofunction[com.pulumi.azurenative.synapse.inputs.GetSqlPoolSensitivityLabelArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.synapse.outputs.GetSqlPoolSensitivityLabelResult] =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.GetSqlPoolSensitivityLabelArgs.builder
      com.pulumi.azurenative.synapse.SynapseFunctions.getSqlPoolSensitivityLabel(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the sensitivity label of a given column
     * 
     * Uses Azure REST API version 2021-06-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-05-01, 2021-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native synapse [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSqlPoolSensitivityLabelPlain(args: Endofunction[com.pulumi.azurenative.synapse.inputs.GetSqlPoolSensitivityLabelPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.synapse.outputs.GetSqlPoolSensitivityLabelResult] =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.GetSqlPoolSensitivityLabelPlainArgs.builder
      com.pulumi.azurenative.synapse.SynapseFunctions.getSqlPoolSensitivityLabelPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a SQL pool&#39;s transparent data encryption configuration.
     * 
     * Uses Azure REST API version 2021-06-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-05-01, 2021-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native synapse [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSqlPoolTransparentDataEncryption(args: Endofunction[com.pulumi.azurenative.synapse.inputs.GetSqlPoolTransparentDataEncryptionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.synapse.outputs.GetSqlPoolTransparentDataEncryptionResult] =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.GetSqlPoolTransparentDataEncryptionArgs.builder
      com.pulumi.azurenative.synapse.SynapseFunctions.getSqlPoolTransparentDataEncryption(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a SQL pool&#39;s transparent data encryption configuration.
     * 
     * Uses Azure REST API version 2021-06-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-05-01, 2021-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native synapse [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSqlPoolTransparentDataEncryptionPlain(args: Endofunction[com.pulumi.azurenative.synapse.inputs.GetSqlPoolTransparentDataEncryptionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.synapse.outputs.GetSqlPoolTransparentDataEncryptionResult] =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.GetSqlPoolTransparentDataEncryptionPlainArgs.builder
      com.pulumi.azurenative.synapse.SynapseFunctions.getSqlPoolTransparentDataEncryptionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the Sql pool&#39;s vulnerability assessment.
     * 
     * Uses Azure REST API version 2021-06-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-05-01, 2021-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native synapse [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSqlPoolVulnerabilityAssessment(args: Endofunction[com.pulumi.azurenative.synapse.inputs.GetSqlPoolVulnerabilityAssessmentArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.synapse.outputs.GetSqlPoolVulnerabilityAssessmentResult] =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.GetSqlPoolVulnerabilityAssessmentArgs.builder
      com.pulumi.azurenative.synapse.SynapseFunctions.getSqlPoolVulnerabilityAssessment(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the Sql pool&#39;s vulnerability assessment.
     * 
     * Uses Azure REST API version 2021-06-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-05-01, 2021-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native synapse [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSqlPoolVulnerabilityAssessmentPlain(args: Endofunction[com.pulumi.azurenative.synapse.inputs.GetSqlPoolVulnerabilityAssessmentPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.synapse.outputs.GetSqlPoolVulnerabilityAssessmentResult] =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.GetSqlPoolVulnerabilityAssessmentPlainArgs.builder
      com.pulumi.azurenative.synapse.SynapseFunctions.getSqlPoolVulnerabilityAssessmentPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a SqlPool&#39;s vulnerability assessment rule baseline.
     * 
     * Uses Azure REST API version 2021-06-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-05-01, 2021-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native synapse [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSqlPoolVulnerabilityAssessmentRuleBaseline(args: Endofunction[com.pulumi.azurenative.synapse.inputs.GetSqlPoolVulnerabilityAssessmentRuleBaselineArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.synapse.outputs.GetSqlPoolVulnerabilityAssessmentRuleBaselineResult] =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.GetSqlPoolVulnerabilityAssessmentRuleBaselineArgs.builder
      com.pulumi.azurenative.synapse.SynapseFunctions.getSqlPoolVulnerabilityAssessmentRuleBaseline(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a SqlPool&#39;s vulnerability assessment rule baseline.
     * 
     * Uses Azure REST API version 2021-06-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-05-01, 2021-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native synapse [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSqlPoolVulnerabilityAssessmentRuleBaselinePlain(args: Endofunction[com.pulumi.azurenative.synapse.inputs.GetSqlPoolVulnerabilityAssessmentRuleBaselinePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.synapse.outputs.GetSqlPoolVulnerabilityAssessmentRuleBaselineResult] =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.GetSqlPoolVulnerabilityAssessmentRuleBaselinePlainArgs.builder
      com.pulumi.azurenative.synapse.SynapseFunctions.getSqlPoolVulnerabilityAssessmentRuleBaselinePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a workload classifier of Sql pool&#39;s workload group.
     * 
     * Uses Azure REST API version 2021-06-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-05-01, 2021-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native synapse [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSqlPoolWorkloadClassifier(args: Endofunction[com.pulumi.azurenative.synapse.inputs.GetSqlPoolWorkloadClassifierArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.synapse.outputs.GetSqlPoolWorkloadClassifierResult] =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.GetSqlPoolWorkloadClassifierArgs.builder
      com.pulumi.azurenative.synapse.SynapseFunctions.getSqlPoolWorkloadClassifier(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a workload classifier of Sql pool&#39;s workload group.
     * 
     * Uses Azure REST API version 2021-06-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-05-01, 2021-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native synapse [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSqlPoolWorkloadClassifierPlain(args: Endofunction[com.pulumi.azurenative.synapse.inputs.GetSqlPoolWorkloadClassifierPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.synapse.outputs.GetSqlPoolWorkloadClassifierResult] =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.GetSqlPoolWorkloadClassifierPlainArgs.builder
      com.pulumi.azurenative.synapse.SynapseFunctions.getSqlPoolWorkloadClassifierPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a Sql pool&#39;s workload group.
     * 
     * Uses Azure REST API version 2021-06-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-05-01, 2021-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native synapse [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSqlPoolWorkloadGroup(args: Endofunction[com.pulumi.azurenative.synapse.inputs.GetSqlPoolWorkloadGroupArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.synapse.outputs.GetSqlPoolWorkloadGroupResult] =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.GetSqlPoolWorkloadGroupArgs.builder
      com.pulumi.azurenative.synapse.SynapseFunctions.getSqlPoolWorkloadGroup(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Sql pool&#39;s workload group.
     * 
     * Uses Azure REST API version 2021-06-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-05-01, 2021-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native synapse [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSqlPoolWorkloadGroupPlain(args: Endofunction[com.pulumi.azurenative.synapse.inputs.GetSqlPoolWorkloadGroupPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.synapse.outputs.GetSqlPoolWorkloadGroupResult] =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.GetSqlPoolWorkloadGroupPlainArgs.builder
      com.pulumi.azurenative.synapse.SynapseFunctions.getSqlPoolWorkloadGroupPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a workspace
     * 
     * Uses Azure REST API version 2021-06-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-05-01, 2021-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native synapse [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkspace(args: Endofunction[com.pulumi.azurenative.synapse.inputs.GetWorkspaceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.synapse.outputs.GetWorkspaceResult] =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.GetWorkspaceArgs.builder
      com.pulumi.azurenative.synapse.SynapseFunctions.getWorkspace(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a workspace
     * 
     * Uses Azure REST API version 2021-06-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-05-01, 2021-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native synapse [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkspacePlain(args: Endofunction[com.pulumi.azurenative.synapse.inputs.GetWorkspacePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.synapse.outputs.GetWorkspaceResult] =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.GetWorkspacePlainArgs.builder
      com.pulumi.azurenative.synapse.SynapseFunctions.getWorkspacePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a workspace active directory admin
     * 
     * Uses Azure REST API version 2021-06-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-05-01, 2021-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native synapse [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkspaceAadAdmin(args: Endofunction[com.pulumi.azurenative.synapse.inputs.GetWorkspaceAadAdminArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.synapse.outputs.GetWorkspaceAadAdminResult] =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.GetWorkspaceAadAdminArgs.builder
      com.pulumi.azurenative.synapse.SynapseFunctions.getWorkspaceAadAdmin(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a workspace active directory admin
     * 
     * Uses Azure REST API version 2021-06-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-05-01, 2021-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native synapse [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkspaceAadAdminPlain(args: Endofunction[com.pulumi.azurenative.synapse.inputs.GetWorkspaceAadAdminPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.synapse.outputs.GetWorkspaceAadAdminResult] =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.GetWorkspaceAadAdminPlainArgs.builder
      com.pulumi.azurenative.synapse.SynapseFunctions.getWorkspaceAadAdminPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get workspace managed sql server&#39;s vulnerability assessment.
     * 
     * Uses Azure REST API version 2021-06-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-05-01, 2021-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native synapse [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkspaceManagedSqlServerVulnerabilityAssessment(args: Endofunction[com.pulumi.azurenative.synapse.inputs.GetWorkspaceManagedSqlServerVulnerabilityAssessmentArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.synapse.outputs.GetWorkspaceManagedSqlServerVulnerabilityAssessmentResult] =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.GetWorkspaceManagedSqlServerVulnerabilityAssessmentArgs.builder
      com.pulumi.azurenative.synapse.SynapseFunctions.getWorkspaceManagedSqlServerVulnerabilityAssessment(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get workspace managed sql server&#39;s vulnerability assessment.
     * 
     * Uses Azure REST API version 2021-06-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-05-01, 2021-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native synapse [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkspaceManagedSqlServerVulnerabilityAssessmentPlain(args: Endofunction[com.pulumi.azurenative.synapse.inputs.GetWorkspaceManagedSqlServerVulnerabilityAssessmentPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.synapse.outputs.GetWorkspaceManagedSqlServerVulnerabilityAssessmentResult] =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.GetWorkspaceManagedSqlServerVulnerabilityAssessmentPlainArgs.builder
      com.pulumi.azurenative.synapse.SynapseFunctions.getWorkspaceManagedSqlServerVulnerabilityAssessmentPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a workspace SQL active directory admin
     * 
     * Uses Azure REST API version 2021-06-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-05-01, 2021-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native synapse [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkspaceSqlAadAdmin(args: Endofunction[com.pulumi.azurenative.synapse.inputs.GetWorkspaceSqlAadAdminArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.synapse.outputs.GetWorkspaceSqlAadAdminResult] =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.GetWorkspaceSqlAadAdminArgs.builder
      com.pulumi.azurenative.synapse.SynapseFunctions.getWorkspaceSqlAadAdmin(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a workspace SQL active directory admin
     * 
     * Uses Azure REST API version 2021-06-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-05-01, 2021-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native synapse [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkspaceSqlAadAdminPlain(args: Endofunction[com.pulumi.azurenative.synapse.inputs.GetWorkspaceSqlAadAdminPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.synapse.outputs.GetWorkspaceSqlAadAdminResult] =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.GetWorkspaceSqlAadAdminPlainArgs.builder
      com.pulumi.azurenative.synapse.SynapseFunctions.getWorkspaceSqlAadAdminPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * List authentication keys in an integration runtime
     * 
     * Uses Azure REST API version 2021-06-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-05-01, 2021-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native synapse [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listIntegrationRuntimeAuthKey(args: Endofunction[com.pulumi.azurenative.synapse.inputs.ListIntegrationRuntimeAuthKeyArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.synapse.outputs.ListIntegrationRuntimeAuthKeyResult] =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.ListIntegrationRuntimeAuthKeyArgs.builder
      com.pulumi.azurenative.synapse.SynapseFunctions.listIntegrationRuntimeAuthKey(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * List authentication keys in an integration runtime
     * 
     * Uses Azure REST API version 2021-06-01.
     * 
     * Other available API versions: 2021-04-01-preview, 2021-05-01, 2021-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native synapse [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listIntegrationRuntimeAuthKeyPlain(args: Endofunction[com.pulumi.azurenative.synapse.inputs.ListIntegrationRuntimeAuthKeyPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.synapse.outputs.ListIntegrationRuntimeAuthKeyResult] =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.ListIntegrationRuntimeAuthKeyPlainArgs.builder
      com.pulumi.azurenative.synapse.SynapseFunctions.listIntegrationRuntimeAuthKeyPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Returns a list of databases that are owned by this Kusto Pool and were followed by another Kusto Pool.
     * 
     * Uses Azure REST API version 2021-06-01-preview.
     */
    inline def listKustoPoolFollowerDatabases(args: Endofunction[com.pulumi.azurenative.synapse.inputs.ListKustoPoolFollowerDatabasesArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.synapse.outputs.ListKustoPoolFollowerDatabasesResult] =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.ListKustoPoolFollowerDatabasesArgs.builder
      com.pulumi.azurenative.synapse.SynapseFunctions.listKustoPoolFollowerDatabases(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns a list of databases that are owned by this Kusto Pool and were followed by another Kusto Pool.
     * 
     * Uses Azure REST API version 2021-06-01-preview.
     */
    inline def listKustoPoolFollowerDatabasesPlain(args: Endofunction[com.pulumi.azurenative.synapse.inputs.ListKustoPoolFollowerDatabasesPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.synapse.outputs.ListKustoPoolFollowerDatabasesResult] =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.ListKustoPoolFollowerDatabasesPlainArgs.builder
      com.pulumi.azurenative.synapse.SynapseFunctions.listKustoPoolFollowerDatabasesPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Returns a list of language extensions that can run within KQL queries.
     * 
     * Uses Azure REST API version 2021-06-01-preview.
     */
    inline def listKustoPoolLanguageExtensions(args: Endofunction[com.pulumi.azurenative.synapse.inputs.ListKustoPoolLanguageExtensionsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.synapse.outputs.ListKustoPoolLanguageExtensionsResult] =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.ListKustoPoolLanguageExtensionsArgs.builder
      com.pulumi.azurenative.synapse.SynapseFunctions.listKustoPoolLanguageExtensions(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns a list of language extensions that can run within KQL queries.
     * 
     * Uses Azure REST API version 2021-06-01-preview.
     */
    inline def listKustoPoolLanguageExtensionsPlain(args: Endofunction[com.pulumi.azurenative.synapse.inputs.ListKustoPoolLanguageExtensionsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.synapse.outputs.ListKustoPoolLanguageExtensionsResult] =
      val argsBuilder = com.pulumi.azurenative.synapse.inputs.ListKustoPoolLanguageExtensionsPlainArgs.builder
      com.pulumi.azurenative.synapse.SynapseFunctions.listKustoPoolLanguageExtensionsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * A workspace
   * 
   * Uses Azure REST API version 2021-06-01. In version 2.x of the Azure Native provider, it used API version 2021-06-01.
   * 
   * Other available API versions: 2021-04-01-preview, 2021-05-01, 2021-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native synapse [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   * ## Import
   * 
   * An existing resource can be imported using its type token, name, and identifier, e.g.
   * 
   * ```sh
   * \$ pulumi import azure-native:synapse:Workspace workspace1 /subscriptions/{subscriptionId}/resourceGroups/{resourceGroupName}/providers/Microsoft.Synapse/workspaces/{workspaceName}
   * ```
   */
  inline def Workspace(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.synapse.WorkspaceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.synapse.WorkspaceArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.synapse.Workspace(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Workspace active directory administrator
   * 
   * Uses Azure REST API version 2021-06-01. In version 2.x of the Azure Native provider, it used API version 2021-06-01.
   * 
   * Other available API versions: 2021-04-01-preview, 2021-05-01, 2021-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native synapse [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def WorkspaceAadAdmin(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.synapse.WorkspaceAadAdminArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.synapse.WorkspaceAadAdminArgs.builder
    com.pulumi.azurenative.synapse.WorkspaceAadAdmin(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A server vulnerability assessment.
   * 
   * Uses Azure REST API version 2021-06-01. In version 2.x of the Azure Native provider, it used API version 2021-06-01.
   * 
   * Other available API versions: 2021-04-01-preview, 2021-05-01, 2021-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native synapse [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def WorkspaceManagedSqlServerVulnerabilityAssessment(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.synapse.WorkspaceManagedSqlServerVulnerabilityAssessmentArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.synapse.WorkspaceManagedSqlServerVulnerabilityAssessmentArgs.builder
    com.pulumi.azurenative.synapse.WorkspaceManagedSqlServerVulnerabilityAssessment(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Workspace active directory administrator
   * 
   * Uses Azure REST API version 2021-06-01. In version 2.x of the Azure Native provider, it used API version 2021-06-01.
   * 
   * Other available API versions: 2021-04-01-preview, 2021-05-01, 2021-06-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native synapse [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   * 
   * Note: SQL AAD Admin is configured automatically during workspace creation and assigned to the current user. One can&#39;t add more admins with this resource unless you manually delete the current SQL AAD Admin.
   */
  inline def WorkspaceSqlAadAdmin(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.synapse.WorkspaceSqlAadAdminArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.synapse.WorkspaceSqlAadAdminArgs.builder
    com.pulumi.azurenative.synapse.WorkspaceSqlAadAdmin(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
