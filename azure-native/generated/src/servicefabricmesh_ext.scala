package org.ukiba.ko_pulumi
package azurenative

object servicefabricmesh_ext:
  extension (builder: com.pulumi.azurenative.servicefabricmesh.ApplicationArgs.Builder)
    /**
     * @param diagnostics Describes the diagnostics definition and usage for an application resource.
     * @return builder
     */
    inline def diagnostics(args: Endofunction[com.pulumi.azurenative.servicefabricmesh.inputs.DiagnosticsDescriptionArgs.Builder]):
        com.pulumi.azurenative.servicefabricmesh.ApplicationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.servicefabricmesh.inputs.DiagnosticsDescriptionArgs.builder
      builder.diagnostics(args(argsBuilder).build)

    /**
     * @param services Describes the services in the application. This property is used to create or modify services of the application. On get only the name of the service is returned. The service description can be obtained by querying for the service resource.
     * @return builder
     */
    inline def services(args: Endofunction[com.pulumi.azurenative.servicefabricmesh.inputs.ServiceResourceDescriptionArgs.Builder]*):
        com.pulumi.azurenative.servicefabricmesh.ApplicationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.servicefabricmesh.inputs.ServiceResourceDescriptionArgs.builder
      builder.services(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.servicefabricmesh.GatewayArgs.Builder)
    /**
     * @param destinationNetwork Network that the Application is using.
     * @return builder
     */
    inline def destinationNetwork(args: Endofunction[com.pulumi.azurenative.servicefabricmesh.inputs.NetworkRefArgs.Builder]):
        com.pulumi.azurenative.servicefabricmesh.GatewayArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.servicefabricmesh.inputs.NetworkRefArgs.builder
      builder.destinationNetwork(args(argsBuilder).build)

    /**
     * @param http Configuration for http connectivity for this gateway.
     * @return builder
     */
    inline def http(args: Endofunction[com.pulumi.azurenative.servicefabricmesh.inputs.HttpConfigArgs.Builder]*):
        com.pulumi.azurenative.servicefabricmesh.GatewayArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.servicefabricmesh.inputs.HttpConfigArgs.builder
      builder.http(args.map(_(argsBuilder).build)*)

    /**
     * @param sourceNetwork Network the gateway should listen on for requests.
     * @return builder
     */
    inline def sourceNetwork(args: Endofunction[com.pulumi.azurenative.servicefabricmesh.inputs.NetworkRefArgs.Builder]):
        com.pulumi.azurenative.servicefabricmesh.GatewayArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.servicefabricmesh.inputs.NetworkRefArgs.builder
      builder.sourceNetwork(args(argsBuilder).build)

    /**
     * @param tcp Configuration for tcp connectivity for this gateway.
     * @return builder
     */
    inline def tcp(args: Endofunction[com.pulumi.azurenative.servicefabricmesh.inputs.TcpConfigArgs.Builder]*):
        com.pulumi.azurenative.servicefabricmesh.GatewayArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.servicefabricmesh.inputs.TcpConfigArgs.builder
      builder.tcp(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.servicefabricmesh.NetworkArgs.Builder)
    /**
     * @param properties Describes properties of a network resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.servicefabricmesh.inputs.NetworkResourcePropertiesArgs.Builder]):
        com.pulumi.azurenative.servicefabricmesh.NetworkArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.servicefabricmesh.inputs.NetworkResourcePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.servicefabricmesh.SecretArgs.Builder)
    /**
     * @param properties Describes the properties of a secret resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.servicefabricmesh.inputs.SecretResourcePropertiesArgs.Builder]):
        com.pulumi.azurenative.servicefabricmesh.SecretArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.servicefabricmesh.inputs.SecretResourcePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.servicefabricmesh.VolumeArgs.Builder)
    /**
     * @param azureFileParameters This type describes a volume provided by an Azure Files file share.
     * @return builder
     */
    inline def azureFileParameters(args: Endofunction[com.pulumi.azurenative.servicefabricmesh.inputs.VolumeProviderParametersAzureFileArgs.Builder]):
        com.pulumi.azurenative.servicefabricmesh.VolumeArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.servicefabricmesh.inputs.VolumeProviderParametersAzureFileArgs.builder
      builder.azureFileParameters(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.servicefabricmesh.inputs.ApplicationScopedVolumeArgs.Builder)
    /**
     * @param creationParameters Describes parameters for creating application-scoped volumes.
     * @return builder
     */
    inline def creationParameters(args: Endofunction[com.pulumi.azurenative.servicefabricmesh.inputs.ApplicationScopedVolumeCreationParametersServiceFabricVolumeDiskArgs.Builder]):
        com.pulumi.azurenative.servicefabricmesh.inputs.ApplicationScopedVolumeArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.servicefabricmesh.inputs.ApplicationScopedVolumeCreationParametersServiceFabricVolumeDiskArgs.builder
      builder.creationParameters(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.servicefabricmesh.inputs.AutoScalingPolicyArgs.Builder)
    /**
     * @param mechanism The mechanism that is used to scale when auto scaling operation is invoked.
     * @return builder
     */
    inline def mechanism(args: Endofunction[com.pulumi.azurenative.servicefabricmesh.inputs.AddRemoveReplicaScalingMechanismArgs.Builder]):
        com.pulumi.azurenative.servicefabricmesh.inputs.AutoScalingPolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.servicefabricmesh.inputs.AddRemoveReplicaScalingMechanismArgs.builder
      builder.mechanism(args(argsBuilder).build)

    /**
     * @param trigger Determines when auto scaling operation will be invoked.
     * @return builder
     */
    inline def trigger(args: Endofunction[com.pulumi.azurenative.servicefabricmesh.inputs.AverageLoadScalingTriggerArgs.Builder]):
        com.pulumi.azurenative.servicefabricmesh.inputs.AutoScalingPolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.servicefabricmesh.inputs.AverageLoadScalingTriggerArgs.builder
      builder.trigger(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.servicefabricmesh.inputs.AverageLoadScalingTriggerArgs.Builder)
    /**
     * @param metric Description of the metric that is used for scaling.
     * @return builder
     */
    inline def metric(args: Endofunction[com.pulumi.azurenative.servicefabricmesh.inputs.AutoScalingResourceMetricArgs.Builder]):
        com.pulumi.azurenative.servicefabricmesh.inputs.AverageLoadScalingTriggerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.servicefabricmesh.inputs.AutoScalingResourceMetricArgs.builder
      builder.metric(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.servicefabricmesh.inputs.ContainerCodePackagePropertiesArgs.Builder)
    /**
     * @param diagnostics Reference to sinks in DiagnosticsDescription.
     * @return builder
     */
    inline def diagnostics(args: Endofunction[com.pulumi.azurenative.servicefabricmesh.inputs.DiagnosticsRefArgs.Builder]):
        com.pulumi.azurenative.servicefabricmesh.inputs.ContainerCodePackagePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.servicefabricmesh.inputs.DiagnosticsRefArgs.builder
      builder.diagnostics(args(argsBuilder).build)

    /**
     * @param endpoints The endpoints exposed by this container.
     * @return builder
     */
    inline def endpoints(args: Endofunction[com.pulumi.azurenative.servicefabricmesh.inputs.EndpointPropertiesArgs.Builder]*):
        com.pulumi.azurenative.servicefabricmesh.inputs.ContainerCodePackagePropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.servicefabricmesh.inputs.EndpointPropertiesArgs.builder
      builder.endpoints(args.map(_(argsBuilder).build)*)

    /**
     * @param environmentVariables The environment variables to set in this container
     * @return builder
     */
    inline def environmentVariables(args: Endofunction[com.pulumi.azurenative.servicefabricmesh.inputs.EnvironmentVariableArgs.Builder]*):
        com.pulumi.azurenative.servicefabricmesh.inputs.ContainerCodePackagePropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.servicefabricmesh.inputs.EnvironmentVariableArgs.builder
      builder.environmentVariables(args.map(_(argsBuilder).build)*)

    /**
     * @param imageRegistryCredential Image registry credential.
     * @return builder
     */
    inline def imageRegistryCredential(args: Endofunction[com.pulumi.azurenative.servicefabricmesh.inputs.ImageRegistryCredentialArgs.Builder]):
        com.pulumi.azurenative.servicefabricmesh.inputs.ContainerCodePackagePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.servicefabricmesh.inputs.ImageRegistryCredentialArgs.builder
      builder.imageRegistryCredential(args(argsBuilder).build)

    /**
     * @param labels The labels to set in this container.
     * @return builder
     */
    inline def labels(args: Endofunction[com.pulumi.azurenative.servicefabricmesh.inputs.ContainerLabelArgs.Builder]*):
        com.pulumi.azurenative.servicefabricmesh.inputs.ContainerCodePackagePropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.servicefabricmesh.inputs.ContainerLabelArgs.builder
      builder.labels(args.map(_(argsBuilder).build)*)

    /**
     * @param reliableCollectionsRefs A list of ReliableCollection resources used by this particular code package. Please refer to ReliableCollectionsRef for more details.
     * @return builder
     */
    inline def reliableCollectionsRefs(args: Endofunction[com.pulumi.azurenative.servicefabricmesh.inputs.ReliableCollectionsRefArgs.Builder]*):
        com.pulumi.azurenative.servicefabricmesh.inputs.ContainerCodePackagePropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.servicefabricmesh.inputs.ReliableCollectionsRefArgs.builder
      builder.reliableCollectionsRefs(args.map(_(argsBuilder).build)*)

    /**
     * @param resources The resources required by this container.
     * @return builder
     */
    inline def resources(args: Endofunction[com.pulumi.azurenative.servicefabricmesh.inputs.ResourceRequirementsArgs.Builder]):
        com.pulumi.azurenative.servicefabricmesh.inputs.ContainerCodePackagePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.servicefabricmesh.inputs.ResourceRequirementsArgs.builder
      builder.resources(args(argsBuilder).build)

    /**
     * @param settings The settings to set in this container. The setting file path can be fetched from environment variable &#34;Fabric_SettingPath&#34;. The path for Windows container is &#34;C:\\secrets&#34;. The path for Linux container is &#34;/var/secrets&#34;.
     * @return builder
     */
    inline def settings(args: Endofunction[com.pulumi.azurenative.servicefabricmesh.inputs.SettingArgs.Builder]*):
        com.pulumi.azurenative.servicefabricmesh.inputs.ContainerCodePackagePropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.servicefabricmesh.inputs.SettingArgs.builder
      builder.settings(args.map(_(argsBuilder).build)*)

    /**
     * @param volumeRefs Volumes to be attached to the container. The lifetime of these volumes is independent of the application&#39;s lifetime.
     * @return builder
     */
    inline def volumeRefs(args: Endofunction[com.pulumi.azurenative.servicefabricmesh.inputs.VolumeReferenceArgs.Builder]*):
        com.pulumi.azurenative.servicefabricmesh.inputs.ContainerCodePackagePropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.servicefabricmesh.inputs.VolumeReferenceArgs.builder
      builder.volumeRefs(args.map(_(argsBuilder).build)*)

    /**
     * @param volumes Volumes to be attached to the container. The lifetime of these volumes is scoped to the application&#39;s lifetime.
     * @return builder
     */
    inline def volumes(args: Endofunction[com.pulumi.azurenative.servicefabricmesh.inputs.ApplicationScopedVolumeArgs.Builder]*):
        com.pulumi.azurenative.servicefabricmesh.inputs.ContainerCodePackagePropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.servicefabricmesh.inputs.ApplicationScopedVolumeArgs.builder
      builder.volumes(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.servicefabricmesh.inputs.DiagnosticsDescriptionArgs.Builder)
    /**
     * @param sinks List of supported sinks that can be referenced.
     * @return builder
     */
    inline def sinks(args: Endofunction[com.pulumi.azurenative.servicefabricmesh.inputs.AzureInternalMonitoringPipelineSinkDescriptionArgs.Builder]*):
        com.pulumi.azurenative.servicefabricmesh.inputs.DiagnosticsDescriptionArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.servicefabricmesh.inputs.AzureInternalMonitoringPipelineSinkDescriptionArgs.builder
      builder.sinks(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.servicefabricmesh.inputs.HttpConfigArgs.Builder)
    /**
     * @param hosts description for routing.
     * @return builder
     */
    inline def hosts(args: Endofunction[com.pulumi.azurenative.servicefabricmesh.inputs.HttpHostConfigArgs.Builder]*):
        com.pulumi.azurenative.servicefabricmesh.inputs.HttpConfigArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.servicefabricmesh.inputs.HttpHostConfigArgs.builder
      builder.hosts(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.servicefabricmesh.inputs.HttpHostConfigArgs.Builder)
    /**
     * @param routes Route information to use for routing. Routes are processed in the order they are specified. Specify routes that are more specific before routes that can handle general cases.
     * @return builder
     */
    inline def routes(args: Endofunction[com.pulumi.azurenative.servicefabricmesh.inputs.HttpRouteConfigArgs.Builder]*):
        com.pulumi.azurenative.servicefabricmesh.inputs.HttpHostConfigArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.servicefabricmesh.inputs.HttpRouteConfigArgs.builder
      builder.routes(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.servicefabricmesh.inputs.HttpRouteConfigArgs.Builder)
    /**
     * @param destination Describes destination endpoint for routing traffic.
     * @return builder
     */
    inline def destination(args: Endofunction[com.pulumi.azurenative.servicefabricmesh.inputs.GatewayDestinationArgs.Builder]):
        com.pulumi.azurenative.servicefabricmesh.inputs.HttpRouteConfigArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.servicefabricmesh.inputs.GatewayDestinationArgs.builder
      builder.destination(args(argsBuilder).build)

    /**
     * @param match Describes a rule for http route matching.
     * @return builder
     */
    inline def `match`(args: Endofunction[com.pulumi.azurenative.servicefabricmesh.inputs.HttpRouteMatchRuleArgs.Builder]):
        com.pulumi.azurenative.servicefabricmesh.inputs.HttpRouteConfigArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.servicefabricmesh.inputs.HttpRouteMatchRuleArgs.builder
      builder.`match`(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.servicefabricmesh.inputs.HttpRouteMatchRuleArgs.Builder)
    /**
     * @param headers headers and their values to match in request.
     * @return builder
     */
    inline def headers(args: Endofunction[com.pulumi.azurenative.servicefabricmesh.inputs.HttpRouteMatchHeaderArgs.Builder]*):
        com.pulumi.azurenative.servicefabricmesh.inputs.HttpRouteMatchRuleArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.servicefabricmesh.inputs.HttpRouteMatchHeaderArgs.builder
      builder.headers(args.map(_(argsBuilder).build)*)

    /**
     * @param path Path to match for routing.
     * @return builder
     */
    inline def path(args: Endofunction[com.pulumi.azurenative.servicefabricmesh.inputs.HttpRouteMatchPathArgs.Builder]):
        com.pulumi.azurenative.servicefabricmesh.inputs.HttpRouteMatchRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.servicefabricmesh.inputs.HttpRouteMatchPathArgs.builder
      builder.path(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.servicefabricmesh.inputs.NetworkRefArgs.Builder)
    /**
     * @param endpointRefs A list of endpoints that are exposed on this network.
     * @return builder
     */
    inline def endpointRefs(args: Endofunction[com.pulumi.azurenative.servicefabricmesh.inputs.EndpointRefArgs.Builder]*):
        com.pulumi.azurenative.servicefabricmesh.inputs.NetworkRefArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.servicefabricmesh.inputs.EndpointRefArgs.builder
      builder.endpointRefs(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.servicefabricmesh.inputs.ResourceRequirementsArgs.Builder)
    /**
     * @param limits Describes the maximum limits on the resources for a given container.
     * @return builder
     */
    inline def limits(args: Endofunction[com.pulumi.azurenative.servicefabricmesh.inputs.ResourceLimitsArgs.Builder]):
        com.pulumi.azurenative.servicefabricmesh.inputs.ResourceRequirementsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.servicefabricmesh.inputs.ResourceLimitsArgs.builder
      builder.limits(args(argsBuilder).build)

    /**
     * @param requests Describes the requested resources for a given container.
     * @return builder
     */
    inline def requests(args: Endofunction[com.pulumi.azurenative.servicefabricmesh.inputs.ResourceRequestsArgs.Builder]):
        com.pulumi.azurenative.servicefabricmesh.inputs.ResourceRequirementsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.servicefabricmesh.inputs.ResourceRequestsArgs.builder
      builder.requests(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.servicefabricmesh.inputs.ServiceResourceDescriptionArgs.Builder)
    /**
     * @param autoScalingPolicies Auto scaling policies
     * @return builder
     */
    inline def autoScalingPolicies(args: Endofunction[com.pulumi.azurenative.servicefabricmesh.inputs.AutoScalingPolicyArgs.Builder]*):
        com.pulumi.azurenative.servicefabricmesh.inputs.ServiceResourceDescriptionArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.servicefabricmesh.inputs.AutoScalingPolicyArgs.builder
      builder.autoScalingPolicies(args.map(_(argsBuilder).build)*)

    /**
     * @param codePackages Describes the set of code packages that forms the service. A code package describes the container and the properties for running it. All the code packages are started together on the same host and share the same context (network, process etc.).
     * @return builder
     */
    inline def codePackages(args: Endofunction[com.pulumi.azurenative.servicefabricmesh.inputs.ContainerCodePackagePropertiesArgs.Builder]*):
        com.pulumi.azurenative.servicefabricmesh.inputs.ServiceResourceDescriptionArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.servicefabricmesh.inputs.ContainerCodePackagePropertiesArgs.builder
      builder.codePackages(args.map(_(argsBuilder).build)*)

    /**
     * @param diagnostics Reference to sinks in DiagnosticsDescription.
     * @return builder
     */
    inline def diagnostics(args: Endofunction[com.pulumi.azurenative.servicefabricmesh.inputs.DiagnosticsRefArgs.Builder]):
        com.pulumi.azurenative.servicefabricmesh.inputs.ServiceResourceDescriptionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.servicefabricmesh.inputs.DiagnosticsRefArgs.builder
      builder.diagnostics(args(argsBuilder).build)

    /**
     * @param networkRefs The names of the private networks that this service needs to be part of.
     * @return builder
     */
    inline def networkRefs(args: Endofunction[com.pulumi.azurenative.servicefabricmesh.inputs.NetworkRefArgs.Builder]*):
        com.pulumi.azurenative.servicefabricmesh.inputs.ServiceResourceDescriptionArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.servicefabricmesh.inputs.NetworkRefArgs.builder
      builder.networkRefs(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.servicefabricmesh.inputs.TcpConfigArgs.Builder)
    /**
     * @param destination Describes destination endpoint for routing traffic.
     * @return builder
     */
    inline def destination(args: Endofunction[com.pulumi.azurenative.servicefabricmesh.inputs.GatewayDestinationArgs.Builder]):
        com.pulumi.azurenative.servicefabricmesh.inputs.TcpConfigArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.servicefabricmesh.inputs.GatewayDestinationArgs.builder
      builder.destination(args(argsBuilder).build)
