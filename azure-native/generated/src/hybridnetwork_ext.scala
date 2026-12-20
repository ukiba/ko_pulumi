package org.ukiba.ko_pulumi
package azurenative

object hybridnetwork_ext:
  extension (builder: com.pulumi.azurenative.hybridnetwork.ArtifactManifestArgs.Builder)
    /**
     * @param properties Artifact manifest properties.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.ArtifactManifestPropertiesFormatArgs.Builder]):
        com.pulumi.azurenative.hybridnetwork.ArtifactManifestArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.ArtifactManifestPropertiesFormatArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.hybridnetwork.ArtifactStoreArgs.Builder)
    /**
     * @param properties ArtifactStores properties.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.ArtifactStorePropertiesFormatArgs.Builder]):
        com.pulumi.azurenative.hybridnetwork.ArtifactStoreArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.ArtifactStorePropertiesFormatArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.hybridnetwork.ConfigurationGroupSchemaArgs.Builder)
    /**
     * @param properties Configuration group schema properties.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.ConfigurationGroupSchemaPropertiesFormatArgs.Builder]):
        com.pulumi.azurenative.hybridnetwork.ConfigurationGroupSchemaArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.ConfigurationGroupSchemaPropertiesFormatArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.hybridnetwork.NetworkFunctionArgs.Builder)
    /**
     * @param identity The managed identity of the network function.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.hybridnetwork.NetworkFunctionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.hybridnetwork.NetworkFunctionDefinitionGroupArgs.Builder)
    /**
     * @param properties Network function definition group properties.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.NetworkFunctionDefinitionGroupPropertiesFormatArgs.Builder]):
        com.pulumi.azurenative.hybridnetwork.NetworkFunctionDefinitionGroupArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.NetworkFunctionDefinitionGroupPropertiesFormatArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.hybridnetwork.NetworkServiceDesignGroupArgs.Builder)
    /**
     * @param properties network service design group properties.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.NetworkServiceDesignGroupPropertiesFormatArgs.Builder]):
        com.pulumi.azurenative.hybridnetwork.NetworkServiceDesignGroupArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.NetworkServiceDesignGroupPropertiesFormatArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.hybridnetwork.NetworkServiceDesignVersionArgs.Builder)
    /**
     * @param properties network service design version properties.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.NetworkServiceDesignVersionPropertiesFormatArgs.Builder]):
        com.pulumi.azurenative.hybridnetwork.NetworkServiceDesignVersionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.NetworkServiceDesignVersionPropertiesFormatArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.hybridnetwork.PublisherArgs.Builder)
    /**
     * @param identity The managed identity of the publisher, if configured.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.hybridnetwork.PublisherArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param properties Publisher properties.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.PublisherPropertiesFormatArgs.Builder]):
        com.pulumi.azurenative.hybridnetwork.PublisherArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.PublisherPropertiesFormatArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.hybridnetwork.SiteArgs.Builder)
    /**
     * @param properties Site properties.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.SitePropertiesFormatArgs.Builder]):
        com.pulumi.azurenative.hybridnetwork.SiteArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.SitePropertiesFormatArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.hybridnetwork.SiteNetworkServiceArgs.Builder)
    /**
     * @param identity The managed identity of the Site network service, if configured.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.hybridnetwork.SiteNetworkServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param properties Site network service properties.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.SiteNetworkServicePropertiesFormatArgs.Builder]):
        com.pulumi.azurenative.hybridnetwork.SiteNetworkServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.SiteNetworkServicePropertiesFormatArgs.builder
      builder.properties(args(argsBuilder).build)

    /**
     * @param sku Sku of the site network service.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.SkuArgs.Builder]):
        com.pulumi.azurenative.hybridnetwork.SiteNetworkServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.SkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.hybridnetwork.VendorSkusArgs.Builder)
    /**
     * @param networkFunctionTemplate The template definition of the network function.
     * @return builder
     */
    inline def networkFunctionTemplate(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.NetworkFunctionTemplateArgs.Builder]):
        com.pulumi.azurenative.hybridnetwork.VendorSkusArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.NetworkFunctionTemplateArgs.builder
      builder.networkFunctionTemplate(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.hybridnetwork.inputs.ArmResourceDefinitionResourceElementTemplateArgs.Builder)
    /**
     * @param artifactProfile Artifact profile properties.
     * @return builder
     */
    inline def artifactProfile(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.NSDArtifactProfileArgs.Builder]):
        com.pulumi.azurenative.hybridnetwork.inputs.ArmResourceDefinitionResourceElementTemplateArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.NSDArtifactProfileArgs.builder
      builder.artifactProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.hybridnetwork.inputs.ArmResourceDefinitionResourceElementTemplateDetailsArgs.Builder)
    /**
     * @param configuration The resource element template type.
     * @return builder
     */
    inline def configuration(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.ArmResourceDefinitionResourceElementTemplateArgs.Builder]):
        com.pulumi.azurenative.hybridnetwork.inputs.ArmResourceDefinitionResourceElementTemplateDetailsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.ArmResourceDefinitionResourceElementTemplateArgs.builder
      builder.configuration(args(argsBuilder).build)

    /**
     * @param dependsOnProfile The depends on profile.
     * @return builder
     */
    inline def dependsOnProfile(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.DependsOnProfileArgs.Builder]):
        com.pulumi.azurenative.hybridnetwork.inputs.ArmResourceDefinitionResourceElementTemplateDetailsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.DependsOnProfileArgs.builder
      builder.dependsOnProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.hybridnetwork.inputs.ArtifactManifestPropertiesFormatArgs.Builder)
    /**
     * @param artifacts The artifacts list.
     * @return builder
     */
    inline def artifacts(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.ManifestArtifactFormatArgs.Builder]*):
        com.pulumi.azurenative.hybridnetwork.inputs.ArtifactManifestPropertiesFormatArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.ManifestArtifactFormatArgs.builder
      builder.artifacts(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.hybridnetwork.inputs.ArtifactStorePropertiesFormatArgs.Builder)
    inline def managedResourceGroupConfiguration(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.ArtifactStorePropertiesFormatManagedResourceGroupConfigurationArgs.Builder]):
        com.pulumi.azurenative.hybridnetwork.inputs.ArtifactStorePropertiesFormatArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.ArtifactStorePropertiesFormatManagedResourceGroupConfigurationArgs.builder
      builder.managedResourceGroupConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.hybridnetwork.inputs.AzureArcK8sClusterNFVIDetailsArgs.Builder)
    /**
     * @param customLocationReference The reference to the custom location.
     * @return builder
     */
    inline def customLocationReference(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.ReferencedResourceArgs.Builder]):
        com.pulumi.azurenative.hybridnetwork.inputs.AzureArcK8sClusterNFVIDetailsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.ReferencedResourceArgs.builder
      builder.customLocationReference(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.hybridnetwork.inputs.AzureArcKubernetesArtifactProfileArgs.Builder)
    /**
     * @param artifactStore The reference to artifact store.
     * @return builder
     */
    inline def artifactStore(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.ReferencedResourceArgs.Builder]):
        com.pulumi.azurenative.hybridnetwork.inputs.AzureArcKubernetesArtifactProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.ReferencedResourceArgs.builder
      builder.artifactStore(args(argsBuilder).build)

    /**
     * @param helmArtifactProfile Helm artifact profile.
     * @return builder
     */
    inline def helmArtifactProfile(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.HelmArtifactProfileArgs.Builder]):
        com.pulumi.azurenative.hybridnetwork.inputs.AzureArcKubernetesArtifactProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.HelmArtifactProfileArgs.builder
      builder.helmArtifactProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.hybridnetwork.inputs.AzureArcKubernetesDeployMappingRuleProfileArgs.Builder)
    /**
     * @param helmMappingRuleProfile The helm mapping rule profile.
     * @return builder
     */
    inline def helmMappingRuleProfile(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.HelmMappingRuleProfileArgs.Builder]):
        com.pulumi.azurenative.hybridnetwork.inputs.AzureArcKubernetesDeployMappingRuleProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.HelmMappingRuleProfileArgs.builder
      builder.helmMappingRuleProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.hybridnetwork.inputs.AzureArcKubernetesHelmApplicationArgs.Builder)
    /**
     * @param artifactProfile Azure arc kubernetes artifact profile.
     * @return builder
     */
    inline def artifactProfile(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.AzureArcKubernetesArtifactProfileArgs.Builder]):
        com.pulumi.azurenative.hybridnetwork.inputs.AzureArcKubernetesHelmApplicationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.AzureArcKubernetesArtifactProfileArgs.builder
      builder.artifactProfile(args(argsBuilder).build)

    /**
     * @param dependsOnProfile Depends on profile definition.
     * @return builder
     */
    inline def dependsOnProfile(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.DependsOnProfileArgs.Builder]):
        com.pulumi.azurenative.hybridnetwork.inputs.AzureArcKubernetesHelmApplicationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.DependsOnProfileArgs.builder
      builder.dependsOnProfile(args(argsBuilder).build)

    /**
     * @param deployParametersMappingRuleProfile Deploy mapping rule profile.
     * @return builder
     */
    inline def deployParametersMappingRuleProfile(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.AzureArcKubernetesDeployMappingRuleProfileArgs.Builder]):
        com.pulumi.azurenative.hybridnetwork.inputs.AzureArcKubernetesHelmApplicationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.AzureArcKubernetesDeployMappingRuleProfileArgs.builder
      builder.deployParametersMappingRuleProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.hybridnetwork.inputs.AzureArcKubernetesNetworkFunctionTemplateArgs.Builder)
    /**
     * @param networkFunctionApplications Network function applications.
     * @return builder
     */
    inline def networkFunctionApplications(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.AzureArcKubernetesHelmApplicationArgs.Builder]*):
        com.pulumi.azurenative.hybridnetwork.inputs.AzureArcKubernetesNetworkFunctionTemplateArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.AzureArcKubernetesHelmApplicationArgs.builder
      builder.networkFunctionApplications(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.hybridnetwork.inputs.AzureCoreArmTemplateArtifactProfileArgs.Builder)
    /**
     * @param artifactStore The reference to artifact store.
     * @return builder
     */
    inline def artifactStore(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.ReferencedResourceArgs.Builder]):
        com.pulumi.azurenative.hybridnetwork.inputs.AzureCoreArmTemplateArtifactProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.ReferencedResourceArgs.builder
      builder.artifactStore(args(argsBuilder).build)

    /**
     * @param templateArtifactProfile Template artifact profile.
     * @return builder
     */
    inline def templateArtifactProfile(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.ArmTemplateArtifactProfileArgs.Builder]):
        com.pulumi.azurenative.hybridnetwork.inputs.AzureCoreArmTemplateArtifactProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.ArmTemplateArtifactProfileArgs.builder
      builder.templateArtifactProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.hybridnetwork.inputs.AzureCoreArmTemplateDeployMappingRuleProfileArgs.Builder)
    /**
     * @param templateMappingRuleProfile The template mapping rule profile.
     * @return builder
     */
    inline def templateMappingRuleProfile(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.ArmTemplateMappingRuleProfileArgs.Builder]):
        com.pulumi.azurenative.hybridnetwork.inputs.AzureCoreArmTemplateDeployMappingRuleProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.ArmTemplateMappingRuleProfileArgs.builder
      builder.templateMappingRuleProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.hybridnetwork.inputs.AzureCoreNetworkFunctionArmTemplateApplicationArgs.Builder)
    /**
     * @param artifactProfile Azure template artifact profile.
     * @return builder
     */
    inline def artifactProfile(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.AzureCoreArmTemplateArtifactProfileArgs.Builder]):
        com.pulumi.azurenative.hybridnetwork.inputs.AzureCoreNetworkFunctionArmTemplateApplicationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.AzureCoreArmTemplateArtifactProfileArgs.builder
      builder.artifactProfile(args(argsBuilder).build)

    /**
     * @param dependsOnProfile Depends on profile definition.
     * @return builder
     */
    inline def dependsOnProfile(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.DependsOnProfileArgs.Builder]):
        com.pulumi.azurenative.hybridnetwork.inputs.AzureCoreNetworkFunctionArmTemplateApplicationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.DependsOnProfileArgs.builder
      builder.dependsOnProfile(args(argsBuilder).build)

    /**
     * @param deployParametersMappingRuleProfile Deploy mapping rule profile.
     * @return builder
     */
    inline def deployParametersMappingRuleProfile(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.AzureCoreArmTemplateDeployMappingRuleProfileArgs.Builder]):
        com.pulumi.azurenative.hybridnetwork.inputs.AzureCoreNetworkFunctionArmTemplateApplicationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.AzureCoreArmTemplateDeployMappingRuleProfileArgs.builder
      builder.deployParametersMappingRuleProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.hybridnetwork.inputs.AzureCoreNetworkFunctionVhdApplicationArgs.Builder)
    /**
     * @param artifactProfile Azure vhd image artifact profile.
     * @return builder
     */
    inline def artifactProfile(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.AzureCoreVhdImageArtifactProfileArgs.Builder]):
        com.pulumi.azurenative.hybridnetwork.inputs.AzureCoreNetworkFunctionVhdApplicationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.AzureCoreVhdImageArtifactProfileArgs.builder
      builder.artifactProfile(args(argsBuilder).build)

    /**
     * @param dependsOnProfile Depends on profile definition.
     * @return builder
     */
    inline def dependsOnProfile(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.DependsOnProfileArgs.Builder]):
        com.pulumi.azurenative.hybridnetwork.inputs.AzureCoreNetworkFunctionVhdApplicationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.DependsOnProfileArgs.builder
      builder.dependsOnProfile(args(argsBuilder).build)

    /**
     * @param deployParametersMappingRuleProfile Deploy mapping rule profile.
     * @return builder
     */
    inline def deployParametersMappingRuleProfile(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.AzureCoreVhdImageDeployMappingRuleProfileArgs.Builder]):
        com.pulumi.azurenative.hybridnetwork.inputs.AzureCoreNetworkFunctionVhdApplicationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.AzureCoreVhdImageDeployMappingRuleProfileArgs.builder
      builder.deployParametersMappingRuleProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.hybridnetwork.inputs.AzureCoreVhdImageArtifactProfileArgs.Builder)
    /**
     * @param artifactStore The reference to artifact store.
     * @return builder
     */
    inline def artifactStore(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.ReferencedResourceArgs.Builder]):
        com.pulumi.azurenative.hybridnetwork.inputs.AzureCoreVhdImageArtifactProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.ReferencedResourceArgs.builder
      builder.artifactStore(args(argsBuilder).build)

    /**
     * @param vhdArtifactProfile Vhd artifact profile.
     * @return builder
     */
    inline def vhdArtifactProfile(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.VhdImageArtifactProfileArgs.Builder]):
        com.pulumi.azurenative.hybridnetwork.inputs.AzureCoreVhdImageArtifactProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.VhdImageArtifactProfileArgs.builder
      builder.vhdArtifactProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.hybridnetwork.inputs.AzureCoreVhdImageDeployMappingRuleProfileArgs.Builder)
    /**
     * @param vhdImageMappingRuleProfile The vhd mapping rule profile.
     * @return builder
     */
    inline def vhdImageMappingRuleProfile(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.VhdImageMappingRuleProfileArgs.Builder]):
        com.pulumi.azurenative.hybridnetwork.inputs.AzureCoreVhdImageDeployMappingRuleProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.VhdImageMappingRuleProfileArgs.builder
      builder.vhdImageMappingRuleProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.hybridnetwork.inputs.AzureOperatorNexusArmTemplateArtifactProfileArgs.Builder)
    /**
     * @param artifactStore The reference to artifact store.
     * @return builder
     */
    inline def artifactStore(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.ReferencedResourceArgs.Builder]):
        com.pulumi.azurenative.hybridnetwork.inputs.AzureOperatorNexusArmTemplateArtifactProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.ReferencedResourceArgs.builder
      builder.artifactStore(args(argsBuilder).build)

    /**
     * @param templateArtifactProfile Template artifact profile.
     * @return builder
     */
    inline def templateArtifactProfile(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.ArmTemplateArtifactProfileArgs.Builder]):
        com.pulumi.azurenative.hybridnetwork.inputs.AzureOperatorNexusArmTemplateArtifactProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.ArmTemplateArtifactProfileArgs.builder
      builder.templateArtifactProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.hybridnetwork.inputs.AzureOperatorNexusArmTemplateDeployMappingRuleProfileArgs.Builder)
    /**
     * @param templateMappingRuleProfile The template mapping rule profile.
     * @return builder
     */
    inline def templateMappingRuleProfile(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.ArmTemplateMappingRuleProfileArgs.Builder]):
        com.pulumi.azurenative.hybridnetwork.inputs.AzureOperatorNexusArmTemplateDeployMappingRuleProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.ArmTemplateMappingRuleProfileArgs.builder
      builder.templateMappingRuleProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.hybridnetwork.inputs.AzureOperatorNexusClusterNFVIDetailsArgs.Builder)
    /**
     * @param customLocationReference The reference to the custom location.
     * @return builder
     */
    inline def customLocationReference(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.ReferencedResourceArgs.Builder]):
        com.pulumi.azurenative.hybridnetwork.inputs.AzureOperatorNexusClusterNFVIDetailsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.ReferencedResourceArgs.builder
      builder.customLocationReference(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.hybridnetwork.inputs.AzureOperatorNexusImageArtifactProfileArgs.Builder)
    /**
     * @param artifactStore The reference to artifact store.
     * @return builder
     */
    inline def artifactStore(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.ReferencedResourceArgs.Builder]):
        com.pulumi.azurenative.hybridnetwork.inputs.AzureOperatorNexusImageArtifactProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.ReferencedResourceArgs.builder
      builder.artifactStore(args(argsBuilder).build)

    /**
     * @param imageArtifactProfile Image artifact profile.
     * @return builder
     */
    inline def imageArtifactProfile(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.ImageArtifactProfileArgs.Builder]):
        com.pulumi.azurenative.hybridnetwork.inputs.AzureOperatorNexusImageArtifactProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.ImageArtifactProfileArgs.builder
      builder.imageArtifactProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.hybridnetwork.inputs.AzureOperatorNexusImageDeployMappingRuleProfileArgs.Builder)
    /**
     * @param imageMappingRuleProfile The vhd mapping rule profile.
     * @return builder
     */
    inline def imageMappingRuleProfile(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.ImageMappingRuleProfileArgs.Builder]):
        com.pulumi.azurenative.hybridnetwork.inputs.AzureOperatorNexusImageDeployMappingRuleProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.ImageMappingRuleProfileArgs.builder
      builder.imageMappingRuleProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.hybridnetwork.inputs.AzureOperatorNexusNetworkFunctionArmTemplateApplicationArgs.Builder)
    /**
     * @param artifactProfile Azure Operator Distributed Services Template artifact profile.
     * @return builder
     */
    inline def artifactProfile(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.AzureOperatorNexusArmTemplateArtifactProfileArgs.Builder]):
        com.pulumi.azurenative.hybridnetwork.inputs.AzureOperatorNexusNetworkFunctionArmTemplateApplicationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.AzureOperatorNexusArmTemplateArtifactProfileArgs.builder
      builder.artifactProfile(args(argsBuilder).build)

    /**
     * @param dependsOnProfile Depends on profile definition.
     * @return builder
     */
    inline def dependsOnProfile(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.DependsOnProfileArgs.Builder]):
        com.pulumi.azurenative.hybridnetwork.inputs.AzureOperatorNexusNetworkFunctionArmTemplateApplicationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.DependsOnProfileArgs.builder
      builder.dependsOnProfile(args(argsBuilder).build)

    /**
     * @param deployParametersMappingRuleProfile Deploy mapping rule profile.
     * @return builder
     */
    inline def deployParametersMappingRuleProfile(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.AzureOperatorNexusArmTemplateDeployMappingRuleProfileArgs.Builder]):
        com.pulumi.azurenative.hybridnetwork.inputs.AzureOperatorNexusNetworkFunctionArmTemplateApplicationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.AzureOperatorNexusArmTemplateDeployMappingRuleProfileArgs.builder
      builder.deployParametersMappingRuleProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.hybridnetwork.inputs.AzureOperatorNexusNetworkFunctionImageApplicationArgs.Builder)
    /**
     * @param artifactProfile Azure Operator Distributed Services image artifact profile.
     * @return builder
     */
    inline def artifactProfile(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.AzureOperatorNexusImageArtifactProfileArgs.Builder]):
        com.pulumi.azurenative.hybridnetwork.inputs.AzureOperatorNexusNetworkFunctionImageApplicationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.AzureOperatorNexusImageArtifactProfileArgs.builder
      builder.artifactProfile(args(argsBuilder).build)

    /**
     * @param dependsOnProfile Depends on profile definition.
     * @return builder
     */
    inline def dependsOnProfile(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.DependsOnProfileArgs.Builder]):
        com.pulumi.azurenative.hybridnetwork.inputs.AzureOperatorNexusNetworkFunctionImageApplicationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.DependsOnProfileArgs.builder
      builder.dependsOnProfile(args(argsBuilder).build)

    /**
     * @param deployParametersMappingRuleProfile Deploy mapping rule profile.
     * @return builder
     */
    inline def deployParametersMappingRuleProfile(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.AzureOperatorNexusImageDeployMappingRuleProfileArgs.Builder]):
        com.pulumi.azurenative.hybridnetwork.inputs.AzureOperatorNexusNetworkFunctionImageApplicationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.AzureOperatorNexusImageDeployMappingRuleProfileArgs.builder
      builder.deployParametersMappingRuleProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.hybridnetwork.inputs.ContainerizedNetworkFunctionDefinitionVersionArgs.Builder)
    /**
     * @param networkFunctionTemplate Containerized network function template.
     * @return builder
     */
    inline def networkFunctionTemplate(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.AzureArcKubernetesNetworkFunctionTemplateArgs.Builder]):
        com.pulumi.azurenative.hybridnetwork.inputs.ContainerizedNetworkFunctionDefinitionVersionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.AzureArcKubernetesNetworkFunctionTemplateArgs.builder
      builder.networkFunctionTemplate(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.hybridnetwork.inputs.HelmMappingRuleProfileArgs.Builder)
    /**
     * @param options The helm deployment options
     * @return builder
     */
    inline def options(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.HelmMappingRuleProfileOptionsArgs.Builder]):
        com.pulumi.azurenative.hybridnetwork.inputs.HelmMappingRuleProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.HelmMappingRuleProfileOptionsArgs.builder
      builder.options(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.hybridnetwork.inputs.HelmMappingRuleProfileOptionsArgs.Builder)
    /**
     * @param installOptions The helm deployment install options
     * @return builder
     */
    inline def installOptions(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.HelmInstallOptionsArgs.Builder]):
        com.pulumi.azurenative.hybridnetwork.inputs.HelmMappingRuleProfileOptionsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.HelmInstallOptionsArgs.builder
      builder.installOptions(args(argsBuilder).build)

    /**
     * @param upgradeOptions The helm deployment upgrade options
     * @return builder
     */
    inline def upgradeOptions(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.HelmUpgradeOptionsArgs.Builder]):
        com.pulumi.azurenative.hybridnetwork.inputs.HelmMappingRuleProfileOptionsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.HelmUpgradeOptionsArgs.builder
      builder.upgradeOptions(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.hybridnetwork.inputs.LinuxConfigurationArgs.Builder)
    /**
     * @param ssh Specifies the ssh key configuration for a Linux OS.
     * @return builder
     */
    inline def ssh(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.SshConfigurationArgs.Builder]):
        com.pulumi.azurenative.hybridnetwork.inputs.LinuxConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.SshConfigurationArgs.builder
      builder.ssh(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.hybridnetwork.inputs.NSDArtifactProfileArgs.Builder)
    /**
     * @param artifactStoreReference The artifact store resource id
     * @return builder
     */
    inline def artifactStoreReference(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.ReferencedResourceArgs.Builder]):
        com.pulumi.azurenative.hybridnetwork.inputs.NSDArtifactProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.ReferencedResourceArgs.builder
      builder.artifactStoreReference(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.hybridnetwork.inputs.NetworkFunctionDefinitionResourceElementTemplateDetailsArgs.Builder)
    /**
     * @param configuration The resource element template type.
     * @return builder
     */
    inline def configuration(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.ArmResourceDefinitionResourceElementTemplateArgs.Builder]):
        com.pulumi.azurenative.hybridnetwork.inputs.NetworkFunctionDefinitionResourceElementTemplateDetailsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.ArmResourceDefinitionResourceElementTemplateArgs.builder
      builder.configuration(args(argsBuilder).build)

    /**
     * @param dependsOnProfile The depends on profile.
     * @return builder
     */
    inline def dependsOnProfile(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.DependsOnProfileArgs.Builder]):
        com.pulumi.azurenative.hybridnetwork.inputs.NetworkFunctionDefinitionResourceElementTemplateDetailsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.DependsOnProfileArgs.builder
      builder.dependsOnProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.hybridnetwork.inputs.NetworkFunctionRoleConfigurationArgs.Builder)
    /**
     * @param customProfile Specifies the custom settings for the virtual machine.
     * @return builder
     */
    inline def customProfile(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.CustomProfileArgs.Builder]):
        com.pulumi.azurenative.hybridnetwork.inputs.NetworkFunctionRoleConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.CustomProfileArgs.builder
      builder.customProfile(args(argsBuilder).build)

    /**
     * @param networkInterfaces The network interface configurations.
     * @return builder
     */
    inline def networkInterfaces(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.NetworkInterfaceArgs.Builder]*):
        com.pulumi.azurenative.hybridnetwork.inputs.NetworkFunctionRoleConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.NetworkInterfaceArgs.builder
      builder.networkInterfaces(args.map(_(argsBuilder).build)*)

    /**
     * @param osProfile Specifies the operating system settings for the role instance. This value can be updated during the deployment of network function.
     * @return builder
     */
    inline def osProfile(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.OsProfileArgs.Builder]):
        com.pulumi.azurenative.hybridnetwork.inputs.NetworkFunctionRoleConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.OsProfileArgs.builder
      builder.osProfile(args(argsBuilder).build)

    /**
     * @param storageProfile Specifies the storage settings for the virtual machine disks.
     * @return builder
     */
    inline def storageProfile(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.StorageProfileArgs.Builder]):
        com.pulumi.azurenative.hybridnetwork.inputs.NetworkFunctionRoleConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.StorageProfileArgs.builder
      builder.storageProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.hybridnetwork.inputs.NetworkFunctionTemplateArgs.Builder)
    /**
     * @param networkFunctionRoleConfigurations An array of network function role definitions.
     * @return builder
     */
    inline def networkFunctionRoleConfigurations(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.NetworkFunctionRoleConfigurationArgs.Builder]*):
        com.pulumi.azurenative.hybridnetwork.inputs.NetworkFunctionTemplateArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.NetworkFunctionRoleConfigurationArgs.builder
      builder.networkFunctionRoleConfigurations(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.hybridnetwork.inputs.NetworkInterfaceArgs.Builder)
    /**
     * @param ipConfigurations A list of IP configurations of the network interface.
     * @return builder
     */
    inline def ipConfigurations(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.NetworkInterfaceIPConfigurationArgs.Builder]*):
        com.pulumi.azurenative.hybridnetwork.inputs.NetworkInterfaceArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.NetworkInterfaceIPConfigurationArgs.builder
      builder.ipConfigurations(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.hybridnetwork.inputs.NetworkServiceDesignVersionPropertiesFormatArgs.Builder)
    /**
     * @param configurationGroupSchemaReferences The configuration schemas to used to define the values.
     * @return builder
     */
    inline def configurationGroupSchemaReferences(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.hybridnetwork.inputs.ReferencedResourceArgs.Builder, com.pulumi.azurenative.hybridnetwork.inputs.ReferencedResourceArgs]]):
        com.pulumi.azurenative.hybridnetwork.inputs.NetworkServiceDesignVersionPropertiesFormatArgs.Builder =
      builder.configurationGroupSchemaReferences(entries(MapEntries.empty(args => args(com.pulumi.azurenative.hybridnetwork.inputs.ReferencedResourceArgs.builder).build)).asJava)

    /**
     * @param nfvisFromSite The nfvis from the site.
     * @return builder
     */
    inline def nfvisFromSite(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.hybridnetwork.inputs.NfviDetailsArgs.Builder, com.pulumi.azurenative.hybridnetwork.inputs.NfviDetailsArgs]]):
        com.pulumi.azurenative.hybridnetwork.inputs.NetworkServiceDesignVersionPropertiesFormatArgs.Builder =
      builder.nfvisFromSite(entries(MapEntries.empty(args => args(com.pulumi.azurenative.hybridnetwork.inputs.NfviDetailsArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.hybridnetwork.inputs.OsDiskArgs.Builder)
    /**
     * @param vhd The virtual hard disk.
     * @return builder
     */
    inline def vhd(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.VirtualHardDiskArgs.Builder]):
        com.pulumi.azurenative.hybridnetwork.inputs.OsDiskArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.VirtualHardDiskArgs.builder
      builder.vhd(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.hybridnetwork.inputs.OsProfileArgs.Builder)
    /**
     * @param linuxConfiguration Specifies the Linux operating system settings on the virtual machine. &lt;br&gt;&lt;br&gt;For a list of supported Linux distributions, see [Linux on Azure-Endorsed Distributions](https://docs.microsoft.com/azure/virtual-machines/virtual-machines-linux-endorsed-distros?toc=%2fazure%2fvirtual-machines%2flinux%2ftoc.json) &lt;br&gt;&lt;br&gt; For running non-endorsed distributions, see [Information for Non-Endorsed Distributions](https://docs.microsoft.com/azure/virtual-machines/virtual-machines-linux-create-upload-generic?toc=%2fazure%2fvirtual-machines%2flinux%2ftoc.json).
     * @return builder
     */
    inline def linuxConfiguration(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.LinuxConfigurationArgs.Builder]):
        com.pulumi.azurenative.hybridnetwork.inputs.OsProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.LinuxConfigurationArgs.builder
      builder.linuxConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.hybridnetwork.inputs.SiteNetworkServicePropertiesFormatArgs.Builder)
    /**
     * @param desiredStateConfigurationGroupValueReferences The goal state of the site network service resource. This has references to the configuration group value objects that describe the desired state of the site network service.
     * @return builder
     */
    inline def desiredStateConfigurationGroupValueReferences(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.hybridnetwork.inputs.ReferencedResourceArgs.Builder, com.pulumi.azurenative.hybridnetwork.inputs.ReferencedResourceArgs]]):
        com.pulumi.azurenative.hybridnetwork.inputs.SiteNetworkServicePropertiesFormatArgs.Builder =
      builder.desiredStateConfigurationGroupValueReferences(entries(MapEntries.empty(args => args(com.pulumi.azurenative.hybridnetwork.inputs.ReferencedResourceArgs.builder).build)).asJava)

    /**
     * @param managedResourceGroupConfiguration Managed resource group configuration.
     * @return builder
     */
    inline def managedResourceGroupConfiguration(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.ManagedResourceGroupConfigurationArgs.Builder]):
        com.pulumi.azurenative.hybridnetwork.inputs.SiteNetworkServicePropertiesFormatArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.ManagedResourceGroupConfigurationArgs.builder
      builder.managedResourceGroupConfiguration(args(argsBuilder).build)

    /**
     * @param siteReference The site details
     * @return builder
     */
    inline def siteReference(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.ReferencedResourceArgs.Builder]):
        com.pulumi.azurenative.hybridnetwork.inputs.SiteNetworkServicePropertiesFormatArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.ReferencedResourceArgs.builder
      builder.siteReference(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.hybridnetwork.inputs.SshConfigurationArgs.Builder)
    /**
     * @param publicKeys The list of SSH public keys used to authenticate with linux based VMs.
     * @return builder
     */
    inline def publicKeys(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.SshPublicKeyArgs.Builder]*):
        com.pulumi.azurenative.hybridnetwork.inputs.SshConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.SshPublicKeyArgs.builder
      builder.publicKeys(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.hybridnetwork.inputs.StorageProfileArgs.Builder)
    /**
     * @param dataDisks Specifies the parameters that are used to add a data disk to a virtual machine.
     * @return builder
     */
    inline def dataDisks(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.DataDiskArgs.Builder]*):
        com.pulumi.azurenative.hybridnetwork.inputs.StorageProfileArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.DataDiskArgs.builder
      builder.dataDisks(args.map(_(argsBuilder).build)*)

    /**
     * @param imageReference The image reference properties.
     * @return builder
     */
    inline def imageReference(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.ImageReferenceArgs.Builder]):
        com.pulumi.azurenative.hybridnetwork.inputs.StorageProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.ImageReferenceArgs.builder
      builder.imageReference(args(argsBuilder).build)

    /**
     * @param osDisk Specifies information about the operating system disk used by the virtual machine.
     * @return builder
     */
    inline def osDisk(args: Endofunction[com.pulumi.azurenative.hybridnetwork.inputs.OsDiskArgs.Builder]):
        com.pulumi.azurenative.hybridnetwork.inputs.StorageProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hybridnetwork.inputs.OsDiskArgs.builder
      builder.osDisk(args(argsBuilder).build)
