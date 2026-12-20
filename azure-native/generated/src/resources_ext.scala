package org.ukiba.ko_pulumi
package azurenative

object resources_ext:
  extension (builder: com.pulumi.azurenative.resources.AzureCliScriptArgs.Builder)
    /**
     * @param containerSettings Container settings.
     * @return builder
     */
    inline def containerSettings(args: Endofunction[com.pulumi.azurenative.resources.inputs.ContainerConfigurationArgs.Builder]):
        com.pulumi.azurenative.resources.AzureCliScriptArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.resources.inputs.ContainerConfigurationArgs.builder
      builder.containerSettings(args(argsBuilder).build)

    /**
     * @param environmentVariables The environment variables to pass over to the script.
     * @return builder
     */
    inline def environmentVariables(args: Endofunction[com.pulumi.azurenative.resources.inputs.EnvironmentVariableArgs.Builder]*):
        com.pulumi.azurenative.resources.AzureCliScriptArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.resources.inputs.EnvironmentVariableArgs.builder
      builder.environmentVariables(args.map(_(argsBuilder).build)*)

    /**
     * @param identity Optional property. Managed identity to be used for this deployment script. Currently, only user-assigned MSI is supported.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.resources.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.resources.AzureCliScriptArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.resources.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param storageAccountSettings Storage Account settings.
     * @return builder
     */
    inline def storageAccountSettings(args: Endofunction[com.pulumi.azurenative.resources.inputs.StorageAccountConfigurationArgs.Builder]):
        com.pulumi.azurenative.resources.AzureCliScriptArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.resources.inputs.StorageAccountConfigurationArgs.builder
      builder.storageAccountSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.resources.AzurePowerShellScriptArgs.Builder)
    /**
     * @param containerSettings Container settings.
     * @return builder
     */
    inline def containerSettings(args: Endofunction[com.pulumi.azurenative.resources.inputs.ContainerConfigurationArgs.Builder]):
        com.pulumi.azurenative.resources.AzurePowerShellScriptArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.resources.inputs.ContainerConfigurationArgs.builder
      builder.containerSettings(args(argsBuilder).build)

    /**
     * @param environmentVariables The environment variables to pass over to the script.
     * @return builder
     */
    inline def environmentVariables(args: Endofunction[com.pulumi.azurenative.resources.inputs.EnvironmentVariableArgs.Builder]*):
        com.pulumi.azurenative.resources.AzurePowerShellScriptArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.resources.inputs.EnvironmentVariableArgs.builder
      builder.environmentVariables(args.map(_(argsBuilder).build)*)

    /**
     * @param identity Optional property. Managed identity to be used for this deployment script. Currently, only user-assigned MSI is supported.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.resources.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.resources.AzurePowerShellScriptArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.resources.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param storageAccountSettings Storage Account settings.
     * @return builder
     */
    inline def storageAccountSettings(args: Endofunction[com.pulumi.azurenative.resources.inputs.StorageAccountConfigurationArgs.Builder]):
        com.pulumi.azurenative.resources.AzurePowerShellScriptArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.resources.inputs.StorageAccountConfigurationArgs.builder
      builder.storageAccountSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.resources.DeploymentArgs.Builder)
    /**
     * @param properties The deployment properties.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.resources.inputs.DeploymentPropertiesArgs.Builder]):
        com.pulumi.azurenative.resources.DeploymentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.resources.inputs.DeploymentPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.resources.DeploymentAtManagementGroupScopeArgs.Builder)
    /**
     * @param properties The deployment properties.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.resources.inputs.DeploymentPropertiesArgs.Builder]):
        com.pulumi.azurenative.resources.DeploymentAtManagementGroupScopeArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.resources.inputs.DeploymentPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.resources.DeploymentAtScopeArgs.Builder)
    /**
     * @param properties The deployment properties.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.resources.inputs.DeploymentPropertiesArgs.Builder]):
        com.pulumi.azurenative.resources.DeploymentAtScopeArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.resources.inputs.DeploymentPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.resources.DeploymentAtSubscriptionScopeArgs.Builder)
    /**
     * @param properties The deployment properties.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.resources.inputs.DeploymentPropertiesArgs.Builder]):
        com.pulumi.azurenative.resources.DeploymentAtSubscriptionScopeArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.resources.inputs.DeploymentPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.resources.DeploymentAtTenantScopeArgs.Builder)
    /**
     * @param properties The deployment properties.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.resources.inputs.DeploymentPropertiesArgs.Builder]):
        com.pulumi.azurenative.resources.DeploymentAtTenantScopeArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.resources.inputs.DeploymentPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.resources.DeploymentStackAtManagementGroupArgs.Builder)
    /**
     * @param actionOnUnmanage Defines the behavior of resources that are no longer managed after the Deployment stack is updated or deleted.
     * @return builder
     */
    inline def actionOnUnmanage(args: Endofunction[com.pulumi.azurenative.resources.inputs.ActionOnUnmanageArgs.Builder]):
        com.pulumi.azurenative.resources.DeploymentStackAtManagementGroupArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.resources.inputs.ActionOnUnmanageArgs.builder
      builder.actionOnUnmanage(args(argsBuilder).build)

    /**
     * @param debugSetting The debug setting of the deployment.
     * @return builder
     */
    inline def debugSetting(args: Endofunction[com.pulumi.azurenative.resources.inputs.DeploymentStacksDebugSettingArgs.Builder]):
        com.pulumi.azurenative.resources.DeploymentStackAtManagementGroupArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.resources.inputs.DeploymentStacksDebugSettingArgs.builder
      builder.debugSetting(args(argsBuilder).build)

    /**
     * @param denySettings Defines how resources deployed by the stack are locked.
     * @return builder
     */
    inline def denySettings(args: Endofunction[com.pulumi.azurenative.resources.inputs.DenySettingsArgs.Builder]):
        com.pulumi.azurenative.resources.DeploymentStackAtManagementGroupArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.resources.inputs.DenySettingsArgs.builder
      builder.denySettings(args(argsBuilder).build)

    /**
     * @param parameters Name and value pairs that define the deployment parameters for the template. Use this element when providing the parameter values directly in the request, rather than linking to an existing parameter file. Use either the parametersLink property or the parameters property, but not both.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.resources.inputs.DeploymentParameterArgs.Builder, com.pulumi.azurenative.resources.inputs.DeploymentParameterArgs]]):
        com.pulumi.azurenative.resources.DeploymentStackAtManagementGroupArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.resources.inputs.DeploymentParameterArgs.builder).build)).asJava)

    /**
     * @param parametersLink The URI of parameters file. Use this element to link to an existing parameters file. Use either the parametersLink property or the parameters property, but not both.
     * @return builder
     */
    inline def parametersLink(args: Endofunction[com.pulumi.azurenative.resources.inputs.DeploymentStacksParametersLinkArgs.Builder]):
        com.pulumi.azurenative.resources.DeploymentStackAtManagementGroupArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.resources.inputs.DeploymentStacksParametersLinkArgs.builder
      builder.parametersLink(args(argsBuilder).build)

    /**
     * @param templateLink The URI of the template. Use either the templateLink property or the template property, but not both.
     * @return builder
     */
    inline def templateLink(args: Endofunction[com.pulumi.azurenative.resources.inputs.DeploymentStacksTemplateLinkArgs.Builder]):
        com.pulumi.azurenative.resources.DeploymentStackAtManagementGroupArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.resources.inputs.DeploymentStacksTemplateLinkArgs.builder
      builder.templateLink(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.resources.DeploymentStackAtResourceGroupArgs.Builder)
    /**
     * @param actionOnUnmanage Defines the behavior of resources that are no longer managed after the Deployment stack is updated or deleted.
     * @return builder
     */
    inline def actionOnUnmanage(args: Endofunction[com.pulumi.azurenative.resources.inputs.ActionOnUnmanageArgs.Builder]):
        com.pulumi.azurenative.resources.DeploymentStackAtResourceGroupArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.resources.inputs.ActionOnUnmanageArgs.builder
      builder.actionOnUnmanage(args(argsBuilder).build)

    /**
     * @param debugSetting The debug setting of the deployment.
     * @return builder
     */
    inline def debugSetting(args: Endofunction[com.pulumi.azurenative.resources.inputs.DeploymentStacksDebugSettingArgs.Builder]):
        com.pulumi.azurenative.resources.DeploymentStackAtResourceGroupArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.resources.inputs.DeploymentStacksDebugSettingArgs.builder
      builder.debugSetting(args(argsBuilder).build)

    /**
     * @param denySettings Defines how resources deployed by the stack are locked.
     * @return builder
     */
    inline def denySettings(args: Endofunction[com.pulumi.azurenative.resources.inputs.DenySettingsArgs.Builder]):
        com.pulumi.azurenative.resources.DeploymentStackAtResourceGroupArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.resources.inputs.DenySettingsArgs.builder
      builder.denySettings(args(argsBuilder).build)

    /**
     * @param parameters Name and value pairs that define the deployment parameters for the template. Use this element when providing the parameter values directly in the request, rather than linking to an existing parameter file. Use either the parametersLink property or the parameters property, but not both.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.resources.inputs.DeploymentParameterArgs.Builder, com.pulumi.azurenative.resources.inputs.DeploymentParameterArgs]]):
        com.pulumi.azurenative.resources.DeploymentStackAtResourceGroupArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.resources.inputs.DeploymentParameterArgs.builder).build)).asJava)

    /**
     * @param parametersLink The URI of parameters file. Use this element to link to an existing parameters file. Use either the parametersLink property or the parameters property, but not both.
     * @return builder
     */
    inline def parametersLink(args: Endofunction[com.pulumi.azurenative.resources.inputs.DeploymentStacksParametersLinkArgs.Builder]):
        com.pulumi.azurenative.resources.DeploymentStackAtResourceGroupArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.resources.inputs.DeploymentStacksParametersLinkArgs.builder
      builder.parametersLink(args(argsBuilder).build)

    /**
     * @param templateLink The URI of the template. Use either the templateLink property or the template property, but not both.
     * @return builder
     */
    inline def templateLink(args: Endofunction[com.pulumi.azurenative.resources.inputs.DeploymentStacksTemplateLinkArgs.Builder]):
        com.pulumi.azurenative.resources.DeploymentStackAtResourceGroupArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.resources.inputs.DeploymentStacksTemplateLinkArgs.builder
      builder.templateLink(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.resources.DeploymentStackAtSubscriptionArgs.Builder)
    /**
     * @param actionOnUnmanage Defines the behavior of resources that are no longer managed after the Deployment stack is updated or deleted.
     * @return builder
     */
    inline def actionOnUnmanage(args: Endofunction[com.pulumi.azurenative.resources.inputs.ActionOnUnmanageArgs.Builder]):
        com.pulumi.azurenative.resources.DeploymentStackAtSubscriptionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.resources.inputs.ActionOnUnmanageArgs.builder
      builder.actionOnUnmanage(args(argsBuilder).build)

    /**
     * @param debugSetting The debug setting of the deployment.
     * @return builder
     */
    inline def debugSetting(args: Endofunction[com.pulumi.azurenative.resources.inputs.DeploymentStacksDebugSettingArgs.Builder]):
        com.pulumi.azurenative.resources.DeploymentStackAtSubscriptionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.resources.inputs.DeploymentStacksDebugSettingArgs.builder
      builder.debugSetting(args(argsBuilder).build)

    /**
     * @param denySettings Defines how resources deployed by the stack are locked.
     * @return builder
     */
    inline def denySettings(args: Endofunction[com.pulumi.azurenative.resources.inputs.DenySettingsArgs.Builder]):
        com.pulumi.azurenative.resources.DeploymentStackAtSubscriptionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.resources.inputs.DenySettingsArgs.builder
      builder.denySettings(args(argsBuilder).build)

    /**
     * @param parameters Name and value pairs that define the deployment parameters for the template. Use this element when providing the parameter values directly in the request, rather than linking to an existing parameter file. Use either the parametersLink property or the parameters property, but not both.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.resources.inputs.DeploymentParameterArgs.Builder, com.pulumi.azurenative.resources.inputs.DeploymentParameterArgs]]):
        com.pulumi.azurenative.resources.DeploymentStackAtSubscriptionArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.resources.inputs.DeploymentParameterArgs.builder).build)).asJava)

    /**
     * @param parametersLink The URI of parameters file. Use this element to link to an existing parameters file. Use either the parametersLink property or the parameters property, but not both.
     * @return builder
     */
    inline def parametersLink(args: Endofunction[com.pulumi.azurenative.resources.inputs.DeploymentStacksParametersLinkArgs.Builder]):
        com.pulumi.azurenative.resources.DeploymentStackAtSubscriptionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.resources.inputs.DeploymentStacksParametersLinkArgs.builder
      builder.parametersLink(args(argsBuilder).build)

    /**
     * @param templateLink The URI of the template. Use either the templateLink property or the template property, but not both.
     * @return builder
     */
    inline def templateLink(args: Endofunction[com.pulumi.azurenative.resources.inputs.DeploymentStacksTemplateLinkArgs.Builder]):
        com.pulumi.azurenative.resources.DeploymentStackAtSubscriptionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.resources.inputs.DeploymentStacksTemplateLinkArgs.builder
      builder.templateLink(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.resources.DeploymentStacksWhatIfResultsAtManagementGroupArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.resources.inputs.DeploymentStacksWhatIfResultPropertiesArgs.Builder]):
        com.pulumi.azurenative.resources.DeploymentStacksWhatIfResultsAtManagementGroupArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.resources.inputs.DeploymentStacksWhatIfResultPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.resources.DeploymentStacksWhatIfResultsAtResourceGroupArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.resources.inputs.DeploymentStacksWhatIfResultPropertiesArgs.Builder]):
        com.pulumi.azurenative.resources.DeploymentStacksWhatIfResultsAtResourceGroupArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.resources.inputs.DeploymentStacksWhatIfResultPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.resources.DeploymentStacksWhatIfResultsAtSubscriptionArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.resources.inputs.DeploymentStacksWhatIfResultPropertiesArgs.Builder]):
        com.pulumi.azurenative.resources.DeploymentStacksWhatIfResultsAtSubscriptionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.resources.inputs.DeploymentStacksWhatIfResultPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.resources.ResourceArgs.Builder)
    /**
     * @param extendedLocation Resource extended location.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.resources.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.resources.ResourceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.resources.inputs.ExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

    /**
     * @param identity The identity of the resource.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.resources.inputs.IdentityArgs.Builder]):
        com.pulumi.azurenative.resources.ResourceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.resources.inputs.IdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param plan The plan of the resource.
     * @return builder
     */
    inline def plan(args: Endofunction[com.pulumi.azurenative.resources.inputs.PlanArgs.Builder]):
        com.pulumi.azurenative.resources.ResourceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.resources.inputs.PlanArgs.builder
      builder.plan(args(argsBuilder).build)

    /**
     * @param sku The SKU of the resource.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.resources.inputs.SkuArgs.Builder]):
        com.pulumi.azurenative.resources.ResourceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.resources.inputs.SkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.resources.TagAtScopeArgs.Builder)
    /**
     * @param properties The set of tags.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.resources.inputs.TagsArgs.Builder]):
        com.pulumi.azurenative.resources.TagAtScopeArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.resources.inputs.TagsArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.resources.TemplateSpecVersionArgs.Builder)
    /**
     * @param linkedTemplates An array of linked template artifacts.
     * @return builder
     */
    inline def linkedTemplates(args: Endofunction[com.pulumi.azurenative.resources.inputs.LinkedTemplateArtifactArgs.Builder]*):
        com.pulumi.azurenative.resources.TemplateSpecVersionArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.resources.inputs.LinkedTemplateArtifactArgs.builder
      builder.linkedTemplates(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.resources.inputs.ContainerConfigurationArgs.Builder)
    /**
     * @param subnetIds The subnet resource IDs for a container group.
     * @return builder
     */
    inline def subnetIds(args: Endofunction[com.pulumi.azurenative.resources.inputs.ContainerGroupSubnetIdArgs.Builder]*):
        com.pulumi.azurenative.resources.inputs.ContainerConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.resources.inputs.ContainerGroupSubnetIdArgs.builder
      builder.subnetIds(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.resources.inputs.DeploymentExtensionConfigItemArgs.Builder)
    /**
     * @param keyVaultReference The key vault reference of the config item.
     * @return builder
     */
    inline def keyVaultReference(args: Endofunction[com.pulumi.azurenative.resources.inputs.KeyVaultParameterReferenceArgs.Builder]):
        com.pulumi.azurenative.resources.inputs.DeploymentExtensionConfigItemArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.resources.inputs.KeyVaultParameterReferenceArgs.builder
      builder.keyVaultReference(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.resources.inputs.DeploymentParameterArgs.Builder)
    /**
     * @param reference Azure Key Vault parameter reference.
     * @return builder
     */
    inline def reference(args: Endofunction[com.pulumi.azurenative.resources.inputs.KeyVaultParameterReferenceArgs.Builder]):
        com.pulumi.azurenative.resources.inputs.DeploymentParameterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.resources.inputs.KeyVaultParameterReferenceArgs.builder
      builder.reference(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.resources.inputs.DeploymentPropertiesArgs.Builder)
    /**
     * @param debugSetting The debug setting of the deployment.
     * @return builder
     */
    inline def debugSetting(args: Endofunction[com.pulumi.azurenative.resources.inputs.DebugSettingArgs.Builder]):
        com.pulumi.azurenative.resources.inputs.DeploymentPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.resources.inputs.DebugSettingArgs.builder
      builder.debugSetting(args(argsBuilder).build)

    /**
     * @param expressionEvaluationOptions Specifies whether template expressions are evaluated within the scope of the parent template or nested template. Only applicable to nested templates. If not specified, default value is outer.
     * @return builder
     */
    inline def expressionEvaluationOptions(args: Endofunction[com.pulumi.azurenative.resources.inputs.ExpressionEvaluationOptionsArgs.Builder]):
        com.pulumi.azurenative.resources.inputs.DeploymentPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.resources.inputs.ExpressionEvaluationOptionsArgs.builder
      builder.expressionEvaluationOptions(args(argsBuilder).build)

    /**
     * @param onErrorDeployment The deployment on error behavior.
     * @return builder
     */
    inline def onErrorDeployment(args: Endofunction[com.pulumi.azurenative.resources.inputs.OnErrorDeploymentArgs.Builder]):
        com.pulumi.azurenative.resources.inputs.DeploymentPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.resources.inputs.OnErrorDeploymentArgs.builder
      builder.onErrorDeployment(args(argsBuilder).build)

    /**
     * @param parameters Name and value pairs that define the deployment parameters for the template. You use this element when you want to provide the parameter values directly in the request rather than link to an existing parameter file. Use either the parametersLink property or the parameters property, but not both. It can be a JObject or a well formed JSON string.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.resources.inputs.DeploymentParameterArgs.Builder, com.pulumi.azurenative.resources.inputs.DeploymentParameterArgs]]):
        com.pulumi.azurenative.resources.inputs.DeploymentPropertiesArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.resources.inputs.DeploymentParameterArgs.builder).build)).asJava)

    /**
     * @param parametersLink The URI of parameters file. You use this element to link to an existing parameters file. Use either the parametersLink property or the parameters property, but not both.
     * @return builder
     */
    inline def parametersLink(args: Endofunction[com.pulumi.azurenative.resources.inputs.ParametersLinkArgs.Builder]):
        com.pulumi.azurenative.resources.inputs.DeploymentPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.resources.inputs.ParametersLinkArgs.builder
      builder.parametersLink(args(argsBuilder).build)

    /**
     * @param templateLink The URI of the template. Use either the templateLink property or the template property, but not both.
     * @return builder
     */
    inline def templateLink(args: Endofunction[com.pulumi.azurenative.resources.inputs.TemplateLinkArgs.Builder]):
        com.pulumi.azurenative.resources.inputs.DeploymentPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.resources.inputs.TemplateLinkArgs.builder
      builder.templateLink(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.resources.inputs.DeploymentStacksWhatIfResultPropertiesArgs.Builder)
    /**
     * @param actionOnUnmanage Defines the behavior of resources that are no longer managed after the Deployment stack is updated or deleted.
     * @return builder
     */
    inline def actionOnUnmanage(args: Endofunction[com.pulumi.azurenative.resources.inputs.ActionOnUnmanageArgs.Builder]):
        com.pulumi.azurenative.resources.inputs.DeploymentStacksWhatIfResultPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.resources.inputs.ActionOnUnmanageArgs.builder
      builder.actionOnUnmanage(args(argsBuilder).build)

    /**
     * @param debugSetting The debug setting of the deployment.
     * @return builder
     */
    inline def debugSetting(args: Endofunction[com.pulumi.azurenative.resources.inputs.DeploymentStacksDebugSettingArgs.Builder]):
        com.pulumi.azurenative.resources.inputs.DeploymentStacksWhatIfResultPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.resources.inputs.DeploymentStacksDebugSettingArgs.builder
      builder.debugSetting(args(argsBuilder).build)

    /**
     * @param denySettings Defines how resources deployed by the stack are locked.
     * @return builder
     */
    inline def denySettings(args: Endofunction[com.pulumi.azurenative.resources.inputs.DenySettingsArgs.Builder]):
        com.pulumi.azurenative.resources.inputs.DeploymentStacksWhatIfResultPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.resources.inputs.DenySettingsArgs.builder
      builder.denySettings(args(argsBuilder).build)

    /**
     * @param externalInputDefinitions External input definitions, used by external tooling to define expected external input values.
     * @return builder
     */
    inline def externalInputDefinitions(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.resources.inputs.DeploymentExternalInputDefinitionArgs.Builder, com.pulumi.azurenative.resources.inputs.DeploymentExternalInputDefinitionArgs]]):
        com.pulumi.azurenative.resources.inputs.DeploymentStacksWhatIfResultPropertiesArgs.Builder =
      builder.externalInputDefinitions(entries(MapEntries.empty(args => args(com.pulumi.azurenative.resources.inputs.DeploymentExternalInputDefinitionArgs.builder).build)).asJava)

    /**
     * @param externalInputs External input values, used by external tooling for parameter evaluation.
     * @return builder
     */
    inline def externalInputs(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.resources.inputs.DeploymentExternalInputArgs.Builder, com.pulumi.azurenative.resources.inputs.DeploymentExternalInputArgs]]):
        com.pulumi.azurenative.resources.inputs.DeploymentStacksWhatIfResultPropertiesArgs.Builder =
      builder.externalInputs(entries(MapEntries.empty(args => args(com.pulumi.azurenative.resources.inputs.DeploymentExternalInputArgs.builder).build)).asJava)

    /**
     * @param parameters Name and value pairs that define the deployment parameters for the template. Use this element when providing the parameter values directly in the request, rather than linking to an existing parameter file. Use either the parametersLink property or the parameters property, but not both.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.resources.inputs.DeploymentParameterArgs.Builder, com.pulumi.azurenative.resources.inputs.DeploymentParameterArgs]]):
        com.pulumi.azurenative.resources.inputs.DeploymentStacksWhatIfResultPropertiesArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.resources.inputs.DeploymentParameterArgs.builder).build)).asJava)

    /**
     * @param parametersLink The URI of parameters file. Use this element to link to an existing parameters file. Use either the parametersLink property or the parameters property, but not both.
     * @return builder
     */
    inline def parametersLink(args: Endofunction[com.pulumi.azurenative.resources.inputs.DeploymentStacksParametersLinkArgs.Builder]):
        com.pulumi.azurenative.resources.inputs.DeploymentStacksWhatIfResultPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.resources.inputs.DeploymentStacksParametersLinkArgs.builder
      builder.parametersLink(args(argsBuilder).build)

    /**
     * @param templateLink The URI of the template. Use either the templateLink property or the template property, but not both.
     * @return builder
     */
    inline def templateLink(args: Endofunction[com.pulumi.azurenative.resources.inputs.DeploymentStacksTemplateLinkArgs.Builder]):
        com.pulumi.azurenative.resources.inputs.DeploymentStacksWhatIfResultPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.resources.inputs.DeploymentStacksTemplateLinkArgs.builder
      builder.templateLink(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.resources.inputs.KeyVaultParameterReferenceArgs.Builder)
    /**
     * @param keyVault Azure Key Vault reference.
     * @return builder
     */
    inline def keyVault(args: Endofunction[com.pulumi.azurenative.resources.inputs.KeyVaultReferenceArgs.Builder]):
        com.pulumi.azurenative.resources.inputs.KeyVaultParameterReferenceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.resources.inputs.KeyVaultReferenceArgs.builder
      builder.keyVault(args(argsBuilder).build)
