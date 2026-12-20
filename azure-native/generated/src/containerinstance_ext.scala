package org.ukiba.ko_pulumi
package azurenative

object containerinstance_ext:
  extension (builder: com.pulumi.azurenative.containerinstance.CGProfileArgs.Builder)
    /**
     * @param confidentialComputeProperties The properties for confidential container group
     * @return builder
     */
    inline def confidentialComputeProperties(args: Endofunction[com.pulumi.azurenative.containerinstance.inputs.ConfidentialComputePropertiesArgs.Builder]):
        com.pulumi.azurenative.containerinstance.CGProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerinstance.inputs.ConfidentialComputePropertiesArgs.builder
      builder.confidentialComputeProperties(args(argsBuilder).build)

    /**
     * @param containers The containers within the container group.
     * @return builder
     */
    inline def containers(args: Endofunction[com.pulumi.azurenative.containerinstance.inputs.ContainerArgs.Builder]*):
        com.pulumi.azurenative.containerinstance.CGProfileArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.containerinstance.inputs.ContainerArgs.builder
      builder.containers(args.map(_(argsBuilder).build)*)

    /**
     * @param diagnostics The diagnostic information for a container group.
     * @return builder
     */
    inline def diagnostics(args: Endofunction[com.pulumi.azurenative.containerinstance.inputs.ContainerGroupDiagnosticsArgs.Builder]):
        com.pulumi.azurenative.containerinstance.CGProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerinstance.inputs.ContainerGroupDiagnosticsArgs.builder
      builder.diagnostics(args(argsBuilder).build)

    /**
     * @param encryptionProperties The encryption properties for a container group.
     * @return builder
     */
    inline def encryptionProperties(args: Endofunction[com.pulumi.azurenative.containerinstance.inputs.EncryptionPropertiesArgs.Builder]):
        com.pulumi.azurenative.containerinstance.CGProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerinstance.inputs.EncryptionPropertiesArgs.builder
      builder.encryptionProperties(args(argsBuilder).build)

    /**
     * @param extensions extensions used by virtual kubelet
     * @return builder
     */
    inline def extensions(args: Endofunction[com.pulumi.azurenative.containerinstance.inputs.DeploymentExtensionSpecArgs.Builder]*):
        com.pulumi.azurenative.containerinstance.CGProfileArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.containerinstance.inputs.DeploymentExtensionSpecArgs.builder
      builder.extensions(args.map(_(argsBuilder).build)*)

    /**
     * @param imageRegistryCredentials The image registry credentials by which the container group is created from.
     * @return builder
     */
    inline def imageRegistryCredentials(args: Endofunction[com.pulumi.azurenative.containerinstance.inputs.ImageRegistryCredentialArgs.Builder]*):
        com.pulumi.azurenative.containerinstance.CGProfileArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.containerinstance.inputs.ImageRegistryCredentialArgs.builder
      builder.imageRegistryCredentials(args.map(_(argsBuilder).build)*)

    /**
     * @param initContainers The init containers for a container group.
     * @return builder
     */
    inline def initContainers(args: Endofunction[com.pulumi.azurenative.containerinstance.inputs.InitContainerDefinitionArgs.Builder]*):
        com.pulumi.azurenative.containerinstance.CGProfileArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.containerinstance.inputs.InitContainerDefinitionArgs.builder
      builder.initContainers(args.map(_(argsBuilder).build)*)

    /**
     * @param ipAddress The IP address type of the container group.
     * @return builder
     */
    inline def ipAddress(args: Endofunction[com.pulumi.azurenative.containerinstance.inputs.IpAddressArgs.Builder]):
        com.pulumi.azurenative.containerinstance.CGProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerinstance.inputs.IpAddressArgs.builder
      builder.ipAddress(args(argsBuilder).build)

    /**
     * @param securityContext The container security properties.
     * @return builder
     */
    inline def securityContext(args: Endofunction[com.pulumi.azurenative.containerinstance.inputs.SecurityContextDefinitionArgs.Builder]):
        com.pulumi.azurenative.containerinstance.CGProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerinstance.inputs.SecurityContextDefinitionArgs.builder
      builder.securityContext(args(argsBuilder).build)

    /**
     * @param volumes The list of volumes that can be mounted by containers in this container group.
     * @return builder
     */
    inline def volumes(args: Endofunction[com.pulumi.azurenative.containerinstance.inputs.VolumeArgs.Builder]*):
        com.pulumi.azurenative.containerinstance.CGProfileArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.containerinstance.inputs.VolumeArgs.builder
      builder.volumes(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.containerinstance.ContainerGroupArgs.Builder)
    /**
     * @param confidentialComputeProperties The properties for confidential container group
     * @return builder
     */
    inline def confidentialComputeProperties(args: Endofunction[com.pulumi.azurenative.containerinstance.inputs.ConfidentialComputePropertiesArgs.Builder]):
        com.pulumi.azurenative.containerinstance.ContainerGroupArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerinstance.inputs.ConfidentialComputePropertiesArgs.builder
      builder.confidentialComputeProperties(args(argsBuilder).build)

    /**
     * @param containerGroupProfile The reference container group profile properties.
     * @return builder
     */
    inline def containerGroupProfile(args: Endofunction[com.pulumi.azurenative.containerinstance.inputs.ContainerGroupProfileReferenceDefinitionArgs.Builder]):
        com.pulumi.azurenative.containerinstance.ContainerGroupArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerinstance.inputs.ContainerGroupProfileReferenceDefinitionArgs.builder
      builder.containerGroupProfile(args(argsBuilder).build)

    /**
     * @param containers The containers within the container group.
     * @return builder
     */
    inline def containers(args: Endofunction[com.pulumi.azurenative.containerinstance.inputs.ContainerArgs.Builder]*):
        com.pulumi.azurenative.containerinstance.ContainerGroupArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.containerinstance.inputs.ContainerArgs.builder
      builder.containers(args.map(_(argsBuilder).build)*)

    /**
     * @param diagnostics The diagnostic information for a container group.
     * @return builder
     */
    inline def diagnostics(args: Endofunction[com.pulumi.azurenative.containerinstance.inputs.ContainerGroupDiagnosticsArgs.Builder]):
        com.pulumi.azurenative.containerinstance.ContainerGroupArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerinstance.inputs.ContainerGroupDiagnosticsArgs.builder
      builder.diagnostics(args(argsBuilder).build)

    /**
     * @param dnsConfig The DNS config information for a container group.
     * @return builder
     */
    inline def dnsConfig(args: Endofunction[com.pulumi.azurenative.containerinstance.inputs.DnsConfigurationArgs.Builder]):
        com.pulumi.azurenative.containerinstance.ContainerGroupArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerinstance.inputs.DnsConfigurationArgs.builder
      builder.dnsConfig(args(argsBuilder).build)

    /**
     * @param encryptionProperties The encryption properties for a container group.
     * @return builder
     */
    inline def encryptionProperties(args: Endofunction[com.pulumi.azurenative.containerinstance.inputs.EncryptionPropertiesArgs.Builder]):
        com.pulumi.azurenative.containerinstance.ContainerGroupArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerinstance.inputs.EncryptionPropertiesArgs.builder
      builder.encryptionProperties(args(argsBuilder).build)

    /**
     * @param extensions extensions used by virtual kubelet
     * @return builder
     */
    inline def extensions(args: Endofunction[com.pulumi.azurenative.containerinstance.inputs.DeploymentExtensionSpecArgs.Builder]*):
        com.pulumi.azurenative.containerinstance.ContainerGroupArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.containerinstance.inputs.DeploymentExtensionSpecArgs.builder
      builder.extensions(args.map(_(argsBuilder).build)*)

    /**
     * @param identity The identity of the container group, if configured.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.containerinstance.inputs.ContainerGroupIdentityArgs.Builder]):
        com.pulumi.azurenative.containerinstance.ContainerGroupArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerinstance.inputs.ContainerGroupIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param imageRegistryCredentials The image registry credentials by which the container group is created from.
     * @return builder
     */
    inline def imageRegistryCredentials(args: Endofunction[com.pulumi.azurenative.containerinstance.inputs.ImageRegistryCredentialArgs.Builder]*):
        com.pulumi.azurenative.containerinstance.ContainerGroupArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.containerinstance.inputs.ImageRegistryCredentialArgs.builder
      builder.imageRegistryCredentials(args.map(_(argsBuilder).build)*)

    /**
     * @param initContainers The init containers for a container group.
     * @return builder
     */
    inline def initContainers(args: Endofunction[com.pulumi.azurenative.containerinstance.inputs.InitContainerDefinitionArgs.Builder]*):
        com.pulumi.azurenative.containerinstance.ContainerGroupArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.containerinstance.inputs.InitContainerDefinitionArgs.builder
      builder.initContainers(args.map(_(argsBuilder).build)*)

    /**
     * @param ipAddress The IP address type of the container group.
     * @return builder
     */
    inline def ipAddress(args: Endofunction[com.pulumi.azurenative.containerinstance.inputs.IpAddressArgs.Builder]):
        com.pulumi.azurenative.containerinstance.ContainerGroupArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerinstance.inputs.IpAddressArgs.builder
      builder.ipAddress(args(argsBuilder).build)

    /**
     * @param standbyPoolProfile The reference standby pool profile properties.
     * @return builder
     */
    inline def standbyPoolProfile(args: Endofunction[com.pulumi.azurenative.containerinstance.inputs.StandbyPoolProfileDefinitionArgs.Builder]):
        com.pulumi.azurenative.containerinstance.ContainerGroupArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerinstance.inputs.StandbyPoolProfileDefinitionArgs.builder
      builder.standbyPoolProfile(args(argsBuilder).build)

    /**
     * @param subnetIds The subnet resource IDs for a container group.
     * @return builder
     */
    inline def subnetIds(args: Endofunction[com.pulumi.azurenative.containerinstance.inputs.ContainerGroupSubnetIdArgs.Builder]*):
        com.pulumi.azurenative.containerinstance.ContainerGroupArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.containerinstance.inputs.ContainerGroupSubnetIdArgs.builder
      builder.subnetIds(args.map(_(argsBuilder).build)*)

    /**
     * @param volumes The list of volumes that can be mounted by containers in this container group.
     * @return builder
     */
    inline def volumes(args: Endofunction[com.pulumi.azurenative.containerinstance.inputs.VolumeArgs.Builder]*):
        com.pulumi.azurenative.containerinstance.ContainerGroupArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.containerinstance.inputs.VolumeArgs.builder
      builder.volumes(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.containerinstance.ContainerGroupProfileArgs.Builder)
    /**
     * @param confidentialComputeProperties The properties for confidential container group
     * @return builder
     */
    inline def confidentialComputeProperties(args: Endofunction[com.pulumi.azurenative.containerinstance.inputs.ConfidentialComputePropertiesArgs.Builder]):
        com.pulumi.azurenative.containerinstance.ContainerGroupProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerinstance.inputs.ConfidentialComputePropertiesArgs.builder
      builder.confidentialComputeProperties(args(argsBuilder).build)

    /**
     * @param containers The containers within the container group.
     * @return builder
     */
    inline def containers(args: Endofunction[com.pulumi.azurenative.containerinstance.inputs.ContainerArgs.Builder]*):
        com.pulumi.azurenative.containerinstance.ContainerGroupProfileArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.containerinstance.inputs.ContainerArgs.builder
      builder.containers(args.map(_(argsBuilder).build)*)

    /**
     * @param diagnostics The diagnostic information for a container group.
     * @return builder
     */
    inline def diagnostics(args: Endofunction[com.pulumi.azurenative.containerinstance.inputs.ContainerGroupDiagnosticsArgs.Builder]):
        com.pulumi.azurenative.containerinstance.ContainerGroupProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerinstance.inputs.ContainerGroupDiagnosticsArgs.builder
      builder.diagnostics(args(argsBuilder).build)

    /**
     * @param encryptionProperties The encryption properties for a container group.
     * @return builder
     */
    inline def encryptionProperties(args: Endofunction[com.pulumi.azurenative.containerinstance.inputs.EncryptionPropertiesArgs.Builder]):
        com.pulumi.azurenative.containerinstance.ContainerGroupProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerinstance.inputs.EncryptionPropertiesArgs.builder
      builder.encryptionProperties(args(argsBuilder).build)

    /**
     * @param extensions extensions used by virtual kubelet
     * @return builder
     */
    inline def extensions(args: Endofunction[com.pulumi.azurenative.containerinstance.inputs.DeploymentExtensionSpecArgs.Builder]*):
        com.pulumi.azurenative.containerinstance.ContainerGroupProfileArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.containerinstance.inputs.DeploymentExtensionSpecArgs.builder
      builder.extensions(args.map(_(argsBuilder).build)*)

    /**
     * @param imageRegistryCredentials The image registry credentials by which the container group is created from.
     * @return builder
     */
    inline def imageRegistryCredentials(args: Endofunction[com.pulumi.azurenative.containerinstance.inputs.ImageRegistryCredentialArgs.Builder]*):
        com.pulumi.azurenative.containerinstance.ContainerGroupProfileArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.containerinstance.inputs.ImageRegistryCredentialArgs.builder
      builder.imageRegistryCredentials(args.map(_(argsBuilder).build)*)

    /**
     * @param initContainers The init containers for a container group.
     * @return builder
     */
    inline def initContainers(args: Endofunction[com.pulumi.azurenative.containerinstance.inputs.InitContainerDefinitionArgs.Builder]*):
        com.pulumi.azurenative.containerinstance.ContainerGroupProfileArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.containerinstance.inputs.InitContainerDefinitionArgs.builder
      builder.initContainers(args.map(_(argsBuilder).build)*)

    /**
     * @param ipAddress The IP address type of the container group.
     * @return builder
     */
    inline def ipAddress(args: Endofunction[com.pulumi.azurenative.containerinstance.inputs.IpAddressArgs.Builder]):
        com.pulumi.azurenative.containerinstance.ContainerGroupProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerinstance.inputs.IpAddressArgs.builder
      builder.ipAddress(args(argsBuilder).build)

    /**
     * @param volumes The list of volumes that can be mounted by containers in this container group.
     * @return builder
     */
    inline def volumes(args: Endofunction[com.pulumi.azurenative.containerinstance.inputs.VolumeArgs.Builder]*):
        com.pulumi.azurenative.containerinstance.ContainerGroupProfileArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.containerinstance.inputs.VolumeArgs.builder
      builder.volumes(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.containerinstance.NGroupArgs.Builder)
    /**
     * @param containerGroupProfiles The Container Group Profiles that could be used in the NGroups resource.
     * @return builder
     */
    inline def containerGroupProfiles(args: Endofunction[com.pulumi.azurenative.containerinstance.inputs.ContainerGroupProfileStubArgs.Builder]*):
        com.pulumi.azurenative.containerinstance.NGroupArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.containerinstance.inputs.ContainerGroupProfileStubArgs.builder
      builder.containerGroupProfiles(args.map(_(argsBuilder).build)*)

    /**
     * @param elasticProfile The elastic profile.
     * @return builder
     */
    inline def elasticProfile(args: Endofunction[com.pulumi.azurenative.containerinstance.inputs.ElasticProfileArgs.Builder]):
        com.pulumi.azurenative.containerinstance.NGroupArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerinstance.inputs.ElasticProfileArgs.builder
      builder.elasticProfile(args(argsBuilder).build)

    /**
     * @param identity The identity of the NGroup, if configured.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.containerinstance.inputs.NGroupIdentityArgs.Builder]):
        com.pulumi.azurenative.containerinstance.NGroupArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerinstance.inputs.NGroupIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param placementProfile Provides options w.r.t allocation and management w.r.t certain placement policies. These utilize capabilities provided by the underlying Azure infrastructure. They are typically used for high availability scenarios. E.g., distributing CGs across fault domains.
     * @return builder
     */
    inline def placementProfile(args: Endofunction[com.pulumi.azurenative.containerinstance.inputs.PlacementProfileArgs.Builder]):
        com.pulumi.azurenative.containerinstance.NGroupArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerinstance.inputs.PlacementProfileArgs.builder
      builder.placementProfile(args(argsBuilder).build)

    /**
     * @param updateProfile Used by the customer to specify the way to update the Container Groups in NGroup.
     * @return builder
     */
    inline def updateProfile(args: Endofunction[com.pulumi.azurenative.containerinstance.inputs.UpdateProfileArgs.Builder]):
        com.pulumi.azurenative.containerinstance.NGroupArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerinstance.inputs.UpdateProfileArgs.builder
      builder.updateProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.containerinstance.inputs.ApplicationGatewayArgs.Builder)
    /**
     * @param backendAddressPools List of Application Gateway Backend Address Pools.
     * @return builder
     */
    inline def backendAddressPools(args: Endofunction[com.pulumi.azurenative.containerinstance.inputs.ApplicationGatewayBackendAddressPoolArgs.Builder]*):
        com.pulumi.azurenative.containerinstance.inputs.ApplicationGatewayArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.containerinstance.inputs.ApplicationGatewayBackendAddressPoolArgs.builder
      builder.backendAddressPools(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.containerinstance.inputs.ContainerArgs.Builder)
    /**
     * @param configMap The config map.
     * @return builder
     */
    inline def configMap(args: Endofunction[com.pulumi.azurenative.containerinstance.inputs.ConfigMapArgs.Builder]):
        com.pulumi.azurenative.containerinstance.inputs.ContainerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerinstance.inputs.ConfigMapArgs.builder
      builder.configMap(args(argsBuilder).build)

    /**
     * @param environmentVariables The environment variables to set in the container instance.
     * @return builder
     */
    inline def environmentVariables(args: Endofunction[com.pulumi.azurenative.containerinstance.inputs.EnvironmentVariableArgs.Builder]*):
        com.pulumi.azurenative.containerinstance.inputs.ContainerArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.containerinstance.inputs.EnvironmentVariableArgs.builder
      builder.environmentVariables(args.map(_(argsBuilder).build)*)

    /**
     * @param livenessProbe The liveness probe.
     * @return builder
     */
    inline def livenessProbe(args: Endofunction[com.pulumi.azurenative.containerinstance.inputs.ContainerProbeArgs.Builder]):
        com.pulumi.azurenative.containerinstance.inputs.ContainerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerinstance.inputs.ContainerProbeArgs.builder
      builder.livenessProbe(args(argsBuilder).build)

    /**
     * @param ports The exposed ports on the container instance.
     * @return builder
     */
    inline def ports(args: Endofunction[com.pulumi.azurenative.containerinstance.inputs.ContainerPortArgs.Builder]*):
        com.pulumi.azurenative.containerinstance.inputs.ContainerArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.containerinstance.inputs.ContainerPortArgs.builder
      builder.ports(args.map(_(argsBuilder).build)*)

    /**
     * @param readinessProbe The readiness probe.
     * @return builder
     */
    inline def readinessProbe(args: Endofunction[com.pulumi.azurenative.containerinstance.inputs.ContainerProbeArgs.Builder]):
        com.pulumi.azurenative.containerinstance.inputs.ContainerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerinstance.inputs.ContainerProbeArgs.builder
      builder.readinessProbe(args(argsBuilder).build)

    /**
     * @param resources The resource requirements of the container instance.
     * @return builder
     */
    inline def resources(args: Endofunction[com.pulumi.azurenative.containerinstance.inputs.ResourceRequirementsArgs.Builder]):
        com.pulumi.azurenative.containerinstance.inputs.ContainerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerinstance.inputs.ResourceRequirementsArgs.builder
      builder.resources(args(argsBuilder).build)

    /**
     * @param securityContext The container security properties.
     * @return builder
     */
    inline def securityContext(args: Endofunction[com.pulumi.azurenative.containerinstance.inputs.SecurityContextDefinitionArgs.Builder]):
        com.pulumi.azurenative.containerinstance.inputs.ContainerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerinstance.inputs.SecurityContextDefinitionArgs.builder
      builder.securityContext(args(argsBuilder).build)

    /**
     * @param volumeMounts The volume mounts available to the container instance.
     * @return builder
     */
    inline def volumeMounts(args: Endofunction[com.pulumi.azurenative.containerinstance.inputs.VolumeMountArgs.Builder]*):
        com.pulumi.azurenative.containerinstance.inputs.ContainerArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.containerinstance.inputs.VolumeMountArgs.builder
      builder.volumeMounts(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.containerinstance.inputs.ContainerGroupDiagnosticsArgs.Builder)
    /**
     * @param logAnalytics Container group log analytics information.
     * @return builder
     */
    inline def logAnalytics(args: Endofunction[com.pulumi.azurenative.containerinstance.inputs.LogAnalyticsArgs.Builder]):
        com.pulumi.azurenative.containerinstance.inputs.ContainerGroupDiagnosticsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerinstance.inputs.LogAnalyticsArgs.builder
      builder.logAnalytics(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.containerinstance.inputs.ContainerGroupProfileStubArgs.Builder)
    /**
     * @param containerGroupProperties Container Group properties which can be set while creating or updating the NGroups.
     * @return builder
     */
    inline def containerGroupProperties(args: Endofunction[com.pulumi.azurenative.containerinstance.inputs.NGroupContainerGroupPropertiesArgs.Builder]):
        com.pulumi.azurenative.containerinstance.inputs.ContainerGroupProfileStubArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerinstance.inputs.NGroupContainerGroupPropertiesArgs.builder
      builder.containerGroupProperties(args(argsBuilder).build)

    /**
     * @param networkProfile A network profile for network settings of a ContainerGroupProfile.
     * @return builder
     */
    inline def networkProfile(args: Endofunction[com.pulumi.azurenative.containerinstance.inputs.NetworkProfileArgs.Builder]):
        com.pulumi.azurenative.containerinstance.inputs.ContainerGroupProfileStubArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerinstance.inputs.NetworkProfileArgs.builder
      builder.networkProfile(args(argsBuilder).build)

    /**
     * @param resource A reference to the container group profile ARM resource hosted in ACI RP.
     * @return builder
     */
    inline def resource(args: Endofunction[com.pulumi.azurenative.containerinstance.inputs.ApiEntityReferenceArgs.Builder]):
        com.pulumi.azurenative.containerinstance.inputs.ContainerGroupProfileStubArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerinstance.inputs.ApiEntityReferenceArgs.builder
      builder.resource(args(argsBuilder).build)

    /**
     * @param storageProfile Storage profile for storage related settings of a container group profile.
     * @return builder
     */
    inline def storageProfile(args: Endofunction[com.pulumi.azurenative.containerinstance.inputs.StorageProfileArgs.Builder]):
        com.pulumi.azurenative.containerinstance.inputs.ContainerGroupProfileStubArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerinstance.inputs.StorageProfileArgs.builder
      builder.storageProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.containerinstance.inputs.ContainerHttpGetArgs.Builder)
    /**
     * @param httpHeaders The HTTP headers.
     * @return builder
     */
    inline def httpHeaders(args: Endofunction[com.pulumi.azurenative.containerinstance.inputs.HttpHeaderArgs.Builder]*):
        com.pulumi.azurenative.containerinstance.inputs.ContainerHttpGetArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.containerinstance.inputs.HttpHeaderArgs.builder
      builder.httpHeaders(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.containerinstance.inputs.ContainerProbeArgs.Builder)
    /**
     * @param exec The execution command to probe
     * @return builder
     */
    inline def exec(args: Endofunction[com.pulumi.azurenative.containerinstance.inputs.ContainerExecArgs.Builder]):
        com.pulumi.azurenative.containerinstance.inputs.ContainerProbeArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerinstance.inputs.ContainerExecArgs.builder
      builder.exec(args(argsBuilder).build)

    /**
     * @param httpGet The Http Get settings to probe
     * @return builder
     */
    inline def httpGet(args: Endofunction[com.pulumi.azurenative.containerinstance.inputs.ContainerHttpGetArgs.Builder]):
        com.pulumi.azurenative.containerinstance.inputs.ContainerProbeArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerinstance.inputs.ContainerHttpGetArgs.builder
      builder.httpGet(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.containerinstance.inputs.ElasticProfileArgs.Builder)
    /**
     * @param containerGroupNamingPolicy Container Groups are named on a generic guid based naming scheme/policy. Customer can modify naming policy to add prefix to CG names during scale out operation.
     * @return builder
     */
    inline def containerGroupNamingPolicy(args: Endofunction[com.pulumi.azurenative.containerinstance.inputs.ElasticProfileContainerGroupNamingPolicyArgs.Builder]):
        com.pulumi.azurenative.containerinstance.inputs.ElasticProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerinstance.inputs.ElasticProfileContainerGroupNamingPolicyArgs.builder
      builder.containerGroupNamingPolicy(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.containerinstance.inputs.ElasticProfileContainerGroupNamingPolicyArgs.Builder)
    inline def guidNamingPolicy(args: Endofunction[com.pulumi.azurenative.containerinstance.inputs.ElasticProfileContainerGroupNamingPolicyGuidNamingPolicyArgs.Builder]):
        com.pulumi.azurenative.containerinstance.inputs.ElasticProfileContainerGroupNamingPolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerinstance.inputs.ElasticProfileContainerGroupNamingPolicyGuidNamingPolicyArgs.builder
      builder.guidNamingPolicy(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.containerinstance.inputs.FileShareArgs.Builder)
    inline def properties(args: Endofunction[com.pulumi.azurenative.containerinstance.inputs.FileSharePropertiesArgs.Builder]):
        com.pulumi.azurenative.containerinstance.inputs.FileShareArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerinstance.inputs.FileSharePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.containerinstance.inputs.InitContainerDefinitionArgs.Builder)
    /**
     * @param environmentVariables The environment variables to set in the init container.
     * @return builder
     */
    inline def environmentVariables(args: Endofunction[com.pulumi.azurenative.containerinstance.inputs.EnvironmentVariableArgs.Builder]*):
        com.pulumi.azurenative.containerinstance.inputs.InitContainerDefinitionArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.containerinstance.inputs.EnvironmentVariableArgs.builder
      builder.environmentVariables(args.map(_(argsBuilder).build)*)

    /**
     * @param securityContext The container security properties.
     * @return builder
     */
    inline def securityContext(args: Endofunction[com.pulumi.azurenative.containerinstance.inputs.SecurityContextDefinitionArgs.Builder]):
        com.pulumi.azurenative.containerinstance.inputs.InitContainerDefinitionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerinstance.inputs.SecurityContextDefinitionArgs.builder
      builder.securityContext(args(argsBuilder).build)

    /**
     * @param volumeMounts The volume mounts available to the init container.
     * @return builder
     */
    inline def volumeMounts(args: Endofunction[com.pulumi.azurenative.containerinstance.inputs.VolumeMountArgs.Builder]*):
        com.pulumi.azurenative.containerinstance.inputs.InitContainerDefinitionArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.containerinstance.inputs.VolumeMountArgs.builder
      builder.volumeMounts(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.containerinstance.inputs.IpAddressArgs.Builder)
    /**
     * @param ports The list of ports exposed on the container group.
     * @return builder
     */
    inline def ports(args: Endofunction[com.pulumi.azurenative.containerinstance.inputs.PortArgs.Builder]*):
        com.pulumi.azurenative.containerinstance.inputs.IpAddressArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.containerinstance.inputs.PortArgs.builder
      builder.ports(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.containerinstance.inputs.LoadBalancerArgs.Builder)
    /**
     * @param backendAddressPools List of Load Balancer Backend Address Pools.
     * @return builder
     */
    inline def backendAddressPools(args: Endofunction[com.pulumi.azurenative.containerinstance.inputs.LoadBalancerBackendAddressPoolArgs.Builder]*):
        com.pulumi.azurenative.containerinstance.inputs.LoadBalancerArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.containerinstance.inputs.LoadBalancerBackendAddressPoolArgs.builder
      builder.backendAddressPools(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.containerinstance.inputs.NGroupCGPropertyContainerArgs.Builder)
    /**
     * @param properties container properties
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.containerinstance.inputs.NGroupCGPropertyContainerPropertiesArgs.Builder]):
        com.pulumi.azurenative.containerinstance.inputs.NGroupCGPropertyContainerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerinstance.inputs.NGroupCGPropertyContainerPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.containerinstance.inputs.NGroupCGPropertyContainerPropertiesArgs.Builder)
    inline def volumeMounts(args: Endofunction[com.pulumi.azurenative.containerinstance.inputs.VolumeMountArgs.Builder]*):
        com.pulumi.azurenative.containerinstance.inputs.NGroupCGPropertyContainerPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.containerinstance.inputs.VolumeMountArgs.builder
      builder.volumeMounts(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.containerinstance.inputs.NGroupCGPropertyVolumeArgs.Builder)
    /**
     * @param azureFile The Azure File volume.
     * @return builder
     */
    inline def azureFile(args: Endofunction[com.pulumi.azurenative.containerinstance.inputs.AzureFileVolumeArgs.Builder]):
        com.pulumi.azurenative.containerinstance.inputs.NGroupCGPropertyVolumeArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerinstance.inputs.AzureFileVolumeArgs.builder
      builder.azureFile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.containerinstance.inputs.NGroupContainerGroupPropertiesArgs.Builder)
    /**
     * @param containers Contains information about Container which can be set while creating or updating the NGroups.
     * @return builder
     */
    inline def containers(args: Endofunction[com.pulumi.azurenative.containerinstance.inputs.NGroupCGPropertyContainerArgs.Builder]*):
        com.pulumi.azurenative.containerinstance.inputs.NGroupContainerGroupPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.containerinstance.inputs.NGroupCGPropertyContainerArgs.builder
      builder.containers(args.map(_(argsBuilder).build)*)

    /**
     * @param subnetIds Contains information about Virtual Network Subnet ARM Resource
     * @return builder
     */
    inline def subnetIds(args: Endofunction[com.pulumi.azurenative.containerinstance.inputs.ContainerGroupSubnetIdArgs.Builder]*):
        com.pulumi.azurenative.containerinstance.inputs.NGroupContainerGroupPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.containerinstance.inputs.ContainerGroupSubnetIdArgs.builder
      builder.subnetIds(args.map(_(argsBuilder).build)*)

    /**
     * @param volumes Contains information about the volumes that can be mounted by Containers in the Container Groups.
     * @return builder
     */
    inline def volumes(args: Endofunction[com.pulumi.azurenative.containerinstance.inputs.NGroupCGPropertyVolumeArgs.Builder]*):
        com.pulumi.azurenative.containerinstance.inputs.NGroupContainerGroupPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.containerinstance.inputs.NGroupCGPropertyVolumeArgs.builder
      builder.volumes(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.containerinstance.inputs.NetworkProfileArgs.Builder)
    /**
     * @param applicationGateway Application Gateway the CG profile will use to interact with CGs in a backend pool
     * @return builder
     */
    inline def applicationGateway(args: Endofunction[com.pulumi.azurenative.containerinstance.inputs.ApplicationGatewayArgs.Builder]):
        com.pulumi.azurenative.containerinstance.inputs.NetworkProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerinstance.inputs.ApplicationGatewayArgs.builder
      builder.applicationGateway(args(argsBuilder).build)

    /**
     * @param loadBalancer LoadBalancer the CG profile will use to interact with CGs in a backend pool
     * @return builder
     */
    inline def loadBalancer(args: Endofunction[com.pulumi.azurenative.containerinstance.inputs.LoadBalancerArgs.Builder]):
        com.pulumi.azurenative.containerinstance.inputs.NetworkProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerinstance.inputs.LoadBalancerArgs.builder
      builder.loadBalancer(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.containerinstance.inputs.ResourceLimitsArgs.Builder)
    /**
     * @param gpu The GPU limit of this container instance.
     * @return builder
     */
    inline def gpu(args: Endofunction[com.pulumi.azurenative.containerinstance.inputs.GpuResourceArgs.Builder]):
        com.pulumi.azurenative.containerinstance.inputs.ResourceLimitsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerinstance.inputs.GpuResourceArgs.builder
      builder.gpu(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.containerinstance.inputs.ResourceRequestsArgs.Builder)
    /**
     * @param gpu The GPU request of this container instance.
     * @return builder
     */
    inline def gpu(args: Endofunction[com.pulumi.azurenative.containerinstance.inputs.GpuResourceArgs.Builder]):
        com.pulumi.azurenative.containerinstance.inputs.ResourceRequestsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerinstance.inputs.GpuResourceArgs.builder
      builder.gpu(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.containerinstance.inputs.ResourceRequirementsArgs.Builder)
    /**
     * @param limits The resource limits of this container instance.
     * @return builder
     */
    inline def limits(args: Endofunction[com.pulumi.azurenative.containerinstance.inputs.ResourceLimitsArgs.Builder]):
        com.pulumi.azurenative.containerinstance.inputs.ResourceRequirementsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerinstance.inputs.ResourceLimitsArgs.builder
      builder.limits(args(argsBuilder).build)

    /**
     * @param requests The resource requests of this container instance.
     * @return builder
     */
    inline def requests(args: Endofunction[com.pulumi.azurenative.containerinstance.inputs.ResourceRequestsArgs.Builder]):
        com.pulumi.azurenative.containerinstance.inputs.ResourceRequirementsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerinstance.inputs.ResourceRequestsArgs.builder
      builder.requests(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.containerinstance.inputs.SecurityContextDefinitionArgs.Builder)
    /**
     * @param capabilities The capabilities to add or drop from a container.
     * @return builder
     */
    inline def capabilities(args: Endofunction[com.pulumi.azurenative.containerinstance.inputs.SecurityContextCapabilitiesDefinitionArgs.Builder]):
        com.pulumi.azurenative.containerinstance.inputs.SecurityContextDefinitionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerinstance.inputs.SecurityContextCapabilitiesDefinitionArgs.builder
      builder.capabilities(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.containerinstance.inputs.StorageProfileArgs.Builder)
    inline def fileShares(args: Endofunction[com.pulumi.azurenative.containerinstance.inputs.FileShareArgs.Builder]*):
        com.pulumi.azurenative.containerinstance.inputs.StorageProfileArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.containerinstance.inputs.FileShareArgs.builder
      builder.fileShares(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.containerinstance.inputs.UpdateProfileArgs.Builder)
    /**
     * @param rollingUpdateProfile This profile allows the customers to customize the rolling update.
     * @return builder
     */
    inline def rollingUpdateProfile(args: Endofunction[com.pulumi.azurenative.containerinstance.inputs.UpdateProfileRollingUpdateProfileArgs.Builder]):
        com.pulumi.azurenative.containerinstance.inputs.UpdateProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerinstance.inputs.UpdateProfileRollingUpdateProfileArgs.builder
      builder.rollingUpdateProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.containerinstance.inputs.VolumeArgs.Builder)
    /**
     * @param azureFile The Azure File volume.
     * @return builder
     */
    inline def azureFile(args: Endofunction[com.pulumi.azurenative.containerinstance.inputs.AzureFileVolumeArgs.Builder]):
        com.pulumi.azurenative.containerinstance.inputs.VolumeArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerinstance.inputs.AzureFileVolumeArgs.builder
      builder.azureFile(args(argsBuilder).build)

    /**
     * @param gitRepo The git repo volume.
     * @return builder
     */
    inline def gitRepo(args: Endofunction[com.pulumi.azurenative.containerinstance.inputs.GitRepoVolumeArgs.Builder]):
        com.pulumi.azurenative.containerinstance.inputs.VolumeArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.containerinstance.inputs.GitRepoVolumeArgs.builder
      builder.gitRepo(args(argsBuilder).build)
