package org.ukiba.ko_pulumi
package azurenative

object kubernetes_ext:
  extension (builder: com.pulumi.azurenative.kubernetes.ConnectedClusterArgs.Builder)
    /**
     * @param aadProfile AAD profile for the connected cluster.
     * @return builder
     */
    inline def aadProfile(args: Endofunction[com.pulumi.azurenative.kubernetes.inputs.AadProfileArgs.Builder]):
        com.pulumi.azurenative.kubernetes.ConnectedClusterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.kubernetes.inputs.AadProfileArgs.builder
      builder.aadProfile(args(argsBuilder).build)

    /**
     * @param arcAgentProfile Arc agentry configuration for the provisioned cluster.
     * @return builder
     */
    inline def arcAgentProfile(args: Endofunction[com.pulumi.azurenative.kubernetes.inputs.ArcAgentProfileArgs.Builder]):
        com.pulumi.azurenative.kubernetes.ConnectedClusterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.kubernetes.inputs.ArcAgentProfileArgs.builder
      builder.arcAgentProfile(args(argsBuilder).build)

    /**
     * @param identity The identity of the connected cluster.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.kubernetes.inputs.ConnectedClusterIdentityArgs.Builder]):
        com.pulumi.azurenative.kubernetes.ConnectedClusterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.kubernetes.inputs.ConnectedClusterIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.kubernetes.inputs.ArcAgentProfileArgs.Builder)
    /**
     * @param systemComponents List of system extensions can be installed on the cluster resource.
     * @return builder
     */
    inline def systemComponents(args: Endofunction[com.pulumi.azurenative.kubernetes.inputs.SystemComponentArgs.Builder]*):
        com.pulumi.azurenative.kubernetes.inputs.ArcAgentProfileArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.kubernetes.inputs.SystemComponentArgs.builder
      builder.systemComponents(args.map(_(argsBuilder).build)*)
