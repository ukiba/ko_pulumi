package org.ukiba.ko_pulumi
package azurenative

object redhatopenshift_ext:
  extension (builder: com.pulumi.azurenative.redhatopenshift.OpenShiftClusterArgs.Builder)
    /**
     * @param apiserverProfile The cluster API server profile.
     * @return builder
     */
    inline def apiserverProfile(args: Endofunction[com.pulumi.azurenative.redhatopenshift.inputs.APIServerProfileArgs.Builder]):
        com.pulumi.azurenative.redhatopenshift.OpenShiftClusterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.redhatopenshift.inputs.APIServerProfileArgs.builder
      builder.apiserverProfile(args(argsBuilder).build)

    /**
     * @param clusterProfile The cluster profile.
     * @return builder
     */
    inline def clusterProfile(args: Endofunction[com.pulumi.azurenative.redhatopenshift.inputs.ClusterProfileArgs.Builder]):
        com.pulumi.azurenative.redhatopenshift.OpenShiftClusterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.redhatopenshift.inputs.ClusterProfileArgs.builder
      builder.clusterProfile(args(argsBuilder).build)

    /**
     * @param ingressProfiles The cluster ingress profiles.
     * @return builder
     */
    inline def ingressProfiles(args: Endofunction[com.pulumi.azurenative.redhatopenshift.inputs.IngressProfileArgs.Builder]*):
        com.pulumi.azurenative.redhatopenshift.OpenShiftClusterArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.redhatopenshift.inputs.IngressProfileArgs.builder
      builder.ingressProfiles(args.map(_(argsBuilder).build)*)

    /**
     * @param masterProfile The cluster master profile.
     * @return builder
     */
    inline def masterProfile(args: Endofunction[com.pulumi.azurenative.redhatopenshift.inputs.MasterProfileArgs.Builder]):
        com.pulumi.azurenative.redhatopenshift.OpenShiftClusterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.redhatopenshift.inputs.MasterProfileArgs.builder
      builder.masterProfile(args(argsBuilder).build)

    /**
     * @param networkProfile The cluster network profile.
     * @return builder
     */
    inline def networkProfile(args: Endofunction[com.pulumi.azurenative.redhatopenshift.inputs.NetworkProfileArgs.Builder]):
        com.pulumi.azurenative.redhatopenshift.OpenShiftClusterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.redhatopenshift.inputs.NetworkProfileArgs.builder
      builder.networkProfile(args(argsBuilder).build)

    /**
     * @param servicePrincipalProfile The cluster service principal profile.
     * @return builder
     */
    inline def servicePrincipalProfile(args: Endofunction[com.pulumi.azurenative.redhatopenshift.inputs.ServicePrincipalProfileArgs.Builder]):
        com.pulumi.azurenative.redhatopenshift.OpenShiftClusterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.redhatopenshift.inputs.ServicePrincipalProfileArgs.builder
      builder.servicePrincipalProfile(args(argsBuilder).build)

    /**
     * @param workerProfiles The cluster worker profiles.
     * @return builder
     */
    inline def workerProfiles(args: Endofunction[com.pulumi.azurenative.redhatopenshift.inputs.WorkerProfileArgs.Builder]*):
        com.pulumi.azurenative.redhatopenshift.OpenShiftClusterArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.redhatopenshift.inputs.WorkerProfileArgs.builder
      builder.workerProfiles(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.redhatopenshift.inputs.LoadBalancerProfileArgs.Builder)
    /**
     * @param managedOutboundIps The desired managed outbound IPs for the cluster public load balancer.
     * @return builder
     */
    inline def managedOutboundIps(args: Endofunction[com.pulumi.azurenative.redhatopenshift.inputs.ManagedOutboundIPsArgs.Builder]):
        com.pulumi.azurenative.redhatopenshift.inputs.LoadBalancerProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.redhatopenshift.inputs.ManagedOutboundIPsArgs.builder
      builder.managedOutboundIps(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.redhatopenshift.inputs.NetworkProfileArgs.Builder)
    /**
     * @param loadBalancerProfile The cluster load balancer profile.
     * @return builder
     */
    inline def loadBalancerProfile(args: Endofunction[com.pulumi.azurenative.redhatopenshift.inputs.LoadBalancerProfileArgs.Builder]):
        com.pulumi.azurenative.redhatopenshift.inputs.NetworkProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.redhatopenshift.inputs.LoadBalancerProfileArgs.builder
      builder.loadBalancerProfile(args(argsBuilder).build)
