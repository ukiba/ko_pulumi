package org.ukiba.ko_pulumi
package azurenative

object machinelearningservices_ext:
  extension (builder: com.pulumi.azurenative.machinelearningservices.BatchDeploymentArgs.Builder)
    /**
     * @param identity Managed service identity (system assigned and/or user assigned identities)
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.BatchDeploymentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param properties [Required] Additional attributes of the entity.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.BatchDeploymentPropertiesArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.BatchDeploymentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.BatchDeploymentPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

    /**
     * @param sku Sku details required for ARM contract for Autoscaling.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.SkuArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.BatchDeploymentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.SkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.BatchEndpointArgs.Builder)
    /**
     * @param identity Managed service identity (system assigned and/or user assigned identities)
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.BatchEndpointArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param properties [Required] Additional attributes of the entity.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.BatchEndpointPropertiesArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.BatchEndpointArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.BatchEndpointPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

    /**
     * @param sku Sku details required for ARM contract for Autoscaling.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.SkuArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.BatchEndpointArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.SkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.CapabilityHostArgs.Builder)
    /**
     * @param properties [Required] Additional attributes of the entity.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.CapabilityHostPropertiesArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.CapabilityHostArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.CapabilityHostPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.CapacityReservationGroupArgs.Builder)
    /**
     * @param capacityReservationGroupProperties [Required] Additional attributes of the entity.
     * @return builder
     */
    inline def capacityReservationGroupProperties(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.CapacityReservationGroupArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.CapacityReservationGroupArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.CapacityReservationGroupArgs.builder
      builder.capacityReservationGroupProperties(args(argsBuilder).build)

    /**
     * @param identity Managed service identity (system assigned and/or user assigned identities)
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.CapacityReservationGroupArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param sku Sku details required for ARM contract for Autoscaling.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.SkuArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.CapacityReservationGroupArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.SkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.CodeContainerArgs.Builder)
    /**
     * @param properties [Required] Additional attributes of the entity.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.CodeContainerPropertiesArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.CodeContainerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.CodeContainerPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.CodeVersionArgs.Builder)
    /**
     * @param properties [Required] Additional attributes of the entity.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.CodeVersionPropertiesArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.CodeVersionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.CodeVersionPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.ComponentContainerArgs.Builder)
    /**
     * @param properties [Required] Additional attributes of the entity.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.ComponentContainerPropertiesArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.ComponentContainerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.ComponentContainerPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.ComponentVersionArgs.Builder)
    /**
     * @param properties [Required] Additional attributes of the entity.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.ComponentVersionPropertiesArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.ComponentVersionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.ComponentVersionPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.ComputeArgs.Builder)
    /**
     * @param identity The identity of the resource.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.ComputeArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param sku The sku of the workspace.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.SkuArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.ComputeArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.SkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.ConnectionRaiBlocklistArgs.Builder)
    /**
     * @param properties RAI Custom Blocklist properties.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.RaiBlocklistPropertiesArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.ConnectionRaiBlocklistArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.RaiBlocklistPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.ConnectionRaiBlocklistItemArgs.Builder)
    /**
     * @param properties RAI Custom Blocklist Item properties.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.RaiBlocklistItemPropertiesArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.ConnectionRaiBlocklistItemArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.RaiBlocklistItemPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.ConnectionRaiPolicyArgs.Builder)
    /**
     * @param properties Azure OpenAI Content Filters properties.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.RaiPolicyPropertiesArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.ConnectionRaiPolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.RaiPolicyPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.DataContainerArgs.Builder)
    /**
     * @param properties [Required] Additional attributes of the entity.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.DataContainerPropertiesArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.DataContainerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.DataContainerPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.EnvironmentContainerArgs.Builder)
    /**
     * @param properties [Required] Additional attributes of the entity.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.EnvironmentContainerPropertiesArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.EnvironmentContainerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.EnvironmentContainerPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.EnvironmentSpecificationVersionArgs.Builder)
    /**
     * @param properties [Required] Additional attributes of the entity.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.EnvironmentSpecificationVersionArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.EnvironmentSpecificationVersionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.EnvironmentSpecificationVersionArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.EnvironmentVersionArgs.Builder)
    /**
     * @param properties [Required] Additional attributes of the entity.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.EnvironmentVersionPropertiesArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.EnvironmentVersionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.EnvironmentVersionPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.FeaturesetContainerEntityArgs.Builder)
    /**
     * @param properties [Required] Additional attributes of the entity.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.FeaturesetContainerPropertiesArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.FeaturesetContainerEntityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.FeaturesetContainerPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.FeaturesetVersionArgs.Builder)
    /**
     * @param properties [Required] Additional attributes of the entity.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.FeaturesetVersionPropertiesArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.FeaturesetVersionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.FeaturesetVersionPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.FeaturestoreEntityContainerEntityArgs.Builder)
    /**
     * @param properties [Required] Additional attributes of the entity.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.FeaturestoreEntityContainerPropertiesArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.FeaturestoreEntityContainerEntityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.FeaturestoreEntityContainerPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.FeaturestoreEntityVersionArgs.Builder)
    /**
     * @param properties [Required] Additional attributes of the entity.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.FeaturestoreEntityVersionPropertiesArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.FeaturestoreEntityVersionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.FeaturestoreEntityVersionPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.InferenceEndpointArgs.Builder)
    /**
     * @param identity Managed service identity (system assigned and/or user assigned identities)
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.InferenceEndpointArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param inferenceEndpointProperties [Required] Additional attributes of the entity.
     * @return builder
     */
    inline def inferenceEndpointProperties(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.InferenceEndpointArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.InferenceEndpointArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.InferenceEndpointArgs.builder
      builder.inferenceEndpointProperties(args(argsBuilder).build)

    /**
     * @param sku Sku details required for ARM contract for Autoscaling.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.SkuArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.InferenceEndpointArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.SkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.InferenceGroupArgs.Builder)
    /**
     * @param identity Managed service identity (system assigned and/or user assigned identities)
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.InferenceGroupArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param inferenceGroupProperties [Required] Additional attributes of the entity.
     * @return builder
     */
    inline def inferenceGroupProperties(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.InferenceGroupArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.InferenceGroupArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.InferenceGroupArgs.builder
      builder.inferenceGroupProperties(args(argsBuilder).build)

    /**
     * @param sku Sku details required for ARM contract for Autoscaling.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.SkuArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.InferenceGroupArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.SkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.InferencePoolArgs.Builder)
    /**
     * @param identity Managed service identity (system assigned and/or user assigned identities)
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.InferencePoolArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param inferencePoolProperties [Required] Additional attributes of the entity.
     * @return builder
     */
    inline def inferencePoolProperties(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.InferencePoolArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.InferencePoolArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.InferencePoolArgs.builder
      builder.inferencePoolProperties(args(argsBuilder).build)

    /**
     * @param sku Sku details required for ARM contract for Autoscaling.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.SkuArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.InferencePoolArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.SkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.LabelingJobArgs.Builder)
    /**
     * @param labelingJobProperties [Required] Additional attributes of the entity.
     * @return builder
     */
    inline def labelingJobProperties(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.LabelingJobArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.LabelingJobArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.LabelingJobArgs.builder
      builder.labelingJobProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.LinkedServiceArgs.Builder)
    /**
     * @param identity Identity for the resource.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.IdentityArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.LinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.IdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param properties LinkedService specific properties.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.LinkedServicePropsArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.LinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.LinkedServicePropsArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.LinkedWorkspaceArgs.Builder)
    /**
     * @param properties LinkedWorkspace specific properties.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.LinkedWorkspacePropsArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.LinkedWorkspaceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.LinkedWorkspacePropsArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.MachineLearningDatasetArgs.Builder)
    inline def parameters(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.DatasetCreateRequestParametersArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.MachineLearningDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.DatasetCreateRequestParametersArgs.builder
      builder.parameters(args(argsBuilder).build)

    inline def registration(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.DatasetCreateRequestRegistrationArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.MachineLearningDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.DatasetCreateRequestRegistrationArgs.builder
      builder.registration(args(argsBuilder).build)

    inline def timeSeries(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.DatasetCreateRequestTimeSeriesArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.MachineLearningDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.DatasetCreateRequestTimeSeriesArgs.builder
      builder.timeSeries(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.MarketplaceSubscriptionArgs.Builder)
    /**
     * @param properties [Required] Additional attributes of the entity.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.MarketplaceSubscriptionPropertiesArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.MarketplaceSubscriptionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.MarketplaceSubscriptionPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.ModelContainerArgs.Builder)
    /**
     * @param properties [Required] Additional attributes of the entity.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.ModelContainerPropertiesArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.ModelContainerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.ModelContainerPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.ModelVersionArgs.Builder)
    /**
     * @param properties [Required] Additional attributes of the entity.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.ModelVersionPropertiesArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.ModelVersionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.ModelVersionPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.OnlineDeploymentArgs.Builder)
    /**
     * @param identity Managed service identity (system assigned and/or user assigned identities)
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.OnlineDeploymentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param sku Sku details required for ARM contract for Autoscaling.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.SkuArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.OnlineDeploymentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.SkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.OnlineEndpointArgs.Builder)
    /**
     * @param identity Managed service identity (system assigned and/or user assigned identities)
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.OnlineEndpointArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param properties [Required] Additional attributes of the entity.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.OnlineEndpointPropertiesArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.OnlineEndpointArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.OnlineEndpointPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

    /**
     * @param sku Sku details required for ARM contract for Autoscaling.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.SkuArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.OnlineEndpointArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.SkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.PrivateEndpointConnectionArgs.Builder)
    /**
     * @param identity The managed service identities assigned to this resource.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.PrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param privateLinkServiceConnectionState The connection state.
     * @return builder
     */
    inline def privateLinkServiceConnectionState(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.PrivateLinkServiceConnectionStateArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.PrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.PrivateLinkServiceConnectionStateArgs.builder
      builder.privateLinkServiceConnectionState(args(argsBuilder).build)

    /**
     * @param sku Optional. This field is required to be implemented by the RP because AML is supporting more than one tier
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.SkuArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.PrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.SkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.RaiPolicyArgs.Builder)
    /**
     * @param properties Azure OpenAI Content Filters properties.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.RaiPolicyPropertiesArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.RaiPolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.RaiPolicyPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.RegistryArgs.Builder)
    /**
     * @param identity Managed service identity (system assigned and/or user assigned identities)
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.RegistryArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param managedResourceGroup ResourceId of the managed RG if the registry has system created resources
     * @return builder
     */
    inline def managedResourceGroup(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.ArmResourceIdArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.RegistryArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.ArmResourceIdArgs.builder
      builder.managedResourceGroup(args(argsBuilder).build)

    /**
     * @param managedResourceGroupSettings Managed resource group specific settings
     * @return builder
     */
    inline def managedResourceGroupSettings(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.ManagedResourceGroupSettingsArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.RegistryArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.ManagedResourceGroupSettingsArgs.builder
      builder.managedResourceGroupSettings(args(argsBuilder).build)

    /**
     * @param regionDetails Details of each region the registry is in
     * @return builder
     */
    inline def regionDetails(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.RegistryRegionArmDetailsArgs.Builder]*):
        com.pulumi.azurenative.machinelearningservices.RegistryArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.RegistryRegionArmDetailsArgs.builder
      builder.regionDetails(args.map(_(argsBuilder).build)*)

    /**
     * @param registryPrivateEndpointConnections Private endpoint connections info used for pending connections in private link portal
     * @return builder
     */
    inline def registryPrivateEndpointConnections(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.RegistryPrivateEndpointConnectionArgs.Builder]*):
        com.pulumi.azurenative.machinelearningservices.RegistryArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.RegistryPrivateEndpointConnectionArgs.builder
      builder.registryPrivateEndpointConnections(args.map(_(argsBuilder).build)*)

    /**
     * @param sku Sku details required for ARM contract for Autoscaling.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.SkuArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.RegistryArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.SkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.RegistryCodeContainerArgs.Builder)
    /**
     * @param properties [Required] Additional attributes of the entity.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.CodeContainerPropertiesArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.RegistryCodeContainerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.CodeContainerPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.RegistryCodeVersionArgs.Builder)
    /**
     * @param properties [Required] Additional attributes of the entity.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.CodeVersionPropertiesArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.RegistryCodeVersionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.CodeVersionPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.RegistryComponentContainerArgs.Builder)
    /**
     * @param properties [Required] Additional attributes of the entity.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.ComponentContainerPropertiesArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.RegistryComponentContainerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.ComponentContainerPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.RegistryComponentVersionArgs.Builder)
    /**
     * @param properties [Required] Additional attributes of the entity.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.ComponentVersionPropertiesArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.RegistryComponentVersionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.ComponentVersionPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.RegistryDataContainerArgs.Builder)
    /**
     * @param properties [Required] Additional attributes of the entity.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.DataContainerPropertiesArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.RegistryDataContainerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.DataContainerPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.RegistryEnvironmentContainerArgs.Builder)
    /**
     * @param properties [Required] Additional attributes of the entity.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.EnvironmentContainerPropertiesArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.RegistryEnvironmentContainerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.EnvironmentContainerPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.RegistryEnvironmentVersionArgs.Builder)
    /**
     * @param properties [Required] Additional attributes of the entity.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.EnvironmentVersionPropertiesArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.RegistryEnvironmentVersionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.EnvironmentVersionPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.RegistryModelContainerArgs.Builder)
    /**
     * @param properties [Required] Additional attributes of the entity.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.ModelContainerPropertiesArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.RegistryModelContainerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.ModelContainerPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.RegistryModelVersionArgs.Builder)
    /**
     * @param properties [Required] Additional attributes of the entity.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.ModelVersionPropertiesArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.RegistryModelVersionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.ModelVersionPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.ScheduleArgs.Builder)
    /**
     * @param properties [Required] Additional attributes of the entity.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.SchedulePropertiesArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.ScheduleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.SchedulePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.ServerlessEndpointArgs.Builder)
    /**
     * @param identity Managed service identity (system assigned and/or user assigned identities)
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.ServerlessEndpointArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param properties [Required] Additional attributes of the entity.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.ServerlessEndpointPropertiesArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.ServerlessEndpointArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.ServerlessEndpointPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

    /**
     * @param sku Sku details required for ARM contract for Autoscaling.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.SkuArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.ServerlessEndpointArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.SkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.WorkspaceArgs.Builder)
    inline def encryption(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.EncryptionPropertyArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.WorkspaceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.EncryptionPropertyArgs.builder
      builder.encryption(args(argsBuilder).build)

    /**
     * @param featureStoreSettings Settings for feature store type workspace.
     * @return builder
     */
    inline def featureStoreSettings(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.FeatureStoreSettingsArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.WorkspaceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.FeatureStoreSettingsArgs.builder
      builder.featureStoreSettings(args(argsBuilder).build)

    /**
     * @param identity The managed service identities assigned to this resource.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.WorkspaceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param managedNetwork Managed Network settings for a machine learning workspace.
     * @return builder
     */
    inline def managedNetwork(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.ManagedNetworkSettingsArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.WorkspaceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.ManagedNetworkSettingsArgs.builder
      builder.managedNetwork(args(argsBuilder).build)

    /**
     * @param serverlessComputeSettings Settings for serverless compute in a workspace
     * @return builder
     */
    inline def serverlessComputeSettings(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.ServerlessComputeSettingsArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.WorkspaceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.ServerlessComputeSettingsArgs.builder
      builder.serverlessComputeSettings(args(argsBuilder).build)

    /**
     * @param serviceManagedResourcesSettings The service managed resource settings.
     * @return builder
     */
    inline def serviceManagedResourcesSettings(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.ServiceManagedResourcesSettingsArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.WorkspaceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.ServiceManagedResourcesSettingsArgs.builder
      builder.serviceManagedResourcesSettings(args(argsBuilder).build)

    /**
     * @param sharedPrivateLinkResources The list of shared private link resources in this workspace.
     * @return builder
     */
    inline def sharedPrivateLinkResources(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.SharedPrivateLinkResourceArgs.Builder]*):
        com.pulumi.azurenative.machinelearningservices.WorkspaceArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.SharedPrivateLinkResourceArgs.builder
      builder.sharedPrivateLinkResources(args.map(_(argsBuilder).build)*)

    /**
     * @param sku Optional. This field is required to be implemented by the RP because AML is supporting more than one tier
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.SkuArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.WorkspaceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.SkuArgs.builder
      builder.sku(args(argsBuilder).build)

    /**
     * @param workspaceHubConfig WorkspaceHub&#39;s configuration object.
     * @return builder
     */
    inline def workspaceHubConfig(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.WorkspaceHubConfigArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.WorkspaceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.WorkspaceHubConfigArgs.builder
      builder.workspaceHubConfig(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.AKSArgs.Builder)
    /**
     * @param properties AKS properties
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.AKSSchemaPropertiesArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.AKSArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.AKSSchemaPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.AKSSchemaPropertiesArgs.Builder)
    /**
     * @param aksNetworkingConfiguration AKS networking configuration for vnet
     * @return builder
     */
    inline def aksNetworkingConfiguration(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.AksNetworkingConfigurationArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.AKSSchemaPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.AksNetworkingConfigurationArgs.builder
      builder.aksNetworkingConfiguration(args(argsBuilder).build)

    /**
     * @param sslConfiguration SSL configuration
     * @return builder
     */
    inline def sslConfiguration(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.SslConfigurationArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.AKSSchemaPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.SslConfigurationArgs.builder
      builder.sslConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.AccessKeyAuthTypeWorkspaceConnectionPropertiesArgs.Builder)
    inline def credentials(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.WorkspaceConnectionAccessKeyArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.AccessKeyAuthTypeWorkspaceConnectionPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.WorkspaceConnectionAccessKeyArgs.builder
      builder.credentials(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.AccountKeyAuthTypeWorkspaceConnectionPropertiesArgs.Builder)
    /**
     * @param credentials Account key object for workspace connection credential.
     * @return builder
     */
    inline def credentials(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.WorkspaceConnectionAccountKeyArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.AccountKeyAuthTypeWorkspaceConnectionPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.WorkspaceConnectionAccountKeyArgs.builder
      builder.credentials(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.AccountKeyDatastoreCredentialsArgs.Builder)
    /**
     * @param secrets [Required] Storage account secrets.
     * @return builder
     */
    inline def secrets(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.AccountKeyDatastoreSecretsArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.AccountKeyDatastoreCredentialsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.AccountKeyDatastoreSecretsArgs.builder
      builder.secrets(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.AcrDetailsArgs.Builder)
    /**
     * @param systemCreatedAcrAccount Details of system created ACR account to be used for the Registry
     * @return builder
     */
    inline def systemCreatedAcrAccount(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.SystemCreatedAcrAccountArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.AcrDetailsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.SystemCreatedAcrAccountArgs.builder
      builder.systemCreatedAcrAccount(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.AmlComputeArgs.Builder)
    /**
     * @param properties Properties of AmlCompute
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.AmlComputePropertiesArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.AmlComputeArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.AmlComputePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.AmlComputePropertiesArgs.Builder)
    /**
     * @param scaleSettings Scale settings for AML Compute
     * @return builder
     */
    inline def scaleSettings(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.ScaleSettingsArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.AmlComputePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.ScaleSettingsArgs.builder
      builder.scaleSettings(args(argsBuilder).build)

    /**
     * @param subnet Virtual network subnet resource ID the compute nodes belong to.
     * @return builder
     */
    inline def subnet(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.ResourceIdArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.AmlComputePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.ResourceIdArgs.builder
      builder.subnet(args(argsBuilder).build)

    /**
     * @param userAccountCredentials Credentials for an administrator user account that will be created on each compute node.
     * @return builder
     */
    inline def userAccountCredentials(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.UserAccountCredentialsArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.AmlComputePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.UserAccountCredentialsArgs.builder
      builder.userAccountCredentials(args(argsBuilder).build)

    /**
     * @param virtualMachineImage Virtual Machine image for AML Compute - windows only
     * @return builder
     */
    inline def virtualMachineImage(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.VirtualMachineImageArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.AmlComputePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.VirtualMachineImageArgs.builder
      builder.virtualMachineImage(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.ApiKeyAuthWorkspaceConnectionPropertiesArgs.Builder)
    /**
     * @param credentials Api key object for workspace connection credential.
     * @return builder
     */
    inline def credentials(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.WorkspaceConnectionApiKeyArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.ApiKeyAuthWorkspaceConnectionPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.WorkspaceConnectionApiKeyArgs.builder
      builder.credentials(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.AutoMLJobArgs.Builder)
    /**
     * @param notificationSetting Notification setting for the job
     * @return builder
     */
    inline def notificationSetting(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.NotificationSettingArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.AutoMLJobArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.NotificationSettingArgs.builder
      builder.notificationSetting(args(argsBuilder).build)

    /**
     * @param queueSettings Queue settings for the job
     * @return builder
     */
    inline def queueSettings(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.QueueSettingsArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.AutoMLJobArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.QueueSettingsArgs.builder
      builder.queueSettings(args(argsBuilder).build)

    /**
     * @param resources Compute Resource configuration for the job.
     * @return builder
     */
    inline def resources(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.JobResourceConfigurationArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.AutoMLJobArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.JobResourceConfigurationArgs.builder
      builder.resources(args(argsBuilder).build)

    /**
     * @param services List of JobEndpoints.
     * For local jobs, a job endpoint will have an endpoint value of FileStreamObject.
     * @return builder
     */
    inline def services(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.machinelearningservices.inputs.JobServiceArgs.Builder, com.pulumi.azurenative.machinelearningservices.inputs.JobServiceArgs]]):
        com.pulumi.azurenative.machinelearningservices.inputs.AutoMLJobArgs.Builder =
      builder.services(entries(MapEntries.empty(args => args(com.pulumi.azurenative.machinelearningservices.inputs.JobServiceArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.BatchDeploymentPropertiesArgs.Builder)
    /**
     * @param codeConfiguration Code configuration for the endpoint deployment.
     * @return builder
     */
    inline def codeConfiguration(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.CodeConfigurationArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.BatchDeploymentPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.CodeConfigurationArgs.builder
      builder.codeConfiguration(args(argsBuilder).build)

    /**
     * @param deploymentConfiguration Properties relevant to different deployment types.
     * @return builder
     */
    inline def deploymentConfiguration(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.BatchPipelineComponentDeploymentConfigurationArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.BatchDeploymentPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.BatchPipelineComponentDeploymentConfigurationArgs.builder
      builder.deploymentConfiguration(args(argsBuilder).build)

    /**
     * @param resources Indicates compute configuration for the job.
     * If not provided, will default to the defaults defined in ResourceConfiguration.
     * @return builder
     */
    inline def resources(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.DeploymentResourceConfigurationArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.BatchDeploymentPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.DeploymentResourceConfigurationArgs.builder
      builder.resources(args(argsBuilder).build)

    /**
     * @param retrySettings Retry Settings for the batch inference operation.
     * If not provided, will default to the defaults defined in BatchRetrySettings.
     * @return builder
     */
    inline def retrySettings(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.BatchRetrySettingsArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.BatchDeploymentPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.BatchRetrySettingsArgs.builder
      builder.retrySettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.BatchEndpointPropertiesArgs.Builder)
    /**
     * @param defaults Default values for Batch Endpoint
     * @return builder
     */
    inline def defaults(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.BatchEndpointDefaultsArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.BatchEndpointPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.BatchEndpointDefaultsArgs.builder
      builder.defaults(args(argsBuilder).build)

    /**
     * @param keys EndpointAuthKeys to set initially on an Endpoint.
     * This property will always be returned as null. AuthKey values must be retrieved using the ListKeys API.
     * @return builder
     */
    inline def keys(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.EndpointAuthKeysArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.BatchEndpointPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.EndpointAuthKeysArgs.builder
      builder.keys(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.BatchPipelineComponentDeploymentConfigurationArgs.Builder)
    /**
     * @param componentId The ARM id of the component to be run.
     * @return builder
     */
    inline def componentId(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.IdAssetReferenceArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.BatchPipelineComponentDeploymentConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.IdAssetReferenceArgs.builder
      builder.componentId(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.CapacityReservationGroupArgs.Builder)
    /**
     * @param offer Offer used by this capacity reservation group.
     * @return builder
     */
    inline def offer(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.ServerlessOfferArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.CapacityReservationGroupArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.ServerlessOfferArgs.builder
      builder.offer(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.CategoricalDataDriftMetricThresholdArgs.Builder)
    /**
     * @param threshold The threshold value. If null, a default value will be set depending on the selected metric.
     * @return builder
     */
    inline def threshold(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.MonitoringThresholdArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.CategoricalDataDriftMetricThresholdArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.MonitoringThresholdArgs.builder
      builder.threshold(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.CategoricalDataQualityMetricThresholdArgs.Builder)
    /**
     * @param threshold The threshold value. If null, a default value will be set depending on the selected metric.
     * @return builder
     */
    inline def threshold(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.MonitoringThresholdArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.CategoricalDataQualityMetricThresholdArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.MonitoringThresholdArgs.builder
      builder.threshold(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.CategoricalPredictionDriftMetricThresholdArgs.Builder)
    /**
     * @param threshold The threshold value. If null, a default value will be set depending on the selected metric.
     * @return builder
     */
    inline def threshold(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.MonitoringThresholdArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.CategoricalPredictionDriftMetricThresholdArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.MonitoringThresholdArgs.builder
      builder.threshold(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.CertificateDatastoreCredentialsArgs.Builder)
    /**
     * @param secrets [Required] Service principal secrets.
     * @return builder
     */
    inline def secrets(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.CertificateDatastoreSecretsArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.CertificateDatastoreCredentialsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.CertificateDatastoreSecretsArgs.builder
      builder.secrets(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.ClassificationArgs.Builder)
    /**
     * @param featurizationSettings Featurization inputs needed for AutoML job.
     * @return builder
     */
    inline def featurizationSettings(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.TableVerticalFeaturizationSettingsArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.ClassificationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.TableVerticalFeaturizationSettingsArgs.builder
      builder.featurizationSettings(args(argsBuilder).build)

    /**
     * @param limitSettings Execution constraints for AutoMLJob.
     * @return builder
     */
    inline def limitSettings(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.TableVerticalLimitSettingsArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.ClassificationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.TableVerticalLimitSettingsArgs.builder
      builder.limitSettings(args(argsBuilder).build)

    /**
     * @param testData Test data input.
     * @return builder
     */
    inline def testData(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.MLTableJobInputArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.ClassificationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.MLTableJobInputArgs.builder
      builder.testData(args(argsBuilder).build)

    /**
     * @param trainingData [Required] Training data input.
     * @return builder
     */
    inline def trainingData(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.MLTableJobInputArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.ClassificationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.MLTableJobInputArgs.builder
      builder.trainingData(args(argsBuilder).build)

    /**
     * @param trainingSettings Inputs for training phase for an AutoML Job.
     * @return builder
     */
    inline def trainingSettings(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.ClassificationTrainingSettingsArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.ClassificationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.ClassificationTrainingSettingsArgs.builder
      builder.trainingSettings(args(argsBuilder).build)

    /**
     * @param validationData Validation data inputs.
     * @return builder
     */
    inline def validationData(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.MLTableJobInputArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.ClassificationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.MLTableJobInputArgs.builder
      builder.validationData(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.ClassificationTrainingSettingsArgs.Builder)
    /**
     * @param stackEnsembleSettings Stack ensemble settings for stack ensemble run.
     * @return builder
     */
    inline def stackEnsembleSettings(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.StackEnsembleSettingsArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.ClassificationTrainingSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.StackEnsembleSettingsArgs.builder
      builder.stackEnsembleSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.CommandJobArgs.Builder)
    /**
     * @param limits Command Job limit.
     * @return builder
     */
    inline def limits(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.CommandJobLimitsArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.CommandJobArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.CommandJobLimitsArgs.builder
      builder.limits(args(argsBuilder).build)

    /**
     * @param notificationSetting Notification setting for the job
     * @return builder
     */
    inline def notificationSetting(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.NotificationSettingArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.CommandJobArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.NotificationSettingArgs.builder
      builder.notificationSetting(args(argsBuilder).build)

    /**
     * @param queueSettings Queue settings for the job
     * @return builder
     */
    inline def queueSettings(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.QueueSettingsArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.CommandJobArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.QueueSettingsArgs.builder
      builder.queueSettings(args(argsBuilder).build)

    /**
     * @param resources Compute Resource configuration for the job.
     * @return builder
     */
    inline def resources(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.JobResourceConfigurationArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.CommandJobArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.JobResourceConfigurationArgs.builder
      builder.resources(args(argsBuilder).build)

    /**
     * @param services List of JobEndpoints.
     * For local jobs, a job endpoint will have an endpoint value of FileStreamObject.
     * @return builder
     */
    inline def services(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.machinelearningservices.inputs.JobServiceArgs.Builder, com.pulumi.azurenative.machinelearningservices.inputs.JobServiceArgs]]):
        com.pulumi.azurenative.machinelearningservices.inputs.CommandJobArgs.Builder =
      builder.services(entries(MapEntries.empty(args => args(com.pulumi.azurenative.machinelearningservices.inputs.JobServiceArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.ComputeInstanceArgs.Builder)
    /**
     * @param properties Properties of ComputeInstance
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.ComputeInstancePropertiesArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.ComputeInstanceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.ComputeInstancePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.ComputeInstancePropertiesArgs.Builder)
    /**
     * @param customServices List of Custom Services added to the compute.
     * @return builder
     */
    inline def customServices(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.CustomServiceArgs.Builder]*):
        com.pulumi.azurenative.machinelearningservices.inputs.ComputeInstancePropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.CustomServiceArgs.builder
      builder.customServices(args.map(_(argsBuilder).build)*)

    /**
     * @param personalComputeInstanceSettings Settings for a personal compute instance.
     * @return builder
     */
    inline def personalComputeInstanceSettings(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.PersonalComputeInstanceSettingsArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.ComputeInstancePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.PersonalComputeInstanceSettingsArgs.builder
      builder.personalComputeInstanceSettings(args(argsBuilder).build)

    /**
     * @param schedules The list of schedules to be applied on the computes.
     * @return builder
     */
    inline def schedules(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.ComputeSchedulesArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.ComputeInstancePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.ComputeSchedulesArgs.builder
      builder.schedules(args(argsBuilder).build)

    /**
     * @param setupScripts Details of customized scripts to execute for setting up the cluster.
     * @return builder
     */
    inline def setupScripts(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.SetupScriptsArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.ComputeInstancePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.SetupScriptsArgs.builder
      builder.setupScripts(args(argsBuilder).build)

    /**
     * @param sshSettings Specifies policy and settings for SSH access.
     * @return builder
     */
    inline def sshSettings(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.ComputeInstanceSshSettingsArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.ComputeInstancePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.ComputeInstanceSshSettingsArgs.builder
      builder.sshSettings(args(argsBuilder).build)

    /**
     * @param subnet Virtual network subnet resource ID the compute nodes belong to.
     * @return builder
     */
    inline def subnet(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.ResourceIdArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.ComputeInstancePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.ResourceIdArgs.builder
      builder.subnet(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.ComputeSchedulesArgs.Builder)
    /**
     * @param computeStartStop The list of compute start stop schedules to be applied.
     * @return builder
     */
    inline def computeStartStop(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.ComputeStartStopScheduleArgs.Builder]*):
        com.pulumi.azurenative.machinelearningservices.inputs.ComputeSchedulesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.ComputeStartStopScheduleArgs.builder
      builder.computeStartStop(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.ComputeStartStopScheduleArgs.Builder)
    /**
     * @param cron Required if triggerType is Cron.
     * @return builder
     */
    inline def cron(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.CronArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.ComputeStartStopScheduleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.CronArgs.builder
      builder.cron(args(argsBuilder).build)

    /**
     * @param recurrence Required if triggerType is Recurrence.
     * @return builder
     */
    inline def recurrence(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.RecurrenceArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.ComputeStartStopScheduleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.RecurrenceArgs.builder
      builder.recurrence(args(argsBuilder).build)

    /**
     * @param schedule [Deprecated] Not used any more.
     * @return builder
     */
    inline def schedule(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.ScheduleBaseArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.ComputeStartStopScheduleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.ScheduleBaseArgs.builder
      builder.schedule(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.ContainerResourceRequirementsArgs.Builder)
    /**
     * @param containerResourceLimits Container resource limit info:
     * @return builder
     */
    inline def containerResourceLimits(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.ContainerResourceSettingsArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.ContainerResourceRequirementsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.ContainerResourceSettingsArgs.builder
      builder.containerResourceLimits(args(argsBuilder).build)

    /**
     * @param containerResourceRequests Container resource request info:
     * @return builder
     */
    inline def containerResourceRequests(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.ContainerResourceSettingsArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.ContainerResourceRequirementsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.ContainerResourceSettingsArgs.builder
      builder.containerResourceRequests(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.ContentSafetyEndpointDeploymentResourcePropertiesArgs.Builder)
    /**
     * @param model Model used for the endpoint deployment.
     * @return builder
     */
    inline def model(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.EndpointDeploymentModelArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.ContentSafetyEndpointDeploymentResourcePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.EndpointDeploymentModelArgs.builder
      builder.model(args(argsBuilder).build)

    inline def sku(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.CognitiveServicesSkuArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.ContentSafetyEndpointDeploymentResourcePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.CognitiveServicesSkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.CreateMonitorActionArgs.Builder)
    /**
     * @param monitorDefinition [Required] Defines the monitor.
     * @return builder
     */
    inline def monitorDefinition(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.MonitorDefinitionArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.CreateMonitorActionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.MonitorDefinitionArgs.builder
      builder.monitorDefinition(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.CustomKeysWorkspaceConnectionPropertiesArgs.Builder)
    /**
     * @param credentials Custom Keys credential object
     * @return builder
     */
    inline def credentials(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.CustomKeysArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.CustomKeysWorkspaceConnectionPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.CustomKeysArgs.builder
      builder.credentials(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.CustomMetricThresholdArgs.Builder)
    /**
     * @param threshold The threshold value. If null, a default value will be set depending on the selected metric.
     * @return builder
     */
    inline def threshold(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.MonitoringThresholdArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.CustomMetricThresholdArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.MonitoringThresholdArgs.builder
      builder.threshold(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.CustomMonitoringSignalArgs.Builder)
    /**
     * @param metricThresholds [Required] A list of metrics to calculate and their associated thresholds.
     * @return builder
     */
    inline def metricThresholds(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.CustomMetricThresholdArgs.Builder]*):
        com.pulumi.azurenative.machinelearningservices.inputs.CustomMonitoringSignalArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.CustomMetricThresholdArgs.builder
      builder.metricThresholds(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.CustomServiceArgs.Builder)
    /**
     * @param docker Describes the docker settings for the image
     * @return builder
     */
    inline def docker(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.DockerArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.CustomServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.DockerArgs.builder
      builder.docker(args(argsBuilder).build)

    /**
     * @param endpoints Configuring the endpoints for the container
     * @return builder
     */
    inline def endpoints(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.EndpointArgs.Builder]*):
        com.pulumi.azurenative.machinelearningservices.inputs.CustomServiceArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.EndpointArgs.builder
      builder.endpoints(args.map(_(argsBuilder).build)*)

    /**
     * @param environmentVariables Environment Variable for the container
     * @return builder
     */
    inline def environmentVariables(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.machinelearningservices.inputs.EnvironmentVariableArgs.Builder, com.pulumi.azurenative.machinelearningservices.inputs.EnvironmentVariableArgs]]):
        com.pulumi.azurenative.machinelearningservices.inputs.CustomServiceArgs.Builder =
      builder.environmentVariables(entries(MapEntries.empty(args => args(com.pulumi.azurenative.machinelearningservices.inputs.EnvironmentVariableArgs.builder).build)).asJava)

    /**
     * @param image Describes the Image Specifications
     * @return builder
     */
    inline def image(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.ImageArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.CustomServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.ImageArgs.builder
      builder.image(args(argsBuilder).build)

    /**
     * @param kernel Describes the jupyter kernel settings for the image if its a custom environment
     * @return builder
     */
    inline def kernel(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.JupyterKernelConfigArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.CustomServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.JupyterKernelConfigArgs.builder
      builder.kernel(args(argsBuilder).build)

    /**
     * @param volumes Configuring the volumes for the container
     * @return builder
     */
    inline def volumes(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.VolumeDefinitionArgs.Builder]*):
        com.pulumi.azurenative.machinelearningservices.inputs.CustomServiceArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.VolumeDefinitionArgs.builder
      builder.volumes(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.DataCollectorArgs.Builder)
    /**
     * @param collections [Required] The collection configuration. Each collection has it own configuration to collect model data and the name of collection can be arbitrary string.
     * Model data collector can be used for either payload logging or custom logging or both of them. Collection request and response are reserved for payload logging, others are for custom logging.
     * @return builder
     */
    inline def collections(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.machinelearningservices.inputs.CollectionArgs.Builder, com.pulumi.azurenative.machinelearningservices.inputs.CollectionArgs]]):
        com.pulumi.azurenative.machinelearningservices.inputs.DataCollectorArgs.Builder =
      builder.collections(entries(MapEntries.empty(args => args(com.pulumi.azurenative.machinelearningservices.inputs.CollectionArgs.builder).build)).asJava)

    /**
     * @param requestLogging The request logging configuration for mdc, it includes advanced logging settings for all collections. It&#39;s optional.
     * @return builder
     */
    inline def requestLogging(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.RequestLoggingArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.DataCollectorArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.RequestLoggingArgs.builder
      builder.requestLogging(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.DataDriftMonitoringSignalArgs.Builder)
    /**
     * @param featureImportanceSettings The settings for computing feature importance.
     * @return builder
     */
    inline def featureImportanceSettings(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.FeatureImportanceSettingsArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.DataDriftMonitoringSignalArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.FeatureImportanceSettingsArgs.builder
      builder.featureImportanceSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.DataLakeAnalyticsArgs.Builder)
    inline def properties(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.DataLakeAnalyticsSchemaPropertiesArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.DataLakeAnalyticsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.DataLakeAnalyticsSchemaPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.DataQualityMonitoringSignalArgs.Builder)
    /**
     * @param featureImportanceSettings The settings for computing feature importance.
     * @return builder
     */
    inline def featureImportanceSettings(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.FeatureImportanceSettingsArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.DataQualityMonitoringSignalArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.FeatureImportanceSettingsArgs.builder
      builder.featureImportanceSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.DatabricksArgs.Builder)
    /**
     * @param properties Properties of Databricks
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.DatabricksPropertiesArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.DatabricksArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.DatabricksPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.DatasetCreateRequestParametersArgs.Builder)
    inline def path(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.DatasetCreateRequestPathArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.DatasetCreateRequestParametersArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.DatasetCreateRequestPathArgs.builder
      builder.path(args(argsBuilder).build)

    inline def query(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.DatasetCreateRequestQueryArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.DatasetCreateRequestParametersArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.DatasetCreateRequestQueryArgs.builder
      builder.query(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.DatasetCreateRequestPathArgs.Builder)
    inline def dataPath(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.DatasetCreateRequestDataPathArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.DatasetCreateRequestPathArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.DatasetCreateRequestDataPathArgs.builder
      builder.dataPath(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.DockerBuildArgs.Builder)
    /**
     * @param platform The platform information of the docker image.
     * @return builder
     */
    inline def platform(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.DockerImagePlatformArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.DockerBuildArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.DockerImagePlatformArgs.builder
      builder.platform(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.DockerImageArgs.Builder)
    /**
     * @param platform The platform information of the docker image.
     * @return builder
     */
    inline def platform(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.DockerImagePlatformArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.DockerImageArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.DockerImagePlatformArgs.builder
      builder.platform(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.EncryptionPropertyArgs.Builder)
    /**
     * @param identity Identity to be used with the keyVault
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.IdentityForCmkArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.EncryptionPropertyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.IdentityForCmkArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param keyVaultProperties KeyVault details to do the encryption
     * @return builder
     */
    inline def keyVaultProperties(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.KeyVaultPropertiesArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.EncryptionPropertyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.KeyVaultPropertiesArgs.builder
      builder.keyVaultProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.EnvironmentSpecificationVersionArgs.Builder)
    /**
     * @param inferenceContainerProperties Defines configuration specific to inference.
     * @return builder
     */
    inline def inferenceContainerProperties(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.InferenceContainerPropertiesArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.EnvironmentSpecificationVersionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.InferenceContainerPropertiesArgs.builder
      builder.inferenceContainerProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.EnvironmentVersionPropertiesArgs.Builder)
    /**
     * @param build Configuration settings for Docker build context.
     * @return builder
     */
    inline def build(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.BuildContextArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.EnvironmentVersionPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.BuildContextArgs.builder
      builder.build(args(argsBuilder).build)

    /**
     * @param inferenceConfig Defines configuration specific to inference.
     * @return builder
     */
    inline def inferenceConfig(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.InferenceContainerPropertiesArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.EnvironmentVersionPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.InferenceContainerPropertiesArgs.builder
      builder.inferenceConfig(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.FeatureAttributionDriftMonitoringSignalArgs.Builder)
    /**
     * @param featureImportanceSettings [Required] The settings for computing feature importance.
     * @return builder
     */
    inline def featureImportanceSettings(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.FeatureImportanceSettingsArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.FeatureAttributionDriftMonitoringSignalArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.FeatureImportanceSettingsArgs.builder
      builder.featureImportanceSettings(args(argsBuilder).build)

    /**
     * @param metricThreshold [Required] A list of metrics to calculate and their associated thresholds.
     * @return builder
     */
    inline def metricThreshold(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.FeatureAttributionMetricThresholdArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.FeatureAttributionDriftMonitoringSignalArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.FeatureAttributionMetricThresholdArgs.builder
      builder.metricThreshold(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.FeatureAttributionMetricThresholdArgs.Builder)
    /**
     * @param threshold The threshold value. If null, a default value will be set depending on the selected metric.
     * @return builder
     */
    inline def threshold(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.MonitoringThresholdArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.FeatureAttributionMetricThresholdArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.MonitoringThresholdArgs.builder
      builder.threshold(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.FeatureStoreSettingsArgs.Builder)
    inline def computeRuntime(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.ComputeRuntimeDtoArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.FeatureStoreSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.ComputeRuntimeDtoArgs.builder
      builder.computeRuntime(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.FeaturesetVersionPropertiesArgs.Builder)
    /**
     * @param materializationSettings Specifies the materialization settings
     * @return builder
     */
    inline def materializationSettings(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.MaterializationSettingsArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.FeaturesetVersionPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.MaterializationSettingsArgs.builder
      builder.materializationSettings(args(argsBuilder).build)

    /**
     * @param specification Specifies the feature spec details
     * @return builder
     */
    inline def specification(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.FeaturesetSpecificationArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.FeaturesetVersionPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.FeaturesetSpecificationArgs.builder
      builder.specification(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.FeaturestoreEntityVersionPropertiesArgs.Builder)
    /**
     * @param indexColumns Specifies index columns
     * @return builder
     */
    inline def indexColumns(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.IndexColumnArgs.Builder]*):
        com.pulumi.azurenative.machinelearningservices.inputs.FeaturestoreEntityVersionPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.IndexColumnArgs.builder
      builder.indexColumns(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.ForecastingArgs.Builder)
    /**
     * @param featurizationSettings Featurization inputs needed for AutoML job.
     * @return builder
     */
    inline def featurizationSettings(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.TableVerticalFeaturizationSettingsArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.ForecastingArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.TableVerticalFeaturizationSettingsArgs.builder
      builder.featurizationSettings(args(argsBuilder).build)

    /**
     * @param forecastingSettings Forecasting task specific inputs.
     * @return builder
     */
    inline def forecastingSettings(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.ForecastingSettingsArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.ForecastingArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.ForecastingSettingsArgs.builder
      builder.forecastingSettings(args(argsBuilder).build)

    /**
     * @param limitSettings Execution constraints for AutoMLJob.
     * @return builder
     */
    inline def limitSettings(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.TableVerticalLimitSettingsArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.ForecastingArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.TableVerticalLimitSettingsArgs.builder
      builder.limitSettings(args(argsBuilder).build)

    /**
     * @param testData Test data input.
     * @return builder
     */
    inline def testData(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.MLTableJobInputArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.ForecastingArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.MLTableJobInputArgs.builder
      builder.testData(args(argsBuilder).build)

    /**
     * @param trainingData [Required] Training data input.
     * @return builder
     */
    inline def trainingData(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.MLTableJobInputArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.ForecastingArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.MLTableJobInputArgs.builder
      builder.trainingData(args(argsBuilder).build)

    /**
     * @param trainingSettings Inputs for training phase for an AutoML Job.
     * @return builder
     */
    inline def trainingSettings(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.ForecastingTrainingSettingsArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.ForecastingArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.ForecastingTrainingSettingsArgs.builder
      builder.trainingSettings(args(argsBuilder).build)

    /**
     * @param validationData Validation data inputs.
     * @return builder
     */
    inline def validationData(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.MLTableJobInputArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.ForecastingArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.MLTableJobInputArgs.builder
      builder.validationData(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.ForecastingTrainingSettingsArgs.Builder)
    /**
     * @param stackEnsembleSettings Stack ensemble settings for stack ensemble run.
     * @return builder
     */
    inline def stackEnsembleSettings(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.StackEnsembleSettingsArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.ForecastingTrainingSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.StackEnsembleSettingsArgs.builder
      builder.stackEnsembleSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.GroupEnvironmentConfigurationArgs.Builder)
    /**
     * @param environmentVariables Environment variables configuration for the inference pool.
     * @return builder
     */
    inline def environmentVariables(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.StringStringKeyValuePairArgs.Builder]*):
        com.pulumi.azurenative.machinelearningservices.inputs.GroupEnvironmentConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.StringStringKeyValuePairArgs.builder
      builder.environmentVariables(args.map(_(argsBuilder).build)*)

    /**
     * @param livenessProbe Liveness probe monitors the health of the container regularly.
     * @return builder
     */
    inline def livenessProbe(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.ProbeSettingsArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.GroupEnvironmentConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.ProbeSettingsArgs.builder
      builder.livenessProbe(args(argsBuilder).build)

    /**
     * @param readinessProbe Readiness probe validates if the container is ready to serve traffic. The properties and defaults are the same as liveness probe.
     * @return builder
     */
    inline def readinessProbe(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.ProbeSettingsArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.GroupEnvironmentConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.ProbeSettingsArgs.builder
      builder.readinessProbe(args(argsBuilder).build)

    /**
     * @param startupProbe This verifies whether the application within a container is started. Startup probes run before any other probe, and, unless it finishes successfully, disables other probes.
     * @return builder
     */
    inline def startupProbe(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.ProbeSettingsArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.GroupEnvironmentConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.ProbeSettingsArgs.builder
      builder.startupProbe(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.HDInsightArgs.Builder)
    /**
     * @param properties HDInsight compute properties
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.HDInsightPropertiesArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.HDInsightArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.HDInsightPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.HDInsightPropertiesArgs.Builder)
    /**
     * @param administratorAccount Admin credentials for master node of the cluster
     * @return builder
     */
    inline def administratorAccount(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.VirtualMachineSshCredentialsArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.HDInsightPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.VirtualMachineSshCredentialsArgs.builder
      builder.administratorAccount(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.ImageClassificationArgs.Builder)
    /**
     * @param limitSettings [Required] Limit settings for the AutoML job.
     * @return builder
     */
    inline def limitSettings(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.ImageLimitSettingsArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.ImageClassificationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.ImageLimitSettingsArgs.builder
      builder.limitSettings(args(argsBuilder).build)

    /**
     * @param modelSettings Settings used for training the model.
     * @return builder
     */
    inline def modelSettings(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.ImageModelSettingsClassificationArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.ImageClassificationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.ImageModelSettingsClassificationArgs.builder
      builder.modelSettings(args(argsBuilder).build)

    /**
     * @param searchSpace Search space for sampling different combinations of models and their hyperparameters.
     * @return builder
     */
    inline def searchSpace(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.ImageModelDistributionSettingsClassificationArgs.Builder]*):
        com.pulumi.azurenative.machinelearningservices.inputs.ImageClassificationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.ImageModelDistributionSettingsClassificationArgs.builder
      builder.searchSpace(args.map(_(argsBuilder).build)*)

    /**
     * @param sweepSettings Model sweeping and hyperparameter sweeping related settings.
     * @return builder
     */
    inline def sweepSettings(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.ImageSweepSettingsArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.ImageClassificationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.ImageSweepSettingsArgs.builder
      builder.sweepSettings(args(argsBuilder).build)

    /**
     * @param trainingData [Required] Training data input.
     * @return builder
     */
    inline def trainingData(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.MLTableJobInputArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.ImageClassificationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.MLTableJobInputArgs.builder
      builder.trainingData(args(argsBuilder).build)

    /**
     * @param validationData Validation data inputs.
     * @return builder
     */
    inline def validationData(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.MLTableJobInputArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.ImageClassificationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.MLTableJobInputArgs.builder
      builder.validationData(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.ImageClassificationMultilabelArgs.Builder)
    /**
     * @param limitSettings [Required] Limit settings for the AutoML job.
     * @return builder
     */
    inline def limitSettings(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.ImageLimitSettingsArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.ImageClassificationMultilabelArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.ImageLimitSettingsArgs.builder
      builder.limitSettings(args(argsBuilder).build)

    /**
     * @param modelSettings Settings used for training the model.
     * @return builder
     */
    inline def modelSettings(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.ImageModelSettingsClassificationArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.ImageClassificationMultilabelArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.ImageModelSettingsClassificationArgs.builder
      builder.modelSettings(args(argsBuilder).build)

    /**
     * @param searchSpace Search space for sampling different combinations of models and their hyperparameters.
     * @return builder
     */
    inline def searchSpace(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.ImageModelDistributionSettingsClassificationArgs.Builder]*):
        com.pulumi.azurenative.machinelearningservices.inputs.ImageClassificationMultilabelArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.ImageModelDistributionSettingsClassificationArgs.builder
      builder.searchSpace(args.map(_(argsBuilder).build)*)

    /**
     * @param sweepSettings Model sweeping and hyperparameter sweeping related settings.
     * @return builder
     */
    inline def sweepSettings(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.ImageSweepSettingsArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.ImageClassificationMultilabelArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.ImageSweepSettingsArgs.builder
      builder.sweepSettings(args(argsBuilder).build)

    /**
     * @param trainingData [Required] Training data input.
     * @return builder
     */
    inline def trainingData(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.MLTableJobInputArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.ImageClassificationMultilabelArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.MLTableJobInputArgs.builder
      builder.trainingData(args(argsBuilder).build)

    /**
     * @param validationData Validation data inputs.
     * @return builder
     */
    inline def validationData(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.MLTableJobInputArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.ImageClassificationMultilabelArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.MLTableJobInputArgs.builder
      builder.validationData(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.ImageInstanceSegmentationArgs.Builder)
    /**
     * @param limitSettings [Required] Limit settings for the AutoML job.
     * @return builder
     */
    inline def limitSettings(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.ImageLimitSettingsArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.ImageInstanceSegmentationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.ImageLimitSettingsArgs.builder
      builder.limitSettings(args(argsBuilder).build)

    /**
     * @param modelSettings Settings used for training the model.
     * @return builder
     */
    inline def modelSettings(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.ImageModelSettingsObjectDetectionArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.ImageInstanceSegmentationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.ImageModelSettingsObjectDetectionArgs.builder
      builder.modelSettings(args(argsBuilder).build)

    /**
     * @param searchSpace Search space for sampling different combinations of models and their hyperparameters.
     * @return builder
     */
    inline def searchSpace(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.ImageModelDistributionSettingsObjectDetectionArgs.Builder]*):
        com.pulumi.azurenative.machinelearningservices.inputs.ImageInstanceSegmentationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.ImageModelDistributionSettingsObjectDetectionArgs.builder
      builder.searchSpace(args.map(_(argsBuilder).build)*)

    /**
     * @param sweepSettings Model sweeping and hyperparameter sweeping related settings.
     * @return builder
     */
    inline def sweepSettings(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.ImageSweepSettingsArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.ImageInstanceSegmentationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.ImageSweepSettingsArgs.builder
      builder.sweepSettings(args(argsBuilder).build)

    /**
     * @param trainingData [Required] Training data input.
     * @return builder
     */
    inline def trainingData(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.MLTableJobInputArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.ImageInstanceSegmentationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.MLTableJobInputArgs.builder
      builder.trainingData(args(argsBuilder).build)

    /**
     * @param validationData Validation data inputs.
     * @return builder
     */
    inline def validationData(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.MLTableJobInputArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.ImageInstanceSegmentationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.MLTableJobInputArgs.builder
      builder.validationData(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.ImageModelSettingsClassificationArgs.Builder)
    /**
     * @param checkpointModel The pretrained checkpoint model for incremental training.
     * @return builder
     */
    inline def checkpointModel(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.MLFlowModelJobInputArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.ImageModelSettingsClassificationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.MLFlowModelJobInputArgs.builder
      builder.checkpointModel(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.ImageModelSettingsObjectDetectionArgs.Builder)
    /**
     * @param checkpointModel The pretrained checkpoint model for incremental training.
     * @return builder
     */
    inline def checkpointModel(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.MLFlowModelJobInputArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.ImageModelSettingsObjectDetectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.MLFlowModelJobInputArgs.builder
      builder.checkpointModel(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.ImageObjectDetectionArgs.Builder)
    /**
     * @param limitSettings [Required] Limit settings for the AutoML job.
     * @return builder
     */
    inline def limitSettings(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.ImageLimitSettingsArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.ImageObjectDetectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.ImageLimitSettingsArgs.builder
      builder.limitSettings(args(argsBuilder).build)

    /**
     * @param modelSettings Settings used for training the model.
     * @return builder
     */
    inline def modelSettings(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.ImageModelSettingsObjectDetectionArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.ImageObjectDetectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.ImageModelSettingsObjectDetectionArgs.builder
      builder.modelSettings(args(argsBuilder).build)

    /**
     * @param searchSpace Search space for sampling different combinations of models and their hyperparameters.
     * @return builder
     */
    inline def searchSpace(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.ImageModelDistributionSettingsObjectDetectionArgs.Builder]*):
        com.pulumi.azurenative.machinelearningservices.inputs.ImageObjectDetectionArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.ImageModelDistributionSettingsObjectDetectionArgs.builder
      builder.searchSpace(args.map(_(argsBuilder).build)*)

    /**
     * @param sweepSettings Model sweeping and hyperparameter sweeping related settings.
     * @return builder
     */
    inline def sweepSettings(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.ImageSweepSettingsArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.ImageObjectDetectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.ImageSweepSettingsArgs.builder
      builder.sweepSettings(args(argsBuilder).build)

    /**
     * @param trainingData [Required] Training data input.
     * @return builder
     */
    inline def trainingData(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.MLTableJobInputArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.ImageObjectDetectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.MLTableJobInputArgs.builder
      builder.trainingData(args(argsBuilder).build)

    /**
     * @param validationData Validation data inputs.
     * @return builder
     */
    inline def validationData(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.MLTableJobInputArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.ImageObjectDetectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.MLTableJobInputArgs.builder
      builder.validationData(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.InferenceContainerPropertiesArgs.Builder)
    /**
     * @param livenessRoute The route to check the liveness of the inference server container.
     * @return builder
     */
    inline def livenessRoute(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.RouteArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.InferenceContainerPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.RouteArgs.builder
      builder.livenessRoute(args(argsBuilder).build)

    /**
     * @param readinessRoute The route to check the readiness of the inference server container.
     * @return builder
     */
    inline def readinessRoute(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.RouteArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.InferenceContainerPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.RouteArgs.builder
      builder.readinessRoute(args(argsBuilder).build)

    /**
     * @param scoringRoute The port to send the scoring requests to, within the inference server container.
     * @return builder
     */
    inline def scoringRoute(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.RouteArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.InferenceContainerPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.RouteArgs.builder
      builder.scoringRoute(args(argsBuilder).build)

    /**
     * @param startupRoute The route to check the startup of the application in the container.
     * @return builder
     */
    inline def startupRoute(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.RouteArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.InferenceContainerPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.RouteArgs.builder
      builder.startupRoute(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.InferenceEndpointArgs.Builder)
    /**
     * @param properties Property dictionary. Properties can be added, but not removed or altered.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.StringStringKeyValuePairArgs.Builder]*):
        com.pulumi.azurenative.machinelearningservices.inputs.InferenceEndpointArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.StringStringKeyValuePairArgs.builder
      builder.properties(args.map(_(argsBuilder).build)*)

    /**
     * @param requestConfiguration RequestConfiguration for endpoint.
     * @return builder
     */
    inline def requestConfiguration(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.RequestConfigurationArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.InferenceEndpointArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.RequestConfigurationArgs.builder
      builder.requestConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.InferenceGroupArgs.Builder)
    /**
     * @param environmentConfiguration Gets or sets environment configuration for the inference group. Used if PoolType=ScaleUnit.
     * @return builder
     */
    inline def environmentConfiguration(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.GroupEnvironmentConfigurationArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.InferenceGroupArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.GroupEnvironmentConfigurationArgs.builder
      builder.environmentConfiguration(args(argsBuilder).build)

    /**
     * @param modelConfiguration Gets or sets model configuration for the inference group. Used if PoolType=ScaleUnit.
     * @return builder
     */
    inline def modelConfiguration(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.GroupModelConfigurationArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.InferenceGroupArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.GroupModelConfigurationArgs.builder
      builder.modelConfiguration(args(argsBuilder).build)

    /**
     * @param properties Property dictionary. Properties can be added, but not removed or altered.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.StringStringKeyValuePairArgs.Builder]*):
        com.pulumi.azurenative.machinelearningservices.inputs.InferenceGroupArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.StringStringKeyValuePairArgs.builder
      builder.properties(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.InferencePoolArgs.Builder)
    /**
     * @param properties Property dictionary. Properties can be added, but not removed or altered.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.StringStringKeyValuePairArgs.Builder]*):
        com.pulumi.azurenative.machinelearningservices.inputs.InferencePoolArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.StringStringKeyValuePairArgs.builder
      builder.properties(args.map(_(argsBuilder).build)*)

    /**
     * @param scaleUnitConfiguration Gets or sets ScaleUnitConfiguration for the inference pool. Used if PoolType=ScaleUnit.
     * @return builder
     */
    inline def scaleUnitConfiguration(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.ScaleUnitConfigurationArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.InferencePoolArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.ScaleUnitConfigurationArgs.builder
      builder.scaleUnitConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.InstanceTypeSchemaArgs.Builder)
    /**
     * @param resources Resource requests/limits for this instance type
     * @return builder
     */
    inline def resources(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.InstanceTypeSchemaResourcesArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.InstanceTypeSchemaArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.InstanceTypeSchemaResourcesArgs.builder
      builder.resources(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.JobServiceArgs.Builder)
    /**
     * @param nodes Nodes that user would like to start the service on.
     * If Nodes is not set or set to null, the service will only be started on leader node.
     * @return builder
     */
    inline def nodes(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.AllNodesArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.JobServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.AllNodesArgs.builder
      builder.nodes(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.KubernetesArgs.Builder)
    /**
     * @param properties Properties of Kubernetes
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.KubernetesPropertiesArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.KubernetesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.KubernetesPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.KubernetesOnlineDeploymentArgs.Builder)
    /**
     * @param codeConfiguration Code configuration for the endpoint deployment.
     * @return builder
     */
    inline def codeConfiguration(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.CodeConfigurationArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.KubernetesOnlineDeploymentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.CodeConfigurationArgs.builder
      builder.codeConfiguration(args(argsBuilder).build)

    /**
     * @param containerResourceRequirements The resource requirements for the container (cpu and memory).
     * @return builder
     */
    inline def containerResourceRequirements(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.ContainerResourceRequirementsArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.KubernetesOnlineDeploymentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.ContainerResourceRequirementsArgs.builder
      builder.containerResourceRequirements(args(argsBuilder).build)

    /**
     * @param dataCollector The mdc configuration, we disable mdc when it&#39;s null.
     * @return builder
     */
    inline def dataCollector(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.DataCollectorArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.KubernetesOnlineDeploymentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.DataCollectorArgs.builder
      builder.dataCollector(args(argsBuilder).build)

    /**
     * @param livenessProbe Liveness probe monitors the health of the container regularly.
     * @return builder
     */
    inline def livenessProbe(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.ProbeSettingsArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.KubernetesOnlineDeploymentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.ProbeSettingsArgs.builder
      builder.livenessProbe(args(argsBuilder).build)

    /**
     * @param readinessProbe Readiness probe validates if the container is ready to serve traffic. The properties and defaults are the same as liveness probe.
     * @return builder
     */
    inline def readinessProbe(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.ProbeSettingsArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.KubernetesOnlineDeploymentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.ProbeSettingsArgs.builder
      builder.readinessProbe(args(argsBuilder).build)

    /**
     * @param requestSettings Request settings for the deployment.
     * @return builder
     */
    inline def requestSettings(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.OnlineRequestSettingsArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.KubernetesOnlineDeploymentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.OnlineRequestSettingsArgs.builder
      builder.requestSettings(args(argsBuilder).build)

    /**
     * @param startupProbe Startup probe verify whether an application within a container has started successfully.
     * @return builder
     */
    inline def startupProbe(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.ProbeSettingsArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.KubernetesOnlineDeploymentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.ProbeSettingsArgs.builder
      builder.startupProbe(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.KubernetesPropertiesArgs.Builder)
    /**
     * @param instanceTypes Instance Type Schema
     * @return builder
     */
    inline def instanceTypes(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.machinelearningservices.inputs.InstanceTypeSchemaArgs.Builder, com.pulumi.azurenative.machinelearningservices.inputs.InstanceTypeSchemaArgs]]):
        com.pulumi.azurenative.machinelearningservices.inputs.KubernetesPropertiesArgs.Builder =
      builder.instanceTypes(entries(MapEntries.empty(args => args(com.pulumi.azurenative.machinelearningservices.inputs.InstanceTypeSchemaArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.LabelCategoryArgs.Builder)
    /**
     * @param classes Dictionary of label classes in this category.
     * @return builder
     */
    inline def classes(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.machinelearningservices.inputs.LabelClassArgs.Builder, com.pulumi.azurenative.machinelearningservices.inputs.LabelClassArgs]]):
        com.pulumi.azurenative.machinelearningservices.inputs.LabelCategoryArgs.Builder =
      builder.classes(entries(MapEntries.empty(args => args(com.pulumi.azurenative.machinelearningservices.inputs.LabelClassArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.LabelClassArgs.Builder)
    /**
     * @param subclasses Dictionary of subclasses of the label class.
     * @return builder
     */
    inline def subclasses(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.machinelearningservices.inputs.LabelClassArgs.Builder, com.pulumi.azurenative.machinelearningservices.inputs.LabelClassArgs]]):
        com.pulumi.azurenative.machinelearningservices.inputs.LabelClassArgs.Builder =
      builder.subclasses(entries(MapEntries.empty(args => args(com.pulumi.azurenative.machinelearningservices.inputs.LabelClassArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.LabelingJobArgs.Builder)
    /**
     * @param dataConfiguration Configuration of data used in the job.
     * @return builder
     */
    inline def dataConfiguration(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.LabelingDataConfigurationArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.LabelingJobArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.LabelingDataConfigurationArgs.builder
      builder.dataConfiguration(args(argsBuilder).build)

    /**
     * @param jobInstructions Labeling instructions of the job.
     * @return builder
     */
    inline def jobInstructions(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.LabelingJobInstructionsArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.LabelingJobArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.LabelingJobInstructionsArgs.builder
      builder.jobInstructions(args(argsBuilder).build)

    /**
     * @param labelCategories Label categories of the job.
     * @return builder
     */
    inline def labelCategories(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.machinelearningservices.inputs.LabelCategoryArgs.Builder, com.pulumi.azurenative.machinelearningservices.inputs.LabelCategoryArgs]]):
        com.pulumi.azurenative.machinelearningservices.inputs.LabelingJobArgs.Builder =
      builder.labelCategories(entries(MapEntries.empty(args => args(com.pulumi.azurenative.machinelearningservices.inputs.LabelCategoryArgs.builder).build)).asJava)

    /**
     * @param notificationSetting Notification setting for the job
     * @return builder
     */
    inline def notificationSetting(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.NotificationSettingArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.LabelingJobArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.NotificationSettingArgs.builder
      builder.notificationSetting(args(argsBuilder).build)

    /**
     * @param secretsConfiguration Configuration for secrets to be made available during runtime.
     * @return builder
     */
    inline def secretsConfiguration(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.machinelearningservices.inputs.SecretConfigurationArgs.Builder, com.pulumi.azurenative.machinelearningservices.inputs.SecretConfigurationArgs]]):
        com.pulumi.azurenative.machinelearningservices.inputs.LabelingJobArgs.Builder =
      builder.secretsConfiguration(entries(MapEntries.empty(args => args(com.pulumi.azurenative.machinelearningservices.inputs.SecretConfigurationArgs.builder).build)).asJava)

    /**
     * @param services List of JobEndpoints.
     * For local jobs, a job endpoint will have an endpoint value of FileStreamObject.
     * @return builder
     */
    inline def services(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.machinelearningservices.inputs.JobServiceArgs.Builder, com.pulumi.azurenative.machinelearningservices.inputs.JobServiceArgs]]):
        com.pulumi.azurenative.machinelearningservices.inputs.LabelingJobArgs.Builder =
      builder.services(entries(MapEntries.empty(args => args(com.pulumi.azurenative.machinelearningservices.inputs.JobServiceArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.ManagedComputeIdentityArgs.Builder)
    /**
     * @param identity The identity which will be leveraged by the monitoring jobs.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.ManagedComputeIdentityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.ManagedIdentityAuthTypeWorkspaceConnectionPropertiesArgs.Builder)
    inline def credentials(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.WorkspaceConnectionManagedIdentityArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.ManagedIdentityAuthTypeWorkspaceConnectionPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.WorkspaceConnectionManagedIdentityArgs.builder
      builder.credentials(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.ManagedNetworkSettingsArgs.Builder)
    /**
     * @param status Status of the Provisioning for the managed network of a machine learning workspace.
     * @return builder
     */
    inline def status(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.ManagedNetworkProvisionStatusArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.ManagedNetworkSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.ManagedNetworkProvisionStatusArgs.builder
      builder.status(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.ManagedOnlineDeploymentArgs.Builder)
    /**
     * @param codeConfiguration Code configuration for the endpoint deployment.
     * @return builder
     */
    inline def codeConfiguration(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.CodeConfigurationArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.ManagedOnlineDeploymentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.CodeConfigurationArgs.builder
      builder.codeConfiguration(args(argsBuilder).build)

    /**
     * @param dataCollector The mdc configuration, we disable mdc when it&#39;s null.
     * @return builder
     */
    inline def dataCollector(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.DataCollectorArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.ManagedOnlineDeploymentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.DataCollectorArgs.builder
      builder.dataCollector(args(argsBuilder).build)

    /**
     * @param livenessProbe Liveness probe monitors the health of the container regularly.
     * @return builder
     */
    inline def livenessProbe(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.ProbeSettingsArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.ManagedOnlineDeploymentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.ProbeSettingsArgs.builder
      builder.livenessProbe(args(argsBuilder).build)

    /**
     * @param readinessProbe Readiness probe validates if the container is ready to serve traffic. The properties and defaults are the same as liveness probe.
     * @return builder
     */
    inline def readinessProbe(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.ProbeSettingsArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.ManagedOnlineDeploymentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.ProbeSettingsArgs.builder
      builder.readinessProbe(args(argsBuilder).build)

    /**
     * @param requestSettings Request settings for the deployment.
     * @return builder
     */
    inline def requestSettings(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.OnlineRequestSettingsArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.ManagedOnlineDeploymentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.OnlineRequestSettingsArgs.builder
      builder.requestSettings(args(argsBuilder).build)

    /**
     * @param startupProbe Startup probe verify whether an application within a container has started successfully.
     * @return builder
     */
    inline def startupProbe(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.ProbeSettingsArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.ManagedOnlineDeploymentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.ProbeSettingsArgs.builder
      builder.startupProbe(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.ManagedResourceGroupSettingsArgs.Builder)
    /**
     * @param assignedIdentities List of assigned identities for the managed resource group
     * @return builder
     */
    inline def assignedIdentities(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.ManagedResourceGroupAssignedIdentitiesArgs.Builder]*):
        com.pulumi.azurenative.machinelearningservices.inputs.ManagedResourceGroupSettingsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.ManagedResourceGroupAssignedIdentitiesArgs.builder
      builder.assignedIdentities(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.MaterializationSettingsArgs.Builder)
    /**
     * @param notification Specifies the notification details
     * @return builder
     */
    inline def notification(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.NotificationSettingArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.MaterializationSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.NotificationSettingArgs.builder
      builder.notification(args(argsBuilder).build)

    /**
     * @param resource Specifies the compute resource settings
     * @return builder
     */
    inline def resource(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.MaterializationComputeResourceArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.MaterializationSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.MaterializationComputeResourceArgs.builder
      builder.resource(args(argsBuilder).build)

    /**
     * @param schedule Specifies the schedule details
     * @return builder
     */
    inline def schedule(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.RecurrenceTriggerArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.MaterializationSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.RecurrenceTriggerArgs.builder
      builder.schedule(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.ModelVersionPropertiesArgs.Builder)
    /**
     * @param datasets Array of dataset references
     * @return builder
     */
    inline def datasets(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.DatasetReferenceArgs.Builder]*):
        com.pulumi.azurenative.machinelearningservices.inputs.ModelVersionPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.DatasetReferenceArgs.builder
      builder.datasets(args.map(_(argsBuilder).build)*)

    /**
     * @param flavors Mapping of model flavors to their properties.
     * @return builder
     */
    inline def flavors(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.machinelearningservices.inputs.FlavorDataArgs.Builder, com.pulumi.azurenative.machinelearningservices.inputs.FlavorDataArgs]]):
        com.pulumi.azurenative.machinelearningservices.inputs.ModelVersionPropertiesArgs.Builder =
      builder.flavors(entries(MapEntries.empty(args => args(com.pulumi.azurenative.machinelearningservices.inputs.FlavorDataArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.MonitorDefinitionArgs.Builder)
    /**
     * @param alertNotificationSettings The monitor&#39;s notification settings.
     * @return builder
     */
    inline def alertNotificationSettings(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.MonitorNotificationSettingsArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.MonitorDefinitionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.MonitorNotificationSettingsArgs.builder
      builder.alertNotificationSettings(args(argsBuilder).build)

    /**
     * @param computeConfiguration [Required] The ARM resource ID of the compute resource to run the monitoring job on.
     * @return builder
     */
    inline def computeConfiguration(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.MonitorServerlessSparkComputeArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.MonitorDefinitionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.MonitorServerlessSparkComputeArgs.builder
      builder.computeConfiguration(args(argsBuilder).build)

    /**
     * @param monitoringTarget The entities targeted by the monitor.
     * @return builder
     */
    inline def monitoringTarget(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.MonitoringTargetArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.MonitorDefinitionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.MonitoringTargetArgs.builder
      builder.monitoringTarget(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.MonitorNotificationSettingsArgs.Builder)
    /**
     * @param emailNotificationSettings The AML notification email settings.
     * @return builder
     */
    inline def emailNotificationSettings(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.MonitorEmailNotificationSettingsArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.MonitorNotificationSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.MonitorEmailNotificationSettingsArgs.builder
      builder.emailNotificationSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.NotificationSettingArgs.Builder)
    /**
     * @param webhooks Send webhook callback to a service. Key is a user-provided name for the webhook.
     * @return builder
     */
    inline def webhooks(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.machinelearningservices.inputs.AzureDevOpsWebhookArgs.Builder, com.pulumi.azurenative.machinelearningservices.inputs.AzureDevOpsWebhookArgs]]):
        com.pulumi.azurenative.machinelearningservices.inputs.NotificationSettingArgs.Builder =
      builder.webhooks(entries(MapEntries.empty(args => args(com.pulumi.azurenative.machinelearningservices.inputs.AzureDevOpsWebhookArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.NumericalDataDriftMetricThresholdArgs.Builder)
    /**
     * @param threshold The threshold value. If null, a default value will be set depending on the selected metric.
     * @return builder
     */
    inline def threshold(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.MonitoringThresholdArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.NumericalDataDriftMetricThresholdArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.MonitoringThresholdArgs.builder
      builder.threshold(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.NumericalDataQualityMetricThresholdArgs.Builder)
    /**
     * @param threshold The threshold value. If null, a default value will be set depending on the selected metric.
     * @return builder
     */
    inline def threshold(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.MonitoringThresholdArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.NumericalDataQualityMetricThresholdArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.MonitoringThresholdArgs.builder
      builder.threshold(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.NumericalPredictionDriftMetricThresholdArgs.Builder)
    /**
     * @param threshold The threshold value. If null, a default value will be set depending on the selected metric.
     * @return builder
     */
    inline def threshold(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.MonitoringThresholdArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.NumericalPredictionDriftMetricThresholdArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.MonitoringThresholdArgs.builder
      builder.threshold(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.OAuth2AuthTypeWorkspaceConnectionPropertiesArgs.Builder)
    /**
     * @param credentials ClientId and ClientSecret are required. Other properties are optional
     * depending on each OAuth2 provider&#39;s implementation.
     * @return builder
     */
    inline def credentials(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.WorkspaceConnectionOAuth2Args.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.OAuth2AuthTypeWorkspaceConnectionPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.WorkspaceConnectionOAuth2Args.builder
      builder.credentials(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.OneLakeDatastoreArgs.Builder)
    /**
     * @param artifact [Required] OneLake artifact backing the datastore.
     * @return builder
     */
    inline def artifact(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.LakeHouseArtifactArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.OneLakeDatastoreArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.LakeHouseArtifactArgs.builder
      builder.artifact(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.OnlineEndpointPropertiesArgs.Builder)
    /**
     * @param keys EndpointAuthKeys to set initially on an Endpoint.
     * This property will always be returned as null. AuthKey values must be retrieved using the ListKeys API.
     * @return builder
     */
    inline def keys(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.EndpointAuthKeysArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.OnlineEndpointPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.EndpointAuthKeysArgs.builder
      builder.keys(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.OpenAIEndpointDeploymentResourcePropertiesArgs.Builder)
    /**
     * @param model Model used for the endpoint deployment.
     * @return builder
     */
    inline def model(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.EndpointDeploymentModelArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.OpenAIEndpointDeploymentResourcePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.EndpointDeploymentModelArgs.builder
      builder.model(args(argsBuilder).build)

    inline def sku(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.CognitiveServicesSkuArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.OpenAIEndpointDeploymentResourcePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.CognitiveServicesSkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.PATAuthTypeWorkspaceConnectionPropertiesArgs.Builder)
    inline def credentials(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.WorkspaceConnectionPersonalAccessTokenArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.PATAuthTypeWorkspaceConnectionPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.WorkspaceConnectionPersonalAccessTokenArgs.builder
      builder.credentials(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.PersonalComputeInstanceSettingsArgs.Builder)
    /**
     * @param assignedUser A user explicitly assigned to a personal compute instance.
     * @return builder
     */
    inline def assignedUser(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.AssignedUserArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.PersonalComputeInstanceSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.AssignedUserArgs.builder
      builder.assignedUser(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.PipelineJobArgs.Builder)
    /**
     * @param notificationSetting Notification setting for the job
     * @return builder
     */
    inline def notificationSetting(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.NotificationSettingArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.PipelineJobArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.NotificationSettingArgs.builder
      builder.notificationSetting(args(argsBuilder).build)

    /**
     * @param services List of JobEndpoints.
     * For local jobs, a job endpoint will have an endpoint value of FileStreamObject.
     * @return builder
     */
    inline def services(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.machinelearningservices.inputs.JobServiceArgs.Builder, com.pulumi.azurenative.machinelearningservices.inputs.JobServiceArgs]]):
        com.pulumi.azurenative.machinelearningservices.inputs.PipelineJobArgs.Builder =
      builder.services(entries(MapEntries.empty(args => args(com.pulumi.azurenative.machinelearningservices.inputs.JobServiceArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.PrivateEndpointOutboundRuleArgs.Builder)
    /**
     * @param destination Private Endpoint destination for a Private Endpoint Outbound Rule for the managed network of a machine learning workspace.
     * @return builder
     */
    inline def destination(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.PrivateEndpointDestinationArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.PrivateEndpointOutboundRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.PrivateEndpointDestinationArgs.builder
      builder.destination(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.RaiPolicyPropertiesArgs.Builder)
    inline def completionBlocklists(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.RaiBlocklistConfigArgs.Builder]*):
        com.pulumi.azurenative.machinelearningservices.inputs.RaiPolicyPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.RaiBlocklistConfigArgs.builder
      builder.completionBlocklists(args.map(_(argsBuilder).build)*)

    inline def contentFilters(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.RaiPolicyContentFilterArgs.Builder]*):
        com.pulumi.azurenative.machinelearningservices.inputs.RaiPolicyPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.RaiPolicyContentFilterArgs.builder
      builder.contentFilters(args.map(_(argsBuilder).build)*)

    inline def promptBlocklists(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.RaiBlocklistConfigArgs.Builder]*):
        com.pulumi.azurenative.machinelearningservices.inputs.RaiPolicyPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.RaiBlocklistConfigArgs.builder
      builder.promptBlocklists(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.RecurrenceArgs.Builder)
    /**
     * @param schedule [Required] The recurrence schedule.
     * @return builder
     */
    inline def schedule(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.ComputeRecurrenceScheduleArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.RecurrenceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.ComputeRecurrenceScheduleArgs.builder
      builder.schedule(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.RecurrenceTriggerArgs.Builder)
    /**
     * @param schedule The recurrence schedule.
     * @return builder
     */
    inline def schedule(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.RecurrenceScheduleArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.RecurrenceTriggerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.RecurrenceScheduleArgs.builder
      builder.schedule(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.RegistryPrivateEndpointConnectionArgs.Builder)
    /**
     * @param privateEndpoint The PE network resource that is linked to this PE connection.
     * @return builder
     */
    inline def privateEndpoint(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.PrivateEndpointResourceArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.RegistryPrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.PrivateEndpointResourceArgs.builder
      builder.privateEndpoint(args(argsBuilder).build)

    /**
     * @param registryPrivateLinkServiceConnectionState The connection state.
     * @return builder
     */
    inline def registryPrivateLinkServiceConnectionState(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.RegistryPrivateLinkServiceConnectionStateArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.RegistryPrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.RegistryPrivateLinkServiceConnectionStateArgs.builder
      builder.registryPrivateLinkServiceConnectionState(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.RegistryRegionArmDetailsArgs.Builder)
    /**
     * @param acrDetails List of ACR accounts
     * @return builder
     */
    inline def acrDetails(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.AcrDetailsArgs.Builder]*):
        com.pulumi.azurenative.machinelearningservices.inputs.RegistryRegionArmDetailsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.AcrDetailsArgs.builder
      builder.acrDetails(args.map(_(argsBuilder).build)*)

    /**
     * @param storageAccountDetails List of storage accounts
     * @return builder
     */
    inline def storageAccountDetails(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.StorageAccountDetailsArgs.Builder]*):
        com.pulumi.azurenative.machinelearningservices.inputs.RegistryRegionArmDetailsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.StorageAccountDetailsArgs.builder
      builder.storageAccountDetails(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.RegressionArgs.Builder)
    /**
     * @param featurizationSettings Featurization inputs needed for AutoML job.
     * @return builder
     */
    inline def featurizationSettings(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.TableVerticalFeaturizationSettingsArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.RegressionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.TableVerticalFeaturizationSettingsArgs.builder
      builder.featurizationSettings(args(argsBuilder).build)

    /**
     * @param limitSettings Execution constraints for AutoMLJob.
     * @return builder
     */
    inline def limitSettings(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.TableVerticalLimitSettingsArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.RegressionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.TableVerticalLimitSettingsArgs.builder
      builder.limitSettings(args(argsBuilder).build)

    /**
     * @param testData Test data input.
     * @return builder
     */
    inline def testData(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.MLTableJobInputArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.RegressionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.MLTableJobInputArgs.builder
      builder.testData(args(argsBuilder).build)

    /**
     * @param trainingData [Required] Training data input.
     * @return builder
     */
    inline def trainingData(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.MLTableJobInputArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.RegressionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.MLTableJobInputArgs.builder
      builder.trainingData(args(argsBuilder).build)

    /**
     * @param trainingSettings Inputs for training phase for an AutoML Job.
     * @return builder
     */
    inline def trainingSettings(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.RegressionTrainingSettingsArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.RegressionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.RegressionTrainingSettingsArgs.builder
      builder.trainingSettings(args(argsBuilder).build)

    /**
     * @param validationData Validation data inputs.
     * @return builder
     */
    inline def validationData(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.MLTableJobInputArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.RegressionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.MLTableJobInputArgs.builder
      builder.validationData(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.RegressionTrainingSettingsArgs.Builder)
    /**
     * @param stackEnsembleSettings Stack ensemble settings for stack ensemble run.
     * @return builder
     */
    inline def stackEnsembleSettings(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.StackEnsembleSettingsArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.RegressionTrainingSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.StackEnsembleSettingsArgs.builder
      builder.stackEnsembleSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.SASAuthTypeWorkspaceConnectionPropertiesArgs.Builder)
    inline def credentials(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.WorkspaceConnectionSharedAccessSignatureArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.SASAuthTypeWorkspaceConnectionPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.WorkspaceConnectionSharedAccessSignatureArgs.builder
      builder.credentials(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.SasDatastoreCredentialsArgs.Builder)
    /**
     * @param secrets [Required] Storage container secrets.
     * @return builder
     */
    inline def secrets(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.SasDatastoreSecretsArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.SasDatastoreCredentialsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.SasDatastoreSecretsArgs.builder
      builder.secrets(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.ScriptsToExecuteArgs.Builder)
    /**
     * @param creationScript Script that&#39;s run only once during provision of the compute.
     * @return builder
     */
    inline def creationScript(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.ScriptReferenceArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.ScriptsToExecuteArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.ScriptReferenceArgs.builder
      builder.creationScript(args(argsBuilder).build)

    /**
     * @param startupScript Script that&#39;s run every time the machine starts.
     * @return builder
     */
    inline def startupScript(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.ScriptReferenceArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.ScriptsToExecuteArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.ScriptReferenceArgs.builder
      builder.startupScript(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.ServerlessEndpointPropertiesArgs.Builder)
    /**
     * @param contentSafety Specifies the content safety options. If omitted, the default content safety settings will be configured
     * @return builder
     */
    inline def contentSafety(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.ContentSafetyArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.ServerlessEndpointPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.ContentSafetyArgs.builder
      builder.contentSafety(args(argsBuilder).build)

    /**
     * @param modelSettings The model settings (model id) for the model being serviced on the ServerlessEndpoint.
     * @return builder
     */
    inline def modelSettings(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.ModelSettingsArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.ServerlessEndpointPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.ModelSettingsArgs.builder
      builder.modelSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.ServiceManagedResourcesSettingsArgs.Builder)
    inline def cosmosDb(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.CosmosDbSettingsArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.ServiceManagedResourcesSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.CosmosDbSettingsArgs.builder
      builder.cosmosDb(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.ServicePrincipalAuthTypeWorkspaceConnectionPropertiesArgs.Builder)
    inline def credentials(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.WorkspaceConnectionServicePrincipalArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.ServicePrincipalAuthTypeWorkspaceConnectionPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.WorkspaceConnectionServicePrincipalArgs.builder
      builder.credentials(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.ServicePrincipalDatastoreCredentialsArgs.Builder)
    /**
     * @param secrets [Required] Service principal secrets.
     * @return builder
     */
    inline def secrets(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.ServicePrincipalDatastoreSecretsArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.ServicePrincipalDatastoreCredentialsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.ServicePrincipalDatastoreSecretsArgs.builder
      builder.secrets(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.ServiceTagOutboundRuleArgs.Builder)
    /**
     * @param destination Service Tag destination for a Service Tag Outbound Rule for the managed network of a machine learning workspace.
     * @return builder
     */
    inline def destination(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.ServiceTagDestinationArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.ServiceTagOutboundRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.ServiceTagDestinationArgs.builder
      builder.destination(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.SetupScriptsArgs.Builder)
    /**
     * @param scripts Customized setup scripts
     * @return builder
     */
    inline def scripts(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.ScriptsToExecuteArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.SetupScriptsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.ScriptsToExecuteArgs.builder
      builder.scripts(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.SparkJobArgs.Builder)
    /**
     * @param notificationSetting Notification setting for the job
     * @return builder
     */
    inline def notificationSetting(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.NotificationSettingArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.SparkJobArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.NotificationSettingArgs.builder
      builder.notificationSetting(args(argsBuilder).build)

    /**
     * @param queueSettings Queue settings for the job
     * @return builder
     */
    inline def queueSettings(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.QueueSettingsArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.SparkJobArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.QueueSettingsArgs.builder
      builder.queueSettings(args(argsBuilder).build)

    /**
     * @param resources Compute Resource configuration for the job.
     * @return builder
     */
    inline def resources(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.SparkResourceConfigurationArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.SparkJobArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.SparkResourceConfigurationArgs.builder
      builder.resources(args(argsBuilder).build)

    /**
     * @param services List of JobEndpoints.
     * For local jobs, a job endpoint will have an endpoint value of FileStreamObject.
     * @return builder
     */
    inline def services(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.machinelearningservices.inputs.JobServiceArgs.Builder, com.pulumi.azurenative.machinelearningservices.inputs.JobServiceArgs]]):
        com.pulumi.azurenative.machinelearningservices.inputs.SparkJobArgs.Builder =
      builder.services(entries(MapEntries.empty(args => args(com.pulumi.azurenative.machinelearningservices.inputs.JobServiceArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.SpeechEndpointDeploymentResourcePropertiesArgs.Builder)
    /**
     * @param model Model used for the endpoint deployment.
     * @return builder
     */
    inline def model(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.EndpointDeploymentModelArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.SpeechEndpointDeploymentResourcePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.EndpointDeploymentModelArgs.builder
      builder.model(args(argsBuilder).build)

    inline def sku(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.CognitiveServicesSkuArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.SpeechEndpointDeploymentResourcePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.CognitiveServicesSkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.StorageAccountDetailsArgs.Builder)
    /**
     * @param systemCreatedStorageAccount Details of system created storage account to be used for the registry
     * @return builder
     */
    inline def systemCreatedStorageAccount(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.SystemCreatedStorageAccountArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.StorageAccountDetailsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.SystemCreatedStorageAccountArgs.builder
      builder.systemCreatedStorageAccount(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.SweepJobArgs.Builder)
    /**
     * @param limits Sweep Job limit.
     * @return builder
     */
    inline def limits(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.SweepJobLimitsArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.SweepJobArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.SweepJobLimitsArgs.builder
      builder.limits(args(argsBuilder).build)

    /**
     * @param notificationSetting Notification setting for the job
     * @return builder
     */
    inline def notificationSetting(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.NotificationSettingArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.SweepJobArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.NotificationSettingArgs.builder
      builder.notificationSetting(args(argsBuilder).build)

    /**
     * @param objective [Required] Optimization objective.
     * @return builder
     */
    inline def objective(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.ObjectiveArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.SweepJobArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.ObjectiveArgs.builder
      builder.objective(args(argsBuilder).build)

    /**
     * @param queueSettings Queue settings for the job
     * @return builder
     */
    inline def queueSettings(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.QueueSettingsArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.SweepJobArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.QueueSettingsArgs.builder
      builder.queueSettings(args(argsBuilder).build)

    /**
     * @param services List of JobEndpoints.
     * For local jobs, a job endpoint will have an endpoint value of FileStreamObject.
     * @return builder
     */
    inline def services(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.machinelearningservices.inputs.JobServiceArgs.Builder, com.pulumi.azurenative.machinelearningservices.inputs.JobServiceArgs]]):
        com.pulumi.azurenative.machinelearningservices.inputs.SweepJobArgs.Builder =
      builder.services(entries(MapEntries.empty(args => args(com.pulumi.azurenative.machinelearningservices.inputs.JobServiceArgs.builder).build)).asJava)

    /**
     * @param trial [Required] Trial component definition.
     * @return builder
     */
    inline def trial(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.TrialComponentArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.SweepJobArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.TrialComponentArgs.builder
      builder.trial(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.SynapseSparkArgs.Builder)
    inline def properties(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.SynapseSparkPropertiesArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.SynapseSparkArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.SynapseSparkPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.SynapseSparkPropertiesArgs.Builder)
    /**
     * @param autoPauseProperties Auto pause properties.
     * @return builder
     */
    inline def autoPauseProperties(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.AutoPausePropertiesArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.SynapseSparkPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.AutoPausePropertiesArgs.builder
      builder.autoPauseProperties(args(argsBuilder).build)

    /**
     * @param autoScaleProperties Auto scale properties.
     * @return builder
     */
    inline def autoScaleProperties(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.AutoScalePropertiesArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.SynapseSparkPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.AutoScalePropertiesArgs.builder
      builder.autoScaleProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.SystemCreatedAcrAccountArgs.Builder)
    /**
     * @param armResourceId This is populated once the ACR account is created.
     * @return builder
     */
    inline def armResourceId(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.ArmResourceIdArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.SystemCreatedAcrAccountArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.ArmResourceIdArgs.builder
      builder.armResourceId(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.SystemCreatedStorageAccountArgs.Builder)
    /**
     * @param armResourceId This is populated once the storage account is created.
     * @return builder
     */
    inline def armResourceId(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.ArmResourceIdArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.SystemCreatedStorageAccountArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.ArmResourceIdArgs.builder
      builder.armResourceId(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.TextClassificationArgs.Builder)
    /**
     * @param featurizationSettings Featurization inputs needed for AutoML job.
     * @return builder
     */
    inline def featurizationSettings(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.NlpVerticalFeaturizationSettingsArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.TextClassificationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.NlpVerticalFeaturizationSettingsArgs.builder
      builder.featurizationSettings(args(argsBuilder).build)

    /**
     * @param limitSettings Execution constraints for AutoMLJob.
     * @return builder
     */
    inline def limitSettings(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.NlpVerticalLimitSettingsArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.TextClassificationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.NlpVerticalLimitSettingsArgs.builder
      builder.limitSettings(args(argsBuilder).build)

    /**
     * @param trainingData [Required] Training data input.
     * @return builder
     */
    inline def trainingData(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.MLTableJobInputArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.TextClassificationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.MLTableJobInputArgs.builder
      builder.trainingData(args(argsBuilder).build)

    /**
     * @param validationData Validation data inputs.
     * @return builder
     */
    inline def validationData(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.MLTableJobInputArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.TextClassificationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.MLTableJobInputArgs.builder
      builder.validationData(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.TextClassificationMultilabelArgs.Builder)
    /**
     * @param featurizationSettings Featurization inputs needed for AutoML job.
     * @return builder
     */
    inline def featurizationSettings(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.NlpVerticalFeaturizationSettingsArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.TextClassificationMultilabelArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.NlpVerticalFeaturizationSettingsArgs.builder
      builder.featurizationSettings(args(argsBuilder).build)

    /**
     * @param limitSettings Execution constraints for AutoMLJob.
     * @return builder
     */
    inline def limitSettings(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.NlpVerticalLimitSettingsArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.TextClassificationMultilabelArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.NlpVerticalLimitSettingsArgs.builder
      builder.limitSettings(args(argsBuilder).build)

    /**
     * @param trainingData [Required] Training data input.
     * @return builder
     */
    inline def trainingData(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.MLTableJobInputArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.TextClassificationMultilabelArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.MLTableJobInputArgs.builder
      builder.trainingData(args(argsBuilder).build)

    /**
     * @param validationData Validation data inputs.
     * @return builder
     */
    inline def validationData(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.MLTableJobInputArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.TextClassificationMultilabelArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.MLTableJobInputArgs.builder
      builder.validationData(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.TextNerArgs.Builder)
    /**
     * @param featurizationSettings Featurization inputs needed for AutoML job.
     * @return builder
     */
    inline def featurizationSettings(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.NlpVerticalFeaturizationSettingsArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.TextNerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.NlpVerticalFeaturizationSettingsArgs.builder
      builder.featurizationSettings(args(argsBuilder).build)

    /**
     * @param limitSettings Execution constraints for AutoMLJob.
     * @return builder
     */
    inline def limitSettings(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.NlpVerticalLimitSettingsArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.TextNerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.NlpVerticalLimitSettingsArgs.builder
      builder.limitSettings(args(argsBuilder).build)

    /**
     * @param trainingData [Required] Training data input.
     * @return builder
     */
    inline def trainingData(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.MLTableJobInputArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.TextNerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.MLTableJobInputArgs.builder
      builder.trainingData(args(argsBuilder).build)

    /**
     * @param validationData Validation data inputs.
     * @return builder
     */
    inline def validationData(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.MLTableJobInputArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.TextNerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.MLTableJobInputArgs.builder
      builder.validationData(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.TrialComponentArgs.Builder)
    /**
     * @param resources Compute Resource configuration for the job.
     * @return builder
     */
    inline def resources(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.JobResourceConfigurationArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.TrialComponentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.JobResourceConfigurationArgs.builder
      builder.resources(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.UsernamePasswordAuthTypeWorkspaceConnectionPropertiesArgs.Builder)
    inline def credentials(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.WorkspaceConnectionUsernamePasswordArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.UsernamePasswordAuthTypeWorkspaceConnectionPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.WorkspaceConnectionUsernamePasswordArgs.builder
      builder.credentials(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.VirtualMachineArgs.Builder)
    inline def properties(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.VirtualMachineSchemaPropertiesArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.VirtualMachineArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.VirtualMachineSchemaPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.VirtualMachineSchemaPropertiesArgs.Builder)
    /**
     * @param administratorAccount Admin credentials for virtual machine
     * @return builder
     */
    inline def administratorAccount(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.VirtualMachineSshCredentialsArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.VirtualMachineSchemaPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.VirtualMachineSshCredentialsArgs.builder
      builder.administratorAccount(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.machinelearningservices.inputs.VolumeDefinitionArgs.Builder)
    /**
     * @param bind Bind Options of the mount
     * @return builder
     */
    inline def bind(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.BindOptionsArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.VolumeDefinitionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.BindOptionsArgs.builder
      builder.bind(args(argsBuilder).build)

    /**
     * @param tmpfs tmpfs option of the mount
     * @return builder
     */
    inline def tmpfs(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.TmpfsOptionsArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.VolumeDefinitionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.TmpfsOptionsArgs.builder
      builder.tmpfs(args(argsBuilder).build)

    /**
     * @param volume Volume Options of the mount
     * @return builder
     */
    inline def volume(args: Endofunction[com.pulumi.azurenative.machinelearningservices.inputs.VolumeOptionsArgs.Builder]):
        com.pulumi.azurenative.machinelearningservices.inputs.VolumeDefinitionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.machinelearningservices.inputs.VolumeOptionsArgs.builder
      builder.volume(args(argsBuilder).build)
