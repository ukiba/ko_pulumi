package org.ukiba.ko_pulumi
package aws

object ivschat_ext:
  extension (builder: com.pulumi.aws.ivschat.LoggingConfigurationArgs.Builder)
    /**
     * @param destinationConfiguration Object containing destination configuration for where chat activity will be logged. This object must contain exactly one of the following children arguments:
     * @return builder
     */
    inline def destinationConfiguration(args: Endofunction[com.pulumi.aws.ivschat.inputs.LoggingConfigurationDestinationConfigurationArgs.Builder]):
        com.pulumi.aws.ivschat.LoggingConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.aws.ivschat.inputs.LoggingConfigurationDestinationConfigurationArgs.builder
      builder.destinationConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.ivschat.RoomArgs.Builder)
    /**
     * @param messageReviewHandler Configuration information for optional
     * review of messages.
     * @return builder
     */
    inline def messageReviewHandler(args: Endofunction[com.pulumi.aws.ivschat.inputs.RoomMessageReviewHandlerArgs.Builder]):
        com.pulumi.aws.ivschat.RoomArgs.Builder =
      val argsBuilder = com.pulumi.aws.ivschat.inputs.RoomMessageReviewHandlerArgs.builder
      builder.messageReviewHandler(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.ivschat.inputs.LoggingConfigurationDestinationConfigurationArgs.Builder)
    /**
     * @param cloudwatchLogs An Amazon CloudWatch Logs destination configuration where chat activity will be logged.
     * @return builder
     */
    inline def cloudwatchLogs(args: Endofunction[com.pulumi.aws.ivschat.inputs.LoggingConfigurationDestinationConfigurationCloudwatchLogsArgs.Builder]):
        com.pulumi.aws.ivschat.inputs.LoggingConfigurationDestinationConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.aws.ivschat.inputs.LoggingConfigurationDestinationConfigurationCloudwatchLogsArgs.builder
      builder.cloudwatchLogs(args(argsBuilder).build)

    /**
     * @param firehose An Amazon Kinesis Data Firehose destination configuration where chat activity will be logged.
     * @return builder
     */
    inline def firehose(args: Endofunction[com.pulumi.aws.ivschat.inputs.LoggingConfigurationDestinationConfigurationFirehoseArgs.Builder]):
        com.pulumi.aws.ivschat.inputs.LoggingConfigurationDestinationConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.aws.ivschat.inputs.LoggingConfigurationDestinationConfigurationFirehoseArgs.builder
      builder.firehose(args(argsBuilder).build)

    /**
     * @param s3 An Amazon S3 destination configuration where chat activity will be logged.
     * @return builder
     */
    inline def s3(args: Endofunction[com.pulumi.aws.ivschat.inputs.LoggingConfigurationDestinationConfigurationS3Args.Builder]):
        com.pulumi.aws.ivschat.inputs.LoggingConfigurationDestinationConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.aws.ivschat.inputs.LoggingConfigurationDestinationConfigurationS3Args.builder
      builder.s3(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.ivschat.inputs.LoggingConfigurationState.Builder)
    /**
     * @param destinationConfiguration Object containing destination configuration for where chat activity will be logged. This object must contain exactly one of the following children arguments:
     * @return builder
     */
    inline def destinationConfiguration(args: Endofunction[com.pulumi.aws.ivschat.inputs.LoggingConfigurationDestinationConfigurationArgs.Builder]):
        com.pulumi.aws.ivschat.inputs.LoggingConfigurationState.Builder =
      val argsBuilder = com.pulumi.aws.ivschat.inputs.LoggingConfigurationDestinationConfigurationArgs.builder
      builder.destinationConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.ivschat.inputs.RoomState.Builder)
    /**
     * @param messageReviewHandler Configuration information for optional
     * review of messages.
     * @return builder
     */
    inline def messageReviewHandler(args: Endofunction[com.pulumi.aws.ivschat.inputs.RoomMessageReviewHandlerArgs.Builder]):
        com.pulumi.aws.ivschat.inputs.RoomState.Builder =
      val argsBuilder = com.pulumi.aws.ivschat.inputs.RoomMessageReviewHandlerArgs.builder
      builder.messageReviewHandler(args(argsBuilder).build)
