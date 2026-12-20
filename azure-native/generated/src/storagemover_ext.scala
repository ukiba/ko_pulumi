package org.ukiba.ko_pulumi
package azurenative

object storagemover_ext:
  extension (builder: com.pulumi.azurenative.storagemover.AgentArgs.Builder)
    /**
     * @param uploadLimitSchedule The WAN-link upload limit schedule that applies to any Job Run the agent executes. Data plane operations (migrating files) are affected. Control plane operations ensure seamless migration functionality and are not limited by this schedule. The schedule is interpreted with the agent&#39;s local time.
     * @return builder
     */
    inline def uploadLimitSchedule(args: Endofunction[com.pulumi.azurenative.storagemover.inputs.UploadLimitScheduleArgs.Builder]):
        com.pulumi.azurenative.storagemover.AgentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storagemover.inputs.UploadLimitScheduleArgs.builder
      builder.uploadLimitSchedule(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.storagemover.ConnectionArgs.Builder)
    /**
     * @param properties Connection properties.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.storagemover.inputs.ConnectionPropertiesArgs.Builder]):
        com.pulumi.azurenative.storagemover.ConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storagemover.inputs.ConnectionPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.storagemover.inputs.SmbMountEndpointPropertiesArgs.Builder)
    /**
     * @param credentials The Azure Key Vault secret URIs which store the required credentials to access the SMB share.
     * @return builder
     */
    inline def credentials(args: Endofunction[com.pulumi.azurenative.storagemover.inputs.AzureKeyVaultSmbCredentialsArgs.Builder]):
        com.pulumi.azurenative.storagemover.inputs.SmbMountEndpointPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storagemover.inputs.AzureKeyVaultSmbCredentialsArgs.builder
      builder.credentials(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.storagemover.inputs.UploadLimitScheduleArgs.Builder)
    /**
     * @param weeklyRecurrences The set of weekly repeating recurrences of the WAN-link upload limit schedule.
     * @return builder
     */
    inline def weeklyRecurrences(args: Endofunction[com.pulumi.azurenative.storagemover.inputs.UploadLimitWeeklyRecurrenceArgs.Builder]*):
        com.pulumi.azurenative.storagemover.inputs.UploadLimitScheduleArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.storagemover.inputs.UploadLimitWeeklyRecurrenceArgs.builder
      builder.weeklyRecurrences(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.storagemover.inputs.UploadLimitWeeklyRecurrenceArgs.Builder)
    /**
     * @param endTime The end time of the schedule recurrence. Full hour and 30-minute intervals are supported.
     * @return builder
     */
    inline def endTime(args: Endofunction[com.pulumi.azurenative.storagemover.inputs.TimeArgs.Builder]):
        com.pulumi.azurenative.storagemover.inputs.UploadLimitWeeklyRecurrenceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storagemover.inputs.TimeArgs.builder
      builder.endTime(args(argsBuilder).build)

    /**
     * @param startTime The start time of the schedule recurrence. Full hour and 30-minute intervals are supported.
     * @return builder
     */
    inline def startTime(args: Endofunction[com.pulumi.azurenative.storagemover.inputs.TimeArgs.Builder]):
        com.pulumi.azurenative.storagemover.inputs.UploadLimitWeeklyRecurrenceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storagemover.inputs.TimeArgs.builder
      builder.startTime(args(argsBuilder).build)
