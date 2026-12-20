package org.ukiba.ko_pulumi
package azurenative

object blueprint_ext:
  extension (builder: com.pulumi.azurenative.blueprint.AssignmentArgs.Builder)
    /**
     * @param identity Managed identity for this blueprint assignment.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.blueprint.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.blueprint.AssignmentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.blueprint.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param locks Defines how resources deployed by a blueprint assignment are locked.
     * @return builder
     */
    inline def locks(args: Endofunction[com.pulumi.azurenative.blueprint.inputs.AssignmentLockSettingsArgs.Builder]):
        com.pulumi.azurenative.blueprint.AssignmentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.blueprint.inputs.AssignmentLockSettingsArgs.builder
      builder.locks(args(argsBuilder).build)

    /**
     * @param parameters Blueprint assignment parameter values.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.blueprint.inputs.ParameterValueArgs.Builder, com.pulumi.azurenative.blueprint.inputs.ParameterValueArgs]]):
        com.pulumi.azurenative.blueprint.AssignmentArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.blueprint.inputs.ParameterValueArgs.builder).build)).asJava)

    /**
     * @param resourceGroups Names and locations of resource group placeholders.
     * @return builder
     */
    inline def resourceGroups(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.blueprint.inputs.ResourceGroupValueArgs.Builder, com.pulumi.azurenative.blueprint.inputs.ResourceGroupValueArgs]]):
        com.pulumi.azurenative.blueprint.AssignmentArgs.Builder =
      builder.resourceGroups(entries(MapEntries.empty(args => args(com.pulumi.azurenative.blueprint.inputs.ResourceGroupValueArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.blueprint.BlueprintArgs.Builder)
    /**
     * @param parameters Parameters required by this blueprint definition.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.blueprint.inputs.ParameterDefinitionArgs.Builder, com.pulumi.azurenative.blueprint.inputs.ParameterDefinitionArgs]]):
        com.pulumi.azurenative.blueprint.BlueprintArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.blueprint.inputs.ParameterDefinitionArgs.builder).build)).asJava)

    /**
     * @param resourceGroups Resource group placeholders defined by this blueprint definition.
     * @return builder
     */
    inline def resourceGroups(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.blueprint.inputs.ResourceGroupDefinitionArgs.Builder, com.pulumi.azurenative.blueprint.inputs.ResourceGroupDefinitionArgs]]):
        com.pulumi.azurenative.blueprint.BlueprintArgs.Builder =
      builder.resourceGroups(entries(MapEntries.empty(args => args(com.pulumi.azurenative.blueprint.inputs.ResourceGroupDefinitionArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.blueprint.PolicyAssignmentArtifactArgs.Builder)
    /**
     * @param parameters Parameter values for the policy definition.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.blueprint.inputs.ParameterValueArgs.Builder, com.pulumi.azurenative.blueprint.inputs.ParameterValueArgs]]):
        com.pulumi.azurenative.blueprint.PolicyAssignmentArtifactArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.blueprint.inputs.ParameterValueArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.blueprint.PublishedBlueprintArgs.Builder)
    /**
     * @param parameters Parameters required by this blueprint definition.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.blueprint.inputs.ParameterDefinitionArgs.Builder, com.pulumi.azurenative.blueprint.inputs.ParameterDefinitionArgs]]):
        com.pulumi.azurenative.blueprint.PublishedBlueprintArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.blueprint.inputs.ParameterDefinitionArgs.builder).build)).asJava)

    /**
     * @param resourceGroups Resource group placeholders defined by this blueprint definition.
     * @return builder
     */
    inline def resourceGroups(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.blueprint.inputs.ResourceGroupDefinitionArgs.Builder, com.pulumi.azurenative.blueprint.inputs.ResourceGroupDefinitionArgs]]):
        com.pulumi.azurenative.blueprint.PublishedBlueprintArgs.Builder =
      builder.resourceGroups(entries(MapEntries.empty(args => args(com.pulumi.azurenative.blueprint.inputs.ResourceGroupDefinitionArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.blueprint.TemplateArtifactArgs.Builder)
    /**
     * @param parameters Resource Manager template blueprint artifact parameter values.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.blueprint.inputs.ParameterValueArgs.Builder, com.pulumi.azurenative.blueprint.inputs.ParameterValueArgs]]):
        com.pulumi.azurenative.blueprint.TemplateArtifactArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.blueprint.inputs.ParameterValueArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.blueprint.inputs.ManagedServiceIdentityArgs.Builder)
    /**
     * @param userAssignedIdentities The list of user-assigned managed identities associated with the resource. Key is the Azure resource Id of the managed identity.
     * @return builder
     */
    inline def userAssignedIdentities(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.blueprint.inputs.UserAssignedIdentityArgs.Builder, com.pulumi.azurenative.blueprint.inputs.UserAssignedIdentityArgs]]):
        com.pulumi.azurenative.blueprint.inputs.ManagedServiceIdentityArgs.Builder =
      builder.userAssignedIdentities(entries(MapEntries.empty(args => args(com.pulumi.azurenative.blueprint.inputs.UserAssignedIdentityArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.blueprint.inputs.ParameterValueArgs.Builder)
    /**
     * @param reference Parameter value as reference type.
     * @return builder
     */
    inline def reference(args: Endofunction[com.pulumi.azurenative.blueprint.inputs.SecretValueReferenceArgs.Builder]):
        com.pulumi.azurenative.blueprint.inputs.ParameterValueArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.blueprint.inputs.SecretValueReferenceArgs.builder
      builder.reference(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.blueprint.inputs.SecretValueReferenceArgs.Builder)
    /**
     * @param keyVault Specifies the reference to a given Azure Key Vault.
     * @return builder
     */
    inline def keyVault(args: Endofunction[com.pulumi.azurenative.blueprint.inputs.KeyVaultReferenceArgs.Builder]):
        com.pulumi.azurenative.blueprint.inputs.SecretValueReferenceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.blueprint.inputs.KeyVaultReferenceArgs.builder
      builder.keyVault(args(argsBuilder).build)
