package org.ukiba.ko_pulumi
package azurenative

object scheduler_ext:
  extension (builder: com.pulumi.azurenative.scheduler.JobArgs.Builder)
    /**
     * @param properties Gets or sets the job properties.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.scheduler.inputs.JobPropertiesArgs.Builder]):
        com.pulumi.azurenative.scheduler.JobArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.scheduler.inputs.JobPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.scheduler.JobCollectionArgs.Builder)
    /**
     * @param properties Gets or sets the job collection properties.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.scheduler.inputs.JobCollectionPropertiesArgs.Builder]):
        com.pulumi.azurenative.scheduler.JobCollectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.scheduler.inputs.JobCollectionPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.scheduler.inputs.JobActionArgs.Builder)
    /**
     * @param errorAction Gets or sets the error action.
     * @return builder
     */
    inline def errorAction(args: Endofunction[com.pulumi.azurenative.scheduler.inputs.JobErrorActionArgs.Builder]):
        com.pulumi.azurenative.scheduler.inputs.JobActionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.scheduler.inputs.JobErrorActionArgs.builder
      builder.errorAction(args(argsBuilder).build)

    /**
     * @param queueMessage Gets or sets the storage queue message.
     * @return builder
     */
    inline def queueMessage(args: Endofunction[com.pulumi.azurenative.scheduler.inputs.StorageQueueMessageArgs.Builder]):
        com.pulumi.azurenative.scheduler.inputs.JobActionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.scheduler.inputs.StorageQueueMessageArgs.builder
      builder.queueMessage(args(argsBuilder).build)

    /**
     * @param request Gets or sets the http requests.
     * @return builder
     */
    inline def request(args: Endofunction[com.pulumi.azurenative.scheduler.inputs.HttpRequestArgs.Builder]):
        com.pulumi.azurenative.scheduler.inputs.JobActionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.scheduler.inputs.HttpRequestArgs.builder
      builder.request(args(argsBuilder).build)

    /**
     * @param retryPolicy Gets or sets the retry policy.
     * @return builder
     */
    inline def retryPolicy(args: Endofunction[com.pulumi.azurenative.scheduler.inputs.RetryPolicyArgs.Builder]):
        com.pulumi.azurenative.scheduler.inputs.JobActionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.scheduler.inputs.RetryPolicyArgs.builder
      builder.retryPolicy(args(argsBuilder).build)

    /**
     * @param serviceBusQueueMessage Gets or sets the service bus queue message.
     * @return builder
     */
    inline def serviceBusQueueMessage(args: Endofunction[com.pulumi.azurenative.scheduler.inputs.ServiceBusQueueMessageArgs.Builder]):
        com.pulumi.azurenative.scheduler.inputs.JobActionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.scheduler.inputs.ServiceBusQueueMessageArgs.builder
      builder.serviceBusQueueMessage(args(argsBuilder).build)

    /**
     * @param serviceBusTopicMessage Gets or sets the service bus topic message.
     * @return builder
     */
    inline def serviceBusTopicMessage(args: Endofunction[com.pulumi.azurenative.scheduler.inputs.ServiceBusTopicMessageArgs.Builder]):
        com.pulumi.azurenative.scheduler.inputs.JobActionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.scheduler.inputs.ServiceBusTopicMessageArgs.builder
      builder.serviceBusTopicMessage(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.scheduler.inputs.JobCollectionPropertiesArgs.Builder)
    /**
     * @param quota Gets or sets the job collection quota.
     * @return builder
     */
    inline def quota(args: Endofunction[com.pulumi.azurenative.scheduler.inputs.JobCollectionQuotaArgs.Builder]):
        com.pulumi.azurenative.scheduler.inputs.JobCollectionPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.scheduler.inputs.JobCollectionQuotaArgs.builder
      builder.quota(args(argsBuilder).build)

    /**
     * @param sku Gets or sets the SKU.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.scheduler.inputs.SkuArgs.Builder]):
        com.pulumi.azurenative.scheduler.inputs.JobCollectionPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.scheduler.inputs.SkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.scheduler.inputs.JobCollectionQuotaArgs.Builder)
    /**
     * @param maxRecurrence Gets or set the maximum recurrence.
     * @return builder
     */
    inline def maxRecurrence(args: Endofunction[com.pulumi.azurenative.scheduler.inputs.JobMaxRecurrenceArgs.Builder]):
        com.pulumi.azurenative.scheduler.inputs.JobCollectionQuotaArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.scheduler.inputs.JobMaxRecurrenceArgs.builder
      builder.maxRecurrence(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.scheduler.inputs.JobErrorActionArgs.Builder)
    /**
     * @param queueMessage Gets or sets the storage queue message.
     * @return builder
     */
    inline def queueMessage(args: Endofunction[com.pulumi.azurenative.scheduler.inputs.StorageQueueMessageArgs.Builder]):
        com.pulumi.azurenative.scheduler.inputs.JobErrorActionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.scheduler.inputs.StorageQueueMessageArgs.builder
      builder.queueMessage(args(argsBuilder).build)

    /**
     * @param request Gets or sets the http requests.
     * @return builder
     */
    inline def request(args: Endofunction[com.pulumi.azurenative.scheduler.inputs.HttpRequestArgs.Builder]):
        com.pulumi.azurenative.scheduler.inputs.JobErrorActionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.scheduler.inputs.HttpRequestArgs.builder
      builder.request(args(argsBuilder).build)

    /**
     * @param retryPolicy Gets or sets the retry policy.
     * @return builder
     */
    inline def retryPolicy(args: Endofunction[com.pulumi.azurenative.scheduler.inputs.RetryPolicyArgs.Builder]):
        com.pulumi.azurenative.scheduler.inputs.JobErrorActionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.scheduler.inputs.RetryPolicyArgs.builder
      builder.retryPolicy(args(argsBuilder).build)

    /**
     * @param serviceBusQueueMessage Gets or sets the service bus queue message.
     * @return builder
     */
    inline def serviceBusQueueMessage(args: Endofunction[com.pulumi.azurenative.scheduler.inputs.ServiceBusQueueMessageArgs.Builder]):
        com.pulumi.azurenative.scheduler.inputs.JobErrorActionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.scheduler.inputs.ServiceBusQueueMessageArgs.builder
      builder.serviceBusQueueMessage(args(argsBuilder).build)

    /**
     * @param serviceBusTopicMessage Gets or sets the service bus topic message.
     * @return builder
     */
    inline def serviceBusTopicMessage(args: Endofunction[com.pulumi.azurenative.scheduler.inputs.ServiceBusTopicMessageArgs.Builder]):
        com.pulumi.azurenative.scheduler.inputs.JobErrorActionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.scheduler.inputs.ServiceBusTopicMessageArgs.builder
      builder.serviceBusTopicMessage(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.scheduler.inputs.JobPropertiesArgs.Builder)
    /**
     * @param action Gets or sets the job action.
     * @return builder
     */
    inline def action(args: Endofunction[com.pulumi.azurenative.scheduler.inputs.JobActionArgs.Builder]):
        com.pulumi.azurenative.scheduler.inputs.JobPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.scheduler.inputs.JobActionArgs.builder
      builder.action(args(argsBuilder).build)

    /**
     * @param recurrence Gets or sets the job recurrence.
     * @return builder
     */
    inline def recurrence(args: Endofunction[com.pulumi.azurenative.scheduler.inputs.JobRecurrenceArgs.Builder]):
        com.pulumi.azurenative.scheduler.inputs.JobPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.scheduler.inputs.JobRecurrenceArgs.builder
      builder.recurrence(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.scheduler.inputs.JobRecurrenceArgs.Builder)
    inline def schedule(args: Endofunction[com.pulumi.azurenative.scheduler.inputs.JobRecurrenceScheduleArgs.Builder]):
        com.pulumi.azurenative.scheduler.inputs.JobRecurrenceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.scheduler.inputs.JobRecurrenceScheduleArgs.builder
      builder.schedule(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.scheduler.inputs.JobRecurrenceScheduleArgs.Builder)
    /**
     * @param monthlyOccurrences Gets or sets the occurrences of days within a month.
     * @return builder
     */
    inline def monthlyOccurrences(args: Endofunction[com.pulumi.azurenative.scheduler.inputs.JobRecurrenceScheduleMonthlyOccurrenceArgs.Builder]*):
        com.pulumi.azurenative.scheduler.inputs.JobRecurrenceScheduleArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.scheduler.inputs.JobRecurrenceScheduleMonthlyOccurrenceArgs.builder
      builder.monthlyOccurrences(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.scheduler.inputs.ServiceBusQueueMessageArgs.Builder)
    /**
     * @param authentication Gets or sets the Service Bus authentication.
     * @return builder
     */
    inline def authentication(args: Endofunction[com.pulumi.azurenative.scheduler.inputs.ServiceBusAuthenticationArgs.Builder]):
        com.pulumi.azurenative.scheduler.inputs.ServiceBusQueueMessageArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.scheduler.inputs.ServiceBusAuthenticationArgs.builder
      builder.authentication(args(argsBuilder).build)

    /**
     * @param brokeredMessageProperties Gets or sets the brokered message properties.
     * @return builder
     */
    inline def brokeredMessageProperties(args: Endofunction[com.pulumi.azurenative.scheduler.inputs.ServiceBusBrokeredMessagePropertiesArgs.Builder]):
        com.pulumi.azurenative.scheduler.inputs.ServiceBusQueueMessageArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.scheduler.inputs.ServiceBusBrokeredMessagePropertiesArgs.builder
      builder.brokeredMessageProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.scheduler.inputs.ServiceBusTopicMessageArgs.Builder)
    /**
     * @param authentication Gets or sets the Service Bus authentication.
     * @return builder
     */
    inline def authentication(args: Endofunction[com.pulumi.azurenative.scheduler.inputs.ServiceBusAuthenticationArgs.Builder]):
        com.pulumi.azurenative.scheduler.inputs.ServiceBusTopicMessageArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.scheduler.inputs.ServiceBusAuthenticationArgs.builder
      builder.authentication(args(argsBuilder).build)

    /**
     * @param brokeredMessageProperties Gets or sets the brokered message properties.
     * @return builder
     */
    inline def brokeredMessageProperties(args: Endofunction[com.pulumi.azurenative.scheduler.inputs.ServiceBusBrokeredMessagePropertiesArgs.Builder]):
        com.pulumi.azurenative.scheduler.inputs.ServiceBusTopicMessageArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.scheduler.inputs.ServiceBusBrokeredMessagePropertiesArgs.builder
      builder.brokeredMessageProperties(args(argsBuilder).build)
