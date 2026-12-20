package org.ukiba.ko_pulumi
package azurenative

object logic_ext:
  extension (builder: com.pulumi.azurenative.logic.IntegrationAccountAgreementArgs.Builder)
    /**
     * @param content The agreement content.
     * @return builder
     */
    inline def content(args: Endofunction[com.pulumi.azurenative.logic.inputs.AgreementContentArgs.Builder]):
        com.pulumi.azurenative.logic.IntegrationAccountAgreementArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.AgreementContentArgs.builder
      builder.content(args(argsBuilder).build)

    /**
     * @param guestIdentity The business identity of the guest partner.
     * @return builder
     */
    inline def guestIdentity(args: Endofunction[com.pulumi.azurenative.logic.inputs.BusinessIdentityArgs.Builder]):
        com.pulumi.azurenative.logic.IntegrationAccountAgreementArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.BusinessIdentityArgs.builder
      builder.guestIdentity(args(argsBuilder).build)

    /**
     * @param hostIdentity The business identity of the host partner.
     * @return builder
     */
    inline def hostIdentity(args: Endofunction[com.pulumi.azurenative.logic.inputs.BusinessIdentityArgs.Builder]):
        com.pulumi.azurenative.logic.IntegrationAccountAgreementArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.BusinessIdentityArgs.builder
      builder.hostIdentity(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.logic.IntegrationAccountArgs.Builder)
    /**
     * @param integrationServiceEnvironment The integration service environment.
     * @return builder
     */
    inline def integrationServiceEnvironment(args: Endofunction[com.pulumi.azurenative.logic.inputs.ResourceReferenceArgs.Builder]):
        com.pulumi.azurenative.logic.IntegrationAccountArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.ResourceReferenceArgs.builder
      builder.integrationServiceEnvironment(args(argsBuilder).build)

    /**
     * @param sku The sku.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.logic.inputs.IntegrationAccountSkuArgs.Builder]):
        com.pulumi.azurenative.logic.IntegrationAccountArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.IntegrationAccountSkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.logic.IntegrationAccountAssemblyArgs.Builder)
    /**
     * @param properties The assembly properties.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.logic.inputs.AssemblyPropertiesArgs.Builder]):
        com.pulumi.azurenative.logic.IntegrationAccountAssemblyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.AssemblyPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.logic.IntegrationAccountBatchConfigurationArgs.Builder)
    /**
     * @param properties The batch configuration properties.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.logic.inputs.BatchConfigurationPropertiesArgs.Builder]):
        com.pulumi.azurenative.logic.IntegrationAccountBatchConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.BatchConfigurationPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.logic.IntegrationAccountCertificateArgs.Builder)
    /**
     * @param key The key details in the key vault.
     * @return builder
     */
    inline def key(args: Endofunction[com.pulumi.azurenative.logic.inputs.KeyVaultKeyReferenceArgs.Builder]):
        com.pulumi.azurenative.logic.IntegrationAccountCertificateArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.KeyVaultKeyReferenceArgs.builder
      builder.key(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.logic.IntegrationAccountMapArgs.Builder)
    /**
     * @param parametersSchema The parameters schema of integration account map.
     * @return builder
     */
    inline def parametersSchema(args: Endofunction[com.pulumi.azurenative.logic.inputs.IntegrationAccountMapPropertiesParametersSchemaArgs.Builder]):
        com.pulumi.azurenative.logic.IntegrationAccountMapArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.IntegrationAccountMapPropertiesParametersSchemaArgs.builder
      builder.parametersSchema(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.logic.IntegrationAccountPartnerArgs.Builder)
    /**
     * @param content The partner content.
     * @return builder
     */
    inline def content(args: Endofunction[com.pulumi.azurenative.logic.inputs.PartnerContentArgs.Builder]):
        com.pulumi.azurenative.logic.IntegrationAccountPartnerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.PartnerContentArgs.builder
      builder.content(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.logic.IntegrationServiceEnvironmentArgs.Builder)
    /**
     * @param identity Managed service identity properties.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.logic.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.logic.IntegrationServiceEnvironmentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param properties The integration service environment properties.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.logic.inputs.IntegrationServiceEnvironmentPropertiesArgs.Builder]):
        com.pulumi.azurenative.logic.IntegrationServiceEnvironmentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.IntegrationServiceEnvironmentPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

    /**
     * @param sku The sku.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.logic.inputs.IntegrationServiceEnvironmentSkuArgs.Builder]):
        com.pulumi.azurenative.logic.IntegrationServiceEnvironmentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.IntegrationServiceEnvironmentSkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.logic.IntegrationServiceEnvironmentManagedApiArgs.Builder)
    /**
     * @param deploymentParameters The integration service environment managed api deployment parameters.
     * @return builder
     */
    inline def deploymentParameters(args: Endofunction[com.pulumi.azurenative.logic.inputs.IntegrationServiceEnvironmentManagedApiDeploymentParametersArgs.Builder]):
        com.pulumi.azurenative.logic.IntegrationServiceEnvironmentManagedApiArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.IntegrationServiceEnvironmentManagedApiDeploymentParametersArgs.builder
      builder.deploymentParameters(args(argsBuilder).build)

    /**
     * @param integrationServiceEnvironment The integration service environment reference.
     * @return builder
     */
    inline def integrationServiceEnvironment(args: Endofunction[com.pulumi.azurenative.logic.inputs.ResourceReferenceArgs.Builder]):
        com.pulumi.azurenative.logic.IntegrationServiceEnvironmentManagedApiArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.ResourceReferenceArgs.builder
      builder.integrationServiceEnvironment(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.logic.RosettaNetProcessConfigurationArgs.Builder)
    /**
     * @param activitySettings The RosettaNet process configuration activity settings.
     * @return builder
     */
    inline def activitySettings(args: Endofunction[com.pulumi.azurenative.logic.inputs.RosettaNetPipActivitySettingsArgs.Builder]):
        com.pulumi.azurenative.logic.RosettaNetProcessConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.RosettaNetPipActivitySettingsArgs.builder
      builder.activitySettings(args(argsBuilder).build)

    /**
     * @param initiatorRoleSettings The RosettaNet initiator role settings.
     * @return builder
     */
    inline def initiatorRoleSettings(args: Endofunction[com.pulumi.azurenative.logic.inputs.RosettaNetPipRoleSettingsArgs.Builder]):
        com.pulumi.azurenative.logic.RosettaNetProcessConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.RosettaNetPipRoleSettingsArgs.builder
      builder.initiatorRoleSettings(args(argsBuilder).build)

    /**
     * @param responderRoleSettings The RosettaNet responder role settings.
     * @return builder
     */
    inline def responderRoleSettings(args: Endofunction[com.pulumi.azurenative.logic.inputs.RosettaNetPipRoleSettingsArgs.Builder]):
        com.pulumi.azurenative.logic.RosettaNetProcessConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.RosettaNetPipRoleSettingsArgs.builder
      builder.responderRoleSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.logic.WorkflowArgs.Builder)
    /**
     * @param accessControl The access control configuration.
     * @return builder
     */
    inline def accessControl(args: Endofunction[com.pulumi.azurenative.logic.inputs.FlowAccessControlConfigurationArgs.Builder]):
        com.pulumi.azurenative.logic.WorkflowArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.FlowAccessControlConfigurationArgs.builder
      builder.accessControl(args(argsBuilder).build)

    /**
     * @param endpointsConfiguration The endpoints configuration.
     * @return builder
     */
    inline def endpointsConfiguration(args: Endofunction[com.pulumi.azurenative.logic.inputs.FlowEndpointsConfigurationArgs.Builder]):
        com.pulumi.azurenative.logic.WorkflowArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.FlowEndpointsConfigurationArgs.builder
      builder.endpointsConfiguration(args(argsBuilder).build)

    /**
     * @param identity Managed service identity properties.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.logic.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.logic.WorkflowArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param integrationAccount The integration account.
     * @return builder
     */
    inline def integrationAccount(args: Endofunction[com.pulumi.azurenative.logic.inputs.ResourceReferenceArgs.Builder]):
        com.pulumi.azurenative.logic.WorkflowArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.ResourceReferenceArgs.builder
      builder.integrationAccount(args(argsBuilder).build)

    /**
     * @param integrationServiceEnvironment The integration service environment.
     * @return builder
     */
    inline def integrationServiceEnvironment(args: Endofunction[com.pulumi.azurenative.logic.inputs.ResourceReferenceArgs.Builder]):
        com.pulumi.azurenative.logic.WorkflowArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.ResourceReferenceArgs.builder
      builder.integrationServiceEnvironment(args(argsBuilder).build)

    /**
     * @param parameters The parameters.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.logic.inputs.WorkflowParameterArgs.Builder, com.pulumi.azurenative.logic.inputs.WorkflowParameterArgs]]):
        com.pulumi.azurenative.logic.WorkflowArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.logic.inputs.WorkflowParameterArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.logic.inputs.AS2AgreementContentArgs.Builder)
    /**
     * @param receiveAgreement The AS2 one-way receive agreement.
     * @return builder
     */
    inline def receiveAgreement(args: Endofunction[com.pulumi.azurenative.logic.inputs.AS2OneWayAgreementArgs.Builder]):
        com.pulumi.azurenative.logic.inputs.AS2AgreementContentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.AS2OneWayAgreementArgs.builder
      builder.receiveAgreement(args(argsBuilder).build)

    /**
     * @param sendAgreement The AS2 one-way send agreement.
     * @return builder
     */
    inline def sendAgreement(args: Endofunction[com.pulumi.azurenative.logic.inputs.AS2OneWayAgreementArgs.Builder]):
        com.pulumi.azurenative.logic.inputs.AS2AgreementContentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.AS2OneWayAgreementArgs.builder
      builder.sendAgreement(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.logic.inputs.AS2OneWayAgreementArgs.Builder)
    /**
     * @param protocolSettings The AS2 protocol settings.
     * @return builder
     */
    inline def protocolSettings(args: Endofunction[com.pulumi.azurenative.logic.inputs.AS2ProtocolSettingsArgs.Builder]):
        com.pulumi.azurenative.logic.inputs.AS2OneWayAgreementArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.AS2ProtocolSettingsArgs.builder
      builder.protocolSettings(args(argsBuilder).build)

    /**
     * @param receiverBusinessIdentity The receiver business identity
     * @return builder
     */
    inline def receiverBusinessIdentity(args: Endofunction[com.pulumi.azurenative.logic.inputs.BusinessIdentityArgs.Builder]):
        com.pulumi.azurenative.logic.inputs.AS2OneWayAgreementArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.BusinessIdentityArgs.builder
      builder.receiverBusinessIdentity(args(argsBuilder).build)

    /**
     * @param senderBusinessIdentity The sender business identity
     * @return builder
     */
    inline def senderBusinessIdentity(args: Endofunction[com.pulumi.azurenative.logic.inputs.BusinessIdentityArgs.Builder]):
        com.pulumi.azurenative.logic.inputs.AS2OneWayAgreementArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.BusinessIdentityArgs.builder
      builder.senderBusinessIdentity(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.logic.inputs.AS2ProtocolSettingsArgs.Builder)
    /**
     * @param acknowledgementConnectionSettings The acknowledgement connection settings.
     * @return builder
     */
    inline def acknowledgementConnectionSettings(args: Endofunction[com.pulumi.azurenative.logic.inputs.AS2AcknowledgementConnectionSettingsArgs.Builder]):
        com.pulumi.azurenative.logic.inputs.AS2ProtocolSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.AS2AcknowledgementConnectionSettingsArgs.builder
      builder.acknowledgementConnectionSettings(args(argsBuilder).build)

    /**
     * @param envelopeSettings The envelope settings.
     * @return builder
     */
    inline def envelopeSettings(args: Endofunction[com.pulumi.azurenative.logic.inputs.AS2EnvelopeSettingsArgs.Builder]):
        com.pulumi.azurenative.logic.inputs.AS2ProtocolSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.AS2EnvelopeSettingsArgs.builder
      builder.envelopeSettings(args(argsBuilder).build)

    /**
     * @param errorSettings The error settings.
     * @return builder
     */
    inline def errorSettings(args: Endofunction[com.pulumi.azurenative.logic.inputs.AS2ErrorSettingsArgs.Builder]):
        com.pulumi.azurenative.logic.inputs.AS2ProtocolSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.AS2ErrorSettingsArgs.builder
      builder.errorSettings(args(argsBuilder).build)

    /**
     * @param mdnSettings The MDN settings.
     * @return builder
     */
    inline def mdnSettings(args: Endofunction[com.pulumi.azurenative.logic.inputs.AS2MdnSettingsArgs.Builder]):
        com.pulumi.azurenative.logic.inputs.AS2ProtocolSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.AS2MdnSettingsArgs.builder
      builder.mdnSettings(args(argsBuilder).build)

    /**
     * @param messageConnectionSettings The message connection settings.
     * @return builder
     */
    inline def messageConnectionSettings(args: Endofunction[com.pulumi.azurenative.logic.inputs.AS2MessageConnectionSettingsArgs.Builder]):
        com.pulumi.azurenative.logic.inputs.AS2ProtocolSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.AS2MessageConnectionSettingsArgs.builder
      builder.messageConnectionSettings(args(argsBuilder).build)

    /**
     * @param securitySettings The security settings.
     * @return builder
     */
    inline def securitySettings(args: Endofunction[com.pulumi.azurenative.logic.inputs.AS2SecuritySettingsArgs.Builder]):
        com.pulumi.azurenative.logic.inputs.AS2ProtocolSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.AS2SecuritySettingsArgs.builder
      builder.securitySettings(args(argsBuilder).build)

    /**
     * @param validationSettings The validation settings.
     * @return builder
     */
    inline def validationSettings(args: Endofunction[com.pulumi.azurenative.logic.inputs.AS2ValidationSettingsArgs.Builder]):
        com.pulumi.azurenative.logic.inputs.AS2ProtocolSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.AS2ValidationSettingsArgs.builder
      builder.validationSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.logic.inputs.AgreementContentArgs.Builder)
    /**
     * @param aS2 The AS2 agreement content.
     * @return builder
     */
    inline def aS2(args: Endofunction[com.pulumi.azurenative.logic.inputs.AS2AgreementContentArgs.Builder]):
        com.pulumi.azurenative.logic.inputs.AgreementContentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.AS2AgreementContentArgs.builder
      builder.aS2(args(argsBuilder).build)

    /**
     * @param edifact The EDIFACT agreement content.
     * @return builder
     */
    inline def edifact(args: Endofunction[com.pulumi.azurenative.logic.inputs.EdifactAgreementContentArgs.Builder]):
        com.pulumi.azurenative.logic.inputs.AgreementContentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.EdifactAgreementContentArgs.builder
      builder.edifact(args(argsBuilder).build)

    /**
     * @param x12 The X12 agreement content.
     * @return builder
     */
    inline def x12(args: Endofunction[com.pulumi.azurenative.logic.inputs.X12AgreementContentArgs.Builder]):
        com.pulumi.azurenative.logic.inputs.AgreementContentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.X12AgreementContentArgs.builder
      builder.x12(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.logic.inputs.AssemblyPropertiesArgs.Builder)
    /**
     * @param contentLink The content link.
     * @return builder
     */
    inline def contentLink(args: Endofunction[com.pulumi.azurenative.logic.inputs.ContentLinkArgs.Builder]):
        com.pulumi.azurenative.logic.inputs.AssemblyPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.ContentLinkArgs.builder
      builder.contentLink(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.logic.inputs.B2BPartnerContentArgs.Builder)
    /**
     * @param businessIdentities The list of partner business identities.
     * @return builder
     */
    inline def businessIdentities(args: Endofunction[com.pulumi.azurenative.logic.inputs.BusinessIdentityArgs.Builder]*):
        com.pulumi.azurenative.logic.inputs.B2BPartnerContentArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.logic.inputs.BusinessIdentityArgs.builder
      builder.businessIdentities(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.logic.inputs.BatchConfigurationPropertiesArgs.Builder)
    /**
     * @param releaseCriteria The batch release criteria.
     * @return builder
     */
    inline def releaseCriteria(args: Endofunction[com.pulumi.azurenative.logic.inputs.BatchReleaseCriteriaArgs.Builder]):
        com.pulumi.azurenative.logic.inputs.BatchConfigurationPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.BatchReleaseCriteriaArgs.builder
      builder.releaseCriteria(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.logic.inputs.BatchReleaseCriteriaArgs.Builder)
    /**
     * @param recurrence The recurrence.
     * @return builder
     */
    inline def recurrence(args: Endofunction[com.pulumi.azurenative.logic.inputs.WorkflowTriggerRecurrenceArgs.Builder]):
        com.pulumi.azurenative.logic.inputs.BatchReleaseCriteriaArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.WorkflowTriggerRecurrenceArgs.builder
      builder.recurrence(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.logic.inputs.EdifactAgreementContentArgs.Builder)
    /**
     * @param receiveAgreement The EDIFACT one-way receive agreement.
     * @return builder
     */
    inline def receiveAgreement(args: Endofunction[com.pulumi.azurenative.logic.inputs.EdifactOneWayAgreementArgs.Builder]):
        com.pulumi.azurenative.logic.inputs.EdifactAgreementContentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.EdifactOneWayAgreementArgs.builder
      builder.receiveAgreement(args(argsBuilder).build)

    /**
     * @param sendAgreement The EDIFACT one-way send agreement.
     * @return builder
     */
    inline def sendAgreement(args: Endofunction[com.pulumi.azurenative.logic.inputs.EdifactOneWayAgreementArgs.Builder]):
        com.pulumi.azurenative.logic.inputs.EdifactAgreementContentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.EdifactOneWayAgreementArgs.builder
      builder.sendAgreement(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.logic.inputs.EdifactOneWayAgreementArgs.Builder)
    /**
     * @param protocolSettings The EDIFACT protocol settings.
     * @return builder
     */
    inline def protocolSettings(args: Endofunction[com.pulumi.azurenative.logic.inputs.EdifactProtocolSettingsArgs.Builder]):
        com.pulumi.azurenative.logic.inputs.EdifactOneWayAgreementArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.EdifactProtocolSettingsArgs.builder
      builder.protocolSettings(args(argsBuilder).build)

    /**
     * @param receiverBusinessIdentity The receiver business identity
     * @return builder
     */
    inline def receiverBusinessIdentity(args: Endofunction[com.pulumi.azurenative.logic.inputs.BusinessIdentityArgs.Builder]):
        com.pulumi.azurenative.logic.inputs.EdifactOneWayAgreementArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.BusinessIdentityArgs.builder
      builder.receiverBusinessIdentity(args(argsBuilder).build)

    /**
     * @param senderBusinessIdentity The sender business identity
     * @return builder
     */
    inline def senderBusinessIdentity(args: Endofunction[com.pulumi.azurenative.logic.inputs.BusinessIdentityArgs.Builder]):
        com.pulumi.azurenative.logic.inputs.EdifactOneWayAgreementArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.BusinessIdentityArgs.builder
      builder.senderBusinessIdentity(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.logic.inputs.EdifactProtocolSettingsArgs.Builder)
    /**
     * @param acknowledgementSettings The EDIFACT acknowledgement settings.
     * @return builder
     */
    inline def acknowledgementSettings(args: Endofunction[com.pulumi.azurenative.logic.inputs.EdifactAcknowledgementSettingsArgs.Builder]):
        com.pulumi.azurenative.logic.inputs.EdifactProtocolSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.EdifactAcknowledgementSettingsArgs.builder
      builder.acknowledgementSettings(args(argsBuilder).build)

    /**
     * @param edifactDelimiterOverrides The EDIFACT delimiter override settings.
     * @return builder
     */
    inline def edifactDelimiterOverrides(args: Endofunction[com.pulumi.azurenative.logic.inputs.EdifactDelimiterOverrideArgs.Builder]*):
        com.pulumi.azurenative.logic.inputs.EdifactProtocolSettingsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.logic.inputs.EdifactDelimiterOverrideArgs.builder
      builder.edifactDelimiterOverrides(args.map(_(argsBuilder).build)*)

    /**
     * @param envelopeOverrides The EDIFACT envelope override settings.
     * @return builder
     */
    inline def envelopeOverrides(args: Endofunction[com.pulumi.azurenative.logic.inputs.EdifactEnvelopeOverrideArgs.Builder]*):
        com.pulumi.azurenative.logic.inputs.EdifactProtocolSettingsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.logic.inputs.EdifactEnvelopeOverrideArgs.builder
      builder.envelopeOverrides(args.map(_(argsBuilder).build)*)

    /**
     * @param envelopeSettings The EDIFACT envelope settings.
     * @return builder
     */
    inline def envelopeSettings(args: Endofunction[com.pulumi.azurenative.logic.inputs.EdifactEnvelopeSettingsArgs.Builder]):
        com.pulumi.azurenative.logic.inputs.EdifactProtocolSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.EdifactEnvelopeSettingsArgs.builder
      builder.envelopeSettings(args(argsBuilder).build)

    /**
     * @param framingSettings The EDIFACT framing settings.
     * @return builder
     */
    inline def framingSettings(args: Endofunction[com.pulumi.azurenative.logic.inputs.EdifactFramingSettingsArgs.Builder]):
        com.pulumi.azurenative.logic.inputs.EdifactProtocolSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.EdifactFramingSettingsArgs.builder
      builder.framingSettings(args(argsBuilder).build)

    /**
     * @param messageFilter The EDIFACT message filter.
     * @return builder
     */
    inline def messageFilter(args: Endofunction[com.pulumi.azurenative.logic.inputs.EdifactMessageFilterArgs.Builder]):
        com.pulumi.azurenative.logic.inputs.EdifactProtocolSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.EdifactMessageFilterArgs.builder
      builder.messageFilter(args(argsBuilder).build)

    /**
     * @param messageFilterList The EDIFACT message filter list.
     * @return builder
     */
    inline def messageFilterList(args: Endofunction[com.pulumi.azurenative.logic.inputs.EdifactMessageIdentifierArgs.Builder]*):
        com.pulumi.azurenative.logic.inputs.EdifactProtocolSettingsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.logic.inputs.EdifactMessageIdentifierArgs.builder
      builder.messageFilterList(args.map(_(argsBuilder).build)*)

    /**
     * @param processingSettings The EDIFACT processing Settings.
     * @return builder
     */
    inline def processingSettings(args: Endofunction[com.pulumi.azurenative.logic.inputs.EdifactProcessingSettingsArgs.Builder]):
        com.pulumi.azurenative.logic.inputs.EdifactProtocolSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.EdifactProcessingSettingsArgs.builder
      builder.processingSettings(args(argsBuilder).build)

    /**
     * @param schemaReferences The EDIFACT schema references.
     * @return builder
     */
    inline def schemaReferences(args: Endofunction[com.pulumi.azurenative.logic.inputs.EdifactSchemaReferenceArgs.Builder]*):
        com.pulumi.azurenative.logic.inputs.EdifactProtocolSettingsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.logic.inputs.EdifactSchemaReferenceArgs.builder
      builder.schemaReferences(args.map(_(argsBuilder).build)*)

    /**
     * @param validationOverrides The EDIFACT validation override settings.
     * @return builder
     */
    inline def validationOverrides(args: Endofunction[com.pulumi.azurenative.logic.inputs.EdifactValidationOverrideArgs.Builder]*):
        com.pulumi.azurenative.logic.inputs.EdifactProtocolSettingsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.logic.inputs.EdifactValidationOverrideArgs.builder
      builder.validationOverrides(args.map(_(argsBuilder).build)*)

    /**
     * @param validationSettings The EDIFACT validation settings.
     * @return builder
     */
    inline def validationSettings(args: Endofunction[com.pulumi.azurenative.logic.inputs.EdifactValidationSettingsArgs.Builder]):
        com.pulumi.azurenative.logic.inputs.EdifactProtocolSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.EdifactValidationSettingsArgs.builder
      builder.validationSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.logic.inputs.FlowAccessControlConfigurationArgs.Builder)
    /**
     * @param actions The access control configuration for workflow actions.
     * @return builder
     */
    inline def actions(args: Endofunction[com.pulumi.azurenative.logic.inputs.FlowAccessControlConfigurationPolicyArgs.Builder]):
        com.pulumi.azurenative.logic.inputs.FlowAccessControlConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.FlowAccessControlConfigurationPolicyArgs.builder
      builder.actions(args(argsBuilder).build)

    /**
     * @param contents The access control configuration for accessing workflow run contents.
     * @return builder
     */
    inline def contents(args: Endofunction[com.pulumi.azurenative.logic.inputs.FlowAccessControlConfigurationPolicyArgs.Builder]):
        com.pulumi.azurenative.logic.inputs.FlowAccessControlConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.FlowAccessControlConfigurationPolicyArgs.builder
      builder.contents(args(argsBuilder).build)

    /**
     * @param triggers The access control configuration for invoking workflow triggers.
     * @return builder
     */
    inline def triggers(args: Endofunction[com.pulumi.azurenative.logic.inputs.FlowAccessControlConfigurationPolicyArgs.Builder]):
        com.pulumi.azurenative.logic.inputs.FlowAccessControlConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.FlowAccessControlConfigurationPolicyArgs.builder
      builder.triggers(args(argsBuilder).build)

    /**
     * @param workflowManagement The access control configuration for workflow management.
     * @return builder
     */
    inline def workflowManagement(args: Endofunction[com.pulumi.azurenative.logic.inputs.FlowAccessControlConfigurationPolicyArgs.Builder]):
        com.pulumi.azurenative.logic.inputs.FlowAccessControlConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.FlowAccessControlConfigurationPolicyArgs.builder
      builder.workflowManagement(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.logic.inputs.FlowAccessControlConfigurationPolicyArgs.Builder)
    /**
     * @param allowedCallerIpAddresses The allowed caller IP address ranges.
     * @return builder
     */
    inline def allowedCallerIpAddresses(args: Endofunction[com.pulumi.azurenative.logic.inputs.IpAddressRangeArgs.Builder]*):
        com.pulumi.azurenative.logic.inputs.FlowAccessControlConfigurationPolicyArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.logic.inputs.IpAddressRangeArgs.builder
      builder.allowedCallerIpAddresses(args.map(_(argsBuilder).build)*)

    /**
     * @param openAuthenticationPolicies The authentication policies for workflow.
     * @return builder
     */
    inline def openAuthenticationPolicies(args: Endofunction[com.pulumi.azurenative.logic.inputs.OpenAuthenticationAccessPoliciesArgs.Builder]):
        com.pulumi.azurenative.logic.inputs.FlowAccessControlConfigurationPolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.OpenAuthenticationAccessPoliciesArgs.builder
      builder.openAuthenticationPolicies(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.logic.inputs.FlowEndpointsArgs.Builder)
    /**
     * @param accessEndpointIpAddresses The access endpoint ip address.
     * @return builder
     */
    inline def accessEndpointIpAddresses(args: Endofunction[com.pulumi.azurenative.logic.inputs.IpAddressArgs.Builder]*):
        com.pulumi.azurenative.logic.inputs.FlowEndpointsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.logic.inputs.IpAddressArgs.builder
      builder.accessEndpointIpAddresses(args.map(_(argsBuilder).build)*)

    /**
     * @param outgoingIpAddresses The outgoing ip address.
     * @return builder
     */
    inline def outgoingIpAddresses(args: Endofunction[com.pulumi.azurenative.logic.inputs.IpAddressArgs.Builder]*):
        com.pulumi.azurenative.logic.inputs.FlowEndpointsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.logic.inputs.IpAddressArgs.builder
      builder.outgoingIpAddresses(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.logic.inputs.FlowEndpointsConfigurationArgs.Builder)
    /**
     * @param connector The connector endpoints.
     * @return builder
     */
    inline def connector(args: Endofunction[com.pulumi.azurenative.logic.inputs.FlowEndpointsArgs.Builder]):
        com.pulumi.azurenative.logic.inputs.FlowEndpointsConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.FlowEndpointsArgs.builder
      builder.connector(args(argsBuilder).build)

    /**
     * @param workflow The workflow endpoints.
     * @return builder
     */
    inline def workflow(args: Endofunction[com.pulumi.azurenative.logic.inputs.FlowEndpointsArgs.Builder]):
        com.pulumi.azurenative.logic.inputs.FlowEndpointsConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.FlowEndpointsArgs.builder
      builder.workflow(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.logic.inputs.IntegrationServiceEnvironmenEncryptionConfigurationArgs.Builder)
    /**
     * @param encryptionKeyReference The encryption key reference.
     * @return builder
     */
    inline def encryptionKeyReference(args: Endofunction[com.pulumi.azurenative.logic.inputs.IntegrationServiceEnvironmenEncryptionKeyReferenceArgs.Builder]):
        com.pulumi.azurenative.logic.inputs.IntegrationServiceEnvironmenEncryptionConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.IntegrationServiceEnvironmenEncryptionKeyReferenceArgs.builder
      builder.encryptionKeyReference(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.logic.inputs.IntegrationServiceEnvironmenEncryptionKeyReferenceArgs.Builder)
    /**
     * @param keyVault The key vault reference.
     * @return builder
     */
    inline def keyVault(args: Endofunction[com.pulumi.azurenative.logic.inputs.ResourceReferenceArgs.Builder]):
        com.pulumi.azurenative.logic.inputs.IntegrationServiceEnvironmenEncryptionKeyReferenceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.ResourceReferenceArgs.builder
      builder.keyVault(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.logic.inputs.IntegrationServiceEnvironmentManagedApiDeploymentParametersArgs.Builder)
    /**
     * @param contentLinkDefinition The integration service environment managed api content link for deployment.
     * @return builder
     */
    inline def contentLinkDefinition(args: Endofunction[com.pulumi.azurenative.logic.inputs.ContentLinkArgs.Builder]):
        com.pulumi.azurenative.logic.inputs.IntegrationServiceEnvironmentManagedApiDeploymentParametersArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.ContentLinkArgs.builder
      builder.contentLinkDefinition(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.logic.inputs.IntegrationServiceEnvironmentPropertiesArgs.Builder)
    /**
     * @param encryptionConfiguration The encryption configuration.
     * @return builder
     */
    inline def encryptionConfiguration(args: Endofunction[com.pulumi.azurenative.logic.inputs.IntegrationServiceEnvironmenEncryptionConfigurationArgs.Builder]):
        com.pulumi.azurenative.logic.inputs.IntegrationServiceEnvironmentPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.IntegrationServiceEnvironmenEncryptionConfigurationArgs.builder
      builder.encryptionConfiguration(args(argsBuilder).build)

    /**
     * @param endpointsConfiguration The endpoints configuration.
     * @return builder
     */
    inline def endpointsConfiguration(args: Endofunction[com.pulumi.azurenative.logic.inputs.FlowEndpointsConfigurationArgs.Builder]):
        com.pulumi.azurenative.logic.inputs.IntegrationServiceEnvironmentPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.FlowEndpointsConfigurationArgs.builder
      builder.endpointsConfiguration(args(argsBuilder).build)

    /**
     * @param networkConfiguration The network configuration.
     * @return builder
     */
    inline def networkConfiguration(args: Endofunction[com.pulumi.azurenative.logic.inputs.NetworkConfigurationArgs.Builder]):
        com.pulumi.azurenative.logic.inputs.IntegrationServiceEnvironmentPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.NetworkConfigurationArgs.builder
      builder.networkConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.logic.inputs.KeyVaultKeyReferenceArgs.Builder)
    /**
     * @param keyVault The key vault reference.
     * @return builder
     */
    inline def keyVault(args: Endofunction[com.pulumi.azurenative.logic.inputs.KeyVaultKeyReferenceKeyVaultArgs.Builder]):
        com.pulumi.azurenative.logic.inputs.KeyVaultKeyReferenceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.KeyVaultKeyReferenceKeyVaultArgs.builder
      builder.keyVault(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.logic.inputs.ListIntegrationAccountKeyVaultKeysArgs.Builder)
    /**
     * @param keyVault The key vault reference.
     * @return builder
     */
    inline def keyVault(args: Endofunction[com.pulumi.azurenative.logic.inputs.KeyVaultReferenceArgs.Builder]):
        com.pulumi.azurenative.logic.inputs.ListIntegrationAccountKeyVaultKeysArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.KeyVaultReferenceArgs.builder
      builder.keyVault(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.logic.inputs.ListIntegrationAccountKeyVaultKeysPlainArgs.Builder)
    /**
     * @param keyVault The key vault reference.
     * @return builder
     */
    inline def keyVault(args: Endofunction[com.pulumi.azurenative.logic.inputs.KeyVaultReference.Builder]):
        com.pulumi.azurenative.logic.inputs.ListIntegrationAccountKeyVaultKeysPlainArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.KeyVaultReference.builder
      builder.keyVault(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.logic.inputs.NetworkConfigurationArgs.Builder)
    /**
     * @param accessEndpoint The access endpoint.
     * @return builder
     */
    inline def accessEndpoint(args: Endofunction[com.pulumi.azurenative.logic.inputs.IntegrationServiceEnvironmentAccessEndpointArgs.Builder]):
        com.pulumi.azurenative.logic.inputs.NetworkConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.IntegrationServiceEnvironmentAccessEndpointArgs.builder
      builder.accessEndpoint(args(argsBuilder).build)

    /**
     * @param subnets The subnets.
     * @return builder
     */
    inline def subnets(args: Endofunction[com.pulumi.azurenative.logic.inputs.ResourceReferenceArgs.Builder]*):
        com.pulumi.azurenative.logic.inputs.NetworkConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.logic.inputs.ResourceReferenceArgs.builder
      builder.subnets(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.logic.inputs.OpenAuthenticationAccessPoliciesArgs.Builder)
    /**
     * @param policies Open authentication policies.
     * @return builder
     */
    inline def policies(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.logic.inputs.OpenAuthenticationAccessPolicyArgs.Builder, com.pulumi.azurenative.logic.inputs.OpenAuthenticationAccessPolicyArgs]]):
        com.pulumi.azurenative.logic.inputs.OpenAuthenticationAccessPoliciesArgs.Builder =
      builder.policies(entries(MapEntries.empty(args => args(com.pulumi.azurenative.logic.inputs.OpenAuthenticationAccessPolicyArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.logic.inputs.OpenAuthenticationAccessPolicyArgs.Builder)
    /**
     * @param claims The access policy claims.
     * @return builder
     */
    inline def claims(args: Endofunction[com.pulumi.azurenative.logic.inputs.OpenAuthenticationPolicyClaimArgs.Builder]*):
        com.pulumi.azurenative.logic.inputs.OpenAuthenticationAccessPolicyArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.logic.inputs.OpenAuthenticationPolicyClaimArgs.builder
      builder.claims(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.logic.inputs.PartnerContentArgs.Builder)
    /**
     * @param b2b The B2B partner content.
     * @return builder
     */
    inline def b2b(args: Endofunction[com.pulumi.azurenative.logic.inputs.B2BPartnerContentArgs.Builder]):
        com.pulumi.azurenative.logic.inputs.PartnerContentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.B2BPartnerContentArgs.builder
      builder.b2b(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.logic.inputs.RecurrenceScheduleArgs.Builder)
    /**
     * @param monthlyOccurrences The monthly occurrences.
     * @return builder
     */
    inline def monthlyOccurrences(args: Endofunction[com.pulumi.azurenative.logic.inputs.RecurrenceScheduleOccurrenceArgs.Builder]*):
        com.pulumi.azurenative.logic.inputs.RecurrenceScheduleArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.logic.inputs.RecurrenceScheduleOccurrenceArgs.builder
      builder.monthlyOccurrences(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.logic.inputs.RosettaNetPipActivitySettingsArgs.Builder)
    /**
     * @param acknowledgmentOfReceiptSettings The RosettaNet ProcessConfiguration acknowledgement settings.
     * @return builder
     */
    inline def acknowledgmentOfReceiptSettings(args: Endofunction[com.pulumi.azurenative.logic.inputs.RosettaNetPipAcknowledgmentOfReceiptSettingsArgs.Builder]):
        com.pulumi.azurenative.logic.inputs.RosettaNetPipActivitySettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.RosettaNetPipAcknowledgmentOfReceiptSettingsArgs.builder
      builder.acknowledgmentOfReceiptSettings(args(argsBuilder).build)

    /**
     * @param activityBehavior The RosettaNet ProcessConfiguration activity behavior.
     * @return builder
     */
    inline def activityBehavior(args: Endofunction[com.pulumi.azurenative.logic.inputs.RosettaNetPipActivityBehaviorArgs.Builder]):
        com.pulumi.azurenative.logic.inputs.RosettaNetPipActivitySettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.RosettaNetPipActivityBehaviorArgs.builder
      builder.activityBehavior(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.logic.inputs.RosettaNetPipRoleSettingsArgs.Builder)
    /**
     * @param businessDocument The RosettaNet ProcessConfiguration business document.
     * @return builder
     */
    inline def businessDocument(args: Endofunction[com.pulumi.azurenative.logic.inputs.RosettaNetPipBusinessDocumentArgs.Builder]):
        com.pulumi.azurenative.logic.inputs.RosettaNetPipRoleSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.RosettaNetPipBusinessDocumentArgs.builder
      builder.businessDocument(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.logic.inputs.WorkflowTriggerRecurrenceArgs.Builder)
    /**
     * @param schedule The recurrence schedule.
     * @return builder
     */
    inline def schedule(args: Endofunction[com.pulumi.azurenative.logic.inputs.RecurrenceScheduleArgs.Builder]):
        com.pulumi.azurenative.logic.inputs.WorkflowTriggerRecurrenceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.RecurrenceScheduleArgs.builder
      builder.schedule(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.logic.inputs.X12AgreementContentArgs.Builder)
    /**
     * @param receiveAgreement The X12 one-way receive agreement.
     * @return builder
     */
    inline def receiveAgreement(args: Endofunction[com.pulumi.azurenative.logic.inputs.X12OneWayAgreementArgs.Builder]):
        com.pulumi.azurenative.logic.inputs.X12AgreementContentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.X12OneWayAgreementArgs.builder
      builder.receiveAgreement(args(argsBuilder).build)

    /**
     * @param sendAgreement The X12 one-way send agreement.
     * @return builder
     */
    inline def sendAgreement(args: Endofunction[com.pulumi.azurenative.logic.inputs.X12OneWayAgreementArgs.Builder]):
        com.pulumi.azurenative.logic.inputs.X12AgreementContentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.X12OneWayAgreementArgs.builder
      builder.sendAgreement(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.logic.inputs.X12OneWayAgreementArgs.Builder)
    /**
     * @param protocolSettings The X12 protocol settings.
     * @return builder
     */
    inline def protocolSettings(args: Endofunction[com.pulumi.azurenative.logic.inputs.X12ProtocolSettingsArgs.Builder]):
        com.pulumi.azurenative.logic.inputs.X12OneWayAgreementArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.X12ProtocolSettingsArgs.builder
      builder.protocolSettings(args(argsBuilder).build)

    /**
     * @param receiverBusinessIdentity The receiver business identity
     * @return builder
     */
    inline def receiverBusinessIdentity(args: Endofunction[com.pulumi.azurenative.logic.inputs.BusinessIdentityArgs.Builder]):
        com.pulumi.azurenative.logic.inputs.X12OneWayAgreementArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.BusinessIdentityArgs.builder
      builder.receiverBusinessIdentity(args(argsBuilder).build)

    /**
     * @param senderBusinessIdentity The sender business identity
     * @return builder
     */
    inline def senderBusinessIdentity(args: Endofunction[com.pulumi.azurenative.logic.inputs.BusinessIdentityArgs.Builder]):
        com.pulumi.azurenative.logic.inputs.X12OneWayAgreementArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.BusinessIdentityArgs.builder
      builder.senderBusinessIdentity(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.logic.inputs.X12ProtocolSettingsArgs.Builder)
    /**
     * @param acknowledgementSettings The X12 acknowledgment settings.
     * @return builder
     */
    inline def acknowledgementSettings(args: Endofunction[com.pulumi.azurenative.logic.inputs.X12AcknowledgementSettingsArgs.Builder]):
        com.pulumi.azurenative.logic.inputs.X12ProtocolSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.X12AcknowledgementSettingsArgs.builder
      builder.acknowledgementSettings(args(argsBuilder).build)

    /**
     * @param envelopeOverrides The X12 envelope override settings.
     * @return builder
     */
    inline def envelopeOverrides(args: Endofunction[com.pulumi.azurenative.logic.inputs.X12EnvelopeOverrideArgs.Builder]*):
        com.pulumi.azurenative.logic.inputs.X12ProtocolSettingsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.logic.inputs.X12EnvelopeOverrideArgs.builder
      builder.envelopeOverrides(args.map(_(argsBuilder).build)*)

    /**
     * @param envelopeSettings The X12 envelope settings.
     * @return builder
     */
    inline def envelopeSettings(args: Endofunction[com.pulumi.azurenative.logic.inputs.X12EnvelopeSettingsArgs.Builder]):
        com.pulumi.azurenative.logic.inputs.X12ProtocolSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.X12EnvelopeSettingsArgs.builder
      builder.envelopeSettings(args(argsBuilder).build)

    /**
     * @param framingSettings The X12 framing settings.
     * @return builder
     */
    inline def framingSettings(args: Endofunction[com.pulumi.azurenative.logic.inputs.X12FramingSettingsArgs.Builder]):
        com.pulumi.azurenative.logic.inputs.X12ProtocolSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.X12FramingSettingsArgs.builder
      builder.framingSettings(args(argsBuilder).build)

    /**
     * @param messageFilter The X12 message filter.
     * @return builder
     */
    inline def messageFilter(args: Endofunction[com.pulumi.azurenative.logic.inputs.X12MessageFilterArgs.Builder]):
        com.pulumi.azurenative.logic.inputs.X12ProtocolSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.X12MessageFilterArgs.builder
      builder.messageFilter(args(argsBuilder).build)

    /**
     * @param messageFilterList The X12 message filter list.
     * @return builder
     */
    inline def messageFilterList(args: Endofunction[com.pulumi.azurenative.logic.inputs.X12MessageIdentifierArgs.Builder]*):
        com.pulumi.azurenative.logic.inputs.X12ProtocolSettingsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.logic.inputs.X12MessageIdentifierArgs.builder
      builder.messageFilterList(args.map(_(argsBuilder).build)*)

    /**
     * @param processingSettings The X12 processing settings.
     * @return builder
     */
    inline def processingSettings(args: Endofunction[com.pulumi.azurenative.logic.inputs.X12ProcessingSettingsArgs.Builder]):
        com.pulumi.azurenative.logic.inputs.X12ProtocolSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.X12ProcessingSettingsArgs.builder
      builder.processingSettings(args(argsBuilder).build)

    /**
     * @param schemaReferences The X12 schema references.
     * @return builder
     */
    inline def schemaReferences(args: Endofunction[com.pulumi.azurenative.logic.inputs.X12SchemaReferenceArgs.Builder]*):
        com.pulumi.azurenative.logic.inputs.X12ProtocolSettingsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.logic.inputs.X12SchemaReferenceArgs.builder
      builder.schemaReferences(args.map(_(argsBuilder).build)*)

    /**
     * @param securitySettings The X12 security settings.
     * @return builder
     */
    inline def securitySettings(args: Endofunction[com.pulumi.azurenative.logic.inputs.X12SecuritySettingsArgs.Builder]):
        com.pulumi.azurenative.logic.inputs.X12ProtocolSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.X12SecuritySettingsArgs.builder
      builder.securitySettings(args(argsBuilder).build)

    /**
     * @param validationOverrides The X12 validation override settings.
     * @return builder
     */
    inline def validationOverrides(args: Endofunction[com.pulumi.azurenative.logic.inputs.X12ValidationOverrideArgs.Builder]*):
        com.pulumi.azurenative.logic.inputs.X12ProtocolSettingsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.logic.inputs.X12ValidationOverrideArgs.builder
      builder.validationOverrides(args.map(_(argsBuilder).build)*)

    /**
     * @param validationSettings The X12 validation settings.
     * @return builder
     */
    inline def validationSettings(args: Endofunction[com.pulumi.azurenative.logic.inputs.X12ValidationSettingsArgs.Builder]):
        com.pulumi.azurenative.logic.inputs.X12ProtocolSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.X12ValidationSettingsArgs.builder
      builder.validationSettings(args(argsBuilder).build)

    /**
     * @param x12DelimiterOverrides The X12 delimiter override settings.
     * @return builder
     */
    inline def x12DelimiterOverrides(args: Endofunction[com.pulumi.azurenative.logic.inputs.X12DelimiterOverridesArgs.Builder]*):
        com.pulumi.azurenative.logic.inputs.X12ProtocolSettingsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.logic.inputs.X12DelimiterOverridesArgs.builder
      builder.x12DelimiterOverrides(args.map(_(argsBuilder).build)*)
