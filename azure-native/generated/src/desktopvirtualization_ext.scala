package org.ukiba.ko_pulumi
package azurenative

object desktopvirtualization_ext:
  extension (builder: com.pulumi.azurenative.desktopvirtualization.AppAttachPackageArgs.Builder)
    /**
     * @param properties Detailed properties for App Attach Package
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.desktopvirtualization.inputs.AppAttachPackagePropertiesArgs.Builder]):
        com.pulumi.azurenative.desktopvirtualization.AppAttachPackageArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.desktopvirtualization.inputs.AppAttachPackagePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.desktopvirtualization.ApplicationGroupArgs.Builder)
    inline def identity(args: Endofunction[com.pulumi.azurenative.desktopvirtualization.inputs.ResourceModelWithAllowedPropertySetIdentityArgs.Builder]):
        com.pulumi.azurenative.desktopvirtualization.ApplicationGroupArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.desktopvirtualization.inputs.ResourceModelWithAllowedPropertySetIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    inline def plan(args: Endofunction[com.pulumi.azurenative.desktopvirtualization.inputs.ResourceModelWithAllowedPropertySetPlanArgs.Builder]):
        com.pulumi.azurenative.desktopvirtualization.ApplicationGroupArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.desktopvirtualization.inputs.ResourceModelWithAllowedPropertySetPlanArgs.builder
      builder.plan(args(argsBuilder).build)

    inline def sku(args: Endofunction[com.pulumi.azurenative.desktopvirtualization.inputs.ResourceModelWithAllowedPropertySetSkuArgs.Builder]):
        com.pulumi.azurenative.desktopvirtualization.ApplicationGroupArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.desktopvirtualization.inputs.ResourceModelWithAllowedPropertySetSkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.desktopvirtualization.HostPoolArgs.Builder)
    /**
     * @param agentUpdate The session host configuration for updating agent, monitoring agent, and stack component.
     * @return builder
     */
    inline def agentUpdate(args: Endofunction[com.pulumi.azurenative.desktopvirtualization.inputs.AgentUpdatePropertiesArgs.Builder]):
        com.pulumi.azurenative.desktopvirtualization.HostPoolArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.desktopvirtualization.inputs.AgentUpdatePropertiesArgs.builder
      builder.agentUpdate(args(argsBuilder).build)

    inline def identity(args: Endofunction[com.pulumi.azurenative.desktopvirtualization.inputs.ResourceModelWithAllowedPropertySetIdentityArgs.Builder]):
        com.pulumi.azurenative.desktopvirtualization.HostPoolArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.desktopvirtualization.inputs.ResourceModelWithAllowedPropertySetIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    inline def plan(args: Endofunction[com.pulumi.azurenative.desktopvirtualization.inputs.ResourceModelWithAllowedPropertySetPlanArgs.Builder]):
        com.pulumi.azurenative.desktopvirtualization.HostPoolArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.desktopvirtualization.inputs.ResourceModelWithAllowedPropertySetPlanArgs.builder
      builder.plan(args(argsBuilder).build)

    /**
     * @param registrationInfo The registration info of HostPool.
     * @return builder
     */
    inline def registrationInfo(args: Endofunction[com.pulumi.azurenative.desktopvirtualization.inputs.RegistrationInfoArgs.Builder]):
        com.pulumi.azurenative.desktopvirtualization.HostPoolArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.desktopvirtualization.inputs.RegistrationInfoArgs.builder
      builder.registrationInfo(args(argsBuilder).build)

    inline def sku(args: Endofunction[com.pulumi.azurenative.desktopvirtualization.inputs.ResourceModelWithAllowedPropertySetSkuArgs.Builder]):
        com.pulumi.azurenative.desktopvirtualization.HostPoolArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.desktopvirtualization.inputs.ResourceModelWithAllowedPropertySetSkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.desktopvirtualization.MSIXPackageArgs.Builder)
    /**
     * @param packageApplications List of package applications.
     * @return builder
     */
    inline def packageApplications(args: Endofunction[com.pulumi.azurenative.desktopvirtualization.inputs.MsixPackageApplicationsArgs.Builder]*):
        com.pulumi.azurenative.desktopvirtualization.MSIXPackageArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.desktopvirtualization.inputs.MsixPackageApplicationsArgs.builder
      builder.packageApplications(args.map(_(argsBuilder).build)*)

    /**
     * @param packageDependencies List of package dependencies.
     * @return builder
     */
    inline def packageDependencies(args: Endofunction[com.pulumi.azurenative.desktopvirtualization.inputs.MsixPackageDependenciesArgs.Builder]*):
        com.pulumi.azurenative.desktopvirtualization.MSIXPackageArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.desktopvirtualization.inputs.MsixPackageDependenciesArgs.builder
      builder.packageDependencies(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.desktopvirtualization.PrivateEndpointConnectionByHostPoolArgs.Builder)
    /**
     * @param privateLinkServiceConnectionState A collection of information about the state of the connection between service consumer and provider.
     * @return builder
     */
    inline def privateLinkServiceConnectionState(args: Endofunction[com.pulumi.azurenative.desktopvirtualization.inputs.PrivateLinkServiceConnectionStateArgs.Builder]):
        com.pulumi.azurenative.desktopvirtualization.PrivateEndpointConnectionByHostPoolArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.desktopvirtualization.inputs.PrivateLinkServiceConnectionStateArgs.builder
      builder.privateLinkServiceConnectionState(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.desktopvirtualization.PrivateEndpointConnectionByWorkspaceArgs.Builder)
    /**
     * @param privateLinkServiceConnectionState A collection of information about the state of the connection between service consumer and provider.
     * @return builder
     */
    inline def privateLinkServiceConnectionState(args: Endofunction[com.pulumi.azurenative.desktopvirtualization.inputs.PrivateLinkServiceConnectionStateArgs.Builder]):
        com.pulumi.azurenative.desktopvirtualization.PrivateEndpointConnectionByWorkspaceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.desktopvirtualization.inputs.PrivateLinkServiceConnectionStateArgs.builder
      builder.privateLinkServiceConnectionState(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.desktopvirtualization.ScalingPlanArgs.Builder)
    /**
     * @param hostPoolReferences List of ScalingHostPoolReference definitions.
     * @return builder
     */
    inline def hostPoolReferences(args: Endofunction[com.pulumi.azurenative.desktopvirtualization.inputs.ScalingHostPoolReferenceArgs.Builder]*):
        com.pulumi.azurenative.desktopvirtualization.ScalingPlanArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.desktopvirtualization.inputs.ScalingHostPoolReferenceArgs.builder
      builder.hostPoolReferences(args.map(_(argsBuilder).build)*)

    inline def identity(args: Endofunction[com.pulumi.azurenative.desktopvirtualization.inputs.ResourceModelWithAllowedPropertySetIdentityArgs.Builder]):
        com.pulumi.azurenative.desktopvirtualization.ScalingPlanArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.desktopvirtualization.inputs.ResourceModelWithAllowedPropertySetIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    inline def plan(args: Endofunction[com.pulumi.azurenative.desktopvirtualization.inputs.ResourceModelWithAllowedPropertySetPlanArgs.Builder]):
        com.pulumi.azurenative.desktopvirtualization.ScalingPlanArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.desktopvirtualization.inputs.ResourceModelWithAllowedPropertySetPlanArgs.builder
      builder.plan(args(argsBuilder).build)

    /**
     * @param schedules List of ScalingPlanPooledSchedule definitions.
     * @return builder
     */
    inline def schedules(args: Endofunction[com.pulumi.azurenative.desktopvirtualization.inputs.ScalingScheduleArgs.Builder]*):
        com.pulumi.azurenative.desktopvirtualization.ScalingPlanArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.desktopvirtualization.inputs.ScalingScheduleArgs.builder
      builder.schedules(args.map(_(argsBuilder).build)*)

    inline def sku(args: Endofunction[com.pulumi.azurenative.desktopvirtualization.inputs.ResourceModelWithAllowedPropertySetSkuArgs.Builder]):
        com.pulumi.azurenative.desktopvirtualization.ScalingPlanArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.desktopvirtualization.inputs.ResourceModelWithAllowedPropertySetSkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.desktopvirtualization.ScalingPlanPersonalScheduleArgs.Builder)
    /**
     * @param offPeakStartTime Starting time for off-peak period.
     * @return builder
     */
    inline def offPeakStartTime(args: Endofunction[com.pulumi.azurenative.desktopvirtualization.inputs.TimeArgs.Builder]):
        com.pulumi.azurenative.desktopvirtualization.ScalingPlanPersonalScheduleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.desktopvirtualization.inputs.TimeArgs.builder
      builder.offPeakStartTime(args(argsBuilder).build)

    /**
     * @param peakStartTime Starting time for peak period.
     * @return builder
     */
    inline def peakStartTime(args: Endofunction[com.pulumi.azurenative.desktopvirtualization.inputs.TimeArgs.Builder]):
        com.pulumi.azurenative.desktopvirtualization.ScalingPlanPersonalScheduleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.desktopvirtualization.inputs.TimeArgs.builder
      builder.peakStartTime(args(argsBuilder).build)

    /**
     * @param rampDownStartTime Starting time for ramp down period.
     * @return builder
     */
    inline def rampDownStartTime(args: Endofunction[com.pulumi.azurenative.desktopvirtualization.inputs.TimeArgs.Builder]):
        com.pulumi.azurenative.desktopvirtualization.ScalingPlanPersonalScheduleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.desktopvirtualization.inputs.TimeArgs.builder
      builder.rampDownStartTime(args(argsBuilder).build)

    /**
     * @param rampUpStartTime Starting time for ramp up period.
     * @return builder
     */
    inline def rampUpStartTime(args: Endofunction[com.pulumi.azurenative.desktopvirtualization.inputs.TimeArgs.Builder]):
        com.pulumi.azurenative.desktopvirtualization.ScalingPlanPersonalScheduleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.desktopvirtualization.inputs.TimeArgs.builder
      builder.rampUpStartTime(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.desktopvirtualization.ScalingPlanPooledScheduleArgs.Builder)
    /**
     * @param offPeakStartTime Starting time for off-peak period.
     * @return builder
     */
    inline def offPeakStartTime(args: Endofunction[com.pulumi.azurenative.desktopvirtualization.inputs.TimeArgs.Builder]):
        com.pulumi.azurenative.desktopvirtualization.ScalingPlanPooledScheduleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.desktopvirtualization.inputs.TimeArgs.builder
      builder.offPeakStartTime(args(argsBuilder).build)

    /**
     * @param peakStartTime Starting time for peak period.
     * @return builder
     */
    inline def peakStartTime(args: Endofunction[com.pulumi.azurenative.desktopvirtualization.inputs.TimeArgs.Builder]):
        com.pulumi.azurenative.desktopvirtualization.ScalingPlanPooledScheduleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.desktopvirtualization.inputs.TimeArgs.builder
      builder.peakStartTime(args(argsBuilder).build)

    /**
     * @param rampDownStartTime Starting time for ramp down period.
     * @return builder
     */
    inline def rampDownStartTime(args: Endofunction[com.pulumi.azurenative.desktopvirtualization.inputs.TimeArgs.Builder]):
        com.pulumi.azurenative.desktopvirtualization.ScalingPlanPooledScheduleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.desktopvirtualization.inputs.TimeArgs.builder
      builder.rampDownStartTime(args(argsBuilder).build)

    /**
     * @param rampUpStartTime Starting time for ramp up period.
     * @return builder
     */
    inline def rampUpStartTime(args: Endofunction[com.pulumi.azurenative.desktopvirtualization.inputs.TimeArgs.Builder]):
        com.pulumi.azurenative.desktopvirtualization.ScalingPlanPooledScheduleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.desktopvirtualization.inputs.TimeArgs.builder
      builder.rampUpStartTime(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.desktopvirtualization.WorkspaceArgs.Builder)
    inline def identity(args: Endofunction[com.pulumi.azurenative.desktopvirtualization.inputs.ResourceModelWithAllowedPropertySetIdentityArgs.Builder]):
        com.pulumi.azurenative.desktopvirtualization.WorkspaceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.desktopvirtualization.inputs.ResourceModelWithAllowedPropertySetIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    inline def plan(args: Endofunction[com.pulumi.azurenative.desktopvirtualization.inputs.ResourceModelWithAllowedPropertySetPlanArgs.Builder]):
        com.pulumi.azurenative.desktopvirtualization.WorkspaceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.desktopvirtualization.inputs.ResourceModelWithAllowedPropertySetPlanArgs.builder
      builder.plan(args(argsBuilder).build)

    inline def sku(args: Endofunction[com.pulumi.azurenative.desktopvirtualization.inputs.ResourceModelWithAllowedPropertySetSkuArgs.Builder]):
        com.pulumi.azurenative.desktopvirtualization.WorkspaceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.desktopvirtualization.inputs.ResourceModelWithAllowedPropertySetSkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.desktopvirtualization.inputs.AgentUpdatePropertiesArgs.Builder)
    /**
     * @param maintenanceWindows List of maintenance windows. Maintenance windows are 2 hours long.
     * @return builder
     */
    inline def maintenanceWindows(args: Endofunction[com.pulumi.azurenative.desktopvirtualization.inputs.MaintenanceWindowPropertiesArgs.Builder]*):
        com.pulumi.azurenative.desktopvirtualization.inputs.AgentUpdatePropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.desktopvirtualization.inputs.MaintenanceWindowPropertiesArgs.builder
      builder.maintenanceWindows(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.desktopvirtualization.inputs.AppAttachPackageInfoPropertiesArgs.Builder)
    /**
     * @param packageApplications List of package applications.
     * @return builder
     */
    inline def packageApplications(args: Endofunction[com.pulumi.azurenative.desktopvirtualization.inputs.MsixPackageApplicationsArgs.Builder]*):
        com.pulumi.azurenative.desktopvirtualization.inputs.AppAttachPackageInfoPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.desktopvirtualization.inputs.MsixPackageApplicationsArgs.builder
      builder.packageApplications(args.map(_(argsBuilder).build)*)

    /**
     * @param packageDependencies List of package dependencies.
     * @return builder
     */
    inline def packageDependencies(args: Endofunction[com.pulumi.azurenative.desktopvirtualization.inputs.MsixPackageDependenciesArgs.Builder]*):
        com.pulumi.azurenative.desktopvirtualization.inputs.AppAttachPackageInfoPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.desktopvirtualization.inputs.MsixPackageDependenciesArgs.builder
      builder.packageDependencies(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.desktopvirtualization.inputs.AppAttachPackagePropertiesArgs.Builder)
    /**
     * @param image Detailed properties for App Attach Package
     * @return builder
     */
    inline def image(args: Endofunction[com.pulumi.azurenative.desktopvirtualization.inputs.AppAttachPackageInfoPropertiesArgs.Builder]):
        com.pulumi.azurenative.desktopvirtualization.inputs.AppAttachPackagePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.desktopvirtualization.inputs.AppAttachPackageInfoPropertiesArgs.builder
      builder.image(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.desktopvirtualization.inputs.ScalingScheduleArgs.Builder)
    /**
     * @param offPeakStartTime Starting time for off-peak period.
     * @return builder
     */
    inline def offPeakStartTime(args: Endofunction[com.pulumi.azurenative.desktopvirtualization.inputs.TimeArgs.Builder]):
        com.pulumi.azurenative.desktopvirtualization.inputs.ScalingScheduleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.desktopvirtualization.inputs.TimeArgs.builder
      builder.offPeakStartTime(args(argsBuilder).build)

    /**
     * @param peakStartTime Starting time for peak period.
     * @return builder
     */
    inline def peakStartTime(args: Endofunction[com.pulumi.azurenative.desktopvirtualization.inputs.TimeArgs.Builder]):
        com.pulumi.azurenative.desktopvirtualization.inputs.ScalingScheduleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.desktopvirtualization.inputs.TimeArgs.builder
      builder.peakStartTime(args(argsBuilder).build)

    /**
     * @param rampDownStartTime Starting time for ramp down period.
     * @return builder
     */
    inline def rampDownStartTime(args: Endofunction[com.pulumi.azurenative.desktopvirtualization.inputs.TimeArgs.Builder]):
        com.pulumi.azurenative.desktopvirtualization.inputs.ScalingScheduleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.desktopvirtualization.inputs.TimeArgs.builder
      builder.rampDownStartTime(args(argsBuilder).build)

    /**
     * @param rampUpStartTime Starting time for ramp up period.
     * @return builder
     */
    inline def rampUpStartTime(args: Endofunction[com.pulumi.azurenative.desktopvirtualization.inputs.TimeArgs.Builder]):
        com.pulumi.azurenative.desktopvirtualization.inputs.ScalingScheduleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.desktopvirtualization.inputs.TimeArgs.builder
      builder.rampUpStartTime(args(argsBuilder).build)
