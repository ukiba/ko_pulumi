package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object awsconnector:
  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def AccessAnalyzerAnalyzer(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.AccessAnalyzerAnalyzerArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.AccessAnalyzerAnalyzerArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.AccessAnalyzerAnalyzer(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def AcmCertificateSummary(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.AcmCertificateSummaryArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.AcmCertificateSummaryArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.AcmCertificateSummary(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def ApiGatewayRestApi(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.ApiGatewayRestApiArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.ApiGatewayRestApiArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.ApiGatewayRestApi(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def ApiGatewayStage(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.ApiGatewayStageArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.ApiGatewayStageArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.ApiGatewayStage(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def AppSyncGraphqlApi(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.AppSyncGraphqlApiArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.AppSyncGraphqlApiArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.AppSyncGraphqlApi(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def AutoScalingAutoScalingGroup(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.AutoScalingAutoScalingGroupArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.AutoScalingAutoScalingGroupArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.AutoScalingAutoScalingGroup(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object AwsconnectorFunctions:
    /**
     * Get a AccessAnalyzerAnalyzer
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getAccessAnalyzerAnalyzer(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetAccessAnalyzerAnalyzerArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetAccessAnalyzerAnalyzerResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetAccessAnalyzerAnalyzerArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getAccessAnalyzerAnalyzer(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a AccessAnalyzerAnalyzer
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getAccessAnalyzerAnalyzerPlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetAccessAnalyzerAnalyzerPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetAccessAnalyzerAnalyzerResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetAccessAnalyzerAnalyzerPlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getAccessAnalyzerAnalyzerPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a AcmCertificateSummary
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getAcmCertificateSummary(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetAcmCertificateSummaryArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetAcmCertificateSummaryResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetAcmCertificateSummaryArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getAcmCertificateSummary(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a AcmCertificateSummary
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getAcmCertificateSummaryPlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetAcmCertificateSummaryPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetAcmCertificateSummaryResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetAcmCertificateSummaryPlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getAcmCertificateSummaryPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a ApiGatewayRestApi
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getApiGatewayRestApi(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetApiGatewayRestApiArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetApiGatewayRestApiResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetApiGatewayRestApiArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getApiGatewayRestApi(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a ApiGatewayRestApi
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getApiGatewayRestApiPlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetApiGatewayRestApiPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetApiGatewayRestApiResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetApiGatewayRestApiPlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getApiGatewayRestApiPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a ApiGatewayStage
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getApiGatewayStage(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetApiGatewayStageArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetApiGatewayStageResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetApiGatewayStageArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getApiGatewayStage(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a ApiGatewayStage
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getApiGatewayStagePlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetApiGatewayStagePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetApiGatewayStageResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetApiGatewayStagePlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getApiGatewayStagePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a AppSyncGraphqlApi
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getAppSyncGraphqlApi(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetAppSyncGraphqlApiArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetAppSyncGraphqlApiResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetAppSyncGraphqlApiArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getAppSyncGraphqlApi(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a AppSyncGraphqlApi
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getAppSyncGraphqlApiPlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetAppSyncGraphqlApiPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetAppSyncGraphqlApiResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetAppSyncGraphqlApiPlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getAppSyncGraphqlApiPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a AutoScalingAutoScalingGroup
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getAutoScalingAutoScalingGroup(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetAutoScalingAutoScalingGroupArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetAutoScalingAutoScalingGroupResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetAutoScalingAutoScalingGroupArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getAutoScalingAutoScalingGroup(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a AutoScalingAutoScalingGroup
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getAutoScalingAutoScalingGroupPlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetAutoScalingAutoScalingGroupPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetAutoScalingAutoScalingGroupResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetAutoScalingAutoScalingGroupPlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getAutoScalingAutoScalingGroupPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a CloudFormationStack
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getCloudFormationStack(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetCloudFormationStackArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetCloudFormationStackResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetCloudFormationStackArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getCloudFormationStack(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a CloudFormationStack
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getCloudFormationStackPlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetCloudFormationStackPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetCloudFormationStackResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetCloudFormationStackPlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getCloudFormationStackPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a CloudFormationStackSet
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getCloudFormationStackSet(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetCloudFormationStackSetArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetCloudFormationStackSetResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetCloudFormationStackSetArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getCloudFormationStackSet(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a CloudFormationStackSet
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getCloudFormationStackSetPlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetCloudFormationStackSetPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetCloudFormationStackSetResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetCloudFormationStackSetPlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getCloudFormationStackSetPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a CloudFrontDistribution
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getCloudFrontDistribution(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetCloudFrontDistributionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetCloudFrontDistributionResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetCloudFrontDistributionArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getCloudFrontDistribution(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a CloudFrontDistribution
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getCloudFrontDistributionPlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetCloudFrontDistributionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetCloudFrontDistributionResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetCloudFrontDistributionPlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getCloudFrontDistributionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a CloudTrailTrail
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getCloudTrailTrail(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetCloudTrailTrailArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetCloudTrailTrailResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetCloudTrailTrailArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getCloudTrailTrail(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a CloudTrailTrail
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getCloudTrailTrailPlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetCloudTrailTrailPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetCloudTrailTrailResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetCloudTrailTrailPlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getCloudTrailTrailPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a CloudWatchAlarm
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getCloudWatchAlarm(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetCloudWatchAlarmArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetCloudWatchAlarmResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetCloudWatchAlarmArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getCloudWatchAlarm(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a CloudWatchAlarm
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getCloudWatchAlarmPlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetCloudWatchAlarmPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetCloudWatchAlarmResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetCloudWatchAlarmPlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getCloudWatchAlarmPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a CodeBuildProject
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getCodeBuildProject(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetCodeBuildProjectArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetCodeBuildProjectResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetCodeBuildProjectArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getCodeBuildProject(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a CodeBuildProject
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getCodeBuildProjectPlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetCodeBuildProjectPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetCodeBuildProjectResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetCodeBuildProjectPlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getCodeBuildProjectPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a CodeBuildSourceCredentialsInfo
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getCodeBuildSourceCredentialsInfo(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetCodeBuildSourceCredentialsInfoArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetCodeBuildSourceCredentialsInfoResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetCodeBuildSourceCredentialsInfoArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getCodeBuildSourceCredentialsInfo(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a CodeBuildSourceCredentialsInfo
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getCodeBuildSourceCredentialsInfoPlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetCodeBuildSourceCredentialsInfoPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetCodeBuildSourceCredentialsInfoResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetCodeBuildSourceCredentialsInfoPlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getCodeBuildSourceCredentialsInfoPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a ConfigServiceConfigurationRecorder
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getConfigServiceConfigurationRecorder(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetConfigServiceConfigurationRecorderArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetConfigServiceConfigurationRecorderResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetConfigServiceConfigurationRecorderArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getConfigServiceConfigurationRecorder(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a ConfigServiceConfigurationRecorder
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getConfigServiceConfigurationRecorderPlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetConfigServiceConfigurationRecorderPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetConfigServiceConfigurationRecorderResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetConfigServiceConfigurationRecorderPlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getConfigServiceConfigurationRecorderPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a ConfigServiceConfigurationRecorderStatus
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getConfigServiceConfigurationRecorderStatus(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetConfigServiceConfigurationRecorderStatusArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetConfigServiceConfigurationRecorderStatusResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetConfigServiceConfigurationRecorderStatusArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getConfigServiceConfigurationRecorderStatus(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a ConfigServiceConfigurationRecorderStatus
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getConfigServiceConfigurationRecorderStatusPlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetConfigServiceConfigurationRecorderStatusPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetConfigServiceConfigurationRecorderStatusResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetConfigServiceConfigurationRecorderStatusPlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getConfigServiceConfigurationRecorderStatusPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a ConfigServiceDeliveryChannel
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getConfigServiceDeliveryChannel(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetConfigServiceDeliveryChannelArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetConfigServiceDeliveryChannelResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetConfigServiceDeliveryChannelArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getConfigServiceDeliveryChannel(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a ConfigServiceDeliveryChannel
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getConfigServiceDeliveryChannelPlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetConfigServiceDeliveryChannelPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetConfigServiceDeliveryChannelResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetConfigServiceDeliveryChannelPlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getConfigServiceDeliveryChannelPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a DatabaseMigrationServiceReplicationInstance
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getDatabaseMigrationServiceReplicationInstance(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetDatabaseMigrationServiceReplicationInstanceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetDatabaseMigrationServiceReplicationInstanceResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetDatabaseMigrationServiceReplicationInstanceArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getDatabaseMigrationServiceReplicationInstance(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a DatabaseMigrationServiceReplicationInstance
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getDatabaseMigrationServiceReplicationInstancePlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetDatabaseMigrationServiceReplicationInstancePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetDatabaseMigrationServiceReplicationInstanceResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetDatabaseMigrationServiceReplicationInstancePlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getDatabaseMigrationServiceReplicationInstancePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a DaxCluster
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getDaxCluster(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetDaxClusterArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetDaxClusterResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetDaxClusterArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getDaxCluster(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a DaxCluster
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getDaxClusterPlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetDaxClusterPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetDaxClusterResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetDaxClusterPlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getDaxClusterPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a DynamoDBContinuousBackupsDescription
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getDynamoDbContinuousBackupsDescription(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetDynamoDbContinuousBackupsDescriptionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetDynamoDbContinuousBackupsDescriptionResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetDynamoDbContinuousBackupsDescriptionArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getDynamoDbContinuousBackupsDescription(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a DynamoDBContinuousBackupsDescription
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getDynamoDbContinuousBackupsDescriptionPlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetDynamoDbContinuousBackupsDescriptionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetDynamoDbContinuousBackupsDescriptionResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetDynamoDbContinuousBackupsDescriptionPlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getDynamoDbContinuousBackupsDescriptionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a DynamoDBTable
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getDynamoDbTable(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetDynamoDbTableArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetDynamoDbTableResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetDynamoDbTableArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getDynamoDbTable(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a DynamoDBTable
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getDynamoDbTablePlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetDynamoDbTablePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetDynamoDbTableResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetDynamoDbTablePlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getDynamoDbTablePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a Ec2AccountAttribute
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getEc2AccountAttribute(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetEc2AccountAttributeArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetEc2AccountAttributeResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetEc2AccountAttributeArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getEc2AccountAttribute(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Ec2AccountAttribute
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getEc2AccountAttributePlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetEc2AccountAttributePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetEc2AccountAttributeResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetEc2AccountAttributePlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getEc2AccountAttributePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a Ec2Address
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getEc2Address(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetEc2AddressArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetEc2AddressResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetEc2AddressArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getEc2Address(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Ec2Address
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getEc2AddressPlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetEc2AddressPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetEc2AddressResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetEc2AddressPlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getEc2AddressPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a Ec2FlowLog
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getEc2FlowLog(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetEc2FlowLogArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetEc2FlowLogResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetEc2FlowLogArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getEc2FlowLog(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Ec2FlowLog
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getEc2FlowLogPlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetEc2FlowLogPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetEc2FlowLogResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetEc2FlowLogPlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getEc2FlowLogPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a Ec2Image
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getEc2Image(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetEc2ImageArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetEc2ImageResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetEc2ImageArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getEc2Image(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Ec2Image
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getEc2ImagePlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetEc2ImagePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetEc2ImageResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetEc2ImagePlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getEc2ImagePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a Ec2Instance
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getEc2Instance(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetEc2InstanceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetEc2InstanceResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetEc2InstanceArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getEc2Instance(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Ec2Instance
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getEc2InstancePlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetEc2InstancePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetEc2InstanceResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetEc2InstancePlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getEc2InstancePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a Ec2InstanceStatus
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getEc2InstanceStatus(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetEc2InstanceStatusArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetEc2InstanceStatusResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetEc2InstanceStatusArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getEc2InstanceStatus(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Ec2InstanceStatus
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getEc2InstanceStatusPlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetEc2InstanceStatusPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetEc2InstanceStatusResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetEc2InstanceStatusPlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getEc2InstanceStatusPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a Ec2Ipam
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getEc2Ipam(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetEc2IpamArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetEc2IpamResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetEc2IpamArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getEc2Ipam(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Ec2Ipam
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getEc2IpamPlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetEc2IpamPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetEc2IpamResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetEc2IpamPlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getEc2IpamPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a Ec2KeyPair
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getEc2KeyPair(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetEc2KeyPairArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetEc2KeyPairResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetEc2KeyPairArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getEc2KeyPair(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Ec2KeyPair
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getEc2KeyPairPlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetEc2KeyPairPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetEc2KeyPairResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetEc2KeyPairPlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getEc2KeyPairPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a Ec2NetworkAcl
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getEc2NetworkAcl(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetEc2NetworkAclArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetEc2NetworkAclResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetEc2NetworkAclArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getEc2NetworkAcl(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Ec2NetworkAcl
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getEc2NetworkAclPlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetEc2NetworkAclPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetEc2NetworkAclResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetEc2NetworkAclPlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getEc2NetworkAclPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a Ec2NetworkInterface
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getEc2NetworkInterface(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetEc2NetworkInterfaceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetEc2NetworkInterfaceResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetEc2NetworkInterfaceArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getEc2NetworkInterface(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Ec2NetworkInterface
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getEc2NetworkInterfacePlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetEc2NetworkInterfacePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetEc2NetworkInterfaceResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetEc2NetworkInterfacePlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getEc2NetworkInterfacePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a Ec2RouteTable
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getEc2RouteTable(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetEc2RouteTableArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetEc2RouteTableResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetEc2RouteTableArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getEc2RouteTable(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Ec2RouteTable
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getEc2RouteTablePlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetEc2RouteTablePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetEc2RouteTableResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetEc2RouteTablePlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getEc2RouteTablePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a Ec2SecurityGroup
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getEc2SecurityGroup(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetEc2SecurityGroupArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetEc2SecurityGroupResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetEc2SecurityGroupArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getEc2SecurityGroup(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Ec2SecurityGroup
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getEc2SecurityGroupPlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetEc2SecurityGroupPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetEc2SecurityGroupResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetEc2SecurityGroupPlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getEc2SecurityGroupPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a Ec2Snapshot
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getEc2Snapshot(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetEc2SnapshotArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetEc2SnapshotResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetEc2SnapshotArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getEc2Snapshot(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Ec2Snapshot
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getEc2SnapshotPlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetEc2SnapshotPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetEc2SnapshotResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetEc2SnapshotPlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getEc2SnapshotPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a Ec2Subnet
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getEc2Subnet(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetEc2SubnetArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetEc2SubnetResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetEc2SubnetArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getEc2Subnet(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Ec2Subnet
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getEc2SubnetPlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetEc2SubnetPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetEc2SubnetResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetEc2SubnetPlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getEc2SubnetPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a Ec2Volume
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getEc2Volume(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetEc2VolumeArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetEc2VolumeResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetEc2VolumeArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getEc2Volume(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Ec2Volume
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getEc2VolumePlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetEc2VolumePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetEc2VolumeResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetEc2VolumePlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getEc2VolumePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a Ec2Vpc
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getEc2Vpc(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetEc2VpcArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetEc2VpcResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetEc2VpcArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getEc2Vpc(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Ec2Vpc
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getEc2VpcPlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetEc2VpcPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetEc2VpcResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetEc2VpcPlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getEc2VpcPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a Ec2VPCEndpoint
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getEc2VpcEndpoint(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetEc2VpcEndpointArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetEc2VpcEndpointResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetEc2VpcEndpointArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getEc2VpcEndpoint(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Ec2VPCEndpoint
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getEc2VpcEndpointPlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetEc2VpcEndpointPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetEc2VpcEndpointResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetEc2VpcEndpointPlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getEc2VpcEndpointPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a Ec2VPCPeeringConnection
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getEc2VpcPeeringConnection(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetEc2VpcPeeringConnectionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetEc2VpcPeeringConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetEc2VpcPeeringConnectionArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getEc2VpcPeeringConnection(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Ec2VPCPeeringConnection
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getEc2VpcPeeringConnectionPlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetEc2VpcPeeringConnectionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetEc2VpcPeeringConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetEc2VpcPeeringConnectionPlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getEc2VpcPeeringConnectionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a EcrImageDetail
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getEcrImageDetail(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetEcrImageDetailArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetEcrImageDetailResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetEcrImageDetailArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getEcrImageDetail(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a EcrImageDetail
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getEcrImageDetailPlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetEcrImageDetailPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetEcrImageDetailResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetEcrImageDetailPlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getEcrImageDetailPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a EcrRepository
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getEcrRepository(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetEcrRepositoryArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetEcrRepositoryResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetEcrRepositoryArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getEcrRepository(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a EcrRepository
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getEcrRepositoryPlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetEcrRepositoryPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetEcrRepositoryResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetEcrRepositoryPlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getEcrRepositoryPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a EcsCluster
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getEcsCluster(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetEcsClusterArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetEcsClusterResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetEcsClusterArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getEcsCluster(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a EcsCluster
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getEcsClusterPlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetEcsClusterPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetEcsClusterResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetEcsClusterPlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getEcsClusterPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a EcsService
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getEcsService(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetEcsServiceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetEcsServiceResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetEcsServiceArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getEcsService(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a EcsService
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getEcsServicePlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetEcsServicePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetEcsServiceResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetEcsServicePlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getEcsServicePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a EcsTaskDefinition
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getEcsTaskDefinition(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetEcsTaskDefinitionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetEcsTaskDefinitionResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetEcsTaskDefinitionArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getEcsTaskDefinition(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a EcsTaskDefinition
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getEcsTaskDefinitionPlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetEcsTaskDefinitionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetEcsTaskDefinitionResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetEcsTaskDefinitionPlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getEcsTaskDefinitionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a EfsFileSystem
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getEfsFileSystem(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetEfsFileSystemArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetEfsFileSystemResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetEfsFileSystemArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getEfsFileSystem(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a EfsFileSystem
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getEfsFileSystemPlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetEfsFileSystemPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetEfsFileSystemResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetEfsFileSystemPlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getEfsFileSystemPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a EfsMountTarget
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getEfsMountTarget(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetEfsMountTargetArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetEfsMountTargetResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetEfsMountTargetArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getEfsMountTarget(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a EfsMountTarget
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getEfsMountTargetPlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetEfsMountTargetPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetEfsMountTargetResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetEfsMountTargetPlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getEfsMountTargetPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a EksCluster
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getEksCluster(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetEksClusterArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetEksClusterResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetEksClusterArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getEksCluster(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a EksCluster
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getEksClusterPlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetEksClusterPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetEksClusterResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetEksClusterPlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getEksClusterPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a EksNodegroup
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getEksNodegroup(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetEksNodegroupArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetEksNodegroupResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetEksNodegroupArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getEksNodegroup(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a EksNodegroup
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getEksNodegroupPlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetEksNodegroupPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetEksNodegroupResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetEksNodegroupPlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getEksNodegroupPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a ElasticBeanstalkApplication
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getElasticBeanstalkApplication(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetElasticBeanstalkApplicationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetElasticBeanstalkApplicationResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetElasticBeanstalkApplicationArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getElasticBeanstalkApplication(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a ElasticBeanstalkApplication
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getElasticBeanstalkApplicationPlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetElasticBeanstalkApplicationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetElasticBeanstalkApplicationResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetElasticBeanstalkApplicationPlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getElasticBeanstalkApplicationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a ElasticBeanstalkConfigurationTemplate
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getElasticBeanstalkConfigurationTemplate(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetElasticBeanstalkConfigurationTemplateArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetElasticBeanstalkConfigurationTemplateResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetElasticBeanstalkConfigurationTemplateArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getElasticBeanstalkConfigurationTemplate(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a ElasticBeanstalkConfigurationTemplate
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getElasticBeanstalkConfigurationTemplatePlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetElasticBeanstalkConfigurationTemplatePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetElasticBeanstalkConfigurationTemplateResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetElasticBeanstalkConfigurationTemplatePlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getElasticBeanstalkConfigurationTemplatePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a ElasticBeanstalkEnvironment
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getElasticBeanstalkEnvironment(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetElasticBeanstalkEnvironmentArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetElasticBeanstalkEnvironmentResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetElasticBeanstalkEnvironmentArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getElasticBeanstalkEnvironment(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a ElasticBeanstalkEnvironment
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getElasticBeanstalkEnvironmentPlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetElasticBeanstalkEnvironmentPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetElasticBeanstalkEnvironmentResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetElasticBeanstalkEnvironmentPlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getElasticBeanstalkEnvironmentPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a ElasticLoadBalancingV2Listener
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getElasticLoadBalancingV2Listener(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetElasticLoadBalancingV2ListenerArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetElasticLoadBalancingV2ListenerResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetElasticLoadBalancingV2ListenerArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getElasticLoadBalancingV2Listener(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a ElasticLoadBalancingV2Listener
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getElasticLoadBalancingV2ListenerPlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetElasticLoadBalancingV2ListenerPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetElasticLoadBalancingV2ListenerResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetElasticLoadBalancingV2ListenerPlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getElasticLoadBalancingV2ListenerPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a ElasticLoadBalancingV2LoadBalancer
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getElasticLoadBalancingV2LoadBalancer(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetElasticLoadBalancingV2LoadBalancerArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetElasticLoadBalancingV2LoadBalancerResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetElasticLoadBalancingV2LoadBalancerArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getElasticLoadBalancingV2LoadBalancer(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a ElasticLoadBalancingV2LoadBalancer
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getElasticLoadBalancingV2LoadBalancerPlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetElasticLoadBalancingV2LoadBalancerPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetElasticLoadBalancingV2LoadBalancerResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetElasticLoadBalancingV2LoadBalancerPlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getElasticLoadBalancingV2LoadBalancerPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a ElasticLoadBalancingV2TargetGroup
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getElasticLoadBalancingV2TargetGroup(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetElasticLoadBalancingV2TargetGroupArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetElasticLoadBalancingV2TargetGroupResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetElasticLoadBalancingV2TargetGroupArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getElasticLoadBalancingV2TargetGroup(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a ElasticLoadBalancingV2TargetGroup
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getElasticLoadBalancingV2TargetGroupPlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetElasticLoadBalancingV2TargetGroupPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetElasticLoadBalancingV2TargetGroupResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetElasticLoadBalancingV2TargetGroupPlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getElasticLoadBalancingV2TargetGroupPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a ElasticLoadBalancingv2TargetHealthDescription
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getElasticLoadBalancingv2TargetHealthDescription(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetElasticLoadBalancingv2TargetHealthDescriptionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetElasticLoadBalancingv2TargetHealthDescriptionResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetElasticLoadBalancingv2TargetHealthDescriptionArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getElasticLoadBalancingv2TargetHealthDescription(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a ElasticLoadBalancingv2TargetHealthDescription
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getElasticLoadBalancingv2TargetHealthDescriptionPlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetElasticLoadBalancingv2TargetHealthDescriptionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetElasticLoadBalancingv2TargetHealthDescriptionResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetElasticLoadBalancingv2TargetHealthDescriptionPlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getElasticLoadBalancingv2TargetHealthDescriptionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a EmrCluster
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getEmrCluster(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetEmrClusterArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetEmrClusterResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetEmrClusterArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getEmrCluster(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a EmrCluster
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getEmrClusterPlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetEmrClusterPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetEmrClusterResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetEmrClusterPlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getEmrClusterPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a GuardDutyDetector
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getGuardDutyDetector(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetGuardDutyDetectorArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetGuardDutyDetectorResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetGuardDutyDetectorArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getGuardDutyDetector(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a GuardDutyDetector
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getGuardDutyDetectorPlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetGuardDutyDetectorPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetGuardDutyDetectorResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetGuardDutyDetectorPlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getGuardDutyDetectorPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a IamAccessKeyLastUsed
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getIamAccessKeyLastUsed(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetIamAccessKeyLastUsedArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetIamAccessKeyLastUsedResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetIamAccessKeyLastUsedArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getIamAccessKeyLastUsed(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a IamAccessKeyLastUsed
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getIamAccessKeyLastUsedPlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetIamAccessKeyLastUsedPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetIamAccessKeyLastUsedResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetIamAccessKeyLastUsedPlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getIamAccessKeyLastUsedPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a IamAccessKeyMetadata
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getIamAccessKeyMetadataInfo(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetIamAccessKeyMetadataInfoArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetIamAccessKeyMetadataInfoResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetIamAccessKeyMetadataInfoArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getIamAccessKeyMetadataInfo(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a IamAccessKeyMetadata
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getIamAccessKeyMetadataInfoPlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetIamAccessKeyMetadataInfoPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetIamAccessKeyMetadataInfoResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetIamAccessKeyMetadataInfoPlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getIamAccessKeyMetadataInfoPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a IamGroup
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getIamGroup(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetIamGroupArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetIamGroupResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetIamGroupArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getIamGroup(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a IamGroup
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getIamGroupPlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetIamGroupPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetIamGroupResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetIamGroupPlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getIamGroupPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a IamInstanceProfile
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getIamInstanceProfile(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetIamInstanceProfileArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetIamInstanceProfileResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetIamInstanceProfileArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getIamInstanceProfile(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a IamInstanceProfile
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getIamInstanceProfilePlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetIamInstanceProfilePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetIamInstanceProfileResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetIamInstanceProfilePlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getIamInstanceProfilePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a IamMFADevice
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getIamMfaDevice(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetIamMfaDeviceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetIamMfaDeviceResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetIamMfaDeviceArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getIamMfaDevice(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a IamMFADevice
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getIamMfaDevicePlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetIamMfaDevicePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetIamMfaDeviceResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetIamMfaDevicePlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getIamMfaDevicePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a IamPasswordPolicy
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getIamPasswordPolicy(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetIamPasswordPolicyArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetIamPasswordPolicyResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetIamPasswordPolicyArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getIamPasswordPolicy(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a IamPasswordPolicy
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getIamPasswordPolicyPlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetIamPasswordPolicyPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetIamPasswordPolicyResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetIamPasswordPolicyPlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getIamPasswordPolicyPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a IamPolicyVersion
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getIamPolicyVersion(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetIamPolicyVersionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetIamPolicyVersionResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetIamPolicyVersionArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getIamPolicyVersion(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a IamPolicyVersion
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getIamPolicyVersionPlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetIamPolicyVersionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetIamPolicyVersionResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetIamPolicyVersionPlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getIamPolicyVersionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a IamRole
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getIamRole(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetIamRoleArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetIamRoleResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetIamRoleArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getIamRole(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a IamRole
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getIamRolePlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetIamRolePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetIamRoleResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetIamRolePlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getIamRolePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a IamServerCertificate
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getIamServerCertificate(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetIamServerCertificateArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetIamServerCertificateResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetIamServerCertificateArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getIamServerCertificate(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a IamServerCertificate
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getIamServerCertificatePlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetIamServerCertificatePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetIamServerCertificateResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetIamServerCertificatePlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getIamServerCertificatePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a IamVirtualMFADevice
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getIamVirtualMfaDevice(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetIamVirtualMfaDeviceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetIamVirtualMfaDeviceResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetIamVirtualMfaDeviceArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getIamVirtualMfaDevice(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a IamVirtualMFADevice
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getIamVirtualMfaDevicePlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetIamVirtualMfaDevicePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetIamVirtualMfaDeviceResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetIamVirtualMfaDevicePlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getIamVirtualMfaDevicePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a KmsAlias
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getKmsAlias(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetKmsAliasArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetKmsAliasResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetKmsAliasArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getKmsAlias(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a KmsAlias
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getKmsAliasPlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetKmsAliasPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetKmsAliasResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetKmsAliasPlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getKmsAliasPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a KmsKey
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getKmsKey(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetKmsKeyArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetKmsKeyResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetKmsKeyArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getKmsKey(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a KmsKey
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getKmsKeyPlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetKmsKeyPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetKmsKeyResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetKmsKeyPlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getKmsKeyPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a LambdaFunction
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getLambdaFunction(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetLambdaFunctionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetLambdaFunctionResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetLambdaFunctionArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getLambdaFunction(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a LambdaFunction
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getLambdaFunctionPlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetLambdaFunctionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetLambdaFunctionResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetLambdaFunctionPlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getLambdaFunctionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a LambdaFunctionCodeLocation
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getLambdaFunctionCodeLocation(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetLambdaFunctionCodeLocationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetLambdaFunctionCodeLocationResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetLambdaFunctionCodeLocationArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getLambdaFunctionCodeLocation(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a LambdaFunctionCodeLocation
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getLambdaFunctionCodeLocationPlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetLambdaFunctionCodeLocationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetLambdaFunctionCodeLocationResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetLambdaFunctionCodeLocationPlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getLambdaFunctionCodeLocationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a LightsailBucket
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getLightsailBucket(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetLightsailBucketArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetLightsailBucketResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetLightsailBucketArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getLightsailBucket(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a LightsailBucket
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getLightsailBucketPlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetLightsailBucketPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetLightsailBucketResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetLightsailBucketPlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getLightsailBucketPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a LightsailInstance
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getLightsailInstance(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetLightsailInstanceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetLightsailInstanceResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetLightsailInstanceArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getLightsailInstance(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a LightsailInstance
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getLightsailInstancePlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetLightsailInstancePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetLightsailInstanceResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetLightsailInstancePlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getLightsailInstancePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a LogsLogGroup
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getLogsLogGroup(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetLogsLogGroupArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetLogsLogGroupResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetLogsLogGroupArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getLogsLogGroup(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a LogsLogGroup
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getLogsLogGroupPlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetLogsLogGroupPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetLogsLogGroupResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetLogsLogGroupPlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getLogsLogGroupPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a LogsLogStream
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getLogsLogStream(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetLogsLogStreamArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetLogsLogStreamResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetLogsLogStreamArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getLogsLogStream(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a LogsLogStream
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getLogsLogStreamPlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetLogsLogStreamPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetLogsLogStreamResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetLogsLogStreamPlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getLogsLogStreamPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a LogsMetricFilter
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getLogsMetricFilter(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetLogsMetricFilterArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetLogsMetricFilterResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetLogsMetricFilterArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getLogsMetricFilter(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a LogsMetricFilter
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getLogsMetricFilterPlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetLogsMetricFilterPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetLogsMetricFilterResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetLogsMetricFilterPlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getLogsMetricFilterPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a LogsSubscriptionFilter
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getLogsSubscriptionFilter(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetLogsSubscriptionFilterArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetLogsSubscriptionFilterResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetLogsSubscriptionFilterArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getLogsSubscriptionFilter(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a LogsSubscriptionFilter
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getLogsSubscriptionFilterPlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetLogsSubscriptionFilterPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetLogsSubscriptionFilterResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetLogsSubscriptionFilterPlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getLogsSubscriptionFilterPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a Macie2JobSummary
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getMacie2JobSummary(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetMacie2JobSummaryArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetMacie2JobSummaryResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetMacie2JobSummaryArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getMacie2JobSummary(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Macie2JobSummary
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getMacie2JobSummaryPlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetMacie2JobSummaryPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetMacie2JobSummaryResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetMacie2JobSummaryPlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getMacie2JobSummaryPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a MacieAllowList
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getMacieAllowList(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetMacieAllowListArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetMacieAllowListResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetMacieAllowListArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getMacieAllowList(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a MacieAllowList
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getMacieAllowListPlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetMacieAllowListPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetMacieAllowListResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetMacieAllowListPlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getMacieAllowListPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a NetworkFirewallFirewall
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getNetworkFirewallFirewall(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetNetworkFirewallFirewallArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetNetworkFirewallFirewallResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetNetworkFirewallFirewallArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getNetworkFirewallFirewall(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a NetworkFirewallFirewall
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getNetworkFirewallFirewallPlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetNetworkFirewallFirewallPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetNetworkFirewallFirewallResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetNetworkFirewallFirewallPlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getNetworkFirewallFirewallPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a NetworkFirewallFirewallPolicy
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getNetworkFirewallFirewallPolicy(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetNetworkFirewallFirewallPolicyArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetNetworkFirewallFirewallPolicyResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetNetworkFirewallFirewallPolicyArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getNetworkFirewallFirewallPolicy(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a NetworkFirewallFirewallPolicy
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getNetworkFirewallFirewallPolicyPlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetNetworkFirewallFirewallPolicyPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetNetworkFirewallFirewallPolicyResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetNetworkFirewallFirewallPolicyPlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getNetworkFirewallFirewallPolicyPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a NetworkFirewallRuleGroup
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getNetworkFirewallRuleGroup(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetNetworkFirewallRuleGroupArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetNetworkFirewallRuleGroupResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetNetworkFirewallRuleGroupArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getNetworkFirewallRuleGroup(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a NetworkFirewallRuleGroup
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getNetworkFirewallRuleGroupPlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetNetworkFirewallRuleGroupPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetNetworkFirewallRuleGroupResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetNetworkFirewallRuleGroupPlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getNetworkFirewallRuleGroupPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a OpenSearchDomainStatus
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getOpenSearchDomainStatus(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetOpenSearchDomainStatusArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetOpenSearchDomainStatusResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetOpenSearchDomainStatusArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getOpenSearchDomainStatus(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a OpenSearchDomainStatus
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getOpenSearchDomainStatusPlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetOpenSearchDomainStatusPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetOpenSearchDomainStatusResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetOpenSearchDomainStatusPlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getOpenSearchDomainStatusPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a OrganizationsAccount
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getOrganizationsAccount(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetOrganizationsAccountArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetOrganizationsAccountResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetOrganizationsAccountArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getOrganizationsAccount(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a OrganizationsAccount
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getOrganizationsAccountPlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetOrganizationsAccountPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetOrganizationsAccountResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetOrganizationsAccountPlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getOrganizationsAccountPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a OrganizationsOrganization
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getOrganizationsOrganization(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetOrganizationsOrganizationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetOrganizationsOrganizationResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetOrganizationsOrganizationArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getOrganizationsOrganization(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a OrganizationsOrganization
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getOrganizationsOrganizationPlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetOrganizationsOrganizationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetOrganizationsOrganizationResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetOrganizationsOrganizationPlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getOrganizationsOrganizationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a RdsDBCluster
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getRdsDbCluster(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetRdsDbClusterArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetRdsDbClusterResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetRdsDbClusterArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getRdsDbCluster(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a RdsDBCluster
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getRdsDbClusterPlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetRdsDbClusterPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetRdsDbClusterResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetRdsDbClusterPlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getRdsDbClusterPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a RdsDBInstance
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getRdsDbInstance(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetRdsDbInstanceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetRdsDbInstanceResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetRdsDbInstanceArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getRdsDbInstance(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a RdsDBInstance
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getRdsDbInstancePlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetRdsDbInstancePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetRdsDbInstanceResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetRdsDbInstancePlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getRdsDbInstancePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a RdsDBSnapshot
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getRdsDbSnapshot(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetRdsDbSnapshotArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetRdsDbSnapshotResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetRdsDbSnapshotArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getRdsDbSnapshot(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a RdsDBSnapshot
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getRdsDbSnapshotPlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetRdsDbSnapshotPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetRdsDbSnapshotResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetRdsDbSnapshotPlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getRdsDbSnapshotPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a RdsDBSnapshotAttributesResult
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getRdsDbSnapshotAttributesResult(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetRdsDbSnapshotAttributesResultArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetRdsDbSnapshotAttributesResultResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetRdsDbSnapshotAttributesResultArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getRdsDbSnapshotAttributesResult(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a RdsDBSnapshotAttributesResult
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getRdsDbSnapshotAttributesResultPlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetRdsDbSnapshotAttributesResultPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetRdsDbSnapshotAttributesResultResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetRdsDbSnapshotAttributesResultPlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getRdsDbSnapshotAttributesResultPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a RdsEventSubscription
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getRdsEventSubscription(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetRdsEventSubscriptionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetRdsEventSubscriptionResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetRdsEventSubscriptionArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getRdsEventSubscription(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a RdsEventSubscription
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getRdsEventSubscriptionPlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetRdsEventSubscriptionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetRdsEventSubscriptionResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetRdsEventSubscriptionPlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getRdsEventSubscriptionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a RdsExportTask
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getRdsExportTask(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetRdsExportTaskArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetRdsExportTaskResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetRdsExportTaskArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getRdsExportTask(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a RdsExportTask
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getRdsExportTaskPlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetRdsExportTaskPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetRdsExportTaskResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetRdsExportTaskPlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getRdsExportTaskPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a RedshiftCluster
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getRedshiftCluster(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetRedshiftClusterArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetRedshiftClusterResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetRedshiftClusterArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getRedshiftCluster(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a RedshiftCluster
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getRedshiftClusterPlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetRedshiftClusterPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetRedshiftClusterResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetRedshiftClusterPlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getRedshiftClusterPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a RedshiftClusterParameterGroup
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getRedshiftClusterParameterGroup(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetRedshiftClusterParameterGroupArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetRedshiftClusterParameterGroupResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetRedshiftClusterParameterGroupArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getRedshiftClusterParameterGroup(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a RedshiftClusterParameterGroup
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getRedshiftClusterParameterGroupPlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetRedshiftClusterParameterGroupPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetRedshiftClusterParameterGroupResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetRedshiftClusterParameterGroupPlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getRedshiftClusterParameterGroupPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a Route53DomainsDomainSummary
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getRoute53DomainsDomainSummary(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetRoute53DomainsDomainSummaryArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetRoute53DomainsDomainSummaryResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetRoute53DomainsDomainSummaryArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getRoute53DomainsDomainSummary(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Route53DomainsDomainSummary
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getRoute53DomainsDomainSummaryPlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetRoute53DomainsDomainSummaryPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetRoute53DomainsDomainSummaryResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetRoute53DomainsDomainSummaryPlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getRoute53DomainsDomainSummaryPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a Route53HostedZone
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getRoute53HostedZone(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetRoute53HostedZoneArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetRoute53HostedZoneResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetRoute53HostedZoneArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getRoute53HostedZone(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Route53HostedZone
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getRoute53HostedZonePlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetRoute53HostedZonePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetRoute53HostedZoneResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetRoute53HostedZonePlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getRoute53HostedZonePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a Route53ResourceRecordSet
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getRoute53ResourceRecordSet(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetRoute53ResourceRecordSetArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetRoute53ResourceRecordSetResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetRoute53ResourceRecordSetArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getRoute53ResourceRecordSet(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Route53ResourceRecordSet
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getRoute53ResourceRecordSetPlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetRoute53ResourceRecordSetPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetRoute53ResourceRecordSetResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetRoute53ResourceRecordSetPlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getRoute53ResourceRecordSetPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a S3AccessControlPolicy
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getS3AccessControlPolicy(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetS3AccessControlPolicyArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetS3AccessControlPolicyResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetS3AccessControlPolicyArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getS3AccessControlPolicy(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a S3AccessControlPolicy
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getS3AccessControlPolicyPlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetS3AccessControlPolicyPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetS3AccessControlPolicyResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetS3AccessControlPolicyPlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getS3AccessControlPolicyPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a S3AccessPoint
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getS3AccessPoint(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetS3AccessPointArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetS3AccessPointResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetS3AccessPointArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getS3AccessPoint(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a S3AccessPoint
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getS3AccessPointPlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetS3AccessPointPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetS3AccessPointResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetS3AccessPointPlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getS3AccessPointPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a S3Bucket
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getS3Bucket(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetS3BucketArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetS3BucketResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetS3BucketArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getS3Bucket(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a S3Bucket
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getS3BucketPlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetS3BucketPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetS3BucketResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetS3BucketPlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getS3BucketPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a S3BucketPolicy
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getS3BucketPolicy(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetS3BucketPolicyArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetS3BucketPolicyResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetS3BucketPolicyArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getS3BucketPolicy(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a S3BucketPolicy
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getS3BucketPolicyPlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetS3BucketPolicyPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetS3BucketPolicyResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetS3BucketPolicyPlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getS3BucketPolicyPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a S3ControlMultiRegionAccessPointPolicyDocument
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getS3ControlMultiRegionAccessPointPolicyDocument(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetS3ControlMultiRegionAccessPointPolicyDocumentArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetS3ControlMultiRegionAccessPointPolicyDocumentResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetS3ControlMultiRegionAccessPointPolicyDocumentArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getS3ControlMultiRegionAccessPointPolicyDocument(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a S3ControlMultiRegionAccessPointPolicyDocument
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getS3ControlMultiRegionAccessPointPolicyDocumentPlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetS3ControlMultiRegionAccessPointPolicyDocumentPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetS3ControlMultiRegionAccessPointPolicyDocumentResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetS3ControlMultiRegionAccessPointPolicyDocumentPlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getS3ControlMultiRegionAccessPointPolicyDocumentPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a SageMakerApp
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getSageMakerApp(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetSageMakerAppArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetSageMakerAppResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetSageMakerAppArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getSageMakerApp(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a SageMakerApp
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getSageMakerAppPlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetSageMakerAppPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetSageMakerAppResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetSageMakerAppPlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getSageMakerAppPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a SageMakerNotebookInstanceSummary
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getSageMakerNotebookInstanceSummary(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetSageMakerNotebookInstanceSummaryArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetSageMakerNotebookInstanceSummaryResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetSageMakerNotebookInstanceSummaryArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getSageMakerNotebookInstanceSummary(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a SageMakerNotebookInstanceSummary
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getSageMakerNotebookInstanceSummaryPlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetSageMakerNotebookInstanceSummaryPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetSageMakerNotebookInstanceSummaryResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetSageMakerNotebookInstanceSummaryPlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getSageMakerNotebookInstanceSummaryPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a SecretsManagerResourcePolicy
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getSecretsManagerResourcePolicy(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetSecretsManagerResourcePolicyArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetSecretsManagerResourcePolicyResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetSecretsManagerResourcePolicyArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getSecretsManagerResourcePolicy(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a SecretsManagerResourcePolicy
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getSecretsManagerResourcePolicyPlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetSecretsManagerResourcePolicyPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetSecretsManagerResourcePolicyResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetSecretsManagerResourcePolicyPlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getSecretsManagerResourcePolicyPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a SecretsManagerSecret
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getSecretsManagerSecret(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetSecretsManagerSecretArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetSecretsManagerSecretResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetSecretsManagerSecretArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getSecretsManagerSecret(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a SecretsManagerSecret
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getSecretsManagerSecretPlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetSecretsManagerSecretPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetSecretsManagerSecretResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetSecretsManagerSecretPlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getSecretsManagerSecretPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a SnsSubscription
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getSnsSubscription(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetSnsSubscriptionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetSnsSubscriptionResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetSnsSubscriptionArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getSnsSubscription(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a SnsSubscription
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getSnsSubscriptionPlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetSnsSubscriptionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetSnsSubscriptionResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetSnsSubscriptionPlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getSnsSubscriptionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a SnsTopic
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getSnsTopic(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetSnsTopicArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetSnsTopicResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetSnsTopicArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getSnsTopic(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a SnsTopic
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getSnsTopicPlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetSnsTopicPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetSnsTopicResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetSnsTopicPlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getSnsTopicPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a SqsQueue
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getSqsQueue(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetSqsQueueArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetSqsQueueResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetSqsQueueArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getSqsQueue(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a SqsQueue
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getSqsQueuePlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetSqsQueuePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetSqsQueueResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetSqsQueuePlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getSqsQueuePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a SsmInstanceInformation
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getSsmInstanceInformation(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetSsmInstanceInformationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetSsmInstanceInformationResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetSsmInstanceInformationArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getSsmInstanceInformation(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a SsmInstanceInformation
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getSsmInstanceInformationPlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetSsmInstanceInformationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetSsmInstanceInformationResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetSsmInstanceInformationPlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getSsmInstanceInformationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a SsmParameter
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getSsmParameter(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetSsmParameterArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetSsmParameterResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetSsmParameterArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getSsmParameter(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a SsmParameter
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getSsmParameterPlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetSsmParameterPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetSsmParameterResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetSsmParameterPlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getSsmParameterPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a SsmResourceComplianceSummaryItem
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getSsmResourceComplianceSummaryItem(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetSsmResourceComplianceSummaryItemArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetSsmResourceComplianceSummaryItemResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetSsmResourceComplianceSummaryItemArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getSsmResourceComplianceSummaryItem(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a SsmResourceComplianceSummaryItem
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getSsmResourceComplianceSummaryItemPlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetSsmResourceComplianceSummaryItemPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetSsmResourceComplianceSummaryItemResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetSsmResourceComplianceSummaryItemPlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getSsmResourceComplianceSummaryItemPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a WafWebACLSummary
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getWafWebAclSummary(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetWafWebAclSummaryArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetWafWebAclSummaryResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetWafWebAclSummaryArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getWafWebAclSummary(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a WafWebACLSummary
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getWafWebAclSummaryPlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetWafWebAclSummaryPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetWafWebAclSummaryResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetWafWebAclSummaryPlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getWafWebAclSummaryPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a Wafv2LoggingConfiguration
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getWafv2LoggingConfiguration(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetWafv2LoggingConfigurationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.awsconnector.outputs.GetWafv2LoggingConfigurationResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetWafv2LoggingConfigurationArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getWafv2LoggingConfiguration(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Wafv2LoggingConfiguration
     * 
     * Uses Azure REST API version 2024-12-01.
     */
    inline def getWafv2LoggingConfigurationPlain(args: Endofunction[com.pulumi.azurenative.awsconnector.inputs.GetWafv2LoggingConfigurationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.awsconnector.outputs.GetWafv2LoggingConfigurationResult] =
      val argsBuilder = com.pulumi.azurenative.awsconnector.inputs.GetWafv2LoggingConfigurationPlainArgs.builder
      com.pulumi.azurenative.awsconnector.AwsconnectorFunctions.getWafv2LoggingConfigurationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def CloudFormationStack(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.CloudFormationStackArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.CloudFormationStackArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.CloudFormationStack(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def CloudFormationStackSet(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.CloudFormationStackSetArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.CloudFormationStackSetArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.CloudFormationStackSet(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   * ## Import
   * 
   * An existing resource can be imported using its type token, name, and identifier, e.g.
   * 
   * ```sh
   * \$ pulumi import azure-native:awsconnector:CloudFrontDistribution lnrbtgon /subscriptions/{subscriptionId}/resourceGroups/{resourceGroupName}/providers/Microsoft.AwsConnector/cloudFrontDistributions/{name}
   * ```
   */
  inline def CloudFrontDistribution(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.CloudFrontDistributionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.CloudFrontDistributionArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.CloudFrontDistribution(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def CloudTrailTrail(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.CloudTrailTrailArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.CloudTrailTrailArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.CloudTrailTrail(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def CloudWatchAlarm(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.CloudWatchAlarmArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.CloudWatchAlarmArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.CloudWatchAlarm(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def CodeBuildProject(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.CodeBuildProjectArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.CodeBuildProjectArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.CodeBuildProject(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def CodeBuildSourceCredentialsInfo(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.CodeBuildSourceCredentialsInfoArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.CodeBuildSourceCredentialsInfoArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.CodeBuildSourceCredentialsInfo(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def ConfigServiceConfigurationRecorder(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.ConfigServiceConfigurationRecorderArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.ConfigServiceConfigurationRecorderArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.ConfigServiceConfigurationRecorder(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def ConfigServiceConfigurationRecorderStatus(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.ConfigServiceConfigurationRecorderStatusArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.ConfigServiceConfigurationRecorderStatusArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.ConfigServiceConfigurationRecorderStatus(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def ConfigServiceDeliveryChannel(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.ConfigServiceDeliveryChannelArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.ConfigServiceDeliveryChannelArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.ConfigServiceDeliveryChannel(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def DatabaseMigrationServiceReplicationInstance(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.DatabaseMigrationServiceReplicationInstanceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.DatabaseMigrationServiceReplicationInstanceArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.DatabaseMigrationServiceReplicationInstance(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def DaxCluster(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.DaxClusterArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.DaxClusterArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.DaxCluster(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def DynamoDbContinuousBackupsDescription(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.DynamoDbContinuousBackupsDescriptionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.DynamoDbContinuousBackupsDescriptionArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.DynamoDbContinuousBackupsDescription(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def DynamoDbTable(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.DynamoDbTableArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.DynamoDbTableArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.DynamoDbTable(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def Ec2AccountAttribute(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.Ec2AccountAttributeArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.Ec2AccountAttributeArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.Ec2AccountAttribute(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def Ec2Address(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.Ec2AddressArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.Ec2AddressArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.Ec2Address(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def Ec2FlowLog(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.Ec2FlowLogArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.Ec2FlowLogArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.Ec2FlowLog(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def Ec2Image(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.Ec2ImageArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.Ec2ImageArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.Ec2Image(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def Ec2Instance(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.Ec2InstanceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.awsconnector.Ec2InstanceArgs.builder
    com.pulumi.azurenative.awsconnector.Ec2Instance(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def Ec2InstanceStatus(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.Ec2InstanceStatusArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.Ec2InstanceStatusArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.Ec2InstanceStatus(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def Ec2Ipam(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.Ec2IpamArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.Ec2IpamArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.Ec2Ipam(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def Ec2KeyPair(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.Ec2KeyPairArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.Ec2KeyPairArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.Ec2KeyPair(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def Ec2NetworkAcl(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.Ec2NetworkAclArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.Ec2NetworkAclArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.Ec2NetworkAcl(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def Ec2NetworkInterface(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.Ec2NetworkInterfaceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.Ec2NetworkInterfaceArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.Ec2NetworkInterface(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def Ec2RouteTable(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.Ec2RouteTableArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.Ec2RouteTableArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.Ec2RouteTable(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def Ec2SecurityGroup(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.Ec2SecurityGroupArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.Ec2SecurityGroupArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.Ec2SecurityGroup(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def Ec2Snapshot(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.Ec2SnapshotArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.Ec2SnapshotArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.Ec2Snapshot(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def Ec2Subnet(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.Ec2SubnetArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.Ec2SubnetArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.Ec2Subnet(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def Ec2Volume(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.Ec2VolumeArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.Ec2VolumeArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.Ec2Volume(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def Ec2Vpc(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.Ec2VpcArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.Ec2VpcArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.Ec2Vpc(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def Ec2VpcEndpoint(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.Ec2VpcEndpointArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.Ec2VpcEndpointArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.Ec2VpcEndpoint(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def Ec2VpcPeeringConnection(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.Ec2VpcPeeringConnectionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.Ec2VpcPeeringConnectionArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.Ec2VpcPeeringConnection(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def EcrImageDetail(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.EcrImageDetailArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.EcrImageDetailArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.EcrImageDetail(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def EcrRepository(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.EcrRepositoryArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.EcrRepositoryArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.EcrRepository(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def EcsCluster(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.EcsClusterArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.EcsClusterArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.EcsCluster(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def EcsService(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.EcsServiceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.EcsServiceArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.EcsService(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def EcsTaskDefinition(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.EcsTaskDefinitionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.EcsTaskDefinitionArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.EcsTaskDefinition(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def EfsFileSystem(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.EfsFileSystemArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.EfsFileSystemArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.EfsFileSystem(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def EfsMountTarget(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.EfsMountTargetArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.EfsMountTargetArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.EfsMountTarget(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def EksCluster(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.EksClusterArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.awsconnector.EksClusterArgs.builder
    com.pulumi.azurenative.awsconnector.EksCluster(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def EksNodegroup(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.EksNodegroupArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.EksNodegroupArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.EksNodegroup(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def ElasticBeanstalkApplication(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.ElasticBeanstalkApplicationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.ElasticBeanstalkApplicationArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.ElasticBeanstalkApplication(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def ElasticBeanstalkConfigurationTemplate(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.ElasticBeanstalkConfigurationTemplateArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.ElasticBeanstalkConfigurationTemplateArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.ElasticBeanstalkConfigurationTemplate(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   * ## Import
   * 
   * An existing resource can be imported using its type token, name, and identifier, e.g.
   * 
   * ```sh
   * \$ pulumi import azure-native:awsconnector:ElasticBeanstalkEnvironment xytloifpzeomlsrzhmb /subscriptions/{subscriptionId}/resourceGroups/{resourceGroupName}/providers/Microsoft.AwsConnector/elasticBeanstalkEnvironments/{name}
   * ```
   */
  inline def ElasticBeanstalkEnvironment(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.ElasticBeanstalkEnvironmentArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.ElasticBeanstalkEnvironmentArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.ElasticBeanstalkEnvironment(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   * ## Import
   * 
   * An existing resource can be imported using its type token, name, and identifier, e.g.
   * 
   * ```sh
   * \$ pulumi import azure-native:awsconnector:ElasticLoadBalancingV2Listener iohfximiossvuyckrysts /subscriptions/{subscriptionId}/resourceGroups/{resourceGroupName}/providers/Microsoft.AwsConnector/elasticLoadBalancingV2Listeners/{name}
   * ```
   */
  inline def ElasticLoadBalancingV2Listener(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.ElasticLoadBalancingV2ListenerArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.ElasticLoadBalancingV2ListenerArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.ElasticLoadBalancingV2Listener(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def ElasticLoadBalancingV2LoadBalancer(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.ElasticLoadBalancingV2LoadBalancerArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.ElasticLoadBalancingV2LoadBalancerArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.ElasticLoadBalancingV2LoadBalancer(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def ElasticLoadBalancingV2TargetGroup(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.ElasticLoadBalancingV2TargetGroupArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.ElasticLoadBalancingV2TargetGroupArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.ElasticLoadBalancingV2TargetGroup(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def ElasticLoadBalancingv2TargetHealthDescription(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.ElasticLoadBalancingv2TargetHealthDescriptionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.ElasticLoadBalancingv2TargetHealthDescriptionArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.ElasticLoadBalancingv2TargetHealthDescription(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def EmrCluster(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.EmrClusterArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.EmrClusterArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.EmrCluster(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def GuardDutyDetector(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.GuardDutyDetectorArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.GuardDutyDetectorArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.GuardDutyDetector(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def IamAccessKeyLastUsed(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.IamAccessKeyLastUsedArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.IamAccessKeyLastUsedArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.IamAccessKeyLastUsed(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def IamAccessKeyMetadataInfo(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.IamAccessKeyMetadataInfoArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.IamAccessKeyMetadataInfoArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.IamAccessKeyMetadataInfo(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def IamGroup(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.IamGroupArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.IamGroupArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.IamGroup(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def IamInstanceProfile(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.IamInstanceProfileArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.IamInstanceProfileArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.IamInstanceProfile(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def IamMfaDevice(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.IamMfaDeviceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.IamMfaDeviceArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.IamMfaDevice(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def IamPasswordPolicy(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.IamPasswordPolicyArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.IamPasswordPolicyArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.IamPasswordPolicy(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def IamPolicyVersion(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.IamPolicyVersionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.IamPolicyVersionArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.IamPolicyVersion(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def IamRole(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.IamRoleArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.IamRoleArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.IamRole(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def IamServerCertificate(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.IamServerCertificateArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.IamServerCertificateArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.IamServerCertificate(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def IamVirtualMfaDevice(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.IamVirtualMfaDeviceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.IamVirtualMfaDeviceArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.IamVirtualMfaDevice(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def KmsAlias(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.KmsAliasArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.KmsAliasArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.KmsAlias(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def KmsKey(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.KmsKeyArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.KmsKeyArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.KmsKey(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def LambdaFunction(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.LambdaFunctionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.LambdaFunctionArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.LambdaFunction(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def LambdaFunctionCodeLocation(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.LambdaFunctionCodeLocationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.LambdaFunctionCodeLocationArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.LambdaFunctionCodeLocation(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def LightsailBucket(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.LightsailBucketArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.LightsailBucketArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.LightsailBucket(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def LightsailInstance(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.LightsailInstanceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.LightsailInstanceArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.LightsailInstance(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def LogsLogGroup(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.LogsLogGroupArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.LogsLogGroupArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.LogsLogGroup(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def LogsLogStream(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.LogsLogStreamArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.LogsLogStreamArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.LogsLogStream(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def LogsMetricFilter(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.LogsMetricFilterArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.LogsMetricFilterArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.LogsMetricFilter(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def LogsSubscriptionFilter(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.LogsSubscriptionFilterArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.LogsSubscriptionFilterArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.LogsSubscriptionFilter(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def Macie2JobSummary(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.Macie2JobSummaryArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.Macie2JobSummaryArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.Macie2JobSummary(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def MacieAllowList(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.MacieAllowListArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.MacieAllowListArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.MacieAllowList(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def NetworkFirewallFirewall(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.NetworkFirewallFirewallArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.NetworkFirewallFirewallArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.NetworkFirewallFirewall(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def NetworkFirewallFirewallPolicy(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.NetworkFirewallFirewallPolicyArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.NetworkFirewallFirewallPolicyArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.NetworkFirewallFirewallPolicy(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def NetworkFirewallRuleGroup(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.NetworkFirewallRuleGroupArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.NetworkFirewallRuleGroupArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.NetworkFirewallRuleGroup(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def OpenSearchDomainStatus(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.OpenSearchDomainStatusArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.OpenSearchDomainStatusArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.OpenSearchDomainStatus(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def OrganizationsAccount(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.OrganizationsAccountArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.OrganizationsAccountArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.OrganizationsAccount(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def OrganizationsOrganization(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.OrganizationsOrganizationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.OrganizationsOrganizationArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.OrganizationsOrganization(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def RdsDbCluster(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.RdsDbClusterArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.RdsDbClusterArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.RdsDbCluster(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def RdsDbInstance(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.RdsDbInstanceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.RdsDbInstanceArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.RdsDbInstance(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def RdsDbSnapshot(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.RdsDbSnapshotArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.RdsDbSnapshotArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.RdsDbSnapshot(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def RdsDbSnapshotAttributesResult(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.RdsDbSnapshotAttributesResultArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.RdsDbSnapshotAttributesResultArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.RdsDbSnapshotAttributesResult(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def RdsEventSubscription(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.RdsEventSubscriptionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.RdsEventSubscriptionArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.RdsEventSubscription(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def RdsExportTask(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.RdsExportTaskArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.RdsExportTaskArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.RdsExportTask(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def RedshiftCluster(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.RedshiftClusterArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.RedshiftClusterArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.RedshiftCluster(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def RedshiftClusterParameterGroup(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.RedshiftClusterParameterGroupArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.RedshiftClusterParameterGroupArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.RedshiftClusterParameterGroup(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def Route53DomainsDomainSummary(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.Route53DomainsDomainSummaryArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.Route53DomainsDomainSummaryArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.Route53DomainsDomainSummary(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def Route53HostedZone(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.Route53HostedZoneArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.Route53HostedZoneArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.Route53HostedZone(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def Route53ResourceRecordSet(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.Route53ResourceRecordSetArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.Route53ResourceRecordSetArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.Route53ResourceRecordSet(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def S3AccessControlPolicy(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.S3AccessControlPolicyArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.S3AccessControlPolicyArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.S3AccessControlPolicy(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def S3AccessPoint(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.S3AccessPointArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.S3AccessPointArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.S3AccessPoint(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def S3Bucket(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.S3BucketArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.S3BucketArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.S3Bucket(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def S3BucketPolicy(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.S3BucketPolicyArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.S3BucketPolicyArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.S3BucketPolicy(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def S3ControlMultiRegionAccessPointPolicyDocument(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.S3ControlMultiRegionAccessPointPolicyDocumentArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.S3ControlMultiRegionAccessPointPolicyDocumentArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.S3ControlMultiRegionAccessPointPolicyDocument(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def SageMakerApp(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.SageMakerAppArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.SageMakerAppArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.SageMakerApp(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def SageMakerNotebookInstanceSummary(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.SageMakerNotebookInstanceSummaryArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.SageMakerNotebookInstanceSummaryArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.SageMakerNotebookInstanceSummary(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def SecretsManagerResourcePolicy(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.SecretsManagerResourcePolicyArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.SecretsManagerResourcePolicyArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.SecretsManagerResourcePolicy(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def SecretsManagerSecret(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.SecretsManagerSecretArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.SecretsManagerSecretArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.SecretsManagerSecret(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def SnsSubscription(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.SnsSubscriptionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.SnsSubscriptionArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.SnsSubscription(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def SnsTopic(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.SnsTopicArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.SnsTopicArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.SnsTopic(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def SqsQueue(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.SqsQueueArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.SqsQueueArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.SqsQueue(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def SsmInstanceInformation(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.SsmInstanceInformationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.SsmInstanceInformationArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.SsmInstanceInformation(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def SsmParameter(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.SsmParameterArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.SsmParameterArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.SsmParameter(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def SsmResourceComplianceSummaryItem(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.SsmResourceComplianceSummaryItemArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.SsmResourceComplianceSummaryItemArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.SsmResourceComplianceSummaryItem(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def WafWebAclSummary(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.WafWebAclSummaryArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.WafWebAclSummaryArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.WafWebAclSummary(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Microsoft.AwsConnector resource
   * 
   * Uses Azure REST API version 2024-12-01. In version 2.x of the Azure Native provider, it used API version 2024-12-01.
   */
  inline def Wafv2LoggingConfiguration(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.awsconnector.Wafv2LoggingConfigurationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.awsconnector.Wafv2LoggingConfigurationArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.awsconnector.Wafv2LoggingConfiguration(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
