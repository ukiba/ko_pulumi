package org.ukiba.ko_pulumi
package azurenative

object storagediscovery_ext:
  extension (builder: com.pulumi.azurenative.storagediscovery.StorageDiscoveryWorkspaceArgs.Builder)
    /**
     * @param properties The resource-specific properties for this resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.storagediscovery.inputs.StorageDiscoveryWorkspacePropertiesArgs.Builder]):
        com.pulumi.azurenative.storagediscovery.StorageDiscoveryWorkspaceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storagediscovery.inputs.StorageDiscoveryWorkspacePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.storagediscovery.inputs.StorageDiscoveryWorkspacePropertiesArgs.Builder)
    /**
     * @param scopes The scopes of the storage discovery workspace.
     * @return builder
     */
    inline def scopes(args: Endofunction[com.pulumi.azurenative.storagediscovery.inputs.StorageDiscoveryScopeArgs.Builder]*):
        com.pulumi.azurenative.storagediscovery.inputs.StorageDiscoveryWorkspacePropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.storagediscovery.inputs.StorageDiscoveryScopeArgs.builder
      builder.scopes(args.map(_(argsBuilder).build)*)
