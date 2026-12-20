package org.ukiba.ko_pulumi
package azurenative

object dataprotection_ext:
  extension (builder: com.pulumi.azurenative.dataprotection.BackupInstanceArgs.Builder)
    /**
     * @param properties BackupInstanceResource properties
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.dataprotection.inputs.BackupInstanceArgs.Builder]):
        com.pulumi.azurenative.dataprotection.BackupInstanceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dataprotection.inputs.BackupInstanceArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.dataprotection.BackupPolicyArgs.Builder)
    /**
     * @param properties BaseBackupPolicyResource properties
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.dataprotection.inputs.BackupPolicyArgs.Builder]):
        com.pulumi.azurenative.dataprotection.BackupPolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dataprotection.inputs.BackupPolicyArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.dataprotection.BackupVaultArgs.Builder)
    /**
     * @param identity Input Managed Identity Details
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.dataprotection.inputs.DppIdentityDetailsArgs.Builder]):
        com.pulumi.azurenative.dataprotection.BackupVaultArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dataprotection.inputs.DppIdentityDetailsArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param properties BackupVaultResource properties
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.dataprotection.inputs.BackupVaultArgs.Builder]):
        com.pulumi.azurenative.dataprotection.BackupVaultArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dataprotection.inputs.BackupVaultArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.dataprotection.DppResourceGuardProxyArgs.Builder)
    /**
     * @param properties ResourceGuardProxyBaseResource properties
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.dataprotection.inputs.ResourceGuardProxyBaseArgs.Builder]):
        com.pulumi.azurenative.dataprotection.DppResourceGuardProxyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dataprotection.inputs.ResourceGuardProxyBaseArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.dataprotection.ResourceGuardArgs.Builder)
    /**
     * @param properties ResourceGuardResource properties
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.dataprotection.inputs.ResourceGuardArgs.Builder]):
        com.pulumi.azurenative.dataprotection.ResourceGuardArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dataprotection.inputs.ResourceGuardArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.dataprotection.inputs.AdhocBasedTaggingCriteriaArgs.Builder)
    /**
     * @param tagInfo Retention tag information
     * @return builder
     */
    inline def tagInfo(args: Endofunction[com.pulumi.azurenative.dataprotection.inputs.RetentionTagArgs.Builder]):
        com.pulumi.azurenative.dataprotection.inputs.AdhocBasedTaggingCriteriaArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dataprotection.inputs.RetentionTagArgs.builder
      builder.tagInfo(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.dataprotection.inputs.AdhocBasedTriggerContextArgs.Builder)
    /**
     * @param taggingCriteria Tagging Criteria containing retention tag for adhoc backup.
     * @return builder
     */
    inline def taggingCriteria(args: Endofunction[com.pulumi.azurenative.dataprotection.inputs.AdhocBasedTaggingCriteriaArgs.Builder]):
        com.pulumi.azurenative.dataprotection.inputs.AdhocBasedTriggerContextArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dataprotection.inputs.AdhocBasedTaggingCriteriaArgs.builder
      builder.taggingCriteria(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.dataprotection.inputs.AzureBackupRuleArgs.Builder)
    /**
     * @param backupParameters BackupParameters base
     * @return builder
     */
    inline def backupParameters(args: Endofunction[com.pulumi.azurenative.dataprotection.inputs.AzureBackupParamsArgs.Builder]):
        com.pulumi.azurenative.dataprotection.inputs.AzureBackupRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dataprotection.inputs.AzureBackupParamsArgs.builder
      builder.backupParameters(args(argsBuilder).build)

    /**
     * @param dataStore DataStoreInfo base
     * @return builder
     */
    inline def dataStore(args: Endofunction[com.pulumi.azurenative.dataprotection.inputs.DataStoreInfoBaseArgs.Builder]):
        com.pulumi.azurenative.dataprotection.inputs.AzureBackupRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dataprotection.inputs.DataStoreInfoBaseArgs.builder
      builder.dataStore(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.dataprotection.inputs.AzureRetentionRuleArgs.Builder)
    inline def lifecycles(args: Endofunction[com.pulumi.azurenative.dataprotection.inputs.SourceLifeCycleArgs.Builder]*):
        com.pulumi.azurenative.dataprotection.inputs.AzureRetentionRuleArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.dataprotection.inputs.SourceLifeCycleArgs.builder
      builder.lifecycles(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.dataprotection.inputs.BackupInstanceArgs.Builder)
    /**
     * @param dataSourceInfo Gets or sets the data source information.
     * @return builder
     */
    inline def dataSourceInfo(args: Endofunction[com.pulumi.azurenative.dataprotection.inputs.DatasourceArgs.Builder]):
        com.pulumi.azurenative.dataprotection.inputs.BackupInstanceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dataprotection.inputs.DatasourceArgs.builder
      builder.dataSourceInfo(args(argsBuilder).build)

    /**
     * @param dataSourceSetInfo Gets or sets the data source set information.
     * @return builder
     */
    inline def dataSourceSetInfo(args: Endofunction[com.pulumi.azurenative.dataprotection.inputs.DatasourceSetArgs.Builder]):
        com.pulumi.azurenative.dataprotection.inputs.BackupInstanceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dataprotection.inputs.DatasourceSetArgs.builder
      builder.dataSourceSetInfo(args(argsBuilder).build)

    /**
     * @param datasourceAuthCredentials Credentials to use to authenticate with data source provider.
     * @return builder
     */
    inline def datasourceAuthCredentials(args: Endofunction[com.pulumi.azurenative.dataprotection.inputs.SecretStoreBasedAuthCredentialsArgs.Builder]):
        com.pulumi.azurenative.dataprotection.inputs.BackupInstanceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dataprotection.inputs.SecretStoreBasedAuthCredentialsArgs.builder
      builder.datasourceAuthCredentials(args(argsBuilder).build)

    /**
     * @param identityDetails Contains information of the Identity Details for the BI.
     * If it is null, default will be considered as System Assigned.
     * @return builder
     */
    inline def identityDetails(args: Endofunction[com.pulumi.azurenative.dataprotection.inputs.IdentityDetailsArgs.Builder]):
        com.pulumi.azurenative.dataprotection.inputs.BackupInstanceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dataprotection.inputs.IdentityDetailsArgs.builder
      builder.identityDetails(args(argsBuilder).build)

    /**
     * @param policyInfo Gets or sets the policy information.
     * @return builder
     */
    inline def policyInfo(args: Endofunction[com.pulumi.azurenative.dataprotection.inputs.PolicyInfoArgs.Builder]):
        com.pulumi.azurenative.dataprotection.inputs.BackupInstanceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dataprotection.inputs.PolicyInfoArgs.builder
      builder.policyInfo(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.dataprotection.inputs.BackupVaultArgs.Builder)
    /**
     * @param featureSettings Feature Settings
     * @return builder
     */
    inline def featureSettings(args: Endofunction[com.pulumi.azurenative.dataprotection.inputs.FeatureSettingsArgs.Builder]):
        com.pulumi.azurenative.dataprotection.inputs.BackupVaultArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dataprotection.inputs.FeatureSettingsArgs.builder
      builder.featureSettings(args(argsBuilder).build)

    /**
     * @param monitoringSettings Monitoring Settings
     * @return builder
     */
    inline def monitoringSettings(args: Endofunction[com.pulumi.azurenative.dataprotection.inputs.MonitoringSettingsArgs.Builder]):
        com.pulumi.azurenative.dataprotection.inputs.BackupVaultArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dataprotection.inputs.MonitoringSettingsArgs.builder
      builder.monitoringSettings(args(argsBuilder).build)

    /**
     * @param securitySettings Security Settings
     * @return builder
     */
    inline def securitySettings(args: Endofunction[com.pulumi.azurenative.dataprotection.inputs.SecuritySettingsArgs.Builder]):
        com.pulumi.azurenative.dataprotection.inputs.BackupVaultArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dataprotection.inputs.SecuritySettingsArgs.builder
      builder.securitySettings(args(argsBuilder).build)

    /**
     * @param storageSettings Storage Settings
     * @return builder
     */
    inline def storageSettings(args: Endofunction[com.pulumi.azurenative.dataprotection.inputs.StorageSettingArgs.Builder]*):
        com.pulumi.azurenative.dataprotection.inputs.BackupVaultArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.dataprotection.inputs.StorageSettingArgs.builder
      builder.storageSettings(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.dataprotection.inputs.DatasourceArgs.Builder)
    /**
     * @param resourceProperties Properties specific to data source
     * @return builder
     */
    inline def resourceProperties(args: Endofunction[com.pulumi.azurenative.dataprotection.inputs.DefaultResourcePropertiesArgs.Builder]):
        com.pulumi.azurenative.dataprotection.inputs.DatasourceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dataprotection.inputs.DefaultResourcePropertiesArgs.builder
      builder.resourceProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.dataprotection.inputs.DatasourceSetArgs.Builder)
    /**
     * @param resourceProperties Properties specific to data source set
     * @return builder
     */
    inline def resourceProperties(args: Endofunction[com.pulumi.azurenative.dataprotection.inputs.DefaultResourcePropertiesArgs.Builder]):
        com.pulumi.azurenative.dataprotection.inputs.DatasourceSetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dataprotection.inputs.DefaultResourcePropertiesArgs.builder
      builder.resourceProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.dataprotection.inputs.EncryptionSettingsArgs.Builder)
    /**
     * @param kekIdentity The details of the managed identity used for CMK
     * @return builder
     */
    inline def kekIdentity(args: Endofunction[com.pulumi.azurenative.dataprotection.inputs.CmkKekIdentityArgs.Builder]):
        com.pulumi.azurenative.dataprotection.inputs.EncryptionSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dataprotection.inputs.CmkKekIdentityArgs.builder
      builder.kekIdentity(args(argsBuilder).build)

    /**
     * @param keyVaultProperties The properties of the Key Vault which hosts CMK
     * @return builder
     */
    inline def keyVaultProperties(args: Endofunction[com.pulumi.azurenative.dataprotection.inputs.CmkKeyVaultPropertiesArgs.Builder]):
        com.pulumi.azurenative.dataprotection.inputs.EncryptionSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dataprotection.inputs.CmkKeyVaultPropertiesArgs.builder
      builder.keyVaultProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.dataprotection.inputs.FeatureSettingsArgs.Builder)
    inline def crossRegionRestoreSettings(args: Endofunction[com.pulumi.azurenative.dataprotection.inputs.CrossRegionRestoreSettingsArgs.Builder]):
        com.pulumi.azurenative.dataprotection.inputs.FeatureSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dataprotection.inputs.CrossRegionRestoreSettingsArgs.builder
      builder.crossRegionRestoreSettings(args(argsBuilder).build)

    /**
     * @param crossSubscriptionRestoreSettings CrossSubscriptionRestore Settings
     * @return builder
     */
    inline def crossSubscriptionRestoreSettings(args: Endofunction[com.pulumi.azurenative.dataprotection.inputs.CrossSubscriptionRestoreSettingsArgs.Builder]):
        com.pulumi.azurenative.dataprotection.inputs.FeatureSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dataprotection.inputs.CrossSubscriptionRestoreSettingsArgs.builder
      builder.crossSubscriptionRestoreSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.dataprotection.inputs.KubernetesClusterBackupDatasourceParametersArgs.Builder)
    /**
     * @param backupHookReferences Gets or sets the backup hook references. This property sets the hook reference to be executed during backup.
     * @return builder
     */
    inline def backupHookReferences(args: Endofunction[com.pulumi.azurenative.dataprotection.inputs.NamespacedNameResourceArgs.Builder]*):
        com.pulumi.azurenative.dataprotection.inputs.KubernetesClusterBackupDatasourceParametersArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.dataprotection.inputs.NamespacedNameResourceArgs.builder
      builder.backupHookReferences(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.dataprotection.inputs.MonitoringSettingsArgs.Builder)
    /**
     * @param azureMonitorAlertSettings Settings for Azure Monitor based alerts
     * @return builder
     */
    inline def azureMonitorAlertSettings(args: Endofunction[com.pulumi.azurenative.dataprotection.inputs.AzureMonitorAlertSettingsArgs.Builder]):
        com.pulumi.azurenative.dataprotection.inputs.MonitoringSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dataprotection.inputs.AzureMonitorAlertSettingsArgs.builder
      builder.azureMonitorAlertSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.dataprotection.inputs.PolicyInfoArgs.Builder)
    /**
     * @param policyParameters Policy parameters for the backup instance
     * @return builder
     */
    inline def policyParameters(args: Endofunction[com.pulumi.azurenative.dataprotection.inputs.PolicyParametersArgs.Builder]):
        com.pulumi.azurenative.dataprotection.inputs.PolicyInfoArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dataprotection.inputs.PolicyParametersArgs.builder
      builder.policyParameters(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.dataprotection.inputs.PolicyParametersArgs.Builder)
    /**
     * @param dataStoreParametersList Gets or sets the DataStore Parameters
     * @return builder
     */
    inline def dataStoreParametersList(args: Endofunction[com.pulumi.azurenative.dataprotection.inputs.AzureOperationalStoreParametersArgs.Builder]*):
        com.pulumi.azurenative.dataprotection.inputs.PolicyParametersArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.dataprotection.inputs.AzureOperationalStoreParametersArgs.builder
      builder.dataStoreParametersList(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.dataprotection.inputs.ResourceGuardProxyBaseArgs.Builder)
    inline def resourceGuardOperationDetails(args: Endofunction[com.pulumi.azurenative.dataprotection.inputs.ResourceGuardOperationDetailArgs.Builder]*):
        com.pulumi.azurenative.dataprotection.inputs.ResourceGuardProxyBaseArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.dataprotection.inputs.ResourceGuardOperationDetailArgs.builder
      builder.resourceGuardOperationDetails(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.dataprotection.inputs.ScheduleBasedBackupCriteriaArgs.Builder)
    /**
     * @param daysOfMonth This is day of the month from 1 to 28 other wise last of month
     * @return builder
     */
    inline def daysOfMonth(args: Endofunction[com.pulumi.azurenative.dataprotection.inputs.DayArgs.Builder]*):
        com.pulumi.azurenative.dataprotection.inputs.ScheduleBasedBackupCriteriaArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.dataprotection.inputs.DayArgs.builder
      builder.daysOfMonth(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.dataprotection.inputs.ScheduleBasedTriggerContextArgs.Builder)
    /**
     * @param schedule Schedule for this backup
     * @return builder
     */
    inline def schedule(args: Endofunction[com.pulumi.azurenative.dataprotection.inputs.BackupScheduleArgs.Builder]):
        com.pulumi.azurenative.dataprotection.inputs.ScheduleBasedTriggerContextArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dataprotection.inputs.BackupScheduleArgs.builder
      builder.schedule(args(argsBuilder).build)

    /**
     * @param taggingCriteria List of tags that can be applicable for given schedule.
     * @return builder
     */
    inline def taggingCriteria(args: Endofunction[com.pulumi.azurenative.dataprotection.inputs.TaggingCriteriaArgs.Builder]*):
        com.pulumi.azurenative.dataprotection.inputs.ScheduleBasedTriggerContextArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.dataprotection.inputs.TaggingCriteriaArgs.builder
      builder.taggingCriteria(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.dataprotection.inputs.SecretStoreBasedAuthCredentialsArgs.Builder)
    /**
     * @param secretStoreResource Secret store resource
     * @return builder
     */
    inline def secretStoreResource(args: Endofunction[com.pulumi.azurenative.dataprotection.inputs.SecretStoreResourceArgs.Builder]):
        com.pulumi.azurenative.dataprotection.inputs.SecretStoreBasedAuthCredentialsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dataprotection.inputs.SecretStoreResourceArgs.builder
      builder.secretStoreResource(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.dataprotection.inputs.SecuritySettingsArgs.Builder)
    /**
     * @param encryptionSettings Customer Managed Key details of the resource.
     * @return builder
     */
    inline def encryptionSettings(args: Endofunction[com.pulumi.azurenative.dataprotection.inputs.EncryptionSettingsArgs.Builder]):
        com.pulumi.azurenative.dataprotection.inputs.SecuritySettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dataprotection.inputs.EncryptionSettingsArgs.builder
      builder.encryptionSettings(args(argsBuilder).build)

    /**
     * @param immutabilitySettings Immutability Settings at vault level
     * @return builder
     */
    inline def immutabilitySettings(args: Endofunction[com.pulumi.azurenative.dataprotection.inputs.ImmutabilitySettingsArgs.Builder]):
        com.pulumi.azurenative.dataprotection.inputs.SecuritySettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dataprotection.inputs.ImmutabilitySettingsArgs.builder
      builder.immutabilitySettings(args(argsBuilder).build)

    /**
     * @param softDeleteSettings Soft delete related settings
     * @return builder
     */
    inline def softDeleteSettings(args: Endofunction[com.pulumi.azurenative.dataprotection.inputs.SoftDeleteSettingsArgs.Builder]):
        com.pulumi.azurenative.dataprotection.inputs.SecuritySettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dataprotection.inputs.SoftDeleteSettingsArgs.builder
      builder.softDeleteSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.dataprotection.inputs.SourceLifeCycleArgs.Builder)
    /**
     * @param deleteAfter Delete Option
     * @return builder
     */
    inline def deleteAfter(args: Endofunction[com.pulumi.azurenative.dataprotection.inputs.AbsoluteDeleteOptionArgs.Builder]):
        com.pulumi.azurenative.dataprotection.inputs.SourceLifeCycleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dataprotection.inputs.AbsoluteDeleteOptionArgs.builder
      builder.deleteAfter(args(argsBuilder).build)

    /**
     * @param sourceDataStore DataStoreInfo base
     * @return builder
     */
    inline def sourceDataStore(args: Endofunction[com.pulumi.azurenative.dataprotection.inputs.DataStoreInfoBaseArgs.Builder]):
        com.pulumi.azurenative.dataprotection.inputs.SourceLifeCycleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dataprotection.inputs.DataStoreInfoBaseArgs.builder
      builder.sourceDataStore(args(argsBuilder).build)

    inline def targetDataStoreCopySettings(args: Endofunction[com.pulumi.azurenative.dataprotection.inputs.TargetCopySettingArgs.Builder]*):
        com.pulumi.azurenative.dataprotection.inputs.SourceLifeCycleArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.dataprotection.inputs.TargetCopySettingArgs.builder
      builder.targetDataStoreCopySettings(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.dataprotection.inputs.TaggingCriteriaArgs.Builder)
    /**
     * @param criteria Criteria which decides whether the tag can be applied to a triggered backup.
     * @return builder
     */
    inline def criteria(args: Endofunction[com.pulumi.azurenative.dataprotection.inputs.ScheduleBasedBackupCriteriaArgs.Builder]*):
        com.pulumi.azurenative.dataprotection.inputs.TaggingCriteriaArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.dataprotection.inputs.ScheduleBasedBackupCriteriaArgs.builder
      builder.criteria(args.map(_(argsBuilder).build)*)

    /**
     * @param tagInfo Retention tag information
     * @return builder
     */
    inline def tagInfo(args: Endofunction[com.pulumi.azurenative.dataprotection.inputs.RetentionTagArgs.Builder]):
        com.pulumi.azurenative.dataprotection.inputs.TaggingCriteriaArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dataprotection.inputs.RetentionTagArgs.builder
      builder.tagInfo(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.dataprotection.inputs.TargetCopySettingArgs.Builder)
    /**
     * @param dataStore Info of target datastore
     * @return builder
     */
    inline def dataStore(args: Endofunction[com.pulumi.azurenative.dataprotection.inputs.DataStoreInfoBaseArgs.Builder]):
        com.pulumi.azurenative.dataprotection.inputs.TargetCopySettingArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dataprotection.inputs.DataStoreInfoBaseArgs.builder
      builder.dataStore(args(argsBuilder).build)
