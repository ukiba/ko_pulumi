package org.ukiba.ko_pulumi
package azurenative

object devopsinfrastructure_ext:
  extension (builder: com.pulumi.azurenative.devopsinfrastructure.PoolArgs.Builder)
    /**
     * @param fabricProfile Defines the type of fabric the agent will run on.
     * @return builder
     */
    inline def fabricProfile(args: Endofunction[com.pulumi.azurenative.devopsinfrastructure.inputs.VmssFabricProfileArgs.Builder]):
        com.pulumi.azurenative.devopsinfrastructure.PoolArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.devopsinfrastructure.inputs.VmssFabricProfileArgs.builder
      builder.fabricProfile(args(argsBuilder).build)

    /**
     * @param identity The managed service identities assigned to this resource.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.devopsinfrastructure.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.devopsinfrastructure.PoolArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.devopsinfrastructure.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.devopsinfrastructure.inputs.AzureDevOpsOrganizationProfileArgs.Builder)
    /**
     * @param organizations The list of Azure DevOps organizations the pool should be present in.
     * @return builder
     */
    inline def organizations(args: Endofunction[com.pulumi.azurenative.devopsinfrastructure.inputs.OrganizationArgs.Builder]*):
        com.pulumi.azurenative.devopsinfrastructure.inputs.AzureDevOpsOrganizationProfileArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.devopsinfrastructure.inputs.OrganizationArgs.builder
      builder.organizations(args.map(_(argsBuilder).build)*)

    /**
     * @param permissionProfile The type of permission which determines which accounts are admins on the Azure DevOps pool.
     * @return builder
     */
    inline def permissionProfile(args: Endofunction[com.pulumi.azurenative.devopsinfrastructure.inputs.AzureDevOpsPermissionProfileArgs.Builder]):
        com.pulumi.azurenative.devopsinfrastructure.inputs.AzureDevOpsOrganizationProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.devopsinfrastructure.inputs.AzureDevOpsPermissionProfileArgs.builder
      builder.permissionProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.devopsinfrastructure.inputs.GitHubOrganizationProfileArgs.Builder)
    /**
     * @param organizations The list of GitHub organizations/repositories the pool should be present in.
     * @return builder
     */
    inline def organizations(args: Endofunction[com.pulumi.azurenative.devopsinfrastructure.inputs.GitHubOrganizationArgs.Builder]*):
        com.pulumi.azurenative.devopsinfrastructure.inputs.GitHubOrganizationProfileArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.devopsinfrastructure.inputs.GitHubOrganizationArgs.builder
      builder.organizations(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.devopsinfrastructure.inputs.OsProfileArgs.Builder)
    /**
     * @param secretsManagementSettings The secret management settings of the machines in the pool.
     * @return builder
     */
    inline def secretsManagementSettings(args: Endofunction[com.pulumi.azurenative.devopsinfrastructure.inputs.SecretsManagementSettingsArgs.Builder]):
        com.pulumi.azurenative.devopsinfrastructure.inputs.OsProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.devopsinfrastructure.inputs.SecretsManagementSettingsArgs.builder
      builder.secretsManagementSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.devopsinfrastructure.inputs.StorageProfileArgs.Builder)
    /**
     * @param dataDisks A list of empty data disks to attach.
     * @return builder
     */
    inline def dataDisks(args: Endofunction[com.pulumi.azurenative.devopsinfrastructure.inputs.DataDiskArgs.Builder]*):
        com.pulumi.azurenative.devopsinfrastructure.inputs.StorageProfileArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.devopsinfrastructure.inputs.DataDiskArgs.builder
      builder.dataDisks(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.devopsinfrastructure.inputs.VmssFabricProfileArgs.Builder)
    /**
     * @param images The VM images of the machines in the pool.
     * @return builder
     */
    inline def images(args: Endofunction[com.pulumi.azurenative.devopsinfrastructure.inputs.PoolImageArgs.Builder]*):
        com.pulumi.azurenative.devopsinfrastructure.inputs.VmssFabricProfileArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.devopsinfrastructure.inputs.PoolImageArgs.builder
      builder.images(args.map(_(argsBuilder).build)*)

    /**
     * @param networkProfile The network profile of the machines in the pool.
     * @return builder
     */
    inline def networkProfile(args: Endofunction[com.pulumi.azurenative.devopsinfrastructure.inputs.NetworkProfileArgs.Builder]):
        com.pulumi.azurenative.devopsinfrastructure.inputs.VmssFabricProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.devopsinfrastructure.inputs.NetworkProfileArgs.builder
      builder.networkProfile(args(argsBuilder).build)

    /**
     * @param osProfile The OS profile of the machines in the pool.
     * @return builder
     */
    inline def osProfile(args: Endofunction[com.pulumi.azurenative.devopsinfrastructure.inputs.OsProfileArgs.Builder]):
        com.pulumi.azurenative.devopsinfrastructure.inputs.VmssFabricProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.devopsinfrastructure.inputs.OsProfileArgs.builder
      builder.osProfile(args(argsBuilder).build)

    /**
     * @param sku The Azure SKU of the machines in the pool.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.devopsinfrastructure.inputs.DevOpsAzureSkuArgs.Builder]):
        com.pulumi.azurenative.devopsinfrastructure.inputs.VmssFabricProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.devopsinfrastructure.inputs.DevOpsAzureSkuArgs.builder
      builder.sku(args(argsBuilder).build)

    /**
     * @param storageProfile The storage profile of the machines in the pool.
     * @return builder
     */
    inline def storageProfile(args: Endofunction[com.pulumi.azurenative.devopsinfrastructure.inputs.StorageProfileArgs.Builder]):
        com.pulumi.azurenative.devopsinfrastructure.inputs.VmssFabricProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.devopsinfrastructure.inputs.StorageProfileArgs.builder
      builder.storageProfile(args(argsBuilder).build)
