package org.ukiba.ko_pulumi
package azurenative

object quantum_ext:
  extension (builder: com.pulumi.azurenative.quantum.WorkspaceArgs.Builder)
    /**
     * @param identity The managed service identities assigned to this resource.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.quantum.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.quantum.WorkspaceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.quantum.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param properties Gets or sets the properties. Define quantum workspace&#39;s specific properties.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.quantum.inputs.WorkspaceResourcePropertiesArgs.Builder]):
        com.pulumi.azurenative.quantum.WorkspaceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.quantum.inputs.WorkspaceResourcePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.quantum.inputs.WorkspaceResourcePropertiesArgs.Builder)
    /**
     * @param providers List of Providers selected for this Workspace
     * @return builder
     */
    inline def providers(args: Endofunction[com.pulumi.azurenative.quantum.inputs.ProviderArgs.Builder]*):
        com.pulumi.azurenative.quantum.inputs.WorkspaceResourcePropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.quantum.inputs.ProviderArgs.builder
      builder.providers(args.map(_(argsBuilder).build)*)
