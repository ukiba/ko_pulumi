package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object customerinsights:
  /**
   * The connector resource format.
   * 
   * Uses Azure REST API version 2017-04-26. In version 2.x of the Azure Native provider, it used API version 2017-04-26.
   */
  inline def Connector(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.customerinsights.ConnectorArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.customerinsights.ConnectorArgs.builder
    com.pulumi.azurenative.customerinsights.Connector(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The connector mapping resource format.
   * 
   * Uses Azure REST API version 2017-04-26. In version 2.x of the Azure Native provider, it used API version 2017-04-26.
   */
  inline def ConnectorMapping(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.customerinsights.ConnectorMappingArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.customerinsights.ConnectorMappingArgs.builder
    com.pulumi.azurenative.customerinsights.ConnectorMapping(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object CustomerinsightsFunctions:
    /**
     * Gets a connector in the hub.
     * 
     * Uses Azure REST API version 2017-04-26.
     */
    inline def getConnector(args: Endofunction[com.pulumi.azurenative.customerinsights.inputs.GetConnectorArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.customerinsights.outputs.GetConnectorResult] =
      val argsBuilder = com.pulumi.azurenative.customerinsights.inputs.GetConnectorArgs.builder
      com.pulumi.azurenative.customerinsights.CustomerinsightsFunctions.getConnector(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a connector in the hub.
     * 
     * Uses Azure REST API version 2017-04-26.
     */
    inline def getConnectorPlain(args: Endofunction[com.pulumi.azurenative.customerinsights.inputs.GetConnectorPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.customerinsights.outputs.GetConnectorResult] =
      val argsBuilder = com.pulumi.azurenative.customerinsights.inputs.GetConnectorPlainArgs.builder
      com.pulumi.azurenative.customerinsights.CustomerinsightsFunctions.getConnectorPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a connector mapping in the connector.
     * 
     * Uses Azure REST API version 2017-04-26.
     */
    inline def getConnectorMapping(args: Endofunction[com.pulumi.azurenative.customerinsights.inputs.GetConnectorMappingArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.customerinsights.outputs.GetConnectorMappingResult] =
      val argsBuilder = com.pulumi.azurenative.customerinsights.inputs.GetConnectorMappingArgs.builder
      com.pulumi.azurenative.customerinsights.CustomerinsightsFunctions.getConnectorMapping(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a connector mapping in the connector.
     * 
     * Uses Azure REST API version 2017-04-26.
     */
    inline def getConnectorMappingPlain(args: Endofunction[com.pulumi.azurenative.customerinsights.inputs.GetConnectorMappingPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.customerinsights.outputs.GetConnectorMappingResult] =
      val argsBuilder = com.pulumi.azurenative.customerinsights.inputs.GetConnectorMappingPlainArgs.builder
      com.pulumi.azurenative.customerinsights.CustomerinsightsFunctions.getConnectorMappingPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets information about the specified hub.
     * 
     * Uses Azure REST API version 2017-04-26.
     */
    inline def getHub(args: Endofunction[com.pulumi.azurenative.customerinsights.inputs.GetHubArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.customerinsights.outputs.GetHubResult] =
      val argsBuilder = com.pulumi.azurenative.customerinsights.inputs.GetHubArgs.builder
      com.pulumi.azurenative.customerinsights.CustomerinsightsFunctions.getHub(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets information about the specified hub.
     * 
     * Uses Azure REST API version 2017-04-26.
     */
    inline def getHubPlain(args: Endofunction[com.pulumi.azurenative.customerinsights.inputs.GetHubPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.customerinsights.outputs.GetHubResult] =
      val argsBuilder = com.pulumi.azurenative.customerinsights.inputs.GetHubPlainArgs.builder
      com.pulumi.azurenative.customerinsights.CustomerinsightsFunctions.getHubPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets data image upload URL.
     * 
     * Uses Azure REST API version 2017-04-26.
     */
    inline def getImageUploadUrlForData(args: Endofunction[com.pulumi.azurenative.customerinsights.inputs.GetImageUploadUrlForDataArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.customerinsights.outputs.GetImageUploadUrlForDataResult] =
      val argsBuilder = com.pulumi.azurenative.customerinsights.inputs.GetImageUploadUrlForDataArgs.builder
      com.pulumi.azurenative.customerinsights.CustomerinsightsFunctions.getImageUploadUrlForData(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets data image upload URL.
     * 
     * Uses Azure REST API version 2017-04-26.
     */
    inline def getImageUploadUrlForDataPlain(args: Endofunction[com.pulumi.azurenative.customerinsights.inputs.GetImageUploadUrlForDataPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.customerinsights.outputs.GetImageUploadUrlForDataResult] =
      val argsBuilder = com.pulumi.azurenative.customerinsights.inputs.GetImageUploadUrlForDataPlainArgs.builder
      com.pulumi.azurenative.customerinsights.CustomerinsightsFunctions.getImageUploadUrlForDataPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets entity type (profile or interaction) image upload URL.
     * 
     * Uses Azure REST API version 2017-04-26.
     */
    inline def getImageUploadUrlForEntityType(args: Endofunction[com.pulumi.azurenative.customerinsights.inputs.GetImageUploadUrlForEntityTypeArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.customerinsights.outputs.GetImageUploadUrlForEntityTypeResult] =
      val argsBuilder = com.pulumi.azurenative.customerinsights.inputs.GetImageUploadUrlForEntityTypeArgs.builder
      com.pulumi.azurenative.customerinsights.CustomerinsightsFunctions.getImageUploadUrlForEntityType(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets entity type (profile or interaction) image upload URL.
     * 
     * Uses Azure REST API version 2017-04-26.
     */
    inline def getImageUploadUrlForEntityTypePlain(args: Endofunction[com.pulumi.azurenative.customerinsights.inputs.GetImageUploadUrlForEntityTypePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.customerinsights.outputs.GetImageUploadUrlForEntityTypeResult] =
      val argsBuilder = com.pulumi.azurenative.customerinsights.inputs.GetImageUploadUrlForEntityTypePlainArgs.builder
      com.pulumi.azurenative.customerinsights.CustomerinsightsFunctions.getImageUploadUrlForEntityTypePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a KPI in the hub.
     * 
     * Uses Azure REST API version 2017-04-26.
     */
    inline def getKpi(args: Endofunction[com.pulumi.azurenative.customerinsights.inputs.GetKpiArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.customerinsights.outputs.GetKpiResult] =
      val argsBuilder = com.pulumi.azurenative.customerinsights.inputs.GetKpiArgs.builder
      com.pulumi.azurenative.customerinsights.CustomerinsightsFunctions.getKpi(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a KPI in the hub.
     * 
     * Uses Azure REST API version 2017-04-26.
     */
    inline def getKpiPlain(args: Endofunction[com.pulumi.azurenative.customerinsights.inputs.GetKpiPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.customerinsights.outputs.GetKpiResult] =
      val argsBuilder = com.pulumi.azurenative.customerinsights.inputs.GetKpiPlainArgs.builder
      com.pulumi.azurenative.customerinsights.CustomerinsightsFunctions.getKpiPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a link in the hub.
     * 
     * Uses Azure REST API version 2017-04-26.
     */
    inline def getLink(args: Endofunction[com.pulumi.azurenative.customerinsights.inputs.GetLinkArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.customerinsights.outputs.GetLinkResult] =
      val argsBuilder = com.pulumi.azurenative.customerinsights.inputs.GetLinkArgs.builder
      com.pulumi.azurenative.customerinsights.CustomerinsightsFunctions.getLink(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a link in the hub.
     * 
     * Uses Azure REST API version 2017-04-26.
     */
    inline def getLinkPlain(args: Endofunction[com.pulumi.azurenative.customerinsights.inputs.GetLinkPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.customerinsights.outputs.GetLinkResult] =
      val argsBuilder = com.pulumi.azurenative.customerinsights.inputs.GetLinkPlainArgs.builder
      com.pulumi.azurenative.customerinsights.CustomerinsightsFunctions.getLinkPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a Prediction in the hub.
     * 
     * Uses Azure REST API version 2017-04-26.
     */
    inline def getPrediction(args: Endofunction[com.pulumi.azurenative.customerinsights.inputs.GetPredictionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.customerinsights.outputs.GetPredictionResult] =
      val argsBuilder = com.pulumi.azurenative.customerinsights.inputs.GetPredictionArgs.builder
      com.pulumi.azurenative.customerinsights.CustomerinsightsFunctions.getPrediction(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a Prediction in the hub.
     * 
     * Uses Azure REST API version 2017-04-26.
     */
    inline def getPredictionPlain(args: Endofunction[com.pulumi.azurenative.customerinsights.inputs.GetPredictionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.customerinsights.outputs.GetPredictionResult] =
      val argsBuilder = com.pulumi.azurenative.customerinsights.inputs.GetPredictionPlainArgs.builder
      com.pulumi.azurenative.customerinsights.CustomerinsightsFunctions.getPredictionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets model status of the prediction.
     * 
     * Uses Azure REST API version 2017-04-26.
     */
    inline def getPredictionModelStatus(args: Endofunction[com.pulumi.azurenative.customerinsights.inputs.GetPredictionModelStatusArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.customerinsights.outputs.GetPredictionModelStatusResult] =
      val argsBuilder = com.pulumi.azurenative.customerinsights.inputs.GetPredictionModelStatusArgs.builder
      com.pulumi.azurenative.customerinsights.CustomerinsightsFunctions.getPredictionModelStatus(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets model status of the prediction.
     * 
     * Uses Azure REST API version 2017-04-26.
     */
    inline def getPredictionModelStatusPlain(args: Endofunction[com.pulumi.azurenative.customerinsights.inputs.GetPredictionModelStatusPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.customerinsights.outputs.GetPredictionModelStatusResult] =
      val argsBuilder = com.pulumi.azurenative.customerinsights.inputs.GetPredictionModelStatusPlainArgs.builder
      com.pulumi.azurenative.customerinsights.CustomerinsightsFunctions.getPredictionModelStatusPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets training results.
     * 
     * Uses Azure REST API version 2017-04-26.
     */
    inline def getPredictionTrainingResults(args: Endofunction[com.pulumi.azurenative.customerinsights.inputs.GetPredictionTrainingResultsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.customerinsights.outputs.GetPredictionTrainingResultsResult] =
      val argsBuilder = com.pulumi.azurenative.customerinsights.inputs.GetPredictionTrainingResultsArgs.builder
      com.pulumi.azurenative.customerinsights.CustomerinsightsFunctions.getPredictionTrainingResults(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets training results.
     * 
     * Uses Azure REST API version 2017-04-26.
     */
    inline def getPredictionTrainingResultsPlain(args: Endofunction[com.pulumi.azurenative.customerinsights.inputs.GetPredictionTrainingResultsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.customerinsights.outputs.GetPredictionTrainingResultsResult] =
      val argsBuilder = com.pulumi.azurenative.customerinsights.inputs.GetPredictionTrainingResultsPlainArgs.builder
      com.pulumi.azurenative.customerinsights.CustomerinsightsFunctions.getPredictionTrainingResultsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets information about the specified profile.
     * 
     * Uses Azure REST API version 2017-04-26.
     */
    inline def getProfile(args: Endofunction[com.pulumi.azurenative.customerinsights.inputs.GetProfileArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.customerinsights.outputs.GetProfileResult] =
      val argsBuilder = com.pulumi.azurenative.customerinsights.inputs.GetProfileArgs.builder
      com.pulumi.azurenative.customerinsights.CustomerinsightsFunctions.getProfile(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets information about the specified profile.
     * 
     * Uses Azure REST API version 2017-04-26.
     */
    inline def getProfilePlain(args: Endofunction[com.pulumi.azurenative.customerinsights.inputs.GetProfilePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.customerinsights.outputs.GetProfileResult] =
      val argsBuilder = com.pulumi.azurenative.customerinsights.inputs.GetProfilePlainArgs.builder
      com.pulumi.azurenative.customerinsights.CustomerinsightsFunctions.getProfilePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets information about the specified relationship.
     * 
     * Uses Azure REST API version 2017-04-26.
     */
    inline def getRelationship(args: Endofunction[com.pulumi.azurenative.customerinsights.inputs.GetRelationshipArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.customerinsights.outputs.GetRelationshipResult] =
      val argsBuilder = com.pulumi.azurenative.customerinsights.inputs.GetRelationshipArgs.builder
      com.pulumi.azurenative.customerinsights.CustomerinsightsFunctions.getRelationship(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets information about the specified relationship.
     * 
     * Uses Azure REST API version 2017-04-26.
     */
    inline def getRelationshipPlain(args: Endofunction[com.pulumi.azurenative.customerinsights.inputs.GetRelationshipPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.customerinsights.outputs.GetRelationshipResult] =
      val argsBuilder = com.pulumi.azurenative.customerinsights.inputs.GetRelationshipPlainArgs.builder
      com.pulumi.azurenative.customerinsights.CustomerinsightsFunctions.getRelationshipPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets information about the specified relationship Link.
     * 
     * Uses Azure REST API version 2017-04-26.
     */
    inline def getRelationshipLink(args: Endofunction[com.pulumi.azurenative.customerinsights.inputs.GetRelationshipLinkArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.customerinsights.outputs.GetRelationshipLinkResult] =
      val argsBuilder = com.pulumi.azurenative.customerinsights.inputs.GetRelationshipLinkArgs.builder
      com.pulumi.azurenative.customerinsights.CustomerinsightsFunctions.getRelationshipLink(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets information about the specified relationship Link.
     * 
     * Uses Azure REST API version 2017-04-26.
     */
    inline def getRelationshipLinkPlain(args: Endofunction[com.pulumi.azurenative.customerinsights.inputs.GetRelationshipLinkPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.customerinsights.outputs.GetRelationshipLinkResult] =
      val argsBuilder = com.pulumi.azurenative.customerinsights.inputs.GetRelationshipLinkPlainArgs.builder
      com.pulumi.azurenative.customerinsights.CustomerinsightsFunctions.getRelationshipLinkPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the role assignment in the hub.
     * 
     * Uses Azure REST API version 2017-04-26.
     */
    inline def getRoleAssignment(args: Endofunction[com.pulumi.azurenative.customerinsights.inputs.GetRoleAssignmentArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.customerinsights.outputs.GetRoleAssignmentResult] =
      val argsBuilder = com.pulumi.azurenative.customerinsights.inputs.GetRoleAssignmentArgs.builder
      com.pulumi.azurenative.customerinsights.CustomerinsightsFunctions.getRoleAssignment(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the role assignment in the hub.
     * 
     * Uses Azure REST API version 2017-04-26.
     */
    inline def getRoleAssignmentPlain(args: Endofunction[com.pulumi.azurenative.customerinsights.inputs.GetRoleAssignmentPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.customerinsights.outputs.GetRoleAssignmentResult] =
      val argsBuilder = com.pulumi.azurenative.customerinsights.inputs.GetRoleAssignmentPlainArgs.builder
      com.pulumi.azurenative.customerinsights.CustomerinsightsFunctions.getRoleAssignmentPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a view in the hub.
     * 
     * Uses Azure REST API version 2017-04-26.
     */
    inline def getView(args: Endofunction[com.pulumi.azurenative.customerinsights.inputs.GetViewArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.customerinsights.outputs.GetViewResult] =
      val argsBuilder = com.pulumi.azurenative.customerinsights.inputs.GetViewArgs.builder
      com.pulumi.azurenative.customerinsights.CustomerinsightsFunctions.getView(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a view in the hub.
     * 
     * Uses Azure REST API version 2017-04-26.
     */
    inline def getViewPlain(args: Endofunction[com.pulumi.azurenative.customerinsights.inputs.GetViewPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.customerinsights.outputs.GetViewResult] =
      val argsBuilder = com.pulumi.azurenative.customerinsights.inputs.GetViewPlainArgs.builder
      com.pulumi.azurenative.customerinsights.CustomerinsightsFunctions.getViewPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * Hub resource.
   * 
   * Uses Azure REST API version 2017-04-26. In version 2.x of the Azure Native provider, it used API version 2017-04-26.
   */
  inline def Hub(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.customerinsights.HubArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.customerinsights.HubArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.customerinsights.Hub(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The KPI resource format.
   * 
   * Uses Azure REST API version 2017-04-26. In version 2.x of the Azure Native provider, it used API version 2017-04-26.
   */
  inline def Kpi(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.customerinsights.KpiArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.customerinsights.KpiArgs.builder
    com.pulumi.azurenative.customerinsights.Kpi(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The link resource format.
   * 
   * Uses Azure REST API version 2017-04-26. In version 2.x of the Azure Native provider, it used API version 2017-04-26.
   */
  inline def Link(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.customerinsights.LinkArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.customerinsights.LinkArgs.builder
    com.pulumi.azurenative.customerinsights.Link(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The prediction resource format.
   * 
   * Uses Azure REST API version 2017-04-26. In version 2.x of the Azure Native provider, it used API version 2017-04-26.
   */
  inline def Prediction(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.customerinsights.PredictionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.customerinsights.PredictionArgs.builder
    com.pulumi.azurenative.customerinsights.Prediction(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The profile resource format.
   * 
   * Uses Azure REST API version 2017-04-26. In version 2.x of the Azure Native provider, it used API version 2017-04-26.
   */
  inline def Profile(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.customerinsights.ProfileArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.customerinsights.ProfileArgs.builder
    com.pulumi.azurenative.customerinsights.Profile(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The relationship resource format.
   * 
   * Uses Azure REST API version 2017-04-26. In version 2.x of the Azure Native provider, it used API version 2017-04-26.
   */
  inline def Relationship(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.customerinsights.RelationshipArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.customerinsights.RelationshipArgs.builder
    com.pulumi.azurenative.customerinsights.Relationship(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The relationship link resource format.
   * 
   * Uses Azure REST API version 2017-04-26. In version 2.x of the Azure Native provider, it used API version 2017-04-26.
   */
  inline def RelationshipLink(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.customerinsights.RelationshipLinkArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.customerinsights.RelationshipLinkArgs.builder
    com.pulumi.azurenative.customerinsights.RelationshipLink(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The Role Assignment resource format.
   * 
   * Uses Azure REST API version 2017-04-26. In version 2.x of the Azure Native provider, it used API version 2017-04-26.
   */
  inline def RoleAssignment(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.customerinsights.RoleAssignmentArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.customerinsights.RoleAssignmentArgs.builder
    com.pulumi.azurenative.customerinsights.RoleAssignment(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The view resource format.
   * 
   * Uses Azure REST API version 2017-04-26. In version 2.x of the Azure Native provider, it used API version 2017-04-26.
   */
  inline def View(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.customerinsights.ViewArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.customerinsights.ViewArgs.builder
    com.pulumi.azurenative.customerinsights.View(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
