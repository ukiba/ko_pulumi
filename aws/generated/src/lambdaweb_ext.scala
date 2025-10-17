package org.ukiba.ko_pulumi
package aws

object lambdaweb_ext:
  extension (builder: com.pulumi.aws.lambdaweb.FunctionArgs.Builder)
    inline def timeouts(args: Endofunction[com.pulumi.aws.lambdaweb.inputs.FunctionTimeoutsArgs.Builder]):
        com.pulumi.aws.lambdaweb.FunctionArgs.Builder =
      val argsBuilder = com.pulumi.aws.lambdaweb.inputs.FunctionTimeoutsArgs.builder
      builder.timeouts(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.lambdaweb.FunctionEndpointArgs.Builder)
    /**
     * @param revisionWeights Traffic routing. Required when `autoDeploymentMode` is `Disabled` and must be omitted when `LatestRevision`. One or two entries; weights must sum to 100. See below. When a new revision is rolled on the function, update these weights to shift traffic to it \u2014 with `autoDeploymentMode = &#34;Disabled&#34;` traffic never moves automatically.
     * @return builder
     */
    inline def revisionWeights(args: Endofunction[com.pulumi.aws.lambdaweb.inputs.FunctionEndpointRevisionWeightArgs.Builder]*):
        com.pulumi.aws.lambdaweb.FunctionEndpointArgs.Builder =
      def argsBuilder = com.pulumi.aws.lambdaweb.inputs.FunctionEndpointRevisionWeightArgs.builder
      builder.revisionWeights(args.map(_(argsBuilder).build)*)

    /**
     * @param scalingConfig Scaling limits for the endpoint. When unset, the endpoint has no `maxEnvironments` limit; removing the block clears a previously set limit. See below.
     * @return builder
     */
    inline def scalingConfig(args: Endofunction[com.pulumi.aws.lambdaweb.inputs.FunctionEndpointScalingConfigArgs.Builder]):
        com.pulumi.aws.lambdaweb.FunctionEndpointArgs.Builder =
      val argsBuilder = com.pulumi.aws.lambdaweb.inputs.FunctionEndpointScalingConfigArgs.builder
      builder.scalingConfig(args(argsBuilder).build)

    /**
     * @param throttleConfig Request throttling for the endpoint. When unset, the endpoint has no `rateLimit`; removing the block clears a previously set limit. See below.
     * @return builder
     */
    inline def throttleConfig(args: Endofunction[com.pulumi.aws.lambdaweb.inputs.FunctionEndpointThrottleConfigArgs.Builder]):
        com.pulumi.aws.lambdaweb.FunctionEndpointArgs.Builder =
      val argsBuilder = com.pulumi.aws.lambdaweb.inputs.FunctionEndpointThrottleConfigArgs.builder
      builder.throttleConfig(args(argsBuilder).build)

    inline def timeouts(args: Endofunction[com.pulumi.aws.lambdaweb.inputs.FunctionEndpointTimeoutsArgs.Builder]):
        com.pulumi.aws.lambdaweb.FunctionEndpointArgs.Builder =
      val argsBuilder = com.pulumi.aws.lambdaweb.inputs.FunctionEndpointTimeoutsArgs.builder
      builder.timeouts(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.lambdaweb.FunctionRevisionArgs.Builder)
    /**
     * @param buildConfig Build configuration for the revision. See `buildConfig` Block below.
     * @return builder
     */
    inline def buildConfig(args: Endofunction[com.pulumi.aws.lambdaweb.inputs.FunctionRevisionBuildConfigArgs.Builder]):
        com.pulumi.aws.lambdaweb.FunctionRevisionArgs.Builder =
      val argsBuilder = com.pulumi.aws.lambdaweb.inputs.FunctionRevisionBuildConfigArgs.builder
      builder.buildConfig(args(argsBuilder).build)

    /**
     * @param serviceConfig Service configuration for the revision. See `serviceConfig` Block below.
     * 
     * The following arguments are optional:
     * @return builder
     */
    inline def serviceConfig(args: Endofunction[com.pulumi.aws.lambdaweb.inputs.FunctionRevisionServiceConfigArgs.Builder]):
        com.pulumi.aws.lambdaweb.FunctionRevisionArgs.Builder =
      val argsBuilder = com.pulumi.aws.lambdaweb.inputs.FunctionRevisionServiceConfigArgs.builder
      builder.serviceConfig(args(argsBuilder).build)

    inline def timeouts(args: Endofunction[com.pulumi.aws.lambdaweb.inputs.FunctionRevisionTimeoutsArgs.Builder]):
        com.pulumi.aws.lambdaweb.FunctionRevisionArgs.Builder =
      val argsBuilder = com.pulumi.aws.lambdaweb.inputs.FunctionRevisionTimeoutsArgs.builder
      builder.timeouts(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.lambdaweb.inputs.FunctionEndpointState.Builder)
    /**
     * @param revisionWeights Traffic routing. Required when `autoDeploymentMode` is `Disabled` and must be omitted when `LatestRevision`. One or two entries; weights must sum to 100. See below. When a new revision is rolled on the function, update these weights to shift traffic to it \u2014 with `autoDeploymentMode = &#34;Disabled&#34;` traffic never moves automatically.
     * @return builder
     */
    inline def revisionWeights(args: Endofunction[com.pulumi.aws.lambdaweb.inputs.FunctionEndpointRevisionWeightArgs.Builder]*):
        com.pulumi.aws.lambdaweb.inputs.FunctionEndpointState.Builder =
      def argsBuilder = com.pulumi.aws.lambdaweb.inputs.FunctionEndpointRevisionWeightArgs.builder
      builder.revisionWeights(args.map(_(argsBuilder).build)*)

    /**
     * @param scalingConfig Scaling limits for the endpoint. When unset, the endpoint has no `maxEnvironments` limit; removing the block clears a previously set limit. See below.
     * @return builder
     */
    inline def scalingConfig(args: Endofunction[com.pulumi.aws.lambdaweb.inputs.FunctionEndpointScalingConfigArgs.Builder]):
        com.pulumi.aws.lambdaweb.inputs.FunctionEndpointState.Builder =
      val argsBuilder = com.pulumi.aws.lambdaweb.inputs.FunctionEndpointScalingConfigArgs.builder
      builder.scalingConfig(args(argsBuilder).build)

    /**
     * @param throttleConfig Request throttling for the endpoint. When unset, the endpoint has no `rateLimit`; removing the block clears a previously set limit. See below.
     * @return builder
     */
    inline def throttleConfig(args: Endofunction[com.pulumi.aws.lambdaweb.inputs.FunctionEndpointThrottleConfigArgs.Builder]):
        com.pulumi.aws.lambdaweb.inputs.FunctionEndpointState.Builder =
      val argsBuilder = com.pulumi.aws.lambdaweb.inputs.FunctionEndpointThrottleConfigArgs.builder
      builder.throttleConfig(args(argsBuilder).build)

    inline def timeouts(args: Endofunction[com.pulumi.aws.lambdaweb.inputs.FunctionEndpointTimeoutsArgs.Builder]):
        com.pulumi.aws.lambdaweb.inputs.FunctionEndpointState.Builder =
      val argsBuilder = com.pulumi.aws.lambdaweb.inputs.FunctionEndpointTimeoutsArgs.builder
      builder.timeouts(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.lambdaweb.inputs.FunctionRevisionBuildConfigArgs.Builder)
    /**
     * @param codeConfig Code configuration. See `build_config.code_config` Block below.
     * @return builder
     */
    inline def codeConfig(args: Endofunction[com.pulumi.aws.lambdaweb.inputs.FunctionRevisionBuildConfigCodeConfigArgs.Builder]):
        com.pulumi.aws.lambdaweb.inputs.FunctionRevisionBuildConfigArgs.Builder =
      val argsBuilder = com.pulumi.aws.lambdaweb.inputs.FunctionRevisionBuildConfigCodeConfigArgs.builder
      builder.codeConfig(args(argsBuilder).build)

    /**
     * @param runtimeConfig Runtime configuration for the revision. See `build_config.runtime_config` Block below.
     * @return builder
     */
    inline def runtimeConfig(args: Endofunction[com.pulumi.aws.lambdaweb.inputs.FunctionRevisionBuildConfigRuntimeConfigArgs.Builder]):
        com.pulumi.aws.lambdaweb.inputs.FunctionRevisionBuildConfigArgs.Builder =
      val argsBuilder = com.pulumi.aws.lambdaweb.inputs.FunctionRevisionBuildConfigRuntimeConfigArgs.builder
      builder.runtimeConfig(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.lambdaweb.inputs.FunctionRevisionBuildConfigCodeConfigArgs.Builder)
    /**
     * @param s3Object Amazon S3 location of the deployment artifact. See `build_config.code_config.s3_object` Block below.
     * @return builder
     */
    inline def s3Object(args: Endofunction[com.pulumi.aws.lambdaweb.inputs.FunctionRevisionBuildConfigCodeConfigS3ObjectArgs.Builder]):
        com.pulumi.aws.lambdaweb.inputs.FunctionRevisionBuildConfigCodeConfigArgs.Builder =
      val argsBuilder = com.pulumi.aws.lambdaweb.inputs.FunctionRevisionBuildConfigCodeConfigS3ObjectArgs.builder
      builder.s3Object(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.lambdaweb.inputs.FunctionRevisionServiceConfigArgs.Builder)
    /**
     * @param telemetryConfig Telemetry configuration for the web function. See `service_config.telemetry_config` Block below.
     * @return builder
     */
    inline def telemetryConfig(args: Endofunction[com.pulumi.aws.lambdaweb.inputs.FunctionRevisionServiceConfigTelemetryConfigArgs.Builder]):
        com.pulumi.aws.lambdaweb.inputs.FunctionRevisionServiceConfigArgs.Builder =
      val argsBuilder = com.pulumi.aws.lambdaweb.inputs.FunctionRevisionServiceConfigTelemetryConfigArgs.builder
      builder.telemetryConfig(args(argsBuilder).build)

    /**
     * @param telemetryConfigActuals Actual deployed telemetry configuration.
     * @return builder
     */
    inline def telemetryConfigActuals(args: Endofunction[com.pulumi.aws.lambdaweb.inputs.FunctionRevisionServiceConfigTelemetryConfigActualArgs.Builder]*):
        com.pulumi.aws.lambdaweb.inputs.FunctionRevisionServiceConfigArgs.Builder =
      def argsBuilder = com.pulumi.aws.lambdaweb.inputs.FunctionRevisionServiceConfigTelemetryConfigActualArgs.builder
      builder.telemetryConfigActuals(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.aws.lambdaweb.inputs.FunctionRevisionServiceConfigTelemetryConfigActualArgs.Builder)
    /**
     * @param loggingConfigs Deployed logging configuration.
     * @return builder
     */
    inline def loggingConfigs(args: Endofunction[com.pulumi.aws.lambdaweb.inputs.FunctionRevisionServiceConfigTelemetryConfigActualLoggingConfigArgs.Builder]*):
        com.pulumi.aws.lambdaweb.inputs.FunctionRevisionServiceConfigTelemetryConfigActualArgs.Builder =
      def argsBuilder = com.pulumi.aws.lambdaweb.inputs.FunctionRevisionServiceConfigTelemetryConfigActualLoggingConfigArgs.builder
      builder.loggingConfigs(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.aws.lambdaweb.inputs.FunctionRevisionServiceConfigTelemetryConfigArgs.Builder)
    /**
     * @param loggingConfig Deployed logging configuration.
     * @return builder
     */
    inline def loggingConfig(args: Endofunction[com.pulumi.aws.lambdaweb.inputs.FunctionRevisionServiceConfigTelemetryConfigLoggingConfigArgs.Builder]):
        com.pulumi.aws.lambdaweb.inputs.FunctionRevisionServiceConfigTelemetryConfigArgs.Builder =
      val argsBuilder = com.pulumi.aws.lambdaweb.inputs.FunctionRevisionServiceConfigTelemetryConfigLoggingConfigArgs.builder
      builder.loggingConfig(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.lambdaweb.inputs.FunctionRevisionState.Builder)
    /**
     * @param buildConfig Build configuration for the revision. See `buildConfig` Block below.
     * @return builder
     */
    inline def buildConfig(args: Endofunction[com.pulumi.aws.lambdaweb.inputs.FunctionRevisionBuildConfigArgs.Builder]):
        com.pulumi.aws.lambdaweb.inputs.FunctionRevisionState.Builder =
      val argsBuilder = com.pulumi.aws.lambdaweb.inputs.FunctionRevisionBuildConfigArgs.builder
      builder.buildConfig(args(argsBuilder).build)

    /**
     * @param serviceConfig Service configuration for the revision. See `serviceConfig` Block below.
     * 
     * The following arguments are optional:
     * @return builder
     */
    inline def serviceConfig(args: Endofunction[com.pulumi.aws.lambdaweb.inputs.FunctionRevisionServiceConfigArgs.Builder]):
        com.pulumi.aws.lambdaweb.inputs.FunctionRevisionState.Builder =
      val argsBuilder = com.pulumi.aws.lambdaweb.inputs.FunctionRevisionServiceConfigArgs.builder
      builder.serviceConfig(args(argsBuilder).build)

    inline def timeouts(args: Endofunction[com.pulumi.aws.lambdaweb.inputs.FunctionRevisionTimeoutsArgs.Builder]):
        com.pulumi.aws.lambdaweb.inputs.FunctionRevisionState.Builder =
      val argsBuilder = com.pulumi.aws.lambdaweb.inputs.FunctionRevisionTimeoutsArgs.builder
      builder.timeouts(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.lambdaweb.inputs.FunctionState.Builder)
    inline def timeouts(args: Endofunction[com.pulumi.aws.lambdaweb.inputs.FunctionTimeoutsArgs.Builder]):
        com.pulumi.aws.lambdaweb.inputs.FunctionState.Builder =
      val argsBuilder = com.pulumi.aws.lambdaweb.inputs.FunctionTimeoutsArgs.builder
      builder.timeouts(args(argsBuilder).build)
