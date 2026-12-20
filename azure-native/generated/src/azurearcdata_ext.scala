package org.ukiba.ko_pulumi
package azurenative

object azurearcdata_ext:
  extension (builder: com.pulumi.azurenative.azurearcdata.ActiveDirectoryConnectorArgs.Builder)
    /**
     * @param properties null
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.azurearcdata.inputs.ActiveDirectoryConnectorPropertiesArgs.Builder]):
        com.pulumi.azurenative.azurearcdata.ActiveDirectoryConnectorArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurearcdata.inputs.ActiveDirectoryConnectorPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurearcdata.DataControllerArgs.Builder)
    /**
     * @param extendedLocation The extendedLocation of the resource.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.azurearcdata.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.azurearcdata.DataControllerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurearcdata.inputs.ExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

    /**
     * @param properties The data controller&#39;s properties
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.azurearcdata.inputs.DataControllerPropertiesArgs.Builder]):
        com.pulumi.azurenative.azurearcdata.DataControllerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurearcdata.inputs.DataControllerPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurearcdata.FailoverGroupArgs.Builder)
    /**
     * @param properties null
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.azurearcdata.inputs.FailoverGroupPropertiesArgs.Builder]):
        com.pulumi.azurenative.azurearcdata.FailoverGroupArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurearcdata.inputs.FailoverGroupPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurearcdata.PostgresInstanceArgs.Builder)
    /**
     * @param extendedLocation The extendedLocation of the resource.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.azurearcdata.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.azurearcdata.PostgresInstanceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurearcdata.inputs.ExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

    /**
     * @param properties null
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.azurearcdata.inputs.PostgresInstancePropertiesArgs.Builder]):
        com.pulumi.azurenative.azurearcdata.PostgresInstanceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurearcdata.inputs.PostgresInstancePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

    /**
     * @param sku Resource sku.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.azurearcdata.inputs.PostgresInstanceSkuArgs.Builder]):
        com.pulumi.azurenative.azurearcdata.PostgresInstanceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurearcdata.inputs.PostgresInstanceSkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurearcdata.SqlManagedInstanceArgs.Builder)
    /**
     * @param extendedLocation The extendedLocation of the resource.
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.azurearcdata.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.azurearcdata.SqlManagedInstanceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurearcdata.inputs.ExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

    /**
     * @param properties null
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.azurearcdata.inputs.SqlManagedInstancePropertiesArgs.Builder]):
        com.pulumi.azurenative.azurearcdata.SqlManagedInstanceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurearcdata.inputs.SqlManagedInstancePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

    /**
     * @param sku Resource sku.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.azurearcdata.inputs.SqlManagedInstanceSkuArgs.Builder]):
        com.pulumi.azurenative.azurearcdata.SqlManagedInstanceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurearcdata.inputs.SqlManagedInstanceSkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurearcdata.SqlServerAvailabilityGroupArgs.Builder)
    /**
     * @param properties Properties of Arc Sql Server availability group
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.azurearcdata.inputs.SqlServerAvailabilityGroupResourcePropertiesArgs.Builder]):
        com.pulumi.azurenative.azurearcdata.SqlServerAvailabilityGroupArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurearcdata.inputs.SqlServerAvailabilityGroupResourcePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurearcdata.SqlServerDatabaseArgs.Builder)
    /**
     * @param properties Properties of Arc Sql Server database
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.azurearcdata.inputs.SqlServerDatabaseResourcePropertiesArgs.Builder]):
        com.pulumi.azurenative.azurearcdata.SqlServerDatabaseArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurearcdata.inputs.SqlServerDatabaseResourcePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurearcdata.SqlServerEsuLicenseArgs.Builder)
    /**
     * @param properties SQL Server ESU license properties
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.azurearcdata.inputs.SqlServerEsuLicensePropertiesArgs.Builder]):
        com.pulumi.azurenative.azurearcdata.SqlServerEsuLicenseArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurearcdata.inputs.SqlServerEsuLicensePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurearcdata.SqlServerInstanceArgs.Builder)
    /**
     * @param properties null
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.azurearcdata.inputs.SqlServerInstancePropertiesArgs.Builder]):
        com.pulumi.azurenative.azurearcdata.SqlServerInstanceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurearcdata.inputs.SqlServerInstancePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurearcdata.SqlServerLicenseArgs.Builder)
    /**
     * @param properties SQL Server license properties
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.azurearcdata.inputs.SqlServerLicensePropertiesArgs.Builder]):
        com.pulumi.azurenative.azurearcdata.SqlServerLicenseArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurearcdata.inputs.SqlServerLicensePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurearcdata.inputs.ActiveDirectoryConnectorDomainDetailsArgs.Builder)
    /**
     * @param domainControllers null
     * @return builder
     */
    inline def domainControllers(args: Endofunction[com.pulumi.azurenative.azurearcdata.inputs.ActiveDirectoryDomainControllersArgs.Builder]):
        com.pulumi.azurenative.azurearcdata.inputs.ActiveDirectoryConnectorDomainDetailsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurearcdata.inputs.ActiveDirectoryDomainControllersArgs.builder
      builder.domainControllers(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurearcdata.inputs.ActiveDirectoryConnectorPropertiesArgs.Builder)
    /**
     * @param domainServiceAccountLoginInformation Username and password for domain service account authentication.
     * @return builder
     */
    inline def domainServiceAccountLoginInformation(args: Endofunction[com.pulumi.azurenative.azurearcdata.inputs.BasicLoginInformationArgs.Builder]):
        com.pulumi.azurenative.azurearcdata.inputs.ActiveDirectoryConnectorPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurearcdata.inputs.BasicLoginInformationArgs.builder
      builder.domainServiceAccountLoginInformation(args(argsBuilder).build)

    /**
     * @param spec null
     * @return builder
     */
    inline def spec(args: Endofunction[com.pulumi.azurenative.azurearcdata.inputs.ActiveDirectoryConnectorSpecArgs.Builder]):
        com.pulumi.azurenative.azurearcdata.inputs.ActiveDirectoryConnectorPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurearcdata.inputs.ActiveDirectoryConnectorSpecArgs.builder
      builder.spec(args(argsBuilder).build)

    /**
     * @param status null
     * @return builder
     */
    inline def status(args: Endofunction[com.pulumi.azurenative.azurearcdata.inputs.ActiveDirectoryConnectorStatusArgs.Builder]):
        com.pulumi.azurenative.azurearcdata.inputs.ActiveDirectoryConnectorPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurearcdata.inputs.ActiveDirectoryConnectorStatusArgs.builder
      builder.status(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurearcdata.inputs.ActiveDirectoryConnectorSpecArgs.Builder)
    /**
     * @param activeDirectory null
     * @return builder
     */
    inline def activeDirectory(args: Endofunction[com.pulumi.azurenative.azurearcdata.inputs.ActiveDirectoryConnectorDomainDetailsArgs.Builder]):
        com.pulumi.azurenative.azurearcdata.inputs.ActiveDirectoryConnectorSpecArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurearcdata.inputs.ActiveDirectoryConnectorDomainDetailsArgs.builder
      builder.activeDirectory(args(argsBuilder).build)

    /**
     * @param dns null
     * @return builder
     */
    inline def dns(args: Endofunction[com.pulumi.azurenative.azurearcdata.inputs.ActiveDirectoryConnectorDNSDetailsArgs.Builder]):
        com.pulumi.azurenative.azurearcdata.inputs.ActiveDirectoryConnectorSpecArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurearcdata.inputs.ActiveDirectoryConnectorDNSDetailsArgs.builder
      builder.dns(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurearcdata.inputs.ActiveDirectoryDomainControllersArgs.Builder)
    /**
     * @param primaryDomainController Information about the Primary Domain Controller (PDC) in the AD domain.
     * @return builder
     */
    inline def primaryDomainController(args: Endofunction[com.pulumi.azurenative.azurearcdata.inputs.ActiveDirectoryDomainControllerArgs.Builder]):
        com.pulumi.azurenative.azurearcdata.inputs.ActiveDirectoryDomainControllersArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurearcdata.inputs.ActiveDirectoryDomainControllerArgs.builder
      builder.primaryDomainController(args(argsBuilder).build)

    /**
     * @param secondaryDomainControllers null
     * @return builder
     */
    inline def secondaryDomainControllers(args: Endofunction[com.pulumi.azurenative.azurearcdata.inputs.ActiveDirectoryDomainControllerArgs.Builder]*):
        com.pulumi.azurenative.azurearcdata.inputs.ActiveDirectoryDomainControllersArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.azurearcdata.inputs.ActiveDirectoryDomainControllerArgs.builder
      builder.secondaryDomainControllers(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.azurearcdata.inputs.ActiveDirectoryInformationArgs.Builder)
    /**
     * @param keytabInformation Keytab information that is used for the Sql Managed Instance when Active Directory authentication is used.
     * @return builder
     */
    inline def keytabInformation(args: Endofunction[com.pulumi.azurenative.azurearcdata.inputs.KeytabInformationArgs.Builder]):
        com.pulumi.azurenative.azurearcdata.inputs.ActiveDirectoryInformationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurearcdata.inputs.KeytabInformationArgs.builder
      builder.keytabInformation(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurearcdata.inputs.AuthenticationArgs.Builder)
    /**
     * @param sqlServerEntraIdentity Entra Authentication configuration for the SQL Server Instance.
     * @return builder
     */
    inline def sqlServerEntraIdentity(args: Endofunction[com.pulumi.azurenative.azurearcdata.inputs.EntraAuthenticationArgs.Builder]*):
        com.pulumi.azurenative.azurearcdata.inputs.AuthenticationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.azurearcdata.inputs.EntraAuthenticationArgs.builder
      builder.sqlServerEntraIdentity(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.azurearcdata.inputs.AvailabilityGroupInfoArgs.Builder)
    /**
     * @param listener The listener for the sql server availability group
     * @return builder
     */
    inline def listener(args: Endofunction[com.pulumi.azurenative.azurearcdata.inputs.SqlAvailabilityGroupStaticIPListenerPropertiesArgs.Builder]):
        com.pulumi.azurenative.azurearcdata.inputs.AvailabilityGroupInfoArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurearcdata.inputs.SqlAvailabilityGroupStaticIPListenerPropertiesArgs.builder
      builder.listener(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurearcdata.inputs.DataControllerPropertiesArgs.Builder)
    /**
     * @param basicLoginInformation Deprecated. Azure Arc Data Services data controller no longer expose any endpoint. All traffic are exposed through Kubernetes native API.
     * @return builder
     */
    inline def basicLoginInformation(args: Endofunction[com.pulumi.azurenative.azurearcdata.inputs.BasicLoginInformationArgs.Builder]):
        com.pulumi.azurenative.azurearcdata.inputs.DataControllerPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurearcdata.inputs.BasicLoginInformationArgs.builder
      builder.basicLoginInformation(args(argsBuilder).build)

    /**
     * @param logAnalyticsWorkspaceConfig Log analytics workspace id and primary key
     * @return builder
     */
    inline def logAnalyticsWorkspaceConfig(args: Endofunction[com.pulumi.azurenative.azurearcdata.inputs.LogAnalyticsWorkspaceConfigArgs.Builder]):
        com.pulumi.azurenative.azurearcdata.inputs.DataControllerPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurearcdata.inputs.LogAnalyticsWorkspaceConfigArgs.builder
      builder.logAnalyticsWorkspaceConfig(args(argsBuilder).build)

    /**
     * @param logsDashboardCredential Login credential for logs dashboard on the Kubernetes cluster.
     * @return builder
     */
    inline def logsDashboardCredential(args: Endofunction[com.pulumi.azurenative.azurearcdata.inputs.BasicLoginInformationArgs.Builder]):
        com.pulumi.azurenative.azurearcdata.inputs.DataControllerPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurearcdata.inputs.BasicLoginInformationArgs.builder
      builder.logsDashboardCredential(args(argsBuilder).build)

    /**
     * @param metricsDashboardCredential Login credential for metrics dashboard on the Kubernetes cluster.
     * @return builder
     */
    inline def metricsDashboardCredential(args: Endofunction[com.pulumi.azurenative.azurearcdata.inputs.BasicLoginInformationArgs.Builder]):
        com.pulumi.azurenative.azurearcdata.inputs.DataControllerPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurearcdata.inputs.BasicLoginInformationArgs.builder
      builder.metricsDashboardCredential(args(argsBuilder).build)

    /**
     * @param onPremiseProperty Properties from the Kubernetes data controller
     * @return builder
     */
    inline def onPremiseProperty(args: Endofunction[com.pulumi.azurenative.azurearcdata.inputs.OnPremisePropertyArgs.Builder]):
        com.pulumi.azurenative.azurearcdata.inputs.DataControllerPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurearcdata.inputs.OnPremisePropertyArgs.builder
      builder.onPremiseProperty(args(argsBuilder).build)

    /**
     * @param uploadServicePrincipal Deprecated. Service principal is deprecated in favor of Arc Kubernetes service extension managed identity.
     * @return builder
     */
    inline def uploadServicePrincipal(args: Endofunction[com.pulumi.azurenative.azurearcdata.inputs.UploadServicePrincipalArgs.Builder]):
        com.pulumi.azurenative.azurearcdata.inputs.DataControllerPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurearcdata.inputs.UploadServicePrincipalArgs.builder
      builder.uploadServicePrincipal(args(argsBuilder).build)

    /**
     * @param uploadWatermark Properties on upload watermark.  Mostly timestamp for each upload data type
     * @return builder
     */
    inline def uploadWatermark(args: Endofunction[com.pulumi.azurenative.azurearcdata.inputs.UploadWatermarkArgs.Builder]):
        com.pulumi.azurenative.azurearcdata.inputs.DataControllerPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurearcdata.inputs.UploadWatermarkArgs.builder
      builder.uploadWatermark(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurearcdata.inputs.FailoverGroupPropertiesArgs.Builder)
    /**
     * @param spec The specifications of the failover group resource.
     * @return builder
     */
    inline def spec(args: Endofunction[com.pulumi.azurenative.azurearcdata.inputs.FailoverGroupSpecArgs.Builder]):
        com.pulumi.azurenative.azurearcdata.inputs.FailoverGroupPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurearcdata.inputs.FailoverGroupSpecArgs.builder
      builder.spec(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurearcdata.inputs.K8sActiveDirectoryArgs.Builder)
    inline def connector(args: Endofunction[com.pulumi.azurenative.azurearcdata.inputs.K8sActiveDirectoryConnectorArgs.Builder]):
        com.pulumi.azurenative.azurearcdata.inputs.K8sActiveDirectoryArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurearcdata.inputs.K8sActiveDirectoryConnectorArgs.builder
      builder.connector(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurearcdata.inputs.K8sSchedulingArgs.Builder)
    /**
     * @param default_ The kubernetes scheduling options. It describes restrictions used to help Kubernetes select appropriate nodes to host the database service
     * @return builder
     */
    inline def default_(args: Endofunction[com.pulumi.azurenative.azurearcdata.inputs.K8sSchedulingOptionsArgs.Builder]):
        com.pulumi.azurenative.azurearcdata.inputs.K8sSchedulingArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurearcdata.inputs.K8sSchedulingOptionsArgs.builder
      builder.default_(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurearcdata.inputs.K8sSchedulingOptionsArgs.Builder)
    /**
     * @param resources The kubernetes resource limits and requests used to restrict or reserve resource usage.
     * @return builder
     */
    inline def resources(args: Endofunction[com.pulumi.azurenative.azurearcdata.inputs.K8sResourceRequirementsArgs.Builder]):
        com.pulumi.azurenative.azurearcdata.inputs.K8sSchedulingOptionsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurearcdata.inputs.K8sResourceRequirementsArgs.builder
      builder.resources(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurearcdata.inputs.K8sSecurityArgs.Builder)
    /**
     * @param activeDirectory The kubernetes active directory information.
     * @return builder
     */
    inline def activeDirectory(args: Endofunction[com.pulumi.azurenative.azurearcdata.inputs.K8sActiveDirectoryArgs.Builder]):
        com.pulumi.azurenative.azurearcdata.inputs.K8sSecurityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurearcdata.inputs.K8sActiveDirectoryArgs.builder
      builder.activeDirectory(args(argsBuilder).build)

    /**
     * @param transparentDataEncryption Transparent data encryption information.
     * @return builder
     */
    inline def transparentDataEncryption(args: Endofunction[com.pulumi.azurenative.azurearcdata.inputs.K8stransparentDataEncryptionArgs.Builder]):
        com.pulumi.azurenative.azurearcdata.inputs.K8sSecurityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurearcdata.inputs.K8stransparentDataEncryptionArgs.builder
      builder.transparentDataEncryption(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurearcdata.inputs.K8sSettingsArgs.Builder)
    /**
     * @param network The kubernetes network settings information.
     * @return builder
     */
    inline def network(args: Endofunction[com.pulumi.azurenative.azurearcdata.inputs.K8sNetworkSettingsArgs.Builder]):
        com.pulumi.azurenative.azurearcdata.inputs.K8sSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurearcdata.inputs.K8sNetworkSettingsArgs.builder
      builder.network(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurearcdata.inputs.MigrationArgs.Builder)
    /**
     * @param assessment Migration assessments related configuration.
     * @return builder
     */
    inline def assessment(args: Endofunction[com.pulumi.azurenative.azurearcdata.inputs.MigrationAssessmentArgs.Builder]):
        com.pulumi.azurenative.azurearcdata.inputs.MigrationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurearcdata.inputs.MigrationAssessmentArgs.builder
      builder.assessment(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurearcdata.inputs.PostgresInstancePropertiesArgs.Builder)
    /**
     * @param basicLoginInformation Username and password for basic authentication.
     * @return builder
     */
    inline def basicLoginInformation(args: Endofunction[com.pulumi.azurenative.azurearcdata.inputs.BasicLoginInformationArgs.Builder]):
        com.pulumi.azurenative.azurearcdata.inputs.PostgresInstancePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurearcdata.inputs.BasicLoginInformationArgs.builder
      builder.basicLoginInformation(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurearcdata.inputs.SqlAvailabilityGroupReplicaResourcePropertiesArgs.Builder)
    /**
     * @param configure null
     * @return builder
     */
    inline def configure(args: Endofunction[com.pulumi.azurenative.azurearcdata.inputs.AvailabilityGroupConfigureArgs.Builder]):
        com.pulumi.azurenative.azurearcdata.inputs.SqlAvailabilityGroupReplicaResourcePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurearcdata.inputs.AvailabilityGroupConfigureArgs.builder
      builder.configure(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurearcdata.inputs.SqlAvailabilityGroupStaticIPListenerPropertiesArgs.Builder)
    /**
     * @param ipV4AddressesAndMasks IP V4 Addresses and masks for the listener.
     * @return builder
     */
    inline def ipV4AddressesAndMasks(args: Endofunction[com.pulumi.azurenative.azurearcdata.inputs.SqlAvailabilityGroupStaticIPListenerPropertiesIpV4AddressesAndMasksArgs.Builder]*):
        com.pulumi.azurenative.azurearcdata.inputs.SqlAvailabilityGroupStaticIPListenerPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.azurearcdata.inputs.SqlAvailabilityGroupStaticIPListenerPropertiesIpV4AddressesAndMasksArgs.builder
      builder.ipV4AddressesAndMasks(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.azurearcdata.inputs.SqlManagedInstanceK8sRawArgs.Builder)
    /**
     * @param spec The kubernetes spec information.
     * @return builder
     */
    inline def spec(args: Endofunction[com.pulumi.azurenative.azurearcdata.inputs.SqlManagedInstanceK8sSpecArgs.Builder]):
        com.pulumi.azurenative.azurearcdata.inputs.SqlManagedInstanceK8sRawArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurearcdata.inputs.SqlManagedInstanceK8sSpecArgs.builder
      builder.spec(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurearcdata.inputs.SqlManagedInstanceK8sSpecArgs.Builder)
    /**
     * @param scheduling The kubernetes scheduling information.
     * @return builder
     */
    inline def scheduling(args: Endofunction[com.pulumi.azurenative.azurearcdata.inputs.K8sSchedulingArgs.Builder]):
        com.pulumi.azurenative.azurearcdata.inputs.SqlManagedInstanceK8sSpecArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurearcdata.inputs.K8sSchedulingArgs.builder
      builder.scheduling(args(argsBuilder).build)

    /**
     * @param security The kubernetes security information.
     * @return builder
     */
    inline def security(args: Endofunction[com.pulumi.azurenative.azurearcdata.inputs.K8sSecurityArgs.Builder]):
        com.pulumi.azurenative.azurearcdata.inputs.SqlManagedInstanceK8sSpecArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurearcdata.inputs.K8sSecurityArgs.builder
      builder.security(args(argsBuilder).build)

    /**
     * @param settings The kubernetes settings information.
     * @return builder
     */
    inline def settings(args: Endofunction[com.pulumi.azurenative.azurearcdata.inputs.K8sSettingsArgs.Builder]):
        com.pulumi.azurenative.azurearcdata.inputs.SqlManagedInstanceK8sSpecArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurearcdata.inputs.K8sSettingsArgs.builder
      builder.settings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurearcdata.inputs.SqlManagedInstancePropertiesArgs.Builder)
    /**
     * @param activeDirectoryInformation Active Directory information related to this SQL Managed Instance.
     * @return builder
     */
    inline def activeDirectoryInformation(args: Endofunction[com.pulumi.azurenative.azurearcdata.inputs.ActiveDirectoryInformationArgs.Builder]):
        com.pulumi.azurenative.azurearcdata.inputs.SqlManagedInstancePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurearcdata.inputs.ActiveDirectoryInformationArgs.builder
      builder.activeDirectoryInformation(args(argsBuilder).build)

    /**
     * @param basicLoginInformation Username and password for basic authentication.
     * @return builder
     */
    inline def basicLoginInformation(args: Endofunction[com.pulumi.azurenative.azurearcdata.inputs.BasicLoginInformationArgs.Builder]):
        com.pulumi.azurenative.azurearcdata.inputs.SqlManagedInstancePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurearcdata.inputs.BasicLoginInformationArgs.builder
      builder.basicLoginInformation(args(argsBuilder).build)

    /**
     * @param k8sRaw The raw kubernetes information
     * @return builder
     */
    inline def k8sRaw(args: Endofunction[com.pulumi.azurenative.azurearcdata.inputs.SqlManagedInstanceK8sRawArgs.Builder]):
        com.pulumi.azurenative.azurearcdata.inputs.SqlManagedInstancePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurearcdata.inputs.SqlManagedInstanceK8sRawArgs.builder
      builder.k8sRaw(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurearcdata.inputs.SqlServerAvailabilityGroupResourcePropertiesArgs.Builder)
    /**
     * @param databases A list of Availability Group Database Replicas.
     * @return builder
     */
    inline def databases(args: Endofunction[com.pulumi.azurenative.azurearcdata.inputs.SqlServerAvailabilityGroupResourcePropertiesDatabasesArgs.Builder]):
        com.pulumi.azurenative.azurearcdata.inputs.SqlServerAvailabilityGroupResourcePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurearcdata.inputs.SqlServerAvailabilityGroupResourcePropertiesDatabasesArgs.builder
      builder.databases(args(argsBuilder).build)

    /**
     * @param info Availability Group Info
     * @return builder
     */
    inline def info(args: Endofunction[com.pulumi.azurenative.azurearcdata.inputs.AvailabilityGroupInfoArgs.Builder]):
        com.pulumi.azurenative.azurearcdata.inputs.SqlServerAvailabilityGroupResourcePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurearcdata.inputs.AvailabilityGroupInfoArgs.builder
      builder.info(args(argsBuilder).build)

    /**
     * @param replicas A list of Availability Group Replicas.
     * @return builder
     */
    inline def replicas(args: Endofunction[com.pulumi.azurenative.azurearcdata.inputs.SqlServerAvailabilityGroupResourcePropertiesReplicasArgs.Builder]):
        com.pulumi.azurenative.azurearcdata.inputs.SqlServerAvailabilityGroupResourcePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurearcdata.inputs.SqlServerAvailabilityGroupResourcePropertiesReplicasArgs.builder
      builder.replicas(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurearcdata.inputs.SqlServerAvailabilityGroupResourcePropertiesDatabasesArgs.Builder)
    /**
     * @param value Array of Availability Group Database Replicas.
     * @return builder
     */
    inline def value(args: Endofunction[com.pulumi.azurenative.azurearcdata.inputs.SqlAvailabilityGroupDatabaseReplicaResourcePropertiesArgs.Builder]*):
        com.pulumi.azurenative.azurearcdata.inputs.SqlServerAvailabilityGroupResourcePropertiesDatabasesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.azurearcdata.inputs.SqlAvailabilityGroupDatabaseReplicaResourcePropertiesArgs.builder
      builder.value(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.azurearcdata.inputs.SqlServerAvailabilityGroupResourcePropertiesReplicasArgs.Builder)
    /**
     * @param value Array of Availability Group Replicas.
     * @return builder
     */
    inline def value(args: Endofunction[com.pulumi.azurenative.azurearcdata.inputs.SqlAvailabilityGroupReplicaResourcePropertiesArgs.Builder]*):
        com.pulumi.azurenative.azurearcdata.inputs.SqlServerAvailabilityGroupResourcePropertiesReplicasArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.azurearcdata.inputs.SqlAvailabilityGroupReplicaResourcePropertiesArgs.builder
      builder.value(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.azurearcdata.inputs.SqlServerDatabaseResourcePropertiesArgs.Builder)
    inline def backupInformation(args: Endofunction[com.pulumi.azurenative.azurearcdata.inputs.SqlServerDatabaseResourcePropertiesBackupInformationArgs.Builder]):
        com.pulumi.azurenative.azurearcdata.inputs.SqlServerDatabaseResourcePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurearcdata.inputs.SqlServerDatabaseResourcePropertiesBackupInformationArgs.builder
      builder.backupInformation(args(argsBuilder).build)

    /**
     * @param backupPolicy The backup profile for the SQL server.
     * @return builder
     */
    inline def backupPolicy(args: Endofunction[com.pulumi.azurenative.azurearcdata.inputs.BackupPolicyArgs.Builder]):
        com.pulumi.azurenative.azurearcdata.inputs.SqlServerDatabaseResourcePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurearcdata.inputs.BackupPolicyArgs.builder
      builder.backupPolicy(args(argsBuilder).build)

    /**
     * @param databaseOptions List of features that are enabled for the database
     * @return builder
     */
    inline def databaseOptions(args: Endofunction[com.pulumi.azurenative.azurearcdata.inputs.SqlServerDatabaseResourcePropertiesDatabaseOptionsArgs.Builder]):
        com.pulumi.azurenative.azurearcdata.inputs.SqlServerDatabaseResourcePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurearcdata.inputs.SqlServerDatabaseResourcePropertiesDatabaseOptionsArgs.builder
      builder.databaseOptions(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azurearcdata.inputs.SqlServerInstancePropertiesArgs.Builder)
    /**
     * @param authentication Authentication related configuration for the SQL Server Instance.
     * @return builder
     */
    inline def authentication(args: Endofunction[com.pulumi.azurenative.azurearcdata.inputs.AuthenticationArgs.Builder]):
        com.pulumi.azurenative.azurearcdata.inputs.SqlServerInstancePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurearcdata.inputs.AuthenticationArgs.builder
      builder.authentication(args(argsBuilder).build)

    /**
     * @param backupPolicy The backup profile for the SQL server.
     * @return builder
     */
    inline def backupPolicy(args: Endofunction[com.pulumi.azurenative.azurearcdata.inputs.BackupPolicyArgs.Builder]):
        com.pulumi.azurenative.azurearcdata.inputs.SqlServerInstancePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurearcdata.inputs.BackupPolicyArgs.builder
      builder.backupPolicy(args(argsBuilder).build)

    /**
     * @param clientConnection Client connection related configuration.
     * @return builder
     */
    inline def clientConnection(args: Endofunction[com.pulumi.azurenative.azurearcdata.inputs.ClientConnectionArgs.Builder]):
        com.pulumi.azurenative.azurearcdata.inputs.SqlServerInstancePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurearcdata.inputs.ClientConnectionArgs.builder
      builder.clientConnection(args(argsBuilder).build)

    /**
     * @param migration Migration related configuration.
     * @return builder
     */
    inline def migration(args: Endofunction[com.pulumi.azurenative.azurearcdata.inputs.MigrationArgs.Builder]):
        com.pulumi.azurenative.azurearcdata.inputs.SqlServerInstancePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurearcdata.inputs.MigrationArgs.builder
      builder.migration(args(argsBuilder).build)

    /**
     * @param monitoring The monitoring configuration.
     * @return builder
     */
    inline def monitoring(args: Endofunction[com.pulumi.azurenative.azurearcdata.inputs.MonitoringArgs.Builder]):
        com.pulumi.azurenative.azurearcdata.inputs.SqlServerInstancePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azurearcdata.inputs.MonitoringArgs.builder
      builder.monitoring(args(argsBuilder).build)
