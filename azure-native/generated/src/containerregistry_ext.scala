package org.ukiba.ko_pulumi
package azurenative

object containerregistry_ext:
  extension (builder: com.pulumi.azurenative.containerregistry.ArchifeArgs.Builder)
    /**
     * @param packageSource The package source of the archive.
     * @return builder
     */
    inline def packageSource(args: Endofunction[com.pulumi.azurenative.containerregistry.inputs.ArchivePackageSourcePropertiesArgs.Builder]):
        com.pulumi.azurenative.containerregistry.ArchifeArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerregistry.inputs.ArchivePackageSourcePropertiesArgs.builder
      builder.packageSource(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.containerregistry.ConnectedRegistryArgs.Builder)
    /**
     * @param garbageCollection The garbage collection properties of the connected registry.
     * @return builder
     */
    inline def garbageCollection(args: Endofunction[com.pulumi.azurenative.containerregistry.inputs.GarbageCollectionPropertiesArgs.Builder]):
        com.pulumi.azurenative.containerregistry.ConnectedRegistryArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerregistry.inputs.GarbageCollectionPropertiesArgs.builder
      builder.garbageCollection(args(argsBuilder).build)

    /**
     * @param logging The logging properties of the connected registry.
     * @return builder
     */
    inline def logging(args: Endofunction[com.pulumi.azurenative.containerregistry.inputs.LoggingPropertiesArgs.Builder]):
        com.pulumi.azurenative.containerregistry.ConnectedRegistryArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerregistry.inputs.LoggingPropertiesArgs.builder
      builder.logging(args(argsBuilder).build)

    /**
     * @param parent The parent of the connected registry.
     * @return builder
     */
    inline def parent(args: Endofunction[com.pulumi.azurenative.containerregistry.inputs.ParentPropertiesArgs.Builder]):
        com.pulumi.azurenative.containerregistry.ConnectedRegistryArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerregistry.inputs.ParentPropertiesArgs.builder
      builder.parent(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.containerregistry.CredentialSetArgs.Builder)
    /**
     * @param authCredentials List of authentication credentials stored for an upstream.
     * Usually consists of a primary and an optional secondary credential.
     * @return builder
     */
    inline def authCredentials(args: Endofunction[com.pulumi.azurenative.containerregistry.inputs.AuthCredentialArgs.Builder]*):
        com.pulumi.azurenative.containerregistry.CredentialSetArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.containerregistry.inputs.AuthCredentialArgs.builder
      builder.authCredentials(args.map(_(argsBuilder).build)*)

    /**
     * @param identity Identities associated with the resource. This is used to access the KeyVault secrets.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.containerregistry.inputs.IdentityPropertiesArgs.Builder]):
        com.pulumi.azurenative.containerregistry.CredentialSetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerregistry.inputs.IdentityPropertiesArgs.builder
      builder.identity(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.containerregistry.ExportPipelineArgs.Builder)
    /**
     * @param identity The identity of the export pipeline.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.containerregistry.inputs.IdentityPropertiesArgs.Builder]):
        com.pulumi.azurenative.containerregistry.ExportPipelineArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerregistry.inputs.IdentityPropertiesArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param target The target properties of the export pipeline.
     * @return builder
     */
    inline def target(args: Endofunction[com.pulumi.azurenative.containerregistry.inputs.ExportPipelineTargetPropertiesArgs.Builder]):
        com.pulumi.azurenative.containerregistry.ExportPipelineArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerregistry.inputs.ExportPipelineTargetPropertiesArgs.builder
      builder.target(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.containerregistry.ImportPipelineArgs.Builder)
    /**
     * @param identity The identity of the import pipeline.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.containerregistry.inputs.IdentityPropertiesArgs.Builder]):
        com.pulumi.azurenative.containerregistry.ImportPipelineArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerregistry.inputs.IdentityPropertiesArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param source The source properties of the import pipeline.
     * @return builder
     */
    inline def source(args: Endofunction[com.pulumi.azurenative.containerregistry.inputs.ImportPipelineSourcePropertiesArgs.Builder]):
        com.pulumi.azurenative.containerregistry.ImportPipelineArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerregistry.inputs.ImportPipelineSourcePropertiesArgs.builder
      builder.source(args(argsBuilder).build)

    /**
     * @param trigger The properties that describe the trigger of the import pipeline.
     * @return builder
     */
    inline def trigger(args: Endofunction[com.pulumi.azurenative.containerregistry.inputs.PipelineTriggerPropertiesArgs.Builder]):
        com.pulumi.azurenative.containerregistry.ImportPipelineArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerregistry.inputs.PipelineTriggerPropertiesArgs.builder
      builder.trigger(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.containerregistry.PipelineRunArgs.Builder)
    /**
     * @param request The request parameters for a pipeline run.
     * @return builder
     */
    inline def request(args: Endofunction[com.pulumi.azurenative.containerregistry.inputs.PipelineRunRequestArgs.Builder]):
        com.pulumi.azurenative.containerregistry.PipelineRunArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerregistry.inputs.PipelineRunRequestArgs.builder
      builder.request(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.containerregistry.PrivateEndpointConnectionArgs.Builder)
    /**
     * @param privateEndpoint The resource of private endpoint.
     * @return builder
     */
    inline def privateEndpoint(args: Endofunction[com.pulumi.azurenative.containerregistry.inputs.PrivateEndpointArgs.Builder]):
        com.pulumi.azurenative.containerregistry.PrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerregistry.inputs.PrivateEndpointArgs.builder
      builder.privateEndpoint(args(argsBuilder).build)

    /**
     * @param privateLinkServiceConnectionState A collection of information about the state of the connection between service consumer and provider.
     * @return builder
     */
    inline def privateLinkServiceConnectionState(args: Endofunction[com.pulumi.azurenative.containerregistry.inputs.PrivateLinkServiceConnectionStateArgs.Builder]):
        com.pulumi.azurenative.containerregistry.PrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerregistry.inputs.PrivateLinkServiceConnectionStateArgs.builder
      builder.privateLinkServiceConnectionState(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.containerregistry.RegistryArgs.Builder)
    /**
     * @param encryption The encryption settings of container registry.
     * @return builder
     */
    inline def encryption(args: Endofunction[com.pulumi.azurenative.containerregistry.inputs.EncryptionPropertyArgs.Builder]):
        com.pulumi.azurenative.containerregistry.RegistryArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerregistry.inputs.EncryptionPropertyArgs.builder
      builder.encryption(args(argsBuilder).build)

    /**
     * @param identity The identity of the container registry.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.containerregistry.inputs.IdentityPropertiesArgs.Builder]):
        com.pulumi.azurenative.containerregistry.RegistryArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerregistry.inputs.IdentityPropertiesArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param networkRuleSet The network rule set for a container registry.
     * @return builder
     */
    inline def networkRuleSet(args: Endofunction[com.pulumi.azurenative.containerregistry.inputs.NetworkRuleSetArgs.Builder]):
        com.pulumi.azurenative.containerregistry.RegistryArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerregistry.inputs.NetworkRuleSetArgs.builder
      builder.networkRuleSet(args(argsBuilder).build)

    /**
     * @param policies The policies for a container registry.
     * @return builder
     */
    inline def policies(args: Endofunction[com.pulumi.azurenative.containerregistry.inputs.PoliciesArgs.Builder]):
        com.pulumi.azurenative.containerregistry.RegistryArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerregistry.inputs.PoliciesArgs.builder
      builder.policies(args(argsBuilder).build)

    /**
     * @param sku The SKU of the container registry.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.containerregistry.inputs.SkuArgs.Builder]):
        com.pulumi.azurenative.containerregistry.RegistryArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerregistry.inputs.SkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.containerregistry.TaskArgs.Builder)
    /**
     * @param agentConfiguration The machine configuration of the run agent.
     * @return builder
     */
    inline def agentConfiguration(args: Endofunction[com.pulumi.azurenative.containerregistry.inputs.AgentPropertiesArgs.Builder]):
        com.pulumi.azurenative.containerregistry.TaskArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerregistry.inputs.AgentPropertiesArgs.builder
      builder.agentConfiguration(args(argsBuilder).build)

    /**
     * @param credentials The properties that describes a set of credentials that will be used when this run is invoked.
     * @return builder
     */
    inline def credentials(args: Endofunction[com.pulumi.azurenative.containerregistry.inputs.CredentialsArgs.Builder]):
        com.pulumi.azurenative.containerregistry.TaskArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerregistry.inputs.CredentialsArgs.builder
      builder.credentials(args(argsBuilder).build)

    /**
     * @param identity Identity for the resource.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.containerregistry.inputs.IdentityPropertiesArgs.Builder]):
        com.pulumi.azurenative.containerregistry.TaskArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerregistry.inputs.IdentityPropertiesArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param platform The platform properties against which the run has to happen.
     * @return builder
     */
    inline def platform(args: Endofunction[com.pulumi.azurenative.containerregistry.inputs.PlatformPropertiesArgs.Builder]):
        com.pulumi.azurenative.containerregistry.TaskArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerregistry.inputs.PlatformPropertiesArgs.builder
      builder.platform(args(argsBuilder).build)

    /**
     * @param trigger The properties that describe all triggers for the task.
     * @return builder
     */
    inline def trigger(args: Endofunction[com.pulumi.azurenative.containerregistry.inputs.TriggerPropertiesArgs.Builder]):
        com.pulumi.azurenative.containerregistry.TaskArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerregistry.inputs.TriggerPropertiesArgs.builder
      builder.trigger(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.containerregistry.TaskRunArgs.Builder)
    /**
     * @param identity Identity for the resource.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.containerregistry.inputs.IdentityPropertiesArgs.Builder]):
        com.pulumi.azurenative.containerregistry.TaskRunArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerregistry.inputs.IdentityPropertiesArgs.builder
      builder.identity(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.containerregistry.TokenArgs.Builder)
    /**
     * @param credentials The credentials that can be used for authenticating the token.
     * @return builder
     */
    inline def credentials(args: Endofunction[com.pulumi.azurenative.containerregistry.inputs.TokenCredentialsPropertiesArgs.Builder]):
        com.pulumi.azurenative.containerregistry.TokenArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerregistry.inputs.TokenCredentialsPropertiesArgs.builder
      builder.credentials(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.containerregistry.inputs.CredentialsArgs.Builder)
    /**
     * @param customRegistries Describes the credential parameters for accessing other custom registries. The key
     * for the dictionary item will be the registry login server (myregistry.azurecr.io) and
     * the value of the item will be the registry credentials for accessing the registry.
     * @return builder
     */
    inline def customRegistries(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.containerregistry.inputs.CustomRegistryCredentialsArgs.Builder, com.pulumi.azurenative.containerregistry.inputs.CustomRegistryCredentialsArgs]]):
        com.pulumi.azurenative.containerregistry.inputs.CredentialsArgs.Builder =
      builder.customRegistries(entries(MapEntries.empty(args => args(com.pulumi.azurenative.containerregistry.inputs.CustomRegistryCredentialsArgs.builder).build)).asJava)

    /**
     * @param sourceRegistry Describes the credential parameters for accessing the source registry.
     * @return builder
     */
    inline def sourceRegistry(args: Endofunction[com.pulumi.azurenative.containerregistry.inputs.SourceRegistryCredentialsArgs.Builder]):
        com.pulumi.azurenative.containerregistry.inputs.CredentialsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerregistry.inputs.SourceRegistryCredentialsArgs.builder
      builder.sourceRegistry(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.containerregistry.inputs.CustomRegistryCredentialsArgs.Builder)
    /**
     * @param password The password for logging into the custom registry. The password is a secret
     * object that allows multiple ways of providing the value for it.
     * @return builder
     */
    inline def password(args: Endofunction[com.pulumi.azurenative.containerregistry.inputs.SecretObjectArgs.Builder]):
        com.pulumi.azurenative.containerregistry.inputs.CustomRegistryCredentialsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerregistry.inputs.SecretObjectArgs.builder
      builder.password(args(argsBuilder).build)

    /**
     * @param userName The username for logging into the custom registry.
     * @return builder
     */
    inline def userName(args: Endofunction[com.pulumi.azurenative.containerregistry.inputs.SecretObjectArgs.Builder]):
        com.pulumi.azurenative.containerregistry.inputs.CustomRegistryCredentialsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerregistry.inputs.SecretObjectArgs.builder
      builder.userName(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.containerregistry.inputs.DockerBuildRequestArgs.Builder)
    /**
     * @param agentConfiguration The machine configuration of the run agent.
     * @return builder
     */
    inline def agentConfiguration(args: Endofunction[com.pulumi.azurenative.containerregistry.inputs.AgentPropertiesArgs.Builder]):
        com.pulumi.azurenative.containerregistry.inputs.DockerBuildRequestArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerregistry.inputs.AgentPropertiesArgs.builder
      builder.agentConfiguration(args(argsBuilder).build)

    /**
     * @param arguments The collection of override arguments to be used when executing the run.
     * @return builder
     */
    inline def arguments(args: Endofunction[com.pulumi.azurenative.containerregistry.inputs.ArgumentArgs.Builder]*):
        com.pulumi.azurenative.containerregistry.inputs.DockerBuildRequestArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.containerregistry.inputs.ArgumentArgs.builder
      builder.arguments(args.map(_(argsBuilder).build)*)

    /**
     * @param credentials The properties that describes a set of credentials that will be used when this run is invoked.
     * @return builder
     */
    inline def credentials(args: Endofunction[com.pulumi.azurenative.containerregistry.inputs.CredentialsArgs.Builder]):
        com.pulumi.azurenative.containerregistry.inputs.DockerBuildRequestArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerregistry.inputs.CredentialsArgs.builder
      builder.credentials(args(argsBuilder).build)

    /**
     * @param platform The platform properties against which the run has to happen.
     * @return builder
     */
    inline def platform(args: Endofunction[com.pulumi.azurenative.containerregistry.inputs.PlatformPropertiesArgs.Builder]):
        com.pulumi.azurenative.containerregistry.inputs.DockerBuildRequestArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerregistry.inputs.PlatformPropertiesArgs.builder
      builder.platform(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.containerregistry.inputs.DockerBuildStepArgs.Builder)
    /**
     * @param arguments The collection of override arguments to be used when executing this build step.
     * @return builder
     */
    inline def arguments(args: Endofunction[com.pulumi.azurenative.containerregistry.inputs.ArgumentArgs.Builder]*):
        com.pulumi.azurenative.containerregistry.inputs.DockerBuildStepArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.containerregistry.inputs.ArgumentArgs.builder
      builder.arguments(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.containerregistry.inputs.EncodedTaskRunRequestArgs.Builder)
    /**
     * @param agentConfiguration The machine configuration of the run agent.
     * @return builder
     */
    inline def agentConfiguration(args: Endofunction[com.pulumi.azurenative.containerregistry.inputs.AgentPropertiesArgs.Builder]):
        com.pulumi.azurenative.containerregistry.inputs.EncodedTaskRunRequestArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerregistry.inputs.AgentPropertiesArgs.builder
      builder.agentConfiguration(args(argsBuilder).build)

    /**
     * @param credentials The properties that describes a set of credentials that will be used when this run is invoked.
     * @return builder
     */
    inline def credentials(args: Endofunction[com.pulumi.azurenative.containerregistry.inputs.CredentialsArgs.Builder]):
        com.pulumi.azurenative.containerregistry.inputs.EncodedTaskRunRequestArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerregistry.inputs.CredentialsArgs.builder
      builder.credentials(args(argsBuilder).build)

    /**
     * @param platform The platform properties against which the run has to happen.
     * @return builder
     */
    inline def platform(args: Endofunction[com.pulumi.azurenative.containerregistry.inputs.PlatformPropertiesArgs.Builder]):
        com.pulumi.azurenative.containerregistry.inputs.EncodedTaskRunRequestArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerregistry.inputs.PlatformPropertiesArgs.builder
      builder.platform(args(argsBuilder).build)

    /**
     * @param values The collection of overridable values that can be passed when running a task.
     * @return builder
     */
    inline def values(args: Endofunction[com.pulumi.azurenative.containerregistry.inputs.SetValueArgs.Builder]*):
        com.pulumi.azurenative.containerregistry.inputs.EncodedTaskRunRequestArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.containerregistry.inputs.SetValueArgs.builder
      builder.values(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.containerregistry.inputs.EncodedTaskStepArgs.Builder)
    /**
     * @param values The collection of overridable values that can be passed when running a task.
     * @return builder
     */
    inline def values(args: Endofunction[com.pulumi.azurenative.containerregistry.inputs.SetValueArgs.Builder]*):
        com.pulumi.azurenative.containerregistry.inputs.EncodedTaskStepArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.containerregistry.inputs.SetValueArgs.builder
      builder.values(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.containerregistry.inputs.EncryptionPropertyArgs.Builder)
    /**
     * @param keyVaultProperties Key vault properties.
     * @return builder
     */
    inline def keyVaultProperties(args: Endofunction[com.pulumi.azurenative.containerregistry.inputs.KeyVaultPropertiesArgs.Builder]):
        com.pulumi.azurenative.containerregistry.inputs.EncryptionPropertyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerregistry.inputs.KeyVaultPropertiesArgs.builder
      builder.keyVaultProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.containerregistry.inputs.FileTaskRunRequestArgs.Builder)
    /**
     * @param agentConfiguration The machine configuration of the run agent.
     * @return builder
     */
    inline def agentConfiguration(args: Endofunction[com.pulumi.azurenative.containerregistry.inputs.AgentPropertiesArgs.Builder]):
        com.pulumi.azurenative.containerregistry.inputs.FileTaskRunRequestArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerregistry.inputs.AgentPropertiesArgs.builder
      builder.agentConfiguration(args(argsBuilder).build)

    /**
     * @param credentials The properties that describes a set of credentials that will be used when this run is invoked.
     * @return builder
     */
    inline def credentials(args: Endofunction[com.pulumi.azurenative.containerregistry.inputs.CredentialsArgs.Builder]):
        com.pulumi.azurenative.containerregistry.inputs.FileTaskRunRequestArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerregistry.inputs.CredentialsArgs.builder
      builder.credentials(args(argsBuilder).build)

    /**
     * @param platform The platform properties against which the run has to happen.
     * @return builder
     */
    inline def platform(args: Endofunction[com.pulumi.azurenative.containerregistry.inputs.PlatformPropertiesArgs.Builder]):
        com.pulumi.azurenative.containerregistry.inputs.FileTaskRunRequestArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerregistry.inputs.PlatformPropertiesArgs.builder
      builder.platform(args(argsBuilder).build)

    /**
     * @param values The collection of overridable values that can be passed when running a task.
     * @return builder
     */
    inline def values(args: Endofunction[com.pulumi.azurenative.containerregistry.inputs.SetValueArgs.Builder]*):
        com.pulumi.azurenative.containerregistry.inputs.FileTaskRunRequestArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.containerregistry.inputs.SetValueArgs.builder
      builder.values(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.containerregistry.inputs.FileTaskStepArgs.Builder)
    /**
     * @param values The collection of overridable values that can be passed when running a task.
     * @return builder
     */
    inline def values(args: Endofunction[com.pulumi.azurenative.containerregistry.inputs.SetValueArgs.Builder]*):
        com.pulumi.azurenative.containerregistry.inputs.FileTaskStepArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.containerregistry.inputs.SetValueArgs.builder
      builder.values(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.containerregistry.inputs.IdentityPropertiesArgs.Builder)
    /**
     * @param userAssignedIdentities The list of user identities associated with the resource. The user identity
     * dictionary key references will be ARM resource ids in the form:
     * &#39;/subscriptions/{subscriptionId}/resourceGroups/{resourceGroupName}/
     *     providers/Microsoft.ManagedIdentity/userAssignedIdentities/{identityName}&#39;.
     * @return builder
     */
    inline def userAssignedIdentities(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.containerregistry.inputs.UserIdentityPropertiesArgs.Builder, com.pulumi.azurenative.containerregistry.inputs.UserIdentityPropertiesArgs]]):
        com.pulumi.azurenative.containerregistry.inputs.IdentityPropertiesArgs.Builder =
      builder.userAssignedIdentities(entries(MapEntries.empty(args => args(com.pulumi.azurenative.containerregistry.inputs.UserIdentityPropertiesArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.containerregistry.inputs.NetworkRuleSetArgs.Builder)
    /**
     * @param ipRules The IP ACL rules.
     * @return builder
     */
    inline def ipRules(args: Endofunction[com.pulumi.azurenative.containerregistry.inputs.IPRuleArgs.Builder]*):
        com.pulumi.azurenative.containerregistry.inputs.NetworkRuleSetArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.containerregistry.inputs.IPRuleArgs.builder
      builder.ipRules(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.containerregistry.inputs.OverrideTaskStepPropertiesArgs.Builder)
    /**
     * @param arguments Gets or sets the collection of override arguments to be used when
     * executing a build step.
     * @return builder
     */
    inline def arguments(args: Endofunction[com.pulumi.azurenative.containerregistry.inputs.ArgumentArgs.Builder]*):
        com.pulumi.azurenative.containerregistry.inputs.OverrideTaskStepPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.containerregistry.inputs.ArgumentArgs.builder
      builder.arguments(args.map(_(argsBuilder).build)*)

    /**
     * @param values The collection of overridable values that can be passed when running a Task.
     * @return builder
     */
    inline def values(args: Endofunction[com.pulumi.azurenative.containerregistry.inputs.SetValueArgs.Builder]*):
        com.pulumi.azurenative.containerregistry.inputs.OverrideTaskStepPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.containerregistry.inputs.SetValueArgs.builder
      builder.values(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.containerregistry.inputs.ParentPropertiesArgs.Builder)
    /**
     * @param syncProperties The sync properties of the connected registry with its parent.
     * @return builder
     */
    inline def syncProperties(args: Endofunction[com.pulumi.azurenative.containerregistry.inputs.SyncPropertiesArgs.Builder]):
        com.pulumi.azurenative.containerregistry.inputs.ParentPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerregistry.inputs.SyncPropertiesArgs.builder
      builder.syncProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.containerregistry.inputs.PipelineRunRequestArgs.Builder)
    /**
     * @param source The source properties of the pipeline run.
     * @return builder
     */
    inline def source(args: Endofunction[com.pulumi.azurenative.containerregistry.inputs.PipelineRunSourcePropertiesArgs.Builder]):
        com.pulumi.azurenative.containerregistry.inputs.PipelineRunRequestArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerregistry.inputs.PipelineRunSourcePropertiesArgs.builder
      builder.source(args(argsBuilder).build)

    /**
     * @param target The target properties of the pipeline run.
     * @return builder
     */
    inline def target(args: Endofunction[com.pulumi.azurenative.containerregistry.inputs.PipelineRunTargetPropertiesArgs.Builder]):
        com.pulumi.azurenative.containerregistry.inputs.PipelineRunRequestArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerregistry.inputs.PipelineRunTargetPropertiesArgs.builder
      builder.target(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.containerregistry.inputs.PipelineTriggerPropertiesArgs.Builder)
    /**
     * @param sourceTrigger The source trigger properties of the pipeline.
     * @return builder
     */
    inline def sourceTrigger(args: Endofunction[com.pulumi.azurenative.containerregistry.inputs.PipelineSourceTriggerPropertiesArgs.Builder]):
        com.pulumi.azurenative.containerregistry.inputs.PipelineTriggerPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerregistry.inputs.PipelineSourceTriggerPropertiesArgs.builder
      builder.sourceTrigger(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.containerregistry.inputs.PoliciesArgs.Builder)
    /**
     * @param azureADAuthenticationAsArmPolicy The policy for using ARM audience token for a container registry.
     * @return builder
     */
    inline def azureADAuthenticationAsArmPolicy(args: Endofunction[com.pulumi.azurenative.containerregistry.inputs.AzureADAuthenticationAsArmPolicyArgs.Builder]):
        com.pulumi.azurenative.containerregistry.inputs.PoliciesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerregistry.inputs.AzureADAuthenticationAsArmPolicyArgs.builder
      builder.azureADAuthenticationAsArmPolicy(args(argsBuilder).build)

    /**
     * @param exportPolicy The export policy for a container registry.
     * @return builder
     */
    inline def exportPolicy(args: Endofunction[com.pulumi.azurenative.containerregistry.inputs.ExportPolicyArgs.Builder]):
        com.pulumi.azurenative.containerregistry.inputs.PoliciesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerregistry.inputs.ExportPolicyArgs.builder
      builder.exportPolicy(args(argsBuilder).build)

    /**
     * @param quarantinePolicy The quarantine policy for a container registry.
     * @return builder
     */
    inline def quarantinePolicy(args: Endofunction[com.pulumi.azurenative.containerregistry.inputs.QuarantinePolicyArgs.Builder]):
        com.pulumi.azurenative.containerregistry.inputs.PoliciesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerregistry.inputs.QuarantinePolicyArgs.builder
      builder.quarantinePolicy(args(argsBuilder).build)

    /**
     * @param retentionPolicy The retention policy for a container registry.
     * @return builder
     */
    inline def retentionPolicy(args: Endofunction[com.pulumi.azurenative.containerregistry.inputs.RetentionPolicyArgs.Builder]):
        com.pulumi.azurenative.containerregistry.inputs.PoliciesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerregistry.inputs.RetentionPolicyArgs.builder
      builder.retentionPolicy(args(argsBuilder).build)

    /**
     * @param softDeletePolicy The soft delete policy for a container registry.
     * @return builder
     */
    inline def softDeletePolicy(args: Endofunction[com.pulumi.azurenative.containerregistry.inputs.SoftDeletePolicyArgs.Builder]):
        com.pulumi.azurenative.containerregistry.inputs.PoliciesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerregistry.inputs.SoftDeletePolicyArgs.builder
      builder.softDeletePolicy(args(argsBuilder).build)

    /**
     * @param trustPolicy The content trust policy for a container registry.
     * @return builder
     */
    inline def trustPolicy(args: Endofunction[com.pulumi.azurenative.containerregistry.inputs.TrustPolicyArgs.Builder]):
        com.pulumi.azurenative.containerregistry.inputs.PoliciesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerregistry.inputs.TrustPolicyArgs.builder
      builder.trustPolicy(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.containerregistry.inputs.SourcePropertiesArgs.Builder)
    /**
     * @param sourceControlAuthProperties The authorization properties for accessing the source code repository and to set up
     * webhooks for notifications.
     * @return builder
     */
    inline def sourceControlAuthProperties(args: Endofunction[com.pulumi.azurenative.containerregistry.inputs.AuthInfoArgs.Builder]):
        com.pulumi.azurenative.containerregistry.inputs.SourcePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerregistry.inputs.AuthInfoArgs.builder
      builder.sourceControlAuthProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.containerregistry.inputs.SourceTriggerArgs.Builder)
    /**
     * @param sourceRepository The properties that describes the source(code) for the task.
     * @return builder
     */
    inline def sourceRepository(args: Endofunction[com.pulumi.azurenative.containerregistry.inputs.SourcePropertiesArgs.Builder]):
        com.pulumi.azurenative.containerregistry.inputs.SourceTriggerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerregistry.inputs.SourcePropertiesArgs.builder
      builder.sourceRepository(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.containerregistry.inputs.TaskRunRequestArgs.Builder)
    /**
     * @param overrideTaskStepProperties Set of overridable parameters that can be passed when running a Task.
     * @return builder
     */
    inline def overrideTaskStepProperties(args: Endofunction[com.pulumi.azurenative.containerregistry.inputs.OverrideTaskStepPropertiesArgs.Builder]):
        com.pulumi.azurenative.containerregistry.inputs.TaskRunRequestArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerregistry.inputs.OverrideTaskStepPropertiesArgs.builder
      builder.overrideTaskStepProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.containerregistry.inputs.TokenCredentialsPropertiesArgs.Builder)
    inline def certificates(args: Endofunction[com.pulumi.azurenative.containerregistry.inputs.TokenCertificateArgs.Builder]*):
        com.pulumi.azurenative.containerregistry.inputs.TokenCredentialsPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.containerregistry.inputs.TokenCertificateArgs.builder
      builder.certificates(args.map(_(argsBuilder).build)*)

    inline def passwords(args: Endofunction[com.pulumi.azurenative.containerregistry.inputs.TokenPasswordArgs.Builder]*):
        com.pulumi.azurenative.containerregistry.inputs.TokenCredentialsPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.containerregistry.inputs.TokenPasswordArgs.builder
      builder.passwords(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.containerregistry.inputs.TriggerPropertiesArgs.Builder)
    /**
     * @param baseImageTrigger The trigger based on base image dependencies.
     * @return builder
     */
    inline def baseImageTrigger(args: Endofunction[com.pulumi.azurenative.containerregistry.inputs.BaseImageTriggerArgs.Builder]):
        com.pulumi.azurenative.containerregistry.inputs.TriggerPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerregistry.inputs.BaseImageTriggerArgs.builder
      builder.baseImageTrigger(args(argsBuilder).build)

    /**
     * @param sourceTriggers The collection of triggers based on source code repository.
     * @return builder
     */
    inline def sourceTriggers(args: Endofunction[com.pulumi.azurenative.containerregistry.inputs.SourceTriggerArgs.Builder]*):
        com.pulumi.azurenative.containerregistry.inputs.TriggerPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.containerregistry.inputs.SourceTriggerArgs.builder
      builder.sourceTriggers(args.map(_(argsBuilder).build)*)

    /**
     * @param timerTriggers The collection of timer triggers.
     * @return builder
     */
    inline def timerTriggers(args: Endofunction[com.pulumi.azurenative.containerregistry.inputs.TimerTriggerArgs.Builder]*):
        com.pulumi.azurenative.containerregistry.inputs.TriggerPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.containerregistry.inputs.TimerTriggerArgs.builder
      builder.timerTriggers(args.map(_(argsBuilder).build)*)
