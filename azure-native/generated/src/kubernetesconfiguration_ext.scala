package org.ukiba.ko_pulumi
package azurenative

object kubernetesconfiguration_ext:
  extension (builder: com.pulumi.azurenative.kubernetesconfiguration.ExtensionArgs.Builder)
    /**
     * @param aksAssignedIdentity Identity of the Extension resource in an AKS cluster
     * @return builder
     */
    inline def aksAssignedIdentity(args: Endofunction[com.pulumi.azurenative.kubernetesconfiguration.inputs.ExtensionAksAssignedIdentityArgs.Builder]):
        com.pulumi.azurenative.kubernetesconfiguration.ExtensionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.kubernetesconfiguration.inputs.ExtensionAksAssignedIdentityArgs.builder
      builder.aksAssignedIdentity(args(argsBuilder).build)

    /**
     * @param identity Identity of the Extension resource
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.kubernetesconfiguration.inputs.IdentityArgs.Builder]):
        com.pulumi.azurenative.kubernetesconfiguration.ExtensionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.kubernetesconfiguration.inputs.IdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param plan The plan information.
     * @return builder
     */
    inline def plan(args: Endofunction[com.pulumi.azurenative.kubernetesconfiguration.inputs.PlanArgs.Builder]):
        com.pulumi.azurenative.kubernetesconfiguration.ExtensionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.kubernetesconfiguration.inputs.PlanArgs.builder
      builder.plan(args(argsBuilder).build)

    /**
     * @param scope Scope at which the extension is installed.
     * @return builder
     */
    inline def scope(args: Endofunction[com.pulumi.azurenative.kubernetesconfiguration.inputs.ScopeArgs.Builder]):
        com.pulumi.azurenative.kubernetesconfiguration.ExtensionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.kubernetesconfiguration.inputs.ScopeArgs.builder
      builder.scope(args(argsBuilder).build)

    /**
     * @param statuses Status from this extension.
     * @return builder
     */
    inline def statuses(args: Endofunction[com.pulumi.azurenative.kubernetesconfiguration.inputs.ExtensionStatusArgs.Builder]*):
        com.pulumi.azurenative.kubernetesconfiguration.ExtensionArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.kubernetesconfiguration.inputs.ExtensionStatusArgs.builder
      builder.statuses(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.kubernetesconfiguration.FluxConfigurationArgs.Builder)
    /**
     * @param azureBlob Parameters to reconcile to the AzureBlob source kind type.
     * @return builder
     */
    inline def azureBlob(args: Endofunction[com.pulumi.azurenative.kubernetesconfiguration.inputs.AzureBlobDefinitionArgs.Builder]):
        com.pulumi.azurenative.kubernetesconfiguration.FluxConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.kubernetesconfiguration.inputs.AzureBlobDefinitionArgs.builder
      builder.azureBlob(args(argsBuilder).build)

    /**
     * @param bucket Parameters to reconcile to the Bucket source kind type.
     * @return builder
     */
    inline def bucket(args: Endofunction[com.pulumi.azurenative.kubernetesconfiguration.inputs.BucketDefinitionArgs.Builder]):
        com.pulumi.azurenative.kubernetesconfiguration.FluxConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.kubernetesconfiguration.inputs.BucketDefinitionArgs.builder
      builder.bucket(args(argsBuilder).build)

    /**
     * @param gitRepository Parameters to reconcile to the GitRepository source kind type.
     * @return builder
     */
    inline def gitRepository(args: Endofunction[com.pulumi.azurenative.kubernetesconfiguration.inputs.GitRepositoryDefinitionArgs.Builder]):
        com.pulumi.azurenative.kubernetesconfiguration.FluxConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.kubernetesconfiguration.inputs.GitRepositoryDefinitionArgs.builder
      builder.gitRepository(args(argsBuilder).build)

    /**
     * @param kustomizations Array of kustomizations used to reconcile the artifact pulled by the source type on the cluster.
     * @return builder
     */
    inline def kustomizations(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.kubernetesconfiguration.inputs.KustomizationDefinitionArgs.Builder, com.pulumi.azurenative.kubernetesconfiguration.inputs.KustomizationDefinitionArgs]]):
        com.pulumi.azurenative.kubernetesconfiguration.FluxConfigurationArgs.Builder =
      builder.kustomizations(entries(MapEntries.empty(args => args(com.pulumi.azurenative.kubernetesconfiguration.inputs.KustomizationDefinitionArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.kubernetesconfiguration.PrivateEndpointConnectionArgs.Builder)
    /**
     * @param privateLinkServiceConnectionState A collection of information about the state of the connection between service consumer and provider.
     * @return builder
     */
    inline def privateLinkServiceConnectionState(args: Endofunction[com.pulumi.azurenative.kubernetesconfiguration.inputs.PrivateLinkServiceConnectionStateArgs.Builder]):
        com.pulumi.azurenative.kubernetesconfiguration.PrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.kubernetesconfiguration.inputs.PrivateLinkServiceConnectionStateArgs.builder
      builder.privateLinkServiceConnectionState(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.kubernetesconfiguration.PrivateLinkScopeArgs.Builder)
    /**
     * @param properties Properties that define a Azure Arc PrivateLinkScope resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.kubernetesconfiguration.inputs.KubernetesConfigurationPrivateLinkScopePropertiesArgs.Builder]):
        com.pulumi.azurenative.kubernetesconfiguration.PrivateLinkScopeArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.kubernetesconfiguration.inputs.KubernetesConfigurationPrivateLinkScopePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.kubernetesconfiguration.SourceControlConfigurationArgs.Builder)
    /**
     * @param helmOperatorProperties Properties for Helm operator.
     * @return builder
     */
    inline def helmOperatorProperties(args: Endofunction[com.pulumi.azurenative.kubernetesconfiguration.inputs.HelmOperatorPropertiesArgs.Builder]):
        com.pulumi.azurenative.kubernetesconfiguration.SourceControlConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.kubernetesconfiguration.inputs.HelmOperatorPropertiesArgs.builder
      builder.helmOperatorProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.kubernetesconfiguration.inputs.AzureBlobDefinitionArgs.Builder)
    /**
     * @param managedIdentity Parameters to authenticate using a Managed Identity.
     * @return builder
     */
    inline def managedIdentity(args: Endofunction[com.pulumi.azurenative.kubernetesconfiguration.inputs.ManagedIdentityDefinitionArgs.Builder]):
        com.pulumi.azurenative.kubernetesconfiguration.inputs.AzureBlobDefinitionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.kubernetesconfiguration.inputs.ManagedIdentityDefinitionArgs.builder
      builder.managedIdentity(args(argsBuilder).build)

    /**
     * @param servicePrincipal Parameters to authenticate using Service Principal.
     * @return builder
     */
    inline def servicePrincipal(args: Endofunction[com.pulumi.azurenative.kubernetesconfiguration.inputs.ServicePrincipalDefinitionArgs.Builder]):
        com.pulumi.azurenative.kubernetesconfiguration.inputs.AzureBlobDefinitionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.kubernetesconfiguration.inputs.ServicePrincipalDefinitionArgs.builder
      builder.servicePrincipal(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.kubernetesconfiguration.inputs.GitRepositoryDefinitionArgs.Builder)
    /**
     * @param repositoryRef The source reference for the GitRepository object.
     * @return builder
     */
    inline def repositoryRef(args: Endofunction[com.pulumi.azurenative.kubernetesconfiguration.inputs.RepositoryRefDefinitionArgs.Builder]):
        com.pulumi.azurenative.kubernetesconfiguration.inputs.GitRepositoryDefinitionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.kubernetesconfiguration.inputs.RepositoryRefDefinitionArgs.builder
      builder.repositoryRef(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.kubernetesconfiguration.inputs.KustomizationDefinitionArgs.Builder)
    /**
     * @param postBuild Used for variable substitution for this Kustomization after kustomize build.
     * @return builder
     */
    inline def postBuild(args: Endofunction[com.pulumi.azurenative.kubernetesconfiguration.inputs.PostBuildDefinitionArgs.Builder]):
        com.pulumi.azurenative.kubernetesconfiguration.inputs.KustomizationDefinitionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.kubernetesconfiguration.inputs.PostBuildDefinitionArgs.builder
      builder.postBuild(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.kubernetesconfiguration.inputs.PostBuildDefinitionArgs.Builder)
    /**
     * @param substituteFrom Array of ConfigMaps/Secrets from which the variables are substituted for this Kustomization.
     * @return builder
     */
    inline def substituteFrom(args: Endofunction[com.pulumi.azurenative.kubernetesconfiguration.inputs.SubstituteFromDefinitionArgs.Builder]*):
        com.pulumi.azurenative.kubernetesconfiguration.inputs.PostBuildDefinitionArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.kubernetesconfiguration.inputs.SubstituteFromDefinitionArgs.builder
      builder.substituteFrom(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.kubernetesconfiguration.inputs.ScopeArgs.Builder)
    /**
     * @param cluster Specifies that the scope of the extension is Cluster
     * @return builder
     */
    inline def cluster(args: Endofunction[com.pulumi.azurenative.kubernetesconfiguration.inputs.ScopeClusterArgs.Builder]):
        com.pulumi.azurenative.kubernetesconfiguration.inputs.ScopeArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.kubernetesconfiguration.inputs.ScopeClusterArgs.builder
      builder.cluster(args(argsBuilder).build)

    /**
     * @param namespace Specifies that the scope of the extension is Namespace
     * @return builder
     */
    inline def namespace(args: Endofunction[com.pulumi.azurenative.kubernetesconfiguration.inputs.ScopeNamespaceArgs.Builder]):
        com.pulumi.azurenative.kubernetesconfiguration.inputs.ScopeArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.kubernetesconfiguration.inputs.ScopeNamespaceArgs.builder
      builder.namespace(args(argsBuilder).build)
