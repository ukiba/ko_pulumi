package org.ukiba.ko_pulumi
package aws

object networkflowmonitor_ext:
  extension (builder: com.pulumi.aws.networkflowmonitor.MonitorArgs.Builder)
    /**
     * @param localResources The local resources to monitor. A local resource in a workload is the location of the hosts where the Network Flow Monitor agent is installed.
     * @return builder
     */
    inline def localResources(args: Endofunction[com.pulumi.aws.networkflowmonitor.inputs.MonitorLocalResourceArgs.Builder]*):
        com.pulumi.aws.networkflowmonitor.MonitorArgs.Builder =
      def argsBuilder = com.pulumi.aws.networkflowmonitor.inputs.MonitorLocalResourceArgs.builder
      builder.localResources(args.map(_(argsBuilder).build)*)

    /**
     * @param remoteResources The remote resources to monitor. A remote resource is the other endpoint specified for the network flow of a workload, with a local resource.
     * @return builder
     */
    inline def remoteResources(args: Endofunction[com.pulumi.aws.networkflowmonitor.inputs.MonitorRemoteResourceArgs.Builder]*):
        com.pulumi.aws.networkflowmonitor.MonitorArgs.Builder =
      def argsBuilder = com.pulumi.aws.networkflowmonitor.inputs.MonitorRemoteResourceArgs.builder
      builder.remoteResources(args.map(_(argsBuilder).build)*)

    inline def timeouts(args: Endofunction[com.pulumi.aws.networkflowmonitor.inputs.MonitorTimeoutsArgs.Builder]):
        com.pulumi.aws.networkflowmonitor.MonitorArgs.Builder =
      val argsBuilder = com.pulumi.aws.networkflowmonitor.inputs.MonitorTimeoutsArgs.builder
      builder.timeouts(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.networkflowmonitor.ScopeArgs.Builder)
    /**
     * @param targets The targets to define the scope to be monitored. A target is an array of target resources, which are currently Region-account pairs.
     * 
     * The following arguments are optional:
     * @return builder
     */
    inline def targets(args: Endofunction[com.pulumi.aws.networkflowmonitor.inputs.ScopeTargetArgs.Builder]*):
        com.pulumi.aws.networkflowmonitor.ScopeArgs.Builder =
      def argsBuilder = com.pulumi.aws.networkflowmonitor.inputs.ScopeTargetArgs.builder
      builder.targets(args.map(_(argsBuilder).build)*)

    inline def timeouts(args: Endofunction[com.pulumi.aws.networkflowmonitor.inputs.ScopeTimeoutsArgs.Builder]):
        com.pulumi.aws.networkflowmonitor.ScopeArgs.Builder =
      val argsBuilder = com.pulumi.aws.networkflowmonitor.inputs.ScopeTimeoutsArgs.builder
      builder.timeouts(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.networkflowmonitor.inputs.MonitorState.Builder)
    /**
     * @param localResources The local resources to monitor. A local resource in a workload is the location of the hosts where the Network Flow Monitor agent is installed.
     * @return builder
     */
    inline def localResources(args: Endofunction[com.pulumi.aws.networkflowmonitor.inputs.MonitorLocalResourceArgs.Builder]*):
        com.pulumi.aws.networkflowmonitor.inputs.MonitorState.Builder =
      def argsBuilder = com.pulumi.aws.networkflowmonitor.inputs.MonitorLocalResourceArgs.builder
      builder.localResources(args.map(_(argsBuilder).build)*)

    /**
     * @param remoteResources The remote resources to monitor. A remote resource is the other endpoint specified for the network flow of a workload, with a local resource.
     * @return builder
     */
    inline def remoteResources(args: Endofunction[com.pulumi.aws.networkflowmonitor.inputs.MonitorRemoteResourceArgs.Builder]*):
        com.pulumi.aws.networkflowmonitor.inputs.MonitorState.Builder =
      def argsBuilder = com.pulumi.aws.networkflowmonitor.inputs.MonitorRemoteResourceArgs.builder
      builder.remoteResources(args.map(_(argsBuilder).build)*)

    inline def timeouts(args: Endofunction[com.pulumi.aws.networkflowmonitor.inputs.MonitorTimeoutsArgs.Builder]):
        com.pulumi.aws.networkflowmonitor.inputs.MonitorState.Builder =
      val argsBuilder = com.pulumi.aws.networkflowmonitor.inputs.MonitorTimeoutsArgs.builder
      builder.timeouts(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.networkflowmonitor.inputs.ScopeState.Builder)
    /**
     * @param targets The targets to define the scope to be monitored. A target is an array of target resources, which are currently Region-account pairs.
     * 
     * The following arguments are optional:
     * @return builder
     */
    inline def targets(args: Endofunction[com.pulumi.aws.networkflowmonitor.inputs.ScopeTargetArgs.Builder]*):
        com.pulumi.aws.networkflowmonitor.inputs.ScopeState.Builder =
      def argsBuilder = com.pulumi.aws.networkflowmonitor.inputs.ScopeTargetArgs.builder
      builder.targets(args.map(_(argsBuilder).build)*)

    inline def timeouts(args: Endofunction[com.pulumi.aws.networkflowmonitor.inputs.ScopeTimeoutsArgs.Builder]):
        com.pulumi.aws.networkflowmonitor.inputs.ScopeState.Builder =
      val argsBuilder = com.pulumi.aws.networkflowmonitor.inputs.ScopeTimeoutsArgs.builder
      builder.timeouts(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.networkflowmonitor.inputs.ScopeTargetArgs.Builder)
    /**
     * @param targetIdentifier A target identifier is a pair of identifying information for a scope.
     * @return builder
     */
    inline def targetIdentifier(args: Endofunction[com.pulumi.aws.networkflowmonitor.inputs.ScopeTargetTargetIdentifierArgs.Builder]):
        com.pulumi.aws.networkflowmonitor.inputs.ScopeTargetArgs.Builder =
      val argsBuilder = com.pulumi.aws.networkflowmonitor.inputs.ScopeTargetTargetIdentifierArgs.builder
      builder.targetIdentifier(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.networkflowmonitor.inputs.ScopeTargetTargetIdentifierArgs.Builder)
    /**
     * @param targetId The identifier for a target, which is currently always an account ID.
     * @return builder
     */
    inline def targetId(args: Endofunction[com.pulumi.aws.networkflowmonitor.inputs.ScopeTargetTargetIdentifierTargetIdArgs.Builder]):
        com.pulumi.aws.networkflowmonitor.inputs.ScopeTargetTargetIdentifierArgs.Builder =
      val argsBuilder = com.pulumi.aws.networkflowmonitor.inputs.ScopeTargetTargetIdentifierTargetIdArgs.builder
      builder.targetId(args(argsBuilder).build)
