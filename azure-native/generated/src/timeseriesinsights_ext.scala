package org.ukiba.ko_pulumi
package azurenative

object timeseriesinsights_ext:
  extension (builder: com.pulumi.azurenative.timeseriesinsights.EventHubEventSourceArgs.Builder)
    /**
     * @param localTimestamp An object that represents the local timestamp property. It contains the format of local timestamp that needs to be used and the corresponding timezone offset information. If a value isn&#39;t specified for localTimestamp, or if null, then the local timestamp will not be ingressed with the events.
     * @return builder
     */
    inline def localTimestamp(args: Endofunction[com.pulumi.azurenative.timeseriesinsights.inputs.LocalTimestampArgs.Builder]):
        com.pulumi.azurenative.timeseriesinsights.EventHubEventSourceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.timeseriesinsights.inputs.LocalTimestampArgs.builder
      builder.localTimestamp(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.timeseriesinsights.Gen1EnvironmentArgs.Builder)
    /**
     * @param partitionKeyProperties The list of event properties which will be used to partition data in the environment. Currently, only a single partition key property is supported.
     * @return builder
     */
    inline def partitionKeyProperties(args: Endofunction[com.pulumi.azurenative.timeseriesinsights.inputs.TimeSeriesIdPropertyArgs.Builder]*):
        com.pulumi.azurenative.timeseriesinsights.Gen1EnvironmentArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.timeseriesinsights.inputs.TimeSeriesIdPropertyArgs.builder
      builder.partitionKeyProperties(args.map(_(argsBuilder).build)*)

    /**
     * @param sku The sku determines the type of environment, either Gen1 (S1 or S2) or Gen2 (L1). For Gen1 environments the sku determines the capacity of the environment, the ingress rate, and the billing rate.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.timeseriesinsights.inputs.SkuArgs.Builder]):
        com.pulumi.azurenative.timeseriesinsights.Gen1EnvironmentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.timeseriesinsights.inputs.SkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.timeseriesinsights.Gen2EnvironmentArgs.Builder)
    /**
     * @param sku The sku determines the type of environment, either Gen1 (S1 or S2) or Gen2 (L1). For Gen1 environments the sku determines the capacity of the environment, the ingress rate, and the billing rate.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.timeseriesinsights.inputs.SkuArgs.Builder]):
        com.pulumi.azurenative.timeseriesinsights.Gen2EnvironmentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.timeseriesinsights.inputs.SkuArgs.builder
      builder.sku(args(argsBuilder).build)

    /**
     * @param storageConfiguration The storage configuration provides the connection details that allows the Time Series Insights service to connect to the customer storage account that is used to store the environment&#39;s data.
     * @return builder
     */
    inline def storageConfiguration(args: Endofunction[com.pulumi.azurenative.timeseriesinsights.inputs.Gen2StorageConfigurationInputArgs.Builder]):
        com.pulumi.azurenative.timeseriesinsights.Gen2EnvironmentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.timeseriesinsights.inputs.Gen2StorageConfigurationInputArgs.builder
      builder.storageConfiguration(args(argsBuilder).build)

    /**
     * @param timeSeriesIdProperties The list of event properties which will be used to define the environment&#39;s time series id.
     * @return builder
     */
    inline def timeSeriesIdProperties(args: Endofunction[com.pulumi.azurenative.timeseriesinsights.inputs.TimeSeriesIdPropertyArgs.Builder]*):
        com.pulumi.azurenative.timeseriesinsights.Gen2EnvironmentArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.timeseriesinsights.inputs.TimeSeriesIdPropertyArgs.builder
      builder.timeSeriesIdProperties(args.map(_(argsBuilder).build)*)

    /**
     * @param warmStoreConfiguration The warm store configuration provides the details to create a warm store cache that will retain a copy of the environment&#39;s data available for faster query.
     * @return builder
     */
    inline def warmStoreConfiguration(args: Endofunction[com.pulumi.azurenative.timeseriesinsights.inputs.WarmStoreConfigurationPropertiesArgs.Builder]):
        com.pulumi.azurenative.timeseriesinsights.Gen2EnvironmentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.timeseriesinsights.inputs.WarmStoreConfigurationPropertiesArgs.builder
      builder.warmStoreConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.timeseriesinsights.IoTHubEventSourceArgs.Builder)
    /**
     * @param localTimestamp An object that represents the local timestamp property. It contains the format of local timestamp that needs to be used and the corresponding timezone offset information. If a value isn&#39;t specified for localTimestamp, or if null, then the local timestamp will not be ingressed with the events.
     * @return builder
     */
    inline def localTimestamp(args: Endofunction[com.pulumi.azurenative.timeseriesinsights.inputs.LocalTimestampArgs.Builder]):
        com.pulumi.azurenative.timeseriesinsights.IoTHubEventSourceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.timeseriesinsights.inputs.LocalTimestampArgs.builder
      builder.localTimestamp(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.timeseriesinsights.ReferenceDataSetArgs.Builder)
    /**
     * @param keyProperties The list of key properties for the reference data set.
     * @return builder
     */
    inline def keyProperties(args: Endofunction[com.pulumi.azurenative.timeseriesinsights.inputs.ReferenceDataSetKeyPropertyArgs.Builder]*):
        com.pulumi.azurenative.timeseriesinsights.ReferenceDataSetArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.timeseriesinsights.inputs.ReferenceDataSetKeyPropertyArgs.builder
      builder.keyProperties(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.timeseriesinsights.inputs.LocalTimestampArgs.Builder)
    /**
     * @param timeZoneOffset An object that represents the offset information for the local timestamp format specified. Should not be specified for LocalTimestampFormat - Embedded.
     * @return builder
     */
    inline def timeZoneOffset(args: Endofunction[com.pulumi.azurenative.timeseriesinsights.inputs.LocalTimestampTimeZoneOffsetArgs.Builder]):
        com.pulumi.azurenative.timeseriesinsights.inputs.LocalTimestampArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.timeseriesinsights.inputs.LocalTimestampTimeZoneOffsetArgs.builder
      builder.timeZoneOffset(args(argsBuilder).build)
