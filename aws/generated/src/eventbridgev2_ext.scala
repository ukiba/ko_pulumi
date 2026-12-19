package org.ukiba.ko_pulumi
package aws

object eventbridgev2_ext:
  extension (builder: com.pulumi.aws.eventbridgev2.EventBusArgs.Builder)
    /**
     * @param encryptionConfiguration Encryption configuration for the event bus. If omitted, events are encrypted with an AWS owned key. Removing it reverts the event bus to an AWS owned key. See `encryptionConfiguration` Block below.
     * @return builder
     */
    inline def encryptionConfiguration(args: Endofunction[com.pulumi.aws.eventbridgev2.inputs.EventBusEncryptionConfigurationArgs.Builder]):
        com.pulumi.aws.eventbridgev2.EventBusArgs.Builder =
      val argsBuilder = com.pulumi.aws.eventbridgev2.inputs.EventBusEncryptionConfigurationArgs.builder
      builder.encryptionConfiguration(args(argsBuilder).build)

    /**
     * @param storageConfiguration Event storage configuration for the event bus. If omitted, the service default is applied. Removing it reverts the event bus to the default retention period. See `storageConfiguration` Block below.
     * @return builder
     */
    inline def storageConfiguration(args: Endofunction[com.pulumi.aws.eventbridgev2.inputs.EventBusStorageConfigurationArgs.Builder]):
        com.pulumi.aws.eventbridgev2.EventBusArgs.Builder =
      val argsBuilder = com.pulumi.aws.eventbridgev2.inputs.EventBusStorageConfigurationArgs.builder
      builder.storageConfiguration(args(argsBuilder).build)

    inline def timeouts(args: Endofunction[com.pulumi.aws.eventbridgev2.inputs.EventBusTimeoutsArgs.Builder]):
        com.pulumi.aws.eventbridgev2.EventBusArgs.Builder =
      val argsBuilder = com.pulumi.aws.eventbridgev2.inputs.EventBusTimeoutsArgs.builder
      builder.timeouts(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.eventbridgev2.inputs.EventBusState.Builder)
    /**
     * @param encryptionConfiguration Encryption configuration for the event bus. If omitted, events are encrypted with an AWS owned key. Removing it reverts the event bus to an AWS owned key. See `encryptionConfiguration` Block below.
     * @return builder
     */
    inline def encryptionConfiguration(args: Endofunction[com.pulumi.aws.eventbridgev2.inputs.EventBusEncryptionConfigurationArgs.Builder]):
        com.pulumi.aws.eventbridgev2.inputs.EventBusState.Builder =
      val argsBuilder = com.pulumi.aws.eventbridgev2.inputs.EventBusEncryptionConfigurationArgs.builder
      builder.encryptionConfiguration(args(argsBuilder).build)

    /**
     * @param storageConfiguration Event storage configuration for the event bus. If omitted, the service default is applied. Removing it reverts the event bus to the default retention period. See `storageConfiguration` Block below.
     * @return builder
     */
    inline def storageConfiguration(args: Endofunction[com.pulumi.aws.eventbridgev2.inputs.EventBusStorageConfigurationArgs.Builder]):
        com.pulumi.aws.eventbridgev2.inputs.EventBusState.Builder =
      val argsBuilder = com.pulumi.aws.eventbridgev2.inputs.EventBusStorageConfigurationArgs.builder
      builder.storageConfiguration(args(argsBuilder).build)

    inline def timeouts(args: Endofunction[com.pulumi.aws.eventbridgev2.inputs.EventBusTimeoutsArgs.Builder]):
        com.pulumi.aws.eventbridgev2.inputs.EventBusState.Builder =
      val argsBuilder = com.pulumi.aws.eventbridgev2.inputs.EventBusTimeoutsArgs.builder
      builder.timeouts(args(argsBuilder).build)
