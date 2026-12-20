package org.ukiba.ko_pulumi
package azurenative

object computeschedule_ext:
  extension (builder: com.pulumi.azurenative.computeschedule.ScheduledActionArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.computeschedule.inputs.ScheduledActionPropertiesArgs.Builder]):
        com.pulumi.azurenative.computeschedule.ScheduledActionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.computeschedule.inputs.ScheduledActionPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.computeschedule.inputs.ExecutionParametersArgs.Builder)
    /**
     * @param retryPolicy Retry policy the user can pass
     * @return builder
     */
    inline def retryPolicy(args: Endofunction[com.pulumi.azurenative.computeschedule.inputs.RetryPolicyArgs.Builder]):
        com.pulumi.azurenative.computeschedule.inputs.ExecutionParametersArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.computeschedule.inputs.RetryPolicyArgs.builder
      builder.retryPolicy(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.computeschedule.inputs.ScheduledActionPropertiesArgs.Builder)
    /**
     * @param notificationSettings The notification settings for the scheduled action
     * @return builder
     */
    inline def notificationSettings(args: Endofunction[com.pulumi.azurenative.computeschedule.inputs.NotificationPropertiesArgs.Builder]*):
        com.pulumi.azurenative.computeschedule.inputs.ScheduledActionPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.computeschedule.inputs.NotificationPropertiesArgs.builder
      builder.notificationSettings(args.map(_(argsBuilder).build)*)

    /**
     * @param schedule The schedule the scheduled action is supposed to follow
     * @return builder
     */
    inline def schedule(args: Endofunction[com.pulumi.azurenative.computeschedule.inputs.ScheduledActionsScheduleArgs.Builder]):
        com.pulumi.azurenative.computeschedule.inputs.ScheduledActionPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.computeschedule.inputs.ScheduledActionsScheduleArgs.builder
      builder.schedule(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.computeschedule.inputs.ScheduledActionsScheduleArgs.Builder)
    /**
     * @param executionParameters The execution parameters the scheduled action is supposed to follow
     * @return builder
     */
    inline def executionParameters(args: Endofunction[com.pulumi.azurenative.computeschedule.inputs.ExecutionParametersArgs.Builder]):
        com.pulumi.azurenative.computeschedule.inputs.ScheduledActionsScheduleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.computeschedule.inputs.ExecutionParametersArgs.builder
      builder.executionParameters(args(argsBuilder).build)
