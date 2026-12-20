package org.ukiba.ko_pulumi
package azurenative

object devcenter_ext:
  extension (builder: com.pulumi.azurenative.devcenter.CatalogArgs.Builder)
    /**
     * @param adoGit Properties for an Azure DevOps catalog type.
     * @return builder
     */
    inline def adoGit(args: Endofunction[com.pulumi.azurenative.devcenter.inputs.GitCatalogArgs.Builder]):
        com.pulumi.azurenative.devcenter.CatalogArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.devcenter.inputs.GitCatalogArgs.builder
      builder.adoGit(args(argsBuilder).build)

    /**
     * @param gitHub Properties for a GitHub catalog type.
     * @return builder
     */
    inline def gitHub(args: Endofunction[com.pulumi.azurenative.devcenter.inputs.GitCatalogArgs.Builder]):
        com.pulumi.azurenative.devcenter.CatalogArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.devcenter.inputs.GitCatalogArgs.builder
      builder.gitHub(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.devcenter.CurationProfileArgs.Builder)
    /**
     * @param resourcePolicies Resource policies that are a part of this curation profile.
     * @return builder
     */
    inline def resourcePolicies(args: Endofunction[com.pulumi.azurenative.devcenter.inputs.ResourcePolicyArgs.Builder]*):
        com.pulumi.azurenative.devcenter.CurationProfileArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.devcenter.inputs.ResourcePolicyArgs.builder
      builder.resourcePolicies(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.devcenter.DevBoxDefinitionArgs.Builder)
    /**
     * @param imageReference Image reference information.
     * @return builder
     */
    inline def imageReference(args: Endofunction[com.pulumi.azurenative.devcenter.inputs.ImageReferenceArgs.Builder]):
        com.pulumi.azurenative.devcenter.DevBoxDefinitionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.devcenter.inputs.ImageReferenceArgs.builder
      builder.imageReference(args(argsBuilder).build)

    /**
     * @param sku The SKU for Dev Boxes created using this definition.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.devcenter.inputs.SkuArgs.Builder]):
        com.pulumi.azurenative.devcenter.DevBoxDefinitionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.devcenter.inputs.SkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.devcenter.DevCenterArgs.Builder)
    /**
     * @param encryption Encryption settings to be used for server-side encryption for proprietary content (such as catalogs, logs, customizations).
     * @return builder
     */
    inline def encryption(args: Endofunction[com.pulumi.azurenative.devcenter.inputs.EncryptionArgs.Builder]):
        com.pulumi.azurenative.devcenter.DevCenterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.devcenter.inputs.EncryptionArgs.builder
      builder.encryption(args(argsBuilder).build)

    /**
     * @param identity Managed identity properties
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.devcenter.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.devcenter.DevCenterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.devcenter.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param projectCatalogSettings Dev Center settings to be used when associating a project with a catalog.
     * @return builder
     */
    inline def projectCatalogSettings(args: Endofunction[com.pulumi.azurenative.devcenter.inputs.DevCenterProjectCatalogSettingsArgs.Builder]):
        com.pulumi.azurenative.devcenter.DevCenterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.devcenter.inputs.DevCenterProjectCatalogSettingsArgs.builder
      builder.projectCatalogSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.devcenter.EncryptionSetArgs.Builder)
    /**
     * @param identity Managed identity properties
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.devcenter.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.devcenter.EncryptionSetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.devcenter.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.devcenter.PlanArgs.Builder)
    /**
     * @param sku The SKU for DevCenters created using this definition.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.devcenter.inputs.SkuArgs.Builder]):
        com.pulumi.azurenative.devcenter.PlanArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.devcenter.inputs.SkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.devcenter.PoolArgs.Builder)
    /**
     * @param stopOnDisconnect Stop on disconnect configuration settings for Dev Boxes created in this pool.
     * @return builder
     */
    inline def stopOnDisconnect(args: Endofunction[com.pulumi.azurenative.devcenter.inputs.StopOnDisconnectConfigurationArgs.Builder]):
        com.pulumi.azurenative.devcenter.PoolArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.devcenter.inputs.StopOnDisconnectConfigurationArgs.builder
      builder.stopOnDisconnect(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.devcenter.ProjectArgs.Builder)
    /**
     * @param catalogSettings Settings to be used when associating a project with a catalog.
     * @return builder
     */
    inline def catalogSettings(args: Endofunction[com.pulumi.azurenative.devcenter.inputs.ProjectCatalogSettingsArgs.Builder]):
        com.pulumi.azurenative.devcenter.ProjectArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.devcenter.inputs.ProjectCatalogSettingsArgs.builder
      builder.catalogSettings(args(argsBuilder).build)

    /**
     * @param identity Managed identity properties
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.devcenter.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.devcenter.ProjectArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.devcenter.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.devcenter.ProjectCatalogArgs.Builder)
    /**
     * @param adoGit Properties for an Azure DevOps catalog type.
     * @return builder
     */
    inline def adoGit(args: Endofunction[com.pulumi.azurenative.devcenter.inputs.GitCatalogArgs.Builder]):
        com.pulumi.azurenative.devcenter.ProjectCatalogArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.devcenter.inputs.GitCatalogArgs.builder
      builder.adoGit(args(argsBuilder).build)

    /**
     * @param gitHub Properties for a GitHub catalog type.
     * @return builder
     */
    inline def gitHub(args: Endofunction[com.pulumi.azurenative.devcenter.inputs.GitCatalogArgs.Builder]):
        com.pulumi.azurenative.devcenter.ProjectCatalogArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.devcenter.inputs.GitCatalogArgs.builder
      builder.gitHub(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.devcenter.ProjectEnvironmentTypeArgs.Builder)
    /**
     * @param creatorRoleAssignment The role definition assigned to the environment creator on backing resources.
     * @return builder
     */
    inline def creatorRoleAssignment(args: Endofunction[com.pulumi.azurenative.devcenter.inputs.ProjectEnvironmentTypeUpdatePropertiesCreatorRoleAssignmentArgs.Builder]):
        com.pulumi.azurenative.devcenter.ProjectEnvironmentTypeArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.devcenter.inputs.ProjectEnvironmentTypeUpdatePropertiesCreatorRoleAssignmentArgs.builder
      builder.creatorRoleAssignment(args(argsBuilder).build)

    /**
     * @param identity Managed identity properties
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.devcenter.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.devcenter.ProjectEnvironmentTypeArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.devcenter.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param userRoleAssignments Role Assignments created on environment backing resources. This is a mapping from a user object ID to an object of role definition IDs.
     * @return builder
     */
    inline def userRoleAssignments(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.devcenter.inputs.UserRoleAssignmentArgs.Builder, com.pulumi.azurenative.devcenter.inputs.UserRoleAssignmentArgs]]):
        com.pulumi.azurenative.devcenter.ProjectEnvironmentTypeArgs.Builder =
      builder.userRoleAssignments(entries(MapEntries.empty(args => args(com.pulumi.azurenative.devcenter.inputs.UserRoleAssignmentArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.devcenter.ProjectPolicyArgs.Builder)
    /**
     * @param resourcePolicies Resource policies that are a part of this project policy.
     * @return builder
     */
    inline def resourcePolicies(args: Endofunction[com.pulumi.azurenative.devcenter.inputs.ResourcePolicyArgs.Builder]*):
        com.pulumi.azurenative.devcenter.ProjectPolicyArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.devcenter.inputs.ResourcePolicyArgs.builder
      builder.resourcePolicies(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.devcenter.inputs.CustomerManagedKeyEncryptionArgs.Builder)
    /**
     * @param keyEncryptionKeyIdentity All identity configuration for Customer-managed key settings defining which identity should be used to auth to Key Vault.
     * @return builder
     */
    inline def keyEncryptionKeyIdentity(args: Endofunction[com.pulumi.azurenative.devcenter.inputs.CustomerManagedKeyEncryptionKeyEncryptionKeyIdentityArgs.Builder]):
        com.pulumi.azurenative.devcenter.inputs.CustomerManagedKeyEncryptionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.devcenter.inputs.CustomerManagedKeyEncryptionKeyEncryptionKeyIdentityArgs.builder
      builder.keyEncryptionKeyIdentity(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.devcenter.inputs.EncryptionArgs.Builder)
    /**
     * @param customerManagedKeyEncryption All Customer-managed key encryption properties for the resource.
     * @return builder
     */
    inline def customerManagedKeyEncryption(args: Endofunction[com.pulumi.azurenative.devcenter.inputs.CustomerManagedKeyEncryptionArgs.Builder]):
        com.pulumi.azurenative.devcenter.inputs.EncryptionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.devcenter.inputs.CustomerManagedKeyEncryptionArgs.builder
      builder.customerManagedKeyEncryption(args(argsBuilder).build)
