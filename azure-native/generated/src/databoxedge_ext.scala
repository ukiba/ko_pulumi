package org.ukiba.ko_pulumi
package azurenative

object databoxedge_ext:
  extension (builder: com.pulumi.azurenative.databoxedge.DeviceArgs.Builder)
    /**
     * @param dataResidency The details of data-residency related properties for this resource
     * @return builder
     */
    inline def dataResidency(args: Endofunction[com.pulumi.azurenative.databoxedge.inputs.DataResidencyArgs.Builder]):
        com.pulumi.azurenative.databoxedge.DeviceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databoxedge.inputs.DataResidencyArgs.builder
      builder.dataResidency(args(argsBuilder).build)

    /**
     * @param identity Msi identity of the resource
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.databoxedge.inputs.ResourceIdentityArgs.Builder]):
        com.pulumi.azurenative.databoxedge.DeviceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databoxedge.inputs.ResourceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param sku The SKU type.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.databoxedge.inputs.SkuArgs.Builder]):
        com.pulumi.azurenative.databoxedge.DeviceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databoxedge.inputs.SkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.databoxedge.FileEventTriggerArgs.Builder)
    /**
     * @param sinkInfo Role sink info.
     * @return builder
     */
    inline def sinkInfo(args: Endofunction[com.pulumi.azurenative.databoxedge.inputs.RoleSinkInfoArgs.Builder]):
        com.pulumi.azurenative.databoxedge.FileEventTriggerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databoxedge.inputs.RoleSinkInfoArgs.builder
      builder.sinkInfo(args(argsBuilder).build)

    /**
     * @param sourceInfo File event source details.
     * @return builder
     */
    inline def sourceInfo(args: Endofunction[com.pulumi.azurenative.databoxedge.inputs.FileSourceInfoArgs.Builder]):
        com.pulumi.azurenative.databoxedge.FileEventTriggerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databoxedge.inputs.FileSourceInfoArgs.builder
      builder.sourceInfo(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.databoxedge.IoTAddonArgs.Builder)
    /**
     * @param ioTDeviceDetails IoT device metadata to which appliance needs to be connected.
     * @return builder
     */
    inline def ioTDeviceDetails(args: Endofunction[com.pulumi.azurenative.databoxedge.inputs.IoTDeviceInfoArgs.Builder]):
        com.pulumi.azurenative.databoxedge.IoTAddonArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databoxedge.inputs.IoTDeviceInfoArgs.builder
      builder.ioTDeviceDetails(args(argsBuilder).build)

    /**
     * @param ioTEdgeDeviceDetails IoT edge device to which the IoT Addon needs to be configured.
     * @return builder
     */
    inline def ioTEdgeDeviceDetails(args: Endofunction[com.pulumi.azurenative.databoxedge.inputs.IoTDeviceInfoArgs.Builder]):
        com.pulumi.azurenative.databoxedge.IoTAddonArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databoxedge.inputs.IoTDeviceInfoArgs.builder
      builder.ioTEdgeDeviceDetails(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.databoxedge.IoTRoleArgs.Builder)
    /**
     * @param computeResource Resource allocation
     * @return builder
     */
    inline def computeResource(args: Endofunction[com.pulumi.azurenative.databoxedge.inputs.ComputeResourceArgs.Builder]):
        com.pulumi.azurenative.databoxedge.IoTRoleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databoxedge.inputs.ComputeResourceArgs.builder
      builder.computeResource(args(argsBuilder).build)

    /**
     * @param ioTDeviceDetails IoT device metadata to which data box edge device needs to be connected.
     * @return builder
     */
    inline def ioTDeviceDetails(args: Endofunction[com.pulumi.azurenative.databoxedge.inputs.IoTDeviceInfoArgs.Builder]):
        com.pulumi.azurenative.databoxedge.IoTRoleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databoxedge.inputs.IoTDeviceInfoArgs.builder
      builder.ioTDeviceDetails(args(argsBuilder).build)

    /**
     * @param ioTEdgeAgentInfo Iot edge agent details to download the agent and bootstrap iot runtime.
     * @return builder
     */
    inline def ioTEdgeAgentInfo(args: Endofunction[com.pulumi.azurenative.databoxedge.inputs.IoTEdgeAgentInfoArgs.Builder]):
        com.pulumi.azurenative.databoxedge.IoTRoleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databoxedge.inputs.IoTEdgeAgentInfoArgs.builder
      builder.ioTEdgeAgentInfo(args(argsBuilder).build)

    /**
     * @param ioTEdgeDeviceDetails IoT edge device to which the IoT role needs to be configured.
     * @return builder
     */
    inline def ioTEdgeDeviceDetails(args: Endofunction[com.pulumi.azurenative.databoxedge.inputs.IoTDeviceInfoArgs.Builder]):
        com.pulumi.azurenative.databoxedge.IoTRoleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databoxedge.inputs.IoTDeviceInfoArgs.builder
      builder.ioTEdgeDeviceDetails(args(argsBuilder).build)

    /**
     * @param shareMappings Mount points of shares in role(s).
     * @return builder
     */
    inline def shareMappings(args: Endofunction[com.pulumi.azurenative.databoxedge.inputs.MountPointMapArgs.Builder]*):
        com.pulumi.azurenative.databoxedge.IoTRoleArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.databoxedge.inputs.MountPointMapArgs.builder
      builder.shareMappings(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.databoxedge.KubernetesRoleArgs.Builder)
    /**
     * @param kubernetesClusterInfo Kubernetes cluster configuration
     * @return builder
     */
    inline def kubernetesClusterInfo(args: Endofunction[com.pulumi.azurenative.databoxedge.inputs.KubernetesClusterInfoArgs.Builder]):
        com.pulumi.azurenative.databoxedge.KubernetesRoleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databoxedge.inputs.KubernetesClusterInfoArgs.builder
      builder.kubernetesClusterInfo(args(argsBuilder).build)

    /**
     * @param kubernetesRoleResources Kubernetes role resources
     * @return builder
     */
    inline def kubernetesRoleResources(args: Endofunction[com.pulumi.azurenative.databoxedge.inputs.KubernetesRoleResourcesArgs.Builder]):
        com.pulumi.azurenative.databoxedge.KubernetesRoleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databoxedge.inputs.KubernetesRoleResourcesArgs.builder
      builder.kubernetesRoleResources(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.databoxedge.MECRoleArgs.Builder)
    /**
     * @param connectionString Activation key of the MEC.
     * @return builder
     */
    inline def connectionString(args: Endofunction[com.pulumi.azurenative.databoxedge.inputs.AsymmetricEncryptedSecretArgs.Builder]):
        com.pulumi.azurenative.databoxedge.MECRoleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databoxedge.inputs.AsymmetricEncryptedSecretArgs.builder
      builder.connectionString(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.databoxedge.MonitoringConfigArgs.Builder)
    /**
     * @param metricConfigurations The metrics configuration details
     * @return builder
     */
    inline def metricConfigurations(args: Endofunction[com.pulumi.azurenative.databoxedge.inputs.MetricConfigurationArgs.Builder]*):
        com.pulumi.azurenative.databoxedge.MonitoringConfigArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.databoxedge.inputs.MetricConfigurationArgs.builder
      builder.metricConfigurations(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.databoxedge.OrderArgs.Builder)
    /**
     * @param contactInformation The contact details.
     * @return builder
     */
    inline def contactInformation(args: Endofunction[com.pulumi.azurenative.databoxedge.inputs.ContactDetailsArgs.Builder]):
        com.pulumi.azurenative.databoxedge.OrderArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databoxedge.inputs.ContactDetailsArgs.builder
      builder.contactInformation(args(argsBuilder).build)

    /**
     * @param shippingAddress The shipping address.
     * @return builder
     */
    inline def shippingAddress(args: Endofunction[com.pulumi.azurenative.databoxedge.inputs.AddressArgs.Builder]):
        com.pulumi.azurenative.databoxedge.OrderArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databoxedge.inputs.AddressArgs.builder
      builder.shippingAddress(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.databoxedge.PeriodicTimerEventTriggerArgs.Builder)
    /**
     * @param sinkInfo Role Sink information.
     * @return builder
     */
    inline def sinkInfo(args: Endofunction[com.pulumi.azurenative.databoxedge.inputs.RoleSinkInfoArgs.Builder]):
        com.pulumi.azurenative.databoxedge.PeriodicTimerEventTriggerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databoxedge.inputs.RoleSinkInfoArgs.builder
      builder.sinkInfo(args(argsBuilder).build)

    /**
     * @param sourceInfo Periodic timer details.
     * @return builder
     */
    inline def sourceInfo(args: Endofunction[com.pulumi.azurenative.databoxedge.inputs.PeriodicTimerSourceInfoArgs.Builder]):
        com.pulumi.azurenative.databoxedge.PeriodicTimerEventTriggerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databoxedge.inputs.PeriodicTimerSourceInfoArgs.builder
      builder.sourceInfo(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.databoxedge.ShareArgs.Builder)
    /**
     * @param azureContainerInfo Azure container mapping for the share.
     * @return builder
     */
    inline def azureContainerInfo(args: Endofunction[com.pulumi.azurenative.databoxedge.inputs.AzureContainerInfoArgs.Builder]):
        com.pulumi.azurenative.databoxedge.ShareArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databoxedge.inputs.AzureContainerInfoArgs.builder
      builder.azureContainerInfo(args(argsBuilder).build)

    /**
     * @param clientAccessRights List of IP addresses and corresponding access rights on the share(required for NFS protocol).
     * @return builder
     */
    inline def clientAccessRights(args: Endofunction[com.pulumi.azurenative.databoxedge.inputs.ClientAccessRightArgs.Builder]*):
        com.pulumi.azurenative.databoxedge.ShareArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.databoxedge.inputs.ClientAccessRightArgs.builder
      builder.clientAccessRights(args.map(_(argsBuilder).build)*)

    /**
     * @param refreshDetails Details of the refresh job on this share.
     * @return builder
     */
    inline def refreshDetails(args: Endofunction[com.pulumi.azurenative.databoxedge.inputs.RefreshDetailsArgs.Builder]):
        com.pulumi.azurenative.databoxedge.ShareArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databoxedge.inputs.RefreshDetailsArgs.builder
      builder.refreshDetails(args(argsBuilder).build)

    /**
     * @param userAccessRights Mapping of users and corresponding access rights on the share (required for SMB protocol).
     * @return builder
     */
    inline def userAccessRights(args: Endofunction[com.pulumi.azurenative.databoxedge.inputs.UserAccessRightArgs.Builder]*):
        com.pulumi.azurenative.databoxedge.ShareArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.databoxedge.inputs.UserAccessRightArgs.builder
      builder.userAccessRights(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.databoxedge.StorageAccountCredentialArgs.Builder)
    /**
     * @param accountKey Encrypted storage key.
     * @return builder
     */
    inline def accountKey(args: Endofunction[com.pulumi.azurenative.databoxedge.inputs.AsymmetricEncryptedSecretArgs.Builder]):
        com.pulumi.azurenative.databoxedge.StorageAccountCredentialArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databoxedge.inputs.AsymmetricEncryptedSecretArgs.builder
      builder.accountKey(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.databoxedge.UserArgs.Builder)
    /**
     * @param encryptedPassword The password details.
     * @return builder
     */
    inline def encryptedPassword(args: Endofunction[com.pulumi.azurenative.databoxedge.inputs.AsymmetricEncryptedSecretArgs.Builder]):
        com.pulumi.azurenative.databoxedge.UserArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databoxedge.inputs.AsymmetricEncryptedSecretArgs.builder
      builder.encryptedPassword(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.databoxedge.inputs.AuthenticationArgs.Builder)
    /**
     * @param symmetricKey Symmetric key for authentication.
     * @return builder
     */
    inline def symmetricKey(args: Endofunction[com.pulumi.azurenative.databoxedge.inputs.SymmetricKeyArgs.Builder]):
        com.pulumi.azurenative.databoxedge.inputs.AuthenticationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databoxedge.inputs.SymmetricKeyArgs.builder
      builder.symmetricKey(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.databoxedge.inputs.ImageRepositoryCredentialArgs.Builder)
    /**
     * @param password Repository user password.
     * @return builder
     */
    inline def password(args: Endofunction[com.pulumi.azurenative.databoxedge.inputs.AsymmetricEncryptedSecretArgs.Builder]):
        com.pulumi.azurenative.databoxedge.inputs.ImageRepositoryCredentialArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databoxedge.inputs.AsymmetricEncryptedSecretArgs.builder
      builder.password(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.databoxedge.inputs.IoTDeviceInfoArgs.Builder)
    /**
     * @param authentication Encrypted IoT device/IoT edge device connection string.
     * @return builder
     */
    inline def authentication(args: Endofunction[com.pulumi.azurenative.databoxedge.inputs.AuthenticationArgs.Builder]):
        com.pulumi.azurenative.databoxedge.inputs.IoTDeviceInfoArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databoxedge.inputs.AuthenticationArgs.builder
      builder.authentication(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.databoxedge.inputs.IoTEdgeAgentInfoArgs.Builder)
    /**
     * @param imageRepository Image repository details.
     * @return builder
     */
    inline def imageRepository(args: Endofunction[com.pulumi.azurenative.databoxedge.inputs.ImageRepositoryCredentialArgs.Builder]):
        com.pulumi.azurenative.databoxedge.inputs.IoTEdgeAgentInfoArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databoxedge.inputs.ImageRepositoryCredentialArgs.builder
      builder.imageRepository(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.databoxedge.inputs.KubernetesRoleResourcesArgs.Builder)
    /**
     * @param compute Kubernetes role compute resource
     * @return builder
     */
    inline def compute(args: Endofunction[com.pulumi.azurenative.databoxedge.inputs.KubernetesRoleComputeArgs.Builder]):
        com.pulumi.azurenative.databoxedge.inputs.KubernetesRoleResourcesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databoxedge.inputs.KubernetesRoleComputeArgs.builder
      builder.compute(args(argsBuilder).build)

    /**
     * @param storage Kubernetes role storage resource
     * @return builder
     */
    inline def storage(args: Endofunction[com.pulumi.azurenative.databoxedge.inputs.KubernetesRoleStorageArgs.Builder]):
        com.pulumi.azurenative.databoxedge.inputs.KubernetesRoleResourcesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databoxedge.inputs.KubernetesRoleStorageArgs.builder
      builder.storage(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.databoxedge.inputs.KubernetesRoleStorageArgs.Builder)
    /**
     * @param endpoints Mount points of shares in role(s).
     * @return builder
     */
    inline def endpoints(args: Endofunction[com.pulumi.azurenative.databoxedge.inputs.MountPointMapArgs.Builder]*):
        com.pulumi.azurenative.databoxedge.inputs.KubernetesRoleStorageArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.databoxedge.inputs.MountPointMapArgs.builder
      builder.endpoints(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.databoxedge.inputs.MetricConfigurationArgs.Builder)
    /**
     * @param counterSets Host name for the IoT hub associated to the device.
     * @return builder
     */
    inline def counterSets(args: Endofunction[com.pulumi.azurenative.databoxedge.inputs.MetricCounterSetArgs.Builder]*):
        com.pulumi.azurenative.databoxedge.inputs.MetricConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.databoxedge.inputs.MetricCounterSetArgs.builder
      builder.counterSets(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.databoxedge.inputs.MetricCounterArgs.Builder)
    /**
     * @param additionalDimensions The additional dimensions to be added to metric.
     * @return builder
     */
    inline def additionalDimensions(args: Endofunction[com.pulumi.azurenative.databoxedge.inputs.MetricDimensionArgs.Builder]*):
        com.pulumi.azurenative.databoxedge.inputs.MetricCounterArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.databoxedge.inputs.MetricDimensionArgs.builder
      builder.additionalDimensions(args.map(_(argsBuilder).build)*)

    /**
     * @param dimensionFilter The dimension filter.
     * @return builder
     */
    inline def dimensionFilter(args: Endofunction[com.pulumi.azurenative.databoxedge.inputs.MetricDimensionArgs.Builder]*):
        com.pulumi.azurenative.databoxedge.inputs.MetricCounterArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.databoxedge.inputs.MetricDimensionArgs.builder
      builder.dimensionFilter(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.databoxedge.inputs.MetricCounterSetArgs.Builder)
    /**
     * @param counters The counters that should be collected in this set.
     * @return builder
     */
    inline def counters(args: Endofunction[com.pulumi.azurenative.databoxedge.inputs.MetricCounterArgs.Builder]*):
        com.pulumi.azurenative.databoxedge.inputs.MetricCounterSetArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.databoxedge.inputs.MetricCounterArgs.builder
      builder.counters(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.databoxedge.inputs.SymmetricKeyArgs.Builder)
    /**
     * @param connectionString Connection string based on the symmetric key.
     * @return builder
     */
    inline def connectionString(args: Endofunction[com.pulumi.azurenative.databoxedge.inputs.AsymmetricEncryptedSecretArgs.Builder]):
        com.pulumi.azurenative.databoxedge.inputs.SymmetricKeyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.databoxedge.inputs.AsymmetricEncryptedSecretArgs.builder
      builder.connectionString(args(argsBuilder).build)
