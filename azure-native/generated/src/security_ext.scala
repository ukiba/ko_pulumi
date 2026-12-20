package org.ukiba.ko_pulumi
package azurenative

object security_ext:
  extension (builder: com.pulumi.azurenative.security.AlertsSuppressionRuleArgs.Builder)
    /**
     * @param suppressionAlertsScope The suppression conditions
     * @return builder
     */
    inline def suppressionAlertsScope(args: Endofunction[com.pulumi.azurenative.security.inputs.SuppressionAlertsScopeArgs.Builder]):
        com.pulumi.azurenative.security.AlertsSuppressionRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.security.inputs.SuppressionAlertsScopeArgs.builder
      builder.suppressionAlertsScope(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.security.AssessmentArgs.Builder)
    /**
     * @param metadata Describes properties of an assessment metadata.
     * @return builder
     */
    inline def metadata(args: Endofunction[com.pulumi.azurenative.security.inputs.SecurityAssessmentMetadataPropertiesArgs.Builder]):
        com.pulumi.azurenative.security.AssessmentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.security.inputs.SecurityAssessmentMetadataPropertiesArgs.builder
      builder.metadata(args(argsBuilder).build)

    /**
     * @param partnersData Data regarding 3rd party partner integration
     * @return builder
     */
    inline def partnersData(args: Endofunction[com.pulumi.azurenative.security.inputs.SecurityAssessmentPartnerDataArgs.Builder]):
        com.pulumi.azurenative.security.AssessmentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.security.inputs.SecurityAssessmentPartnerDataArgs.builder
      builder.partnersData(args(argsBuilder).build)

    /**
     * @param status The result of the assessment
     * @return builder
     */
    inline def status(args: Endofunction[com.pulumi.azurenative.security.inputs.AssessmentStatusArgs.Builder]):
        com.pulumi.azurenative.security.AssessmentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.security.inputs.AssessmentStatusArgs.builder
      builder.status(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.security.AssessmentMetadataInSubscriptionArgs.Builder)
    /**
     * @param partnerData Describes the partner that created the assessment
     * @return builder
     */
    inline def partnerData(args: Endofunction[com.pulumi.azurenative.security.inputs.SecurityAssessmentMetadataPartnerDataArgs.Builder]):
        com.pulumi.azurenative.security.AssessmentMetadataInSubscriptionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.security.inputs.SecurityAssessmentMetadataPartnerDataArgs.builder
      builder.partnerData(args(argsBuilder).build)

    inline def publishDates(args: Endofunction[com.pulumi.azurenative.security.inputs.SecurityAssessmentMetadataPropertiesResponsePublishDatesArgs.Builder]):
        com.pulumi.azurenative.security.AssessmentMetadataInSubscriptionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.security.inputs.SecurityAssessmentMetadataPropertiesResponsePublishDatesArgs.builder
      builder.publishDates(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.security.AssignmentArgs.Builder)
    /**
     * @param additionalData Additional data about the assignment
     * @return builder
     */
    inline def additionalData(args: Endofunction[com.pulumi.azurenative.security.inputs.AssignmentPropertiesAdditionalDataArgs.Builder]):
        com.pulumi.azurenative.security.AssignmentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.security.inputs.AssignmentPropertiesAdditionalDataArgs.builder
      builder.additionalData(args(argsBuilder).build)

    /**
     * @param assignedComponent Component item with key as applied to this standard assignment over the given scope
     * @return builder
     */
    inline def assignedComponent(args: Endofunction[com.pulumi.azurenative.security.inputs.AssignedComponentItemArgs.Builder]):
        com.pulumi.azurenative.security.AssignmentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.security.inputs.AssignedComponentItemArgs.builder
      builder.assignedComponent(args(argsBuilder).build)

    /**
     * @param assignedStandard Standard item with key as applied to this standard assignment over the given scope
     * @return builder
     */
    inline def assignedStandard(args: Endofunction[com.pulumi.azurenative.security.inputs.CommonAssignedStandardItemArgs.Builder]):
        com.pulumi.azurenative.security.AssignmentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.security.inputs.CommonAssignedStandardItemArgs.builder
      builder.assignedStandard(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.security.AutomationArgs.Builder)
    /**
     * @param scopes A collection of scopes on which the security automations logic is applied. Supported scopes are the subscription itself or a resource group under that subscription. The automation will only apply on defined scopes.
     * @return builder
     */
    inline def scopes(args: Endofunction[com.pulumi.azurenative.security.inputs.AutomationScopeArgs.Builder]*):
        com.pulumi.azurenative.security.AutomationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.security.inputs.AutomationScopeArgs.builder
      builder.scopes(args.map(_(argsBuilder).build)*)

    /**
     * @param sources A collection of the source event types which evaluate the security automation set of rules.
     * @return builder
     */
    inline def sources(args: Endofunction[com.pulumi.azurenative.security.inputs.AutomationSourceArgs.Builder]*):
        com.pulumi.azurenative.security.AutomationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.security.inputs.AutomationSourceArgs.builder
      builder.sources(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.security.DataScannerArgs.Builder)
    /**
     * @param identity The managed service identities assigned to this resource.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.security.inputs.SystemAssignedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.security.DataScannerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.security.inputs.SystemAssignedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.security.DefenderForStorageArgs.Builder)
    /**
     * @param properties Defender for Storage resource properties.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.security.inputs.DefenderForStorageSettingPropertiesArgs.Builder]):
        com.pulumi.azurenative.security.DefenderForStorageArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.security.inputs.DefenderForStorageSettingPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.security.DevOpsConfigurationArgs.Builder)
    /**
     * @param properties DevOps Configuration properties.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.security.inputs.DevOpsConfigurationPropertiesArgs.Builder]):
        com.pulumi.azurenative.security.DevOpsConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.security.inputs.DevOpsConfigurationPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.security.DeviceSecurityGroupArgs.Builder)
    /**
     * @param allowlistRules The allow-list custom alert rules.
     * @return builder
     */
    inline def allowlistRules(args: Endofunction[com.pulumi.azurenative.security.inputs.AllowlistCustomAlertRuleArgs.Builder]*):
        com.pulumi.azurenative.security.DeviceSecurityGroupArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.security.inputs.AllowlistCustomAlertRuleArgs.builder
      builder.allowlistRules(args.map(_(argsBuilder).build)*)

    /**
     * @param denylistRules The deny-list custom alert rules.
     * @return builder
     */
    inline def denylistRules(args: Endofunction[com.pulumi.azurenative.security.inputs.DenylistCustomAlertRuleArgs.Builder]*):
        com.pulumi.azurenative.security.DeviceSecurityGroupArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.security.inputs.DenylistCustomAlertRuleArgs.builder
      builder.denylistRules(args.map(_(argsBuilder).build)*)

    /**
     * @param thresholdRules The list of custom alert threshold rules.
     * @return builder
     */
    inline def thresholdRules(args: Endofunction[com.pulumi.azurenative.security.inputs.ThresholdCustomAlertRuleArgs.Builder]*):
        com.pulumi.azurenative.security.DeviceSecurityGroupArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.security.inputs.ThresholdCustomAlertRuleArgs.builder
      builder.thresholdRules(args.map(_(argsBuilder).build)*)

    /**
     * @param timeWindowRules The list of custom alert time-window rules.
     * @return builder
     */
    inline def timeWindowRules(args: Endofunction[com.pulumi.azurenative.security.inputs.TimeWindowCustomAlertRuleArgs.Builder]*):
        com.pulumi.azurenative.security.DeviceSecurityGroupArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.security.inputs.TimeWindowCustomAlertRuleArgs.builder
      builder.timeWindowRules(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.security.GovernanceAssignmentArgs.Builder)
    /**
     * @param additionalData The additional data for the governance assignment - e.g. links to ticket (optional), see example
     * @return builder
     */
    inline def additionalData(args: Endofunction[com.pulumi.azurenative.security.inputs.GovernanceAssignmentAdditionalDataArgs.Builder]):
        com.pulumi.azurenative.security.GovernanceAssignmentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.security.inputs.GovernanceAssignmentAdditionalDataArgs.builder
      builder.additionalData(args(argsBuilder).build)

    /**
     * @param governanceEmailNotification The email notifications settings for the governance rule, states whether to disable notifications for mangers and owners
     * @return builder
     */
    inline def governanceEmailNotification(args: Endofunction[com.pulumi.azurenative.security.inputs.GovernanceEmailNotificationArgs.Builder]):
        com.pulumi.azurenative.security.GovernanceAssignmentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.security.inputs.GovernanceEmailNotificationArgs.builder
      builder.governanceEmailNotification(args(argsBuilder).build)

    /**
     * @param remediationEta The ETA (estimated time of arrival) for remediation (optional), see example
     * @return builder
     */
    inline def remediationEta(args: Endofunction[com.pulumi.azurenative.security.inputs.RemediationEtaArgs.Builder]):
        com.pulumi.azurenative.security.GovernanceAssignmentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.security.inputs.RemediationEtaArgs.builder
      builder.remediationEta(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.security.GovernanceRuleArgs.Builder)
    /**
     * @param governanceEmailNotification The email notifications settings for the governance rule, states whether to disable notifications for mangers and owners
     * @return builder
     */
    inline def governanceEmailNotification(args: Endofunction[com.pulumi.azurenative.security.inputs.GovernanceRuleEmailNotificationArgs.Builder]):
        com.pulumi.azurenative.security.GovernanceRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.security.inputs.GovernanceRuleEmailNotificationArgs.builder
      builder.governanceEmailNotification(args(argsBuilder).build)

    /**
     * @param ownerSource The owner source for the governance rule - e.g. Manually by user{@literal @}contoso.com - see example
     * @return builder
     */
    inline def ownerSource(args: Endofunction[com.pulumi.azurenative.security.inputs.GovernanceRuleOwnerSourceArgs.Builder]):
        com.pulumi.azurenative.security.GovernanceRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.security.inputs.GovernanceRuleOwnerSourceArgs.builder
      builder.ownerSource(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.security.IotSecuritySolutionArgs.Builder)
    /**
     * @param additionalWorkspaces List of additional workspaces
     * @return builder
     */
    inline def additionalWorkspaces(args: Endofunction[com.pulumi.azurenative.security.inputs.AdditionalWorkspacesPropertiesArgs.Builder]*):
        com.pulumi.azurenative.security.IotSecuritySolutionArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.security.inputs.AdditionalWorkspacesPropertiesArgs.builder
      builder.additionalWorkspaces(args.map(_(argsBuilder).build)*)

    /**
     * @param recommendationsConfiguration List of the configuration status for each recommendation type.
     * @return builder
     */
    inline def recommendationsConfiguration(args: Endofunction[com.pulumi.azurenative.security.inputs.RecommendationConfigurationPropertiesArgs.Builder]*):
        com.pulumi.azurenative.security.IotSecuritySolutionArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.security.inputs.RecommendationConfigurationPropertiesArgs.builder
      builder.recommendationsConfiguration(args.map(_(argsBuilder).build)*)

    /**
     * @param userDefinedResources Properties of the IoT Security solution&#39;s user defined resources.
     * @return builder
     */
    inline def userDefinedResources(args: Endofunction[com.pulumi.azurenative.security.inputs.UserDefinedResourcesPropertiesArgs.Builder]):
        com.pulumi.azurenative.security.IotSecuritySolutionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.security.inputs.UserDefinedResourcesPropertiesArgs.builder
      builder.userDefinedResources(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.security.JitNetworkAccessPolicyArgs.Builder)
    inline def requests(args: Endofunction[com.pulumi.azurenative.security.inputs.JitNetworkAccessRequestArgs.Builder]*):
        com.pulumi.azurenative.security.JitNetworkAccessPolicyArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.security.inputs.JitNetworkAccessRequestArgs.builder
      builder.requests(args.map(_(argsBuilder).build)*)

    /**
     * @param virtualMachines Configurations for Microsoft.Compute/virtualMachines resource type.
     * @return builder
     */
    inline def virtualMachines(args: Endofunction[com.pulumi.azurenative.security.inputs.JitNetworkAccessPolicyVirtualMachineArgs.Builder]*):
        com.pulumi.azurenative.security.JitNetworkAccessPolicyArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.security.inputs.JitNetworkAccessPolicyVirtualMachineArgs.builder
      builder.virtualMachines(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.security.PricingArgs.Builder)
    /**
     * @param extensions Optional. List of extensions offered under a plan.
     * @return builder
     */
    inline def extensions(args: Endofunction[com.pulumi.azurenative.security.inputs.ExtensionArgs.Builder]*):
        com.pulumi.azurenative.security.PricingArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.security.inputs.ExtensionArgs.builder
      builder.extensions(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.security.PrivateEndpointConnectionArgs.Builder)
    /**
     * @param privateLinkServiceConnectionState A collection of information about the state of the connection between service consumer and provider.
     * @return builder
     */
    inline def privateLinkServiceConnectionState(args: Endofunction[com.pulumi.azurenative.security.inputs.PrivateLinkServiceConnectionStateArgs.Builder]):
        com.pulumi.azurenative.security.PrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.security.inputs.PrivateLinkServiceConnectionStateArgs.builder
      builder.privateLinkServiceConnectionState(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.security.SecurityContactArgs.Builder)
    /**
     * @param notificationsByRole Defines whether to send email notifications from Microsoft Defender for Cloud to persons with specific RBAC roles on the subscription.
     * @return builder
     */
    inline def notificationsByRole(args: Endofunction[com.pulumi.azurenative.security.inputs.SecurityContactPropertiesNotificationsByRoleArgs.Builder]):
        com.pulumi.azurenative.security.SecurityContactArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.security.inputs.SecurityContactPropertiesNotificationsByRoleArgs.builder
      builder.notificationsByRole(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.security.SecurityStandardArgs.Builder)
    /**
     * @param assessments List of assessment keys to apply to standard scope.
     * @return builder
     */
    inline def assessments(args: Endofunction[com.pulumi.azurenative.security.inputs.PartialAssessmentPropertiesArgs.Builder]*):
        com.pulumi.azurenative.security.SecurityStandardArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.security.inputs.PartialAssessmentPropertiesArgs.builder
      builder.assessments(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.security.StandardArgs.Builder)
    /**
     * @param components List of component objects containing component unique keys (such as assessment keys) to apply to standard scope.  Currently only supports assessment keys.
     * @return builder
     */
    inline def components(args: Endofunction[com.pulumi.azurenative.security.inputs.StandardComponentPropertiesArgs.Builder]*):
        com.pulumi.azurenative.security.StandardArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.security.inputs.StandardComponentPropertiesArgs.builder
      builder.components(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.security.StandardAssignmentArgs.Builder)
    /**
     * @param assignedStandard Standard item with key as applied to this standard assignment over the given scope
     * @return builder
     */
    inline def assignedStandard(args: Endofunction[com.pulumi.azurenative.security.inputs.CommonAssignedStandardItemArgs.Builder]):
        com.pulumi.azurenative.security.StandardAssignmentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.security.inputs.CommonAssignedStandardItemArgs.builder
      builder.assignedStandard(args(argsBuilder).build)

    /**
     * @param attestationData Additional data about assignment that has Attest effect
     * @return builder
     */
    inline def attestationData(args: Endofunction[com.pulumi.azurenative.security.inputs.StandardAssignmentPropertiesAttestationDataArgs.Builder]):
        com.pulumi.azurenative.security.StandardAssignmentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.security.inputs.StandardAssignmentPropertiesAttestationDataArgs.builder
      builder.attestationData(args(argsBuilder).build)

    /**
     * @param exemptionData Additional data about assignment that has Exempt effect
     * @return builder
     */
    inline def exemptionData(args: Endofunction[com.pulumi.azurenative.security.inputs.StandardAssignmentPropertiesExemptionDataArgs.Builder]):
        com.pulumi.azurenative.security.StandardAssignmentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.security.inputs.StandardAssignmentPropertiesExemptionDataArgs.builder
      builder.exemptionData(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.security.inputs.AutomationRuleSetArgs.Builder)
    inline def rules(args: Endofunction[com.pulumi.azurenative.security.inputs.AutomationTriggeringRuleArgs.Builder]*):
        com.pulumi.azurenative.security.inputs.AutomationRuleSetArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.security.inputs.AutomationTriggeringRuleArgs.builder
      builder.rules(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.security.inputs.AutomationSourceArgs.Builder)
    /**
     * @param ruleSets A set of rules which evaluate upon event interception. A logical disjunction is applied between defined rule sets (logical &#39;or&#39;).
     * @return builder
     */
    inline def ruleSets(args: Endofunction[com.pulumi.azurenative.security.inputs.AutomationRuleSetArgs.Builder]*):
        com.pulumi.azurenative.security.inputs.AutomationSourceArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.security.inputs.AutomationRuleSetArgs.builder
      builder.ruleSets(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.security.inputs.CspmMonitorAwsOfferingArgs.Builder)
    /**
     * @param nativeCloudConnection The native cloud connection configuration
     * @return builder
     */
    inline def nativeCloudConnection(args: Endofunction[com.pulumi.azurenative.security.inputs.CspmMonitorAwsOfferingNativeCloudConnectionArgs.Builder]):
        com.pulumi.azurenative.security.inputs.CspmMonitorAwsOfferingArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.security.inputs.CspmMonitorAwsOfferingNativeCloudConnectionArgs.builder
      builder.nativeCloudConnection(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.security.inputs.CspmMonitorGcpOfferingArgs.Builder)
    /**
     * @param nativeCloudConnection The native cloud connection configuration
     * @return builder
     */
    inline def nativeCloudConnection(args: Endofunction[com.pulumi.azurenative.security.inputs.CspmMonitorGcpOfferingNativeCloudConnectionArgs.Builder]):
        com.pulumi.azurenative.security.inputs.CspmMonitorGcpOfferingArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.security.inputs.CspmMonitorGcpOfferingNativeCloudConnectionArgs.builder
      builder.nativeCloudConnection(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.security.inputs.DefenderCspmAwsOfferingArgs.Builder)
    /**
     * @param ciem Defenders CSPM Permissions Management offering configurations
     * @return builder
     */
    inline def ciem(args: Endofunction[com.pulumi.azurenative.security.inputs.DefenderCspmAwsOfferingCiemArgs.Builder]):
        com.pulumi.azurenative.security.inputs.DefenderCspmAwsOfferingArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.security.inputs.DefenderCspmAwsOfferingCiemArgs.builder
      builder.ciem(args(argsBuilder).build)

    /**
     * @param dataSensitivityDiscovery The Microsoft Defender Data Sensitivity discovery configuration
     * @return builder
     */
    inline def dataSensitivityDiscovery(args: Endofunction[com.pulumi.azurenative.security.inputs.DefenderCspmAwsOfferingDataSensitivityDiscoveryArgs.Builder]):
        com.pulumi.azurenative.security.inputs.DefenderCspmAwsOfferingArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.security.inputs.DefenderCspmAwsOfferingDataSensitivityDiscoveryArgs.builder
      builder.dataSensitivityDiscovery(args(argsBuilder).build)

    /**
     * @param databasesDspm The databases DSPM configuration
     * @return builder
     */
    inline def databasesDspm(args: Endofunction[com.pulumi.azurenative.security.inputs.DefenderCspmAwsOfferingDatabasesDspmArgs.Builder]):
        com.pulumi.azurenative.security.inputs.DefenderCspmAwsOfferingArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.security.inputs.DefenderCspmAwsOfferingDatabasesDspmArgs.builder
      builder.databasesDspm(args(argsBuilder).build)

    /**
     * @param mdcContainersAgentlessDiscoveryK8S The Microsoft Defender container agentless discovery K8s configuration
     * @return builder
     */
    inline def mdcContainersAgentlessDiscoveryK8S(args: Endofunction[com.pulumi.azurenative.security.inputs.DefenderCspmAwsOfferingMdcContainersAgentlessDiscoveryK8SArgs.Builder]):
        com.pulumi.azurenative.security.inputs.DefenderCspmAwsOfferingArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.security.inputs.DefenderCspmAwsOfferingMdcContainersAgentlessDiscoveryK8SArgs.builder
      builder.mdcContainersAgentlessDiscoveryK8S(args(argsBuilder).build)

    /**
     * @param mdcContainersImageAssessment The Microsoft Defender container image assessment configuration
     * @return builder
     */
    inline def mdcContainersImageAssessment(args: Endofunction[com.pulumi.azurenative.security.inputs.DefenderCspmAwsOfferingMdcContainersImageAssessmentArgs.Builder]):
        com.pulumi.azurenative.security.inputs.DefenderCspmAwsOfferingArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.security.inputs.DefenderCspmAwsOfferingMdcContainersImageAssessmentArgs.builder
      builder.mdcContainersImageAssessment(args(argsBuilder).build)

    /**
     * @param vmScanners The Microsoft Defender for CSPM offering VM scanning configuration
     * @return builder
     */
    inline def vmScanners(args: Endofunction[com.pulumi.azurenative.security.inputs.DefenderCspmAwsOfferingVmScannersArgs.Builder]):
        com.pulumi.azurenative.security.inputs.DefenderCspmAwsOfferingArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.security.inputs.DefenderCspmAwsOfferingVmScannersArgs.builder
      builder.vmScanners(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.security.inputs.DefenderCspmAwsOfferingCiemArgs.Builder)
    /**
     * @param ciemDiscovery Defender CSPM Permissions Management discovery configuration
     * @return builder
     */
    inline def ciemDiscovery(args: Endofunction[com.pulumi.azurenative.security.inputs.DefenderCspmAwsOfferingCiemCiemDiscoveryArgs.Builder]):
        com.pulumi.azurenative.security.inputs.DefenderCspmAwsOfferingCiemArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.security.inputs.DefenderCspmAwsOfferingCiemCiemDiscoveryArgs.builder
      builder.ciemDiscovery(args(argsBuilder).build)

    /**
     * @param ciemOidc AWS Defender CSPM Permissions Management OIDC (open id connect) connection configurations
     * @return builder
     */
    inline def ciemOidc(args: Endofunction[com.pulumi.azurenative.security.inputs.DefenderCspmAwsOfferingCiemCiemOidcArgs.Builder]):
        com.pulumi.azurenative.security.inputs.DefenderCspmAwsOfferingCiemArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.security.inputs.DefenderCspmAwsOfferingCiemCiemOidcArgs.builder
      builder.ciemOidc(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.security.inputs.DefenderCspmAwsOfferingVmScannersArgs.Builder)
    /**
     * @param configuration Configuration for VM scanning
     * @return builder
     */
    inline def configuration(args: Endofunction[com.pulumi.azurenative.security.inputs.VmScannersBaseConfigurationArgs.Builder]):
        com.pulumi.azurenative.security.inputs.DefenderCspmAwsOfferingVmScannersArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.security.inputs.VmScannersBaseConfigurationArgs.builder
      builder.configuration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.security.inputs.DefenderCspmGcpOfferingArgs.Builder)
    /**
     * @param ciemDiscovery GCP Defenders CSPM Permissions Management OIDC (Open ID connect) connection configurations
     * @return builder
     */
    inline def ciemDiscovery(args: Endofunction[com.pulumi.azurenative.security.inputs.DefenderCspmGcpOfferingCiemDiscoveryArgs.Builder]):
        com.pulumi.azurenative.security.inputs.DefenderCspmGcpOfferingArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.security.inputs.DefenderCspmGcpOfferingCiemDiscoveryArgs.builder
      builder.ciemDiscovery(args(argsBuilder).build)

    /**
     * @param dataSensitivityDiscovery The Microsoft Defender Data Sensitivity discovery configuration
     * @return builder
     */
    inline def dataSensitivityDiscovery(args: Endofunction[com.pulumi.azurenative.security.inputs.DefenderCspmGcpOfferingDataSensitivityDiscoveryArgs.Builder]):
        com.pulumi.azurenative.security.inputs.DefenderCspmGcpOfferingArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.security.inputs.DefenderCspmGcpOfferingDataSensitivityDiscoveryArgs.builder
      builder.dataSensitivityDiscovery(args(argsBuilder).build)

    /**
     * @param mdcContainersAgentlessDiscoveryK8S The Microsoft Defender Container agentless discovery configuration
     * @return builder
     */
    inline def mdcContainersAgentlessDiscoveryK8S(args: Endofunction[com.pulumi.azurenative.security.inputs.DefenderCspmGcpOfferingMdcContainersAgentlessDiscoveryK8SArgs.Builder]):
        com.pulumi.azurenative.security.inputs.DefenderCspmGcpOfferingArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.security.inputs.DefenderCspmGcpOfferingMdcContainersAgentlessDiscoveryK8SArgs.builder
      builder.mdcContainersAgentlessDiscoveryK8S(args(argsBuilder).build)

    /**
     * @param mdcContainersImageAssessment The Microsoft Defender Container image assessment configuration
     * @return builder
     */
    inline def mdcContainersImageAssessment(args: Endofunction[com.pulumi.azurenative.security.inputs.DefenderCspmGcpOfferingMdcContainersImageAssessmentArgs.Builder]):
        com.pulumi.azurenative.security.inputs.DefenderCspmGcpOfferingArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.security.inputs.DefenderCspmGcpOfferingMdcContainersImageAssessmentArgs.builder
      builder.mdcContainersImageAssessment(args(argsBuilder).build)

    /**
     * @param vmScanners The Microsoft Defender for CSPM VM scanning configuration
     * @return builder
     */
    inline def vmScanners(args: Endofunction[com.pulumi.azurenative.security.inputs.DefenderCspmGcpOfferingVmScannersArgs.Builder]):
        com.pulumi.azurenative.security.inputs.DefenderCspmGcpOfferingArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.security.inputs.DefenderCspmGcpOfferingVmScannersArgs.builder
      builder.vmScanners(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.security.inputs.DefenderCspmGcpOfferingVmScannersArgs.Builder)
    /**
     * @param configuration Configuration for VM scanning
     * @return builder
     */
    inline def configuration(args: Endofunction[com.pulumi.azurenative.security.inputs.VmScannersBaseConfigurationArgs.Builder]):
        com.pulumi.azurenative.security.inputs.DefenderCspmGcpOfferingVmScannersArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.security.inputs.VmScannersBaseConfigurationArgs.builder
      builder.configuration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.security.inputs.DefenderCspmJFrogOfferingArgs.Builder)
    /**
     * @param mdcContainersImageAssessment The Microsoft Defender Container image assessment configuration
     * @return builder
     */
    inline def mdcContainersImageAssessment(args: Endofunction[com.pulumi.azurenative.security.inputs.DefenderCspmJFrogOfferingMdcContainersImageAssessmentArgs.Builder]):
        com.pulumi.azurenative.security.inputs.DefenderCspmJFrogOfferingArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.security.inputs.DefenderCspmJFrogOfferingMdcContainersImageAssessmentArgs.builder
      builder.mdcContainersImageAssessment(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.security.inputs.DefenderFoDatabasesAwsOfferingArcAutoProvisioningArgs.Builder)
    /**
     * @param configuration Configuration for servers Arc auto provisioning for a given environment
     * @return builder
     */
    inline def configuration(args: Endofunction[com.pulumi.azurenative.security.inputs.ArcAutoProvisioningConfigurationArgs.Builder]):
        com.pulumi.azurenative.security.inputs.DefenderFoDatabasesAwsOfferingArcAutoProvisioningArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.security.inputs.ArcAutoProvisioningConfigurationArgs.builder
      builder.configuration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.security.inputs.DefenderFoDatabasesAwsOfferingArgs.Builder)
    /**
     * @param arcAutoProvisioning The ARC autoprovisioning configuration
     * @return builder
     */
    inline def arcAutoProvisioning(args: Endofunction[com.pulumi.azurenative.security.inputs.DefenderFoDatabasesAwsOfferingArcAutoProvisioningArgs.Builder]):
        com.pulumi.azurenative.security.inputs.DefenderFoDatabasesAwsOfferingArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.security.inputs.DefenderFoDatabasesAwsOfferingArcAutoProvisioningArgs.builder
      builder.arcAutoProvisioning(args(argsBuilder).build)

    /**
     * @param databasesDspm The databases data security posture management (DSPM) configuration
     * @return builder
     */
    inline def databasesDspm(args: Endofunction[com.pulumi.azurenative.security.inputs.DefenderFoDatabasesAwsOfferingDatabasesDspmArgs.Builder]):
        com.pulumi.azurenative.security.inputs.DefenderFoDatabasesAwsOfferingArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.security.inputs.DefenderFoDatabasesAwsOfferingDatabasesDspmArgs.builder
      builder.databasesDspm(args(argsBuilder).build)

    /**
     * @param rds The RDS configuration
     * @return builder
     */
    inline def rds(args: Endofunction[com.pulumi.azurenative.security.inputs.DefenderFoDatabasesAwsOfferingRdsArgs.Builder]):
        com.pulumi.azurenative.security.inputs.DefenderFoDatabasesAwsOfferingArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.security.inputs.DefenderFoDatabasesAwsOfferingRdsArgs.builder
      builder.rds(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.security.inputs.DefenderForContainersAwsOfferingArgs.Builder)
    /**
     * @param cloudWatchToKinesis The cloudwatch to kinesis connection configuration
     * @return builder
     */
    inline def cloudWatchToKinesis(args: Endofunction[com.pulumi.azurenative.security.inputs.DefenderForContainersAwsOfferingCloudWatchToKinesisArgs.Builder]):
        com.pulumi.azurenative.security.inputs.DefenderForContainersAwsOfferingArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.security.inputs.DefenderForContainersAwsOfferingCloudWatchToKinesisArgs.builder
      builder.cloudWatchToKinesis(args(argsBuilder).build)

    /**
     * @param kinesisToS3 The kinesis to s3 connection configuration
     * @return builder
     */
    inline def kinesisToS3(args: Endofunction[com.pulumi.azurenative.security.inputs.DefenderForContainersAwsOfferingKinesisToS3Args.Builder]):
        com.pulumi.azurenative.security.inputs.DefenderForContainersAwsOfferingArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.security.inputs.DefenderForContainersAwsOfferingKinesisToS3Args.builder
      builder.kinesisToS3(args(argsBuilder).build)

    /**
     * @param kubernetesDataCollection The kubernetes data collection connection configuration
     * @return builder
     */
    inline def kubernetesDataCollection(args: Endofunction[com.pulumi.azurenative.security.inputs.DefenderForContainersAwsOfferingKubernetesDataCollectionArgs.Builder]):
        com.pulumi.azurenative.security.inputs.DefenderForContainersAwsOfferingArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.security.inputs.DefenderForContainersAwsOfferingKubernetesDataCollectionArgs.builder
      builder.kubernetesDataCollection(args(argsBuilder).build)

    /**
     * @param kubernetesService The kubernetes service connection configuration
     * @return builder
     */
    inline def kubernetesService(args: Endofunction[com.pulumi.azurenative.security.inputs.DefenderForContainersAwsOfferingKubernetesServiceArgs.Builder]):
        com.pulumi.azurenative.security.inputs.DefenderForContainersAwsOfferingArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.security.inputs.DefenderForContainersAwsOfferingKubernetesServiceArgs.builder
      builder.kubernetesService(args(argsBuilder).build)

    /**
     * @param mdcContainersAgentlessDiscoveryK8S The Microsoft Defender container agentless discovery K8s configuration
     * @return builder
     */
    inline def mdcContainersAgentlessDiscoveryK8S(args: Endofunction[com.pulumi.azurenative.security.inputs.DefenderForContainersAwsOfferingMdcContainersAgentlessDiscoveryK8SArgs.Builder]):
        com.pulumi.azurenative.security.inputs.DefenderForContainersAwsOfferingArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.security.inputs.DefenderForContainersAwsOfferingMdcContainersAgentlessDiscoveryK8SArgs.builder
      builder.mdcContainersAgentlessDiscoveryK8S(args(argsBuilder).build)

    /**
     * @param mdcContainersImageAssessment The Microsoft Defender container image assessment configuration
     * @return builder
     */
    inline def mdcContainersImageAssessment(args: Endofunction[com.pulumi.azurenative.security.inputs.DefenderForContainersAwsOfferingMdcContainersImageAssessmentArgs.Builder]):
        com.pulumi.azurenative.security.inputs.DefenderForContainersAwsOfferingArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.security.inputs.DefenderForContainersAwsOfferingMdcContainersImageAssessmentArgs.builder
      builder.mdcContainersImageAssessment(args(argsBuilder).build)

    /**
     * @param vmScanners The Microsoft Defender for Container K8s VM host scanning configuration
     * @return builder
     */
    inline def vmScanners(args: Endofunction[com.pulumi.azurenative.security.inputs.DefenderForContainersAwsOfferingVmScannersArgs.Builder]):
        com.pulumi.azurenative.security.inputs.DefenderForContainersAwsOfferingArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.security.inputs.DefenderForContainersAwsOfferingVmScannersArgs.builder
      builder.vmScanners(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.security.inputs.DefenderForContainersAwsOfferingVmScannersArgs.Builder)
    /**
     * @param configuration Configuration for VM scanning
     * @return builder
     */
    inline def configuration(args: Endofunction[com.pulumi.azurenative.security.inputs.VmScannersBaseConfigurationArgs.Builder]):
        com.pulumi.azurenative.security.inputs.DefenderForContainersAwsOfferingVmScannersArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.security.inputs.VmScannersBaseConfigurationArgs.builder
      builder.configuration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.security.inputs.DefenderForContainersGcpOfferingArgs.Builder)
    /**
     * @param dataPipelineNativeCloudConnection The native cloud connection configuration
     * @return builder
     */
    inline def dataPipelineNativeCloudConnection(args: Endofunction[com.pulumi.azurenative.security.inputs.DefenderForContainersGcpOfferingDataPipelineNativeCloudConnectionArgs.Builder]):
        com.pulumi.azurenative.security.inputs.DefenderForContainersGcpOfferingArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.security.inputs.DefenderForContainersGcpOfferingDataPipelineNativeCloudConnectionArgs.builder
      builder.dataPipelineNativeCloudConnection(args(argsBuilder).build)

    /**
     * @param mdcContainersAgentlessDiscoveryK8S The Microsoft Defender Container agentless discovery configuration
     * @return builder
     */
    inline def mdcContainersAgentlessDiscoveryK8S(args: Endofunction[com.pulumi.azurenative.security.inputs.DefenderForContainersGcpOfferingMdcContainersAgentlessDiscoveryK8SArgs.Builder]):
        com.pulumi.azurenative.security.inputs.DefenderForContainersGcpOfferingArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.security.inputs.DefenderForContainersGcpOfferingMdcContainersAgentlessDiscoveryK8SArgs.builder
      builder.mdcContainersAgentlessDiscoveryK8S(args(argsBuilder).build)

    /**
     * @param mdcContainersImageAssessment The Microsoft Defender Container image assessment configuration
     * @return builder
     */
    inline def mdcContainersImageAssessment(args: Endofunction[com.pulumi.azurenative.security.inputs.DefenderForContainersGcpOfferingMdcContainersImageAssessmentArgs.Builder]):
        com.pulumi.azurenative.security.inputs.DefenderForContainersGcpOfferingArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.security.inputs.DefenderForContainersGcpOfferingMdcContainersImageAssessmentArgs.builder
      builder.mdcContainersImageAssessment(args(argsBuilder).build)

    /**
     * @param nativeCloudConnection The native cloud connection configuration
     * @return builder
     */
    inline def nativeCloudConnection(args: Endofunction[com.pulumi.azurenative.security.inputs.DefenderForContainersGcpOfferingNativeCloudConnectionArgs.Builder]):
        com.pulumi.azurenative.security.inputs.DefenderForContainersGcpOfferingArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.security.inputs.DefenderForContainersGcpOfferingNativeCloudConnectionArgs.builder
      builder.nativeCloudConnection(args(argsBuilder).build)

    /**
     * @param vmScanners The Microsoft Defender for Container K8s VM host scanning configuration
     * @return builder
     */
    inline def vmScanners(args: Endofunction[com.pulumi.azurenative.security.inputs.DefenderForContainersGcpOfferingVmScannersArgs.Builder]):
        com.pulumi.azurenative.security.inputs.DefenderForContainersGcpOfferingArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.security.inputs.DefenderForContainersGcpOfferingVmScannersArgs.builder
      builder.vmScanners(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.security.inputs.DefenderForContainersGcpOfferingVmScannersArgs.Builder)
    /**
     * @param configuration Configuration for VM scanning
     * @return builder
     */
    inline def configuration(args: Endofunction[com.pulumi.azurenative.security.inputs.VmScannersBaseConfigurationArgs.Builder]):
        com.pulumi.azurenative.security.inputs.DefenderForContainersGcpOfferingVmScannersArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.security.inputs.VmScannersBaseConfigurationArgs.builder
      builder.configuration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.security.inputs.DefenderForDatabasesGcpOfferingArcAutoProvisioningArgs.Builder)
    /**
     * @param configuration Configuration for servers Arc auto provisioning for a given environment
     * @return builder
     */
    inline def configuration(args: Endofunction[com.pulumi.azurenative.security.inputs.ArcAutoProvisioningConfigurationArgs.Builder]):
        com.pulumi.azurenative.security.inputs.DefenderForDatabasesGcpOfferingArcAutoProvisioningArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.security.inputs.ArcAutoProvisioningConfigurationArgs.builder
      builder.configuration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.security.inputs.DefenderForDatabasesGcpOfferingArgs.Builder)
    /**
     * @param arcAutoProvisioning The ARC autoprovisioning configuration
     * @return builder
     */
    inline def arcAutoProvisioning(args: Endofunction[com.pulumi.azurenative.security.inputs.DefenderForDatabasesGcpOfferingArcAutoProvisioningArgs.Builder]):
        com.pulumi.azurenative.security.inputs.DefenderForDatabasesGcpOfferingArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.security.inputs.DefenderForDatabasesGcpOfferingArcAutoProvisioningArgs.builder
      builder.arcAutoProvisioning(args(argsBuilder).build)

    /**
     * @param defenderForDatabasesArcAutoProvisioning The native cloud connection configuration
     * @return builder
     */
    inline def defenderForDatabasesArcAutoProvisioning(args: Endofunction[com.pulumi.azurenative.security.inputs.DefenderForDatabasesGcpOfferingDefenderForDatabasesArcAutoProvisioningArgs.Builder]):
        com.pulumi.azurenative.security.inputs.DefenderForDatabasesGcpOfferingArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.security.inputs.DefenderForDatabasesGcpOfferingDefenderForDatabasesArcAutoProvisioningArgs.builder
      builder.defenderForDatabasesArcAutoProvisioning(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.security.inputs.DefenderForServersAwsOfferingArcAutoProvisioningArgs.Builder)
    /**
     * @param configuration Configuration for servers Arc auto provisioning for a given environment
     * @return builder
     */
    inline def configuration(args: Endofunction[com.pulumi.azurenative.security.inputs.ArcAutoProvisioningConfigurationArgs.Builder]):
        com.pulumi.azurenative.security.inputs.DefenderForServersAwsOfferingArcAutoProvisioningArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.security.inputs.ArcAutoProvisioningConfigurationArgs.builder
      builder.configuration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.security.inputs.DefenderForServersAwsOfferingArgs.Builder)
    /**
     * @param arcAutoProvisioning The ARC autoprovisioning configuration
     * @return builder
     */
    inline def arcAutoProvisioning(args: Endofunction[com.pulumi.azurenative.security.inputs.DefenderForServersAwsOfferingArcAutoProvisioningArgs.Builder]):
        com.pulumi.azurenative.security.inputs.DefenderForServersAwsOfferingArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.security.inputs.DefenderForServersAwsOfferingArcAutoProvisioningArgs.builder
      builder.arcAutoProvisioning(args(argsBuilder).build)

    /**
     * @param defenderForServers The Defender for servers connection configuration
     * @return builder
     */
    inline def defenderForServers(args: Endofunction[com.pulumi.azurenative.security.inputs.DefenderForServersAwsOfferingDefenderForServersArgs.Builder]):
        com.pulumi.azurenative.security.inputs.DefenderForServersAwsOfferingArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.security.inputs.DefenderForServersAwsOfferingDefenderForServersArgs.builder
      builder.defenderForServers(args(argsBuilder).build)

    /**
     * @param mdeAutoProvisioning The Microsoft Defender for Endpoint autoprovisioning configuration
     * @return builder
     */
    inline def mdeAutoProvisioning(args: Endofunction[com.pulumi.azurenative.security.inputs.DefenderForServersAwsOfferingMdeAutoProvisioningArgs.Builder]):
        com.pulumi.azurenative.security.inputs.DefenderForServersAwsOfferingArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.security.inputs.DefenderForServersAwsOfferingMdeAutoProvisioningArgs.builder
      builder.mdeAutoProvisioning(args(argsBuilder).build)

    /**
     * @param subPlan configuration for the servers offering subPlan
     * @return builder
     */
    inline def subPlan(args: Endofunction[com.pulumi.azurenative.security.inputs.DefenderForServersAwsOfferingSubPlanArgs.Builder]):
        com.pulumi.azurenative.security.inputs.DefenderForServersAwsOfferingArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.security.inputs.DefenderForServersAwsOfferingSubPlanArgs.builder
      builder.subPlan(args(argsBuilder).build)

    /**
     * @param vaAutoProvisioning The Vulnerability Assessment autoprovisioning configuration
     * @return builder
     */
    inline def vaAutoProvisioning(args: Endofunction[com.pulumi.azurenative.security.inputs.DefenderForServersAwsOfferingVaAutoProvisioningArgs.Builder]):
        com.pulumi.azurenative.security.inputs.DefenderForServersAwsOfferingArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.security.inputs.DefenderForServersAwsOfferingVaAutoProvisioningArgs.builder
      builder.vaAutoProvisioning(args(argsBuilder).build)

    /**
     * @param vmScanners The Microsoft Defender for Server VM scanning configuration
     * @return builder
     */
    inline def vmScanners(args: Endofunction[com.pulumi.azurenative.security.inputs.DefenderForServersAwsOfferingVmScannersArgs.Builder]):
        com.pulumi.azurenative.security.inputs.DefenderForServersAwsOfferingArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.security.inputs.DefenderForServersAwsOfferingVmScannersArgs.builder
      builder.vmScanners(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.security.inputs.DefenderForServersAwsOfferingVaAutoProvisioningArgs.Builder)
    /**
     * @param configuration configuration for Vulnerability Assessment autoprovisioning
     * @return builder
     */
    inline def configuration(args: Endofunction[com.pulumi.azurenative.security.inputs.DefenderForServersAwsOfferingVaAutoProvisioningConfigurationArgs.Builder]):
        com.pulumi.azurenative.security.inputs.DefenderForServersAwsOfferingVaAutoProvisioningArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.security.inputs.DefenderForServersAwsOfferingVaAutoProvisioningConfigurationArgs.builder
      builder.configuration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.security.inputs.DefenderForServersAwsOfferingVmScannersArgs.Builder)
    /**
     * @param configuration Configuration for VM scanning
     * @return builder
     */
    inline def configuration(args: Endofunction[com.pulumi.azurenative.security.inputs.VmScannersBaseConfigurationArgs.Builder]):
        com.pulumi.azurenative.security.inputs.DefenderForServersAwsOfferingVmScannersArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.security.inputs.VmScannersBaseConfigurationArgs.builder
      builder.configuration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.security.inputs.DefenderForServersGcpOfferingArcAutoProvisioningArgs.Builder)
    /**
     * @param configuration Configuration for servers Arc auto provisioning for a given environment
     * @return builder
     */
    inline def configuration(args: Endofunction[com.pulumi.azurenative.security.inputs.ArcAutoProvisioningConfigurationArgs.Builder]):
        com.pulumi.azurenative.security.inputs.DefenderForServersGcpOfferingArcAutoProvisioningArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.security.inputs.ArcAutoProvisioningConfigurationArgs.builder
      builder.configuration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.security.inputs.DefenderForServersGcpOfferingArgs.Builder)
    /**
     * @param arcAutoProvisioning The ARC autoprovisioning configuration
     * @return builder
     */
    inline def arcAutoProvisioning(args: Endofunction[com.pulumi.azurenative.security.inputs.DefenderForServersGcpOfferingArcAutoProvisioningArgs.Builder]):
        com.pulumi.azurenative.security.inputs.DefenderForServersGcpOfferingArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.security.inputs.DefenderForServersGcpOfferingArcAutoProvisioningArgs.builder
      builder.arcAutoProvisioning(args(argsBuilder).build)

    /**
     * @param defenderForServers The Defender for servers connection configuration
     * @return builder
     */
    inline def defenderForServers(args: Endofunction[com.pulumi.azurenative.security.inputs.DefenderForServersGcpOfferingDefenderForServersArgs.Builder]):
        com.pulumi.azurenative.security.inputs.DefenderForServersGcpOfferingArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.security.inputs.DefenderForServersGcpOfferingDefenderForServersArgs.builder
      builder.defenderForServers(args(argsBuilder).build)

    /**
     * @param mdeAutoProvisioning The Microsoft Defender for Endpoint autoprovisioning configuration
     * @return builder
     */
    inline def mdeAutoProvisioning(args: Endofunction[com.pulumi.azurenative.security.inputs.DefenderForServersGcpOfferingMdeAutoProvisioningArgs.Builder]):
        com.pulumi.azurenative.security.inputs.DefenderForServersGcpOfferingArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.security.inputs.DefenderForServersGcpOfferingMdeAutoProvisioningArgs.builder
      builder.mdeAutoProvisioning(args(argsBuilder).build)

    /**
     * @param subPlan configuration for the servers offering subPlan
     * @return builder
     */
    inline def subPlan(args: Endofunction[com.pulumi.azurenative.security.inputs.DefenderForServersGcpOfferingSubPlanArgs.Builder]):
        com.pulumi.azurenative.security.inputs.DefenderForServersGcpOfferingArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.security.inputs.DefenderForServersGcpOfferingSubPlanArgs.builder
      builder.subPlan(args(argsBuilder).build)

    /**
     * @param vaAutoProvisioning The Vulnerability Assessment autoprovisioning configuration
     * @return builder
     */
    inline def vaAutoProvisioning(args: Endofunction[com.pulumi.azurenative.security.inputs.DefenderForServersGcpOfferingVaAutoProvisioningArgs.Builder]):
        com.pulumi.azurenative.security.inputs.DefenderForServersGcpOfferingArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.security.inputs.DefenderForServersGcpOfferingVaAutoProvisioningArgs.builder
      builder.vaAutoProvisioning(args(argsBuilder).build)

    /**
     * @param vmScanners The Microsoft Defender for Server VM scanning configuration
     * @return builder
     */
    inline def vmScanners(args: Endofunction[com.pulumi.azurenative.security.inputs.DefenderForServersGcpOfferingVmScannersArgs.Builder]):
        com.pulumi.azurenative.security.inputs.DefenderForServersGcpOfferingArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.security.inputs.DefenderForServersGcpOfferingVmScannersArgs.builder
      builder.vmScanners(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.security.inputs.DefenderForServersGcpOfferingVaAutoProvisioningArgs.Builder)
    /**
     * @param configuration configuration for Vulnerability Assessment autoprovisioning
     * @return builder
     */
    inline def configuration(args: Endofunction[com.pulumi.azurenative.security.inputs.DefenderForServersGcpOfferingVaAutoProvisioningConfigurationArgs.Builder]):
        com.pulumi.azurenative.security.inputs.DefenderForServersGcpOfferingVaAutoProvisioningArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.security.inputs.DefenderForServersGcpOfferingVaAutoProvisioningConfigurationArgs.builder
      builder.configuration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.security.inputs.DefenderForServersGcpOfferingVmScannersArgs.Builder)
    /**
     * @param configuration Configuration for VM scanning
     * @return builder
     */
    inline def configuration(args: Endofunction[com.pulumi.azurenative.security.inputs.VmScannersBaseConfigurationArgs.Builder]):
        com.pulumi.azurenative.security.inputs.DefenderForServersGcpOfferingVmScannersArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.security.inputs.VmScannersBaseConfigurationArgs.builder
      builder.configuration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.security.inputs.DefenderForStorageSettingPropertiesArgs.Builder)
    /**
     * @param malwareScanning Properties of Malware Scanning.
     * @return builder
     */
    inline def malwareScanning(args: Endofunction[com.pulumi.azurenative.security.inputs.MalwareScanningPropertiesArgs.Builder]):
        com.pulumi.azurenative.security.inputs.DefenderForStorageSettingPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.security.inputs.MalwareScanningPropertiesArgs.builder
      builder.malwareScanning(args(argsBuilder).build)

    /**
     * @param sensitiveDataDiscovery Properties of Sensitive Data Discovery.
     * @return builder
     */
    inline def sensitiveDataDiscovery(args: Endofunction[com.pulumi.azurenative.security.inputs.SensitiveDataDiscoveryPropertiesArgs.Builder]):
        com.pulumi.azurenative.security.inputs.DefenderForStorageSettingPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.security.inputs.SensitiveDataDiscoveryPropertiesArgs.builder
      builder.sensitiveDataDiscovery(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.security.inputs.DevOpsConfigurationPropertiesArgs.Builder)
    /**
     * @param authorization Authorization payload.
     * @return builder
     */
    inline def authorization(args: Endofunction[com.pulumi.azurenative.security.inputs.AuthorizationArgs.Builder]):
        com.pulumi.azurenative.security.inputs.DevOpsConfigurationPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.security.inputs.AuthorizationArgs.builder
      builder.authorization(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.security.inputs.DockerHubEnvironmentDataArgs.Builder)
    /**
     * @param authentication The Docker Hub organization authentication details
     * @return builder
     */
    inline def authentication(args: Endofunction[com.pulumi.azurenative.security.inputs.AccessTokenAuthenticationArgs.Builder]):
        com.pulumi.azurenative.security.inputs.DockerHubEnvironmentDataArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.security.inputs.AccessTokenAuthenticationArgs.builder
      builder.authentication(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.security.inputs.GcpProjectEnvironmentDataArgs.Builder)
    /**
     * @param projectDetails The Gcp project&#39;s details
     * @return builder
     */
    inline def projectDetails(args: Endofunction[com.pulumi.azurenative.security.inputs.GcpProjectDetailsArgs.Builder]):
        com.pulumi.azurenative.security.inputs.GcpProjectEnvironmentDataArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.security.inputs.GcpProjectDetailsArgs.builder
      builder.projectDetails(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.security.inputs.JitNetworkAccessPolicyVirtualMachineArgs.Builder)
    /**
     * @param ports Port configurations for the virtual machine
     * @return builder
     */
    inline def ports(args: Endofunction[com.pulumi.azurenative.security.inputs.JitNetworkAccessPortRuleArgs.Builder]*):
        com.pulumi.azurenative.security.inputs.JitNetworkAccessPolicyVirtualMachineArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.security.inputs.JitNetworkAccessPortRuleArgs.builder
      builder.ports(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.security.inputs.JitNetworkAccessRequestArgs.Builder)
    inline def virtualMachines(args: Endofunction[com.pulumi.azurenative.security.inputs.JitNetworkAccessRequestVirtualMachineArgs.Builder]*):
        com.pulumi.azurenative.security.inputs.JitNetworkAccessRequestArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.security.inputs.JitNetworkAccessRequestVirtualMachineArgs.builder
      builder.virtualMachines(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.security.inputs.JitNetworkAccessRequestVirtualMachineArgs.Builder)
    /**
     * @param ports The ports that were opened for the virtual machine
     * @return builder
     */
    inline def ports(args: Endofunction[com.pulumi.azurenative.security.inputs.JitNetworkAccessRequestPortArgs.Builder]*):
        com.pulumi.azurenative.security.inputs.JitNetworkAccessRequestVirtualMachineArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.security.inputs.JitNetworkAccessRequestPortArgs.builder
      builder.ports(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.security.inputs.MalwareScanningPropertiesArgs.Builder)
    /**
     * @param onUpload Properties of On Upload malware scanning.
     * @return builder
     */
    inline def onUpload(args: Endofunction[com.pulumi.azurenative.security.inputs.OnUploadPropertiesArgs.Builder]):
        com.pulumi.azurenative.security.inputs.MalwareScanningPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.security.inputs.OnUploadPropertiesArgs.builder
      builder.onUpload(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.security.inputs.SecurityAssessmentMetadataPropertiesArgs.Builder)
    /**
     * @param partnerData Describes the partner that created the assessment
     * @return builder
     */
    inline def partnerData(args: Endofunction[com.pulumi.azurenative.security.inputs.SecurityAssessmentMetadataPartnerDataArgs.Builder]):
        com.pulumi.azurenative.security.inputs.SecurityAssessmentMetadataPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.security.inputs.SecurityAssessmentMetadataPartnerDataArgs.builder
      builder.partnerData(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.security.inputs.StandardAssignmentPropertiesAttestationDataArgs.Builder)
    /**
     * @param assignedAssessment Component item with key as applied to this standard assignment over the given scope
     * @return builder
     */
    inline def assignedAssessment(args: Endofunction[com.pulumi.azurenative.security.inputs.AssignedAssessmentItemArgs.Builder]):
        com.pulumi.azurenative.security.inputs.StandardAssignmentPropertiesAttestationDataArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.security.inputs.AssignedAssessmentItemArgs.builder
      builder.assignedAssessment(args(argsBuilder).build)

    /**
     * @param evidence Array of links to attestation evidence
     * @return builder
     */
    inline def evidence(args: Endofunction[com.pulumi.azurenative.security.inputs.AttestationEvidenceArgs.Builder]*):
        com.pulumi.azurenative.security.inputs.StandardAssignmentPropertiesAttestationDataArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.security.inputs.AttestationEvidenceArgs.builder
      builder.evidence(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.security.inputs.StandardAssignmentPropertiesExemptionDataArgs.Builder)
    /**
     * @param assignedAssessment Component item with key as applied to this standard assignment over the given scope
     * @return builder
     */
    inline def assignedAssessment(args: Endofunction[com.pulumi.azurenative.security.inputs.AssignedAssessmentItemArgs.Builder]):
        com.pulumi.azurenative.security.inputs.StandardAssignmentPropertiesExemptionDataArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.security.inputs.AssignedAssessmentItemArgs.builder
      builder.assignedAssessment(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.security.inputs.SuppressionAlertsScopeArgs.Builder)
    /**
     * @param allOf All the conditions inside need to be true in order to suppress the alert
     * @return builder
     */
    inline def allOf(args: Endofunction[com.pulumi.azurenative.security.inputs.ScopeElementArgs.Builder]*):
        com.pulumi.azurenative.security.inputs.SuppressionAlertsScopeArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.security.inputs.ScopeElementArgs.builder
      builder.allOf(args.map(_(argsBuilder).build)*)
