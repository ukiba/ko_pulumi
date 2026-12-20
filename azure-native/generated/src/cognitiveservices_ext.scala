package org.ukiba.ko_pulumi
package azurenative

object cognitiveservices_ext:
  extension (builder: com.pulumi.azurenative.cognitiveservices.AccountArgs.Builder)
    /**
     * @param identity Identity for the resource.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.IdentityArgs.Builder]):
        com.pulumi.azurenative.cognitiveservices.AccountArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.IdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param properties Properties of Cognitive Services account.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.AccountPropertiesArgs.Builder]):
        com.pulumi.azurenative.cognitiveservices.AccountArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.AccountPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

    /**
     * @param sku The resource model definition representing SKU
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.SkuArgs.Builder]):
        com.pulumi.azurenative.cognitiveservices.AccountArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.SkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cognitiveservices.AccountCapabilityHostArgs.Builder)
    /**
     * @param capabilityHostProperties [Required] Additional attributes of the entity.
     * @return builder
     */
    inline def capabilityHostProperties(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.CapabilityHostArgs.Builder]):
        com.pulumi.azurenative.cognitiveservices.AccountCapabilityHostArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.CapabilityHostArgs.builder
      builder.capabilityHostProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cognitiveservices.AgentApplicationArgs.Builder)
    /**
     * @param properties [Required] Additional attributes of the entity.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.AgenticApplicationPropertiesArgs.Builder]):
        com.pulumi.azurenative.cognitiveservices.AgentApplicationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.AgenticApplicationPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cognitiveservices.CommitmentPlanArgs.Builder)
    /**
     * @param properties Properties of Cognitive Services account commitment plan.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.CommitmentPlanPropertiesArgs.Builder]):
        com.pulumi.azurenative.cognitiveservices.CommitmentPlanArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.CommitmentPlanPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

    /**
     * @param sku The resource model definition representing SKU
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.SkuArgs.Builder]):
        com.pulumi.azurenative.cognitiveservices.CommitmentPlanArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.SkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cognitiveservices.DeploymentArgs.Builder)
    /**
     * @param properties Properties of Cognitive Services account deployment.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.DeploymentPropertiesArgs.Builder]):
        com.pulumi.azurenative.cognitiveservices.DeploymentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.DeploymentPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

    /**
     * @param sku The resource model definition representing SKU
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.SkuArgs.Builder]):
        com.pulumi.azurenative.cognitiveservices.DeploymentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.SkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cognitiveservices.EncryptionScopeArgs.Builder)
    /**
     * @param properties Properties of Cognitive Services EncryptionScope.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.EncryptionScopePropertiesArgs.Builder]):
        com.pulumi.azurenative.cognitiveservices.EncryptionScopeArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.EncryptionScopePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cognitiveservices.ManagedNetworkSettingArgs.Builder)
    /**
     * @param properties The properties of the managed network settings of a cognitive services account.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.ManagedNetworkSettingsPropertiesArgs.Builder]):
        com.pulumi.azurenative.cognitiveservices.ManagedNetworkSettingArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.ManagedNetworkSettingsPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cognitiveservices.PrivateEndpointConnectionArgs.Builder)
    /**
     * @param properties Resource properties.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.PrivateEndpointConnectionPropertiesArgs.Builder]):
        com.pulumi.azurenative.cognitiveservices.PrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.PrivateEndpointConnectionPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cognitiveservices.ProjectArgs.Builder)
    /**
     * @param identity Identity for the resource.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.IdentityArgs.Builder]):
        com.pulumi.azurenative.cognitiveservices.ProjectArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.IdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param properties Properties of Cognitive Services project.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.ProjectPropertiesArgs.Builder]):
        com.pulumi.azurenative.cognitiveservices.ProjectArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.ProjectPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cognitiveservices.ProjectCapabilityHostArgs.Builder)
    /**
     * @param projectCapabilityHostProperties [Required] Additional attributes of the entity.
     * @return builder
     */
    inline def projectCapabilityHostProperties(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.ProjectCapabilityHostArgs.Builder]):
        com.pulumi.azurenative.cognitiveservices.ProjectCapabilityHostArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.ProjectCapabilityHostArgs.builder
      builder.projectCapabilityHostProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cognitiveservices.RaiBlocklistArgs.Builder)
    /**
     * @param properties Properties of Cognitive Services RaiBlocklist.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.RaiBlocklistPropertiesArgs.Builder]):
        com.pulumi.azurenative.cognitiveservices.RaiBlocklistArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.RaiBlocklistPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cognitiveservices.RaiBlocklistItemArgs.Builder)
    /**
     * @param properties Properties of Cognitive Services RaiBlocklist Item.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.RaiBlocklistItemPropertiesArgs.Builder]):
        com.pulumi.azurenative.cognitiveservices.RaiBlocklistItemArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.RaiBlocklistItemPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cognitiveservices.RaiExternalSafetyProviderArgs.Builder)
    /**
     * @param properties Properties of Cognitive Services Rai External Safety provider.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.RaiExternalSafetyProviderSchemaPropertiesArgs.Builder]):
        com.pulumi.azurenative.cognitiveservices.RaiExternalSafetyProviderArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.RaiExternalSafetyProviderSchemaPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cognitiveservices.RaiPolicyArgs.Builder)
    /**
     * @param properties Properties of Cognitive Services RaiPolicy.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.RaiPolicyPropertiesArgs.Builder]):
        com.pulumi.azurenative.cognitiveservices.RaiPolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.RaiPolicyPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cognitiveservices.RaiToolLabelArgs.Builder)
    /**
     * @param properties Properties of the RAI Tool Label.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.RaiToolLabelPropertiesArgs.Builder]):
        com.pulumi.azurenative.cognitiveservices.RaiToolLabelArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.RaiToolLabelPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cognitiveservices.RaiTopicArgs.Builder)
    /**
     * @param properties Properties of Cognitive Services Rai Topic.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.RaiTopicPropertiesArgs.Builder]):
        com.pulumi.azurenative.cognitiveservices.RaiTopicArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.RaiTopicPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cognitiveservices.SharedCommitmentPlanArgs.Builder)
    /**
     * @param properties Properties of Cognitive Services account commitment plan.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.CommitmentPlanPropertiesArgs.Builder]):
        com.pulumi.azurenative.cognitiveservices.SharedCommitmentPlanArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.CommitmentPlanPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

    /**
     * @param sku The resource model definition representing SKU
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.SkuArgs.Builder]):
        com.pulumi.azurenative.cognitiveservices.SharedCommitmentPlanArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.SkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cognitiveservices.SubscriptionRaiPolicyArgs.Builder)
    /**
     * @param properties Properties of Cognitive Services RaiPolicy.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.RaiPolicyPropertiesArgs.Builder]):
        com.pulumi.azurenative.cognitiveservices.SubscriptionRaiPolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.RaiPolicyPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cognitiveservices.inputs.AccessKeyAuthTypeConnectionPropertiesArgs.Builder)
    inline def credentials(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.ConnectionAccessKeyArgs.Builder]):
        com.pulumi.azurenative.cognitiveservices.inputs.AccessKeyAuthTypeConnectionPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.ConnectionAccessKeyArgs.builder
      builder.credentials(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cognitiveservices.inputs.AccountKeyAuthTypeConnectionPropertiesArgs.Builder)
    /**
     * @param credentials Account key object for connection credential.
     * @return builder
     */
    inline def credentials(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.ConnectionAccountKeyArgs.Builder]):
        com.pulumi.azurenative.cognitiveservices.inputs.AccountKeyAuthTypeConnectionPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.ConnectionAccountKeyArgs.builder
      builder.credentials(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cognitiveservices.inputs.AccountPropertiesArgs.Builder)
    /**
     * @param amlWorkspace The user owned AML account properties.
     * @return builder
     */
    inline def amlWorkspace(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.UserOwnedAmlWorkspaceArgs.Builder]):
        com.pulumi.azurenative.cognitiveservices.inputs.AccountPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.UserOwnedAmlWorkspaceArgs.builder
      builder.amlWorkspace(args(argsBuilder).build)

    /**
     * @param apiProperties The api properties for special APIs.
     * @return builder
     */
    inline def apiProperties(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.ApiPropertiesArgs.Builder]):
        com.pulumi.azurenative.cognitiveservices.inputs.AccountPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.ApiPropertiesArgs.builder
      builder.apiProperties(args(argsBuilder).build)

    /**
     * @param encryption The encryption properties for this resource.
     * @return builder
     */
    inline def encryption(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.EncryptionArgs.Builder]):
        com.pulumi.azurenative.cognitiveservices.inputs.AccountPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.EncryptionArgs.builder
      builder.encryption(args(argsBuilder).build)

    /**
     * @param locations The multiregion settings of Cognitive Services account.
     * @return builder
     */
    inline def locations(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.MultiRegionSettingsArgs.Builder]):
        com.pulumi.azurenative.cognitiveservices.inputs.AccountPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.MultiRegionSettingsArgs.builder
      builder.locations(args(argsBuilder).build)

    /**
     * @param networkAcls A collection of rules governing the accessibility from specific network locations.
     * @return builder
     */
    inline def networkAcls(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.NetworkRuleSetArgs.Builder]):
        com.pulumi.azurenative.cognitiveservices.inputs.AccountPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.NetworkRuleSetArgs.builder
      builder.networkAcls(args(argsBuilder).build)

    inline def networkInjections(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.NetworkInjectionArgs.Builder]*):
        com.pulumi.azurenative.cognitiveservices.inputs.AccountPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.NetworkInjectionArgs.builder
      builder.networkInjections(args.map(_(argsBuilder).build)*)

    /**
     * @param raiMonitorConfig Cognitive Services Rai Monitor Config.
     * @return builder
     */
    inline def raiMonitorConfig(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.RaiMonitorConfigArgs.Builder]):
        com.pulumi.azurenative.cognitiveservices.inputs.AccountPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.RaiMonitorConfigArgs.builder
      builder.raiMonitorConfig(args(argsBuilder).build)

    /**
     * @param userOwnedStorage The storage accounts for this resource.
     * @return builder
     */
    inline def userOwnedStorage(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.UserOwnedStorageArgs.Builder]*):
        com.pulumi.azurenative.cognitiveservices.inputs.AccountPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.UserOwnedStorageArgs.builder
      builder.userOwnedStorage(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.cognitiveservices.inputs.AgenticApplicationPropertiesArgs.Builder)
    /**
     * @param agentIdentityBlueprint The EntraId Agentic Blueprint of the application.
     * @return builder
     */
    inline def agentIdentityBlueprint(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.AssignedIdentityArgs.Builder]):
        com.pulumi.azurenative.cognitiveservices.inputs.AgenticApplicationPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.AssignedIdentityArgs.builder
      builder.agentIdentityBlueprint(args(argsBuilder).build)

    /**
     * @param agents The list of agent definitions comprising this application, returned as references to the objects under the parent project; use this to obtain a flat list of all agent-version pairs represented by this application.
     * @return builder
     */
    inline def agents(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.AgentReferencePropertiesArgs.Builder]*):
        com.pulumi.azurenative.cognitiveservices.inputs.AgenticApplicationPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.AgentReferencePropertiesArgs.builder
      builder.agents(args.map(_(argsBuilder).build)*)

    /**
     * @param defaultInstanceIdentity The (default) agent instance identity of the application.
     * @return builder
     */
    inline def defaultInstanceIdentity(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.AssignedIdentityArgs.Builder]):
        com.pulumi.azurenative.cognitiveservices.inputs.AgenticApplicationPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.AssignedIdentityArgs.builder
      builder.defaultInstanceIdentity(args(argsBuilder).build)

    /**
     * @param trafficRoutingPolicy Gets or sets the traffic routing policy for the application&#39;s deployments.
     * @return builder
     */
    inline def trafficRoutingPolicy(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.ApplicationTrafficRoutingPolicyArgs.Builder]):
        com.pulumi.azurenative.cognitiveservices.inputs.AgenticApplicationPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.ApplicationTrafficRoutingPolicyArgs.builder
      builder.trafficRoutingPolicy(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cognitiveservices.inputs.ApiKeyAuthConnectionPropertiesArgs.Builder)
    /**
     * @param credentials Api key object for connection credential.
     * @return builder
     */
    inline def credentials(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.ConnectionApiKeyArgs.Builder]):
        com.pulumi.azurenative.cognitiveservices.inputs.ApiKeyAuthConnectionPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.ConnectionApiKeyArgs.builder
      builder.credentials(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cognitiveservices.inputs.ApplicationTrafficRoutingPolicyArgs.Builder)
    /**
     * @param rules Gets or sets the collection of traffic routing rules.
     * @return builder
     */
    inline def rules(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.TrafficRoutingRuleArgs.Builder]*):
        com.pulumi.azurenative.cognitiveservices.inputs.ApplicationTrafficRoutingPolicyArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.TrafficRoutingRuleArgs.builder
      builder.rules(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.cognitiveservices.inputs.CommitmentPlanPropertiesArgs.Builder)
    /**
     * @param current Cognitive Services account commitment period.
     * @return builder
     */
    inline def current(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.CommitmentPeriodArgs.Builder]):
        com.pulumi.azurenative.cognitiveservices.inputs.CommitmentPlanPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.CommitmentPeriodArgs.builder
      builder.current(args(argsBuilder).build)

    /**
     * @param next Cognitive Services account commitment period.
     * @return builder
     */
    inline def next(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.CommitmentPeriodArgs.Builder]):
        com.pulumi.azurenative.cognitiveservices.inputs.CommitmentPlanPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.CommitmentPeriodArgs.builder
      builder.next(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cognitiveservices.inputs.CustomKeysConnectionPropertiesArgs.Builder)
    /**
     * @param credentials Custom Keys credential object
     * @return builder
     */
    inline def credentials(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.CustomKeysArgs.Builder]):
        com.pulumi.azurenative.cognitiveservices.inputs.CustomKeysConnectionPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.CustomKeysArgs.builder
      builder.credentials(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cognitiveservices.inputs.DeploymentPropertiesArgs.Builder)
    /**
     * @param capacitySettings Internal use only.
     * @return builder
     */
    inline def capacitySettings(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.DeploymentCapacitySettingsArgs.Builder]):
        com.pulumi.azurenative.cognitiveservices.inputs.DeploymentPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.DeploymentCapacitySettingsArgs.builder
      builder.capacitySettings(args(argsBuilder).build)

    /**
     * @param model Properties of Cognitive Services account deployment model.
     * @return builder
     */
    inline def model(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.DeploymentModelArgs.Builder]):
        com.pulumi.azurenative.cognitiveservices.inputs.DeploymentPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.DeploymentModelArgs.builder
      builder.model(args(argsBuilder).build)

    /**
     * @param scaleSettings Properties of Cognitive Services account deployment model. (Deprecated, please use Deployment.sku instead.)
     * @return builder
     */
    inline def scaleSettings(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.DeploymentScaleSettingsArgs.Builder]):
        com.pulumi.azurenative.cognitiveservices.inputs.DeploymentPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.DeploymentScaleSettingsArgs.builder
      builder.scaleSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cognitiveservices.inputs.EncryptionArgs.Builder)
    /**
     * @param keyVaultProperties Properties of KeyVault
     * @return builder
     */
    inline def keyVaultProperties(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.KeyVaultPropertiesArgs.Builder]):
        com.pulumi.azurenative.cognitiveservices.inputs.EncryptionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.KeyVaultPropertiesArgs.builder
      builder.keyVaultProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cognitiveservices.inputs.EncryptionScopePropertiesArgs.Builder)
    /**
     * @param keyVaultProperties Properties of KeyVault
     * @return builder
     */
    inline def keyVaultProperties(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.KeyVaultPropertiesArgs.Builder]):
        com.pulumi.azurenative.cognitiveservices.inputs.EncryptionScopePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.KeyVaultPropertiesArgs.builder
      builder.keyVaultProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cognitiveservices.inputs.HostedAgentDeploymentArgs.Builder)
    /**
     * @param agents Returns a flat list of agent:version deployed in this deployment.
     * @return builder
     */
    inline def agents(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.VersionedAgentReferenceArgs.Builder]*):
        com.pulumi.azurenative.cognitiveservices.inputs.HostedAgentDeploymentArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.VersionedAgentReferenceArgs.builder
      builder.agents(args.map(_(argsBuilder).build)*)

    /**
     * @param protocols Gets or sets the supported protocol types and versions exposed by this deployment.
     * @return builder
     */
    inline def protocols(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.AgentProtocolVersionArgs.Builder]*):
        com.pulumi.azurenative.cognitiveservices.inputs.HostedAgentDeploymentArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.AgentProtocolVersionArgs.builder
      builder.protocols(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.cognitiveservices.inputs.ManagedAgentDeploymentArgs.Builder)
    /**
     * @param agents Returns a flat list of agent:version deployed in this deployment.
     * @return builder
     */
    inline def agents(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.VersionedAgentReferenceArgs.Builder]*):
        com.pulumi.azurenative.cognitiveservices.inputs.ManagedAgentDeploymentArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.VersionedAgentReferenceArgs.builder
      builder.agents(args.map(_(argsBuilder).build)*)

    /**
     * @param protocols Gets or sets the supported protocol types and versions exposed by this deployment.
     * @return builder
     */
    inline def protocols(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.AgentProtocolVersionArgs.Builder]*):
        com.pulumi.azurenative.cognitiveservices.inputs.ManagedAgentDeploymentArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.AgentProtocolVersionArgs.builder
      builder.protocols(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.cognitiveservices.inputs.ManagedIdentityAuthTypeConnectionPropertiesArgs.Builder)
    inline def credentials(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.ConnectionManagedIdentityArgs.Builder]):
        com.pulumi.azurenative.cognitiveservices.inputs.ManagedIdentityAuthTypeConnectionPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.ConnectionManagedIdentityArgs.builder
      builder.credentials(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cognitiveservices.inputs.ManagedNetworkSettingsExArgs.Builder)
    /**
     * @param status Status of the Provisioning for the managed network of a cognitive services account.
     * @return builder
     */
    inline def status(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.ManagedNetworkProvisionStatusArgs.Builder]):
        com.pulumi.azurenative.cognitiveservices.inputs.ManagedNetworkSettingsExArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.ManagedNetworkProvisionStatusArgs.builder
      builder.status(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cognitiveservices.inputs.ManagedNetworkSettingsPropertiesArgs.Builder)
    /**
     * @param managedNetwork Managed Network settings for a cognitive services account.
     * @return builder
     */
    inline def managedNetwork(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.ManagedNetworkSettingsExArgs.Builder]):
        com.pulumi.azurenative.cognitiveservices.inputs.ManagedNetworkSettingsPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.ManagedNetworkSettingsExArgs.builder
      builder.managedNetwork(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cognitiveservices.inputs.MultiRegionSettingsArgs.Builder)
    inline def regions(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.RegionSettingArgs.Builder]*):
        com.pulumi.azurenative.cognitiveservices.inputs.MultiRegionSettingsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.RegionSettingArgs.builder
      builder.regions(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.cognitiveservices.inputs.NetworkRuleSetArgs.Builder)
    /**
     * @param ipRules The list of IP address rules.
     * @return builder
     */
    inline def ipRules(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.IpRuleArgs.Builder]*):
        com.pulumi.azurenative.cognitiveservices.inputs.NetworkRuleSetArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.IpRuleArgs.builder
      builder.ipRules(args.map(_(argsBuilder).build)*)

    /**
     * @param virtualNetworkRules The list of virtual network rules.
     * @return builder
     */
    inline def virtualNetworkRules(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.VirtualNetworkRuleArgs.Builder]*):
        com.pulumi.azurenative.cognitiveservices.inputs.NetworkRuleSetArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.VirtualNetworkRuleArgs.builder
      builder.virtualNetworkRules(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.cognitiveservices.inputs.OAuth2AuthTypeConnectionPropertiesArgs.Builder)
    /**
     * @param credentials ClientId and ClientSecret are required. Other properties are optional
     * depending on each OAuth2 provider&#39;s implementation.
     * @return builder
     */
    inline def credentials(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.ConnectionOAuth2Args.Builder]):
        com.pulumi.azurenative.cognitiveservices.inputs.OAuth2AuthTypeConnectionPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.ConnectionOAuth2Args.builder
      builder.credentials(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cognitiveservices.inputs.PATAuthTypeConnectionPropertiesArgs.Builder)
    inline def credentials(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.ConnectionPersonalAccessTokenArgs.Builder]):
        com.pulumi.azurenative.cognitiveservices.inputs.PATAuthTypeConnectionPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.ConnectionPersonalAccessTokenArgs.builder
      builder.credentials(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cognitiveservices.inputs.PrivateEndpointConnectionPropertiesArgs.Builder)
    /**
     * @param privateLinkServiceConnectionState A collection of information about the state of the connection between service consumer and provider.
     * @return builder
     */
    inline def privateLinkServiceConnectionState(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.PrivateLinkServiceConnectionStateArgs.Builder]):
        com.pulumi.azurenative.cognitiveservices.inputs.PrivateEndpointConnectionPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.PrivateLinkServiceConnectionStateArgs.builder
      builder.privateLinkServiceConnectionState(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cognitiveservices.inputs.PrivateEndpointOutboundRuleArgs.Builder)
    /**
     * @param destination Private Endpoint destination.
     * @return builder
     */
    inline def destination(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.PrivateEndpointOutboundRuleDestinationArgs.Builder]):
        com.pulumi.azurenative.cognitiveservices.inputs.PrivateEndpointOutboundRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.PrivateEndpointOutboundRuleDestinationArgs.builder
      builder.destination(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cognitiveservices.inputs.RaiPolicyPropertiesArgs.Builder)
    /**
     * @param contentFilters The list of Content Filters.
     * @return builder
     */
    inline def contentFilters(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.RaiPolicyContentFilterArgs.Builder]*):
        com.pulumi.azurenative.cognitiveservices.inputs.RaiPolicyPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.RaiPolicyContentFilterArgs.builder
      builder.contentFilters(args.map(_(argsBuilder).build)*)

    /**
     * @param customBlocklists The list of custom Blocklist.
     * @return builder
     */
    inline def customBlocklists(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.CustomBlocklistConfigArgs.Builder]*):
        com.pulumi.azurenative.cognitiveservices.inputs.RaiPolicyPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.CustomBlocklistConfigArgs.builder
      builder.customBlocklists(args.map(_(argsBuilder).build)*)

    /**
     * @param safetyProviders The list of Safety Providers.
     * @return builder
     */
    inline def safetyProviders(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.SafetyProviderConfigArgs.Builder]*):
        com.pulumi.azurenative.cognitiveservices.inputs.RaiPolicyPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.SafetyProviderConfigArgs.builder
      builder.safetyProviders(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.cognitiveservices.inputs.RaiToolLabelPropertiesArgs.Builder)
    /**
     * @param accountScope Account-level tool label definition.
     * @return builder
     */
    inline def accountScope(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.RaiToolLabelPropertiesAccountScopeArgs.Builder]):
        com.pulumi.azurenative.cognitiveservices.inputs.RaiToolLabelPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.RaiToolLabelPropertiesAccountScopeArgs.builder
      builder.accountScope(args(argsBuilder).build)

    /**
     * @param projectScopes List of project-level tool label definitions.
     * @return builder
     */
    inline def projectScopes(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.RaiToolLabelPropertiesProjectScopesItemArgs.Builder]*):
        com.pulumi.azurenative.cognitiveservices.inputs.RaiToolLabelPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.RaiToolLabelPropertiesProjectScopesItemArgs.builder
      builder.projectScopes(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.cognitiveservices.inputs.SASAuthTypeConnectionPropertiesArgs.Builder)
    inline def credentials(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.ConnectionSharedAccessSignatureArgs.Builder]):
        com.pulumi.azurenative.cognitiveservices.inputs.SASAuthTypeConnectionPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.ConnectionSharedAccessSignatureArgs.builder
      builder.credentials(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cognitiveservices.inputs.ServicePrincipalAuthTypeConnectionPropertiesArgs.Builder)
    inline def credentials(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.ConnectionServicePrincipalArgs.Builder]):
        com.pulumi.azurenative.cognitiveservices.inputs.ServicePrincipalAuthTypeConnectionPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.ConnectionServicePrincipalArgs.builder
      builder.credentials(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cognitiveservices.inputs.ServiceTagOutboundRuleArgs.Builder)
    /**
     * @param destination Service Tag destination.
     * @return builder
     */
    inline def destination(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.ServiceTagOutboundRuleDestinationArgs.Builder]):
        com.pulumi.azurenative.cognitiveservices.inputs.ServiceTagOutboundRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.ServiceTagOutboundRuleDestinationArgs.builder
      builder.destination(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.cognitiveservices.inputs.UsernamePasswordAuthTypeConnectionPropertiesArgs.Builder)
    inline def credentials(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.ConnectionUsernamePasswordArgs.Builder]):
        com.pulumi.azurenative.cognitiveservices.inputs.UsernamePasswordAuthTypeConnectionPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.ConnectionUsernamePasswordArgs.builder
      builder.credentials(args(argsBuilder).build)
