package org.ukiba.ko_pulumi
package aws

object mwaa_ext:
  extension (builder: com.pulumi.aws.mwaa.EnvironmentArgs.Builder)
    /**
     * @param loggingConfiguration Apache Airflow logs you want to send to Amazon CloudWatch Logs. See `loggingConfiguration` Block for details.
     * @return builder
     */
    inline def loggingConfiguration(args: Endofunction[com.pulumi.aws.mwaa.inputs.EnvironmentLoggingConfigurationArgs.Builder]):
        com.pulumi.aws.mwaa.EnvironmentArgs.Builder =
      val argsBuilder = com.pulumi.aws.mwaa.inputs.EnvironmentLoggingConfigurationArgs.builder
      builder.loggingConfiguration(args(argsBuilder).build)

    /**
     * @param networkConfiguration Network configuration for your Apache Airflow Environment. This includes two private subnets as well as security groups for the Airflow environment. Each subnet requires internet connection, otherwise the deployment will fail. See `networkConfiguration` Block for details.
     * @return builder
     */
    inline def networkConfiguration(args: Endofunction[com.pulumi.aws.mwaa.inputs.EnvironmentNetworkConfigurationArgs.Builder]):
        com.pulumi.aws.mwaa.EnvironmentArgs.Builder =
      val argsBuilder = com.pulumi.aws.mwaa.inputs.EnvironmentNetworkConfigurationArgs.builder
      builder.networkConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.mwaa.inputs.EnvironmentLastUpdatedArgs.Builder)
    /**
     * @param errors Error that occurred during the last update, if any. See `last_updated.error` Block for details.
     * @return builder
     */
    inline def errors(args: Endofunction[com.pulumi.aws.mwaa.inputs.EnvironmentLastUpdatedErrorArgs.Builder]*):
        com.pulumi.aws.mwaa.inputs.EnvironmentLastUpdatedArgs.Builder =
      def argsBuilder = com.pulumi.aws.mwaa.inputs.EnvironmentLastUpdatedErrorArgs.builder
      builder.errors(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.aws.mwaa.inputs.EnvironmentLoggingConfigurationArgs.Builder)
    /**
     * @param dagProcessingLogs Log configuration options for processing DAGs. See Module logging configuration blocks for details. Disabled by default.
     * @return builder
     */
    inline def dagProcessingLogs(args: Endofunction[com.pulumi.aws.mwaa.inputs.EnvironmentLoggingConfigurationDagProcessingLogsArgs.Builder]):
        com.pulumi.aws.mwaa.inputs.EnvironmentLoggingConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.aws.mwaa.inputs.EnvironmentLoggingConfigurationDagProcessingLogsArgs.builder
      builder.dagProcessingLogs(args(argsBuilder).build)

    /**
     * @param schedulerLogs Log configuration options for the schedulers. See Module logging configuration blocks for details. Disabled by default.
     * @return builder
     */
    inline def schedulerLogs(args: Endofunction[com.pulumi.aws.mwaa.inputs.EnvironmentLoggingConfigurationSchedulerLogsArgs.Builder]):
        com.pulumi.aws.mwaa.inputs.EnvironmentLoggingConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.aws.mwaa.inputs.EnvironmentLoggingConfigurationSchedulerLogsArgs.builder
      builder.schedulerLogs(args(argsBuilder).build)

    /**
     * @param taskLogs Log configuration options for DAG tasks. See Module logging configuration blocks for details. Enabled by default with `INFO` log level.
     * @return builder
     */
    inline def taskLogs(args: Endofunction[com.pulumi.aws.mwaa.inputs.EnvironmentLoggingConfigurationTaskLogsArgs.Builder]):
        com.pulumi.aws.mwaa.inputs.EnvironmentLoggingConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.aws.mwaa.inputs.EnvironmentLoggingConfigurationTaskLogsArgs.builder
      builder.taskLogs(args(argsBuilder).build)

    /**
     * @param webserverLogs Log configuration options for the webservers. See Module logging configuration blocks for details. Disabled by default.
     * @return builder
     */
    inline def webserverLogs(args: Endofunction[com.pulumi.aws.mwaa.inputs.EnvironmentLoggingConfigurationWebserverLogsArgs.Builder]):
        com.pulumi.aws.mwaa.inputs.EnvironmentLoggingConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.aws.mwaa.inputs.EnvironmentLoggingConfigurationWebserverLogsArgs.builder
      builder.webserverLogs(args(argsBuilder).build)

    /**
     * @param workerLogs Log configuration options for the workers. See Module logging configuration blocks for details. Disabled by default.
     * @return builder
     */
    inline def workerLogs(args: Endofunction[com.pulumi.aws.mwaa.inputs.EnvironmentLoggingConfigurationWorkerLogsArgs.Builder]):
        com.pulumi.aws.mwaa.inputs.EnvironmentLoggingConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.aws.mwaa.inputs.EnvironmentLoggingConfigurationWorkerLogsArgs.builder
      builder.workerLogs(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.mwaa.inputs.EnvironmentState.Builder)
    /**
     * @param lastUpdateds Information about the last update of the environment. See `lastUpdated` Block for details.
     * @return builder
     */
    inline def lastUpdateds(args: Endofunction[com.pulumi.aws.mwaa.inputs.EnvironmentLastUpdatedArgs.Builder]*):
        com.pulumi.aws.mwaa.inputs.EnvironmentState.Builder =
      def argsBuilder = com.pulumi.aws.mwaa.inputs.EnvironmentLastUpdatedArgs.builder
      builder.lastUpdateds(args.map(_(argsBuilder).build)*)

    /**
     * @param loggingConfiguration Apache Airflow logs you want to send to Amazon CloudWatch Logs. See `loggingConfiguration` Block for details.
     * @return builder
     */
    inline def loggingConfiguration(args: Endofunction[com.pulumi.aws.mwaa.inputs.EnvironmentLoggingConfigurationArgs.Builder]):
        com.pulumi.aws.mwaa.inputs.EnvironmentState.Builder =
      val argsBuilder = com.pulumi.aws.mwaa.inputs.EnvironmentLoggingConfigurationArgs.builder
      builder.loggingConfiguration(args(argsBuilder).build)

    /**
     * @param networkConfiguration Network configuration for your Apache Airflow Environment. This includes two private subnets as well as security groups for the Airflow environment. Each subnet requires internet connection, otherwise the deployment will fail. See `networkConfiguration` Block for details.
     * @return builder
     */
    inline def networkConfiguration(args: Endofunction[com.pulumi.aws.mwaa.inputs.EnvironmentNetworkConfigurationArgs.Builder]):
        com.pulumi.aws.mwaa.inputs.EnvironmentState.Builder =
      val argsBuilder = com.pulumi.aws.mwaa.inputs.EnvironmentNetworkConfigurationArgs.builder
      builder.networkConfiguration(args(argsBuilder).build)
