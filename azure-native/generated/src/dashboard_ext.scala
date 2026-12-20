package org.ukiba.ko_pulumi
package azurenative

object dashboard_ext:
  extension (builder: com.pulumi.azurenative.dashboard.DashboardDefinitionArgs.Builder)
    /**
     * @param properties Properties specific to the dashboard definition resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.dashboard.inputs.DashboardDefinitionPropertiesArgs.Builder]):
        com.pulumi.azurenative.dashboard.DashboardDefinitionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dashboard.inputs.DashboardDefinitionPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.dashboard.GrafanaArgs.Builder)
    /**
     * @param identity The managed identity of the grafana resource.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.dashboard.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.dashboard.GrafanaArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dashboard.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param properties Properties specific to the grafana resource.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.dashboard.inputs.ManagedGrafanaPropertiesArgs.Builder]):
        com.pulumi.azurenative.dashboard.GrafanaArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dashboard.inputs.ManagedGrafanaPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

    /**
     * @param sku The Sku of the grafana resource.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.dashboard.inputs.ResourceSkuArgs.Builder]):
        com.pulumi.azurenative.dashboard.GrafanaArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dashboard.inputs.ResourceSkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.dashboard.IntegrationFabricArgs.Builder)
    inline def properties(args: Endofunction[com.pulumi.azurenative.dashboard.inputs.IntegrationFabricPropertiesArgs.Builder]):
        com.pulumi.azurenative.dashboard.IntegrationFabricArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dashboard.inputs.IntegrationFabricPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.dashboard.PrivateEndpointConnectionArgs.Builder)
    /**
     * @param privateLinkServiceConnectionState A collection of information about the state of the connection between service consumer and provider.
     * @return builder
     */
    inline def privateLinkServiceConnectionState(args: Endofunction[com.pulumi.azurenative.dashboard.inputs.PrivateLinkServiceConnectionStateArgs.Builder]):
        com.pulumi.azurenative.dashboard.PrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dashboard.inputs.PrivateLinkServiceConnectionStateArgs.builder
      builder.privateLinkServiceConnectionState(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.dashboard.inputs.GrafanaConfigurationsArgs.Builder)
    /**
     * @param security Grafana security settings
     * @return builder
     */
    inline def security(args: Endofunction[com.pulumi.azurenative.dashboard.inputs.SecurityArgs.Builder]):
        com.pulumi.azurenative.dashboard.inputs.GrafanaConfigurationsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dashboard.inputs.SecurityArgs.builder
      builder.security(args(argsBuilder).build)

    /**
     * @param smtp Email server settings.
     * https://grafana.com/docs/grafana/v9.0/setup-grafana/configure-grafana/#smtp
     * @return builder
     */
    inline def smtp(args: Endofunction[com.pulumi.azurenative.dashboard.inputs.SmtpArgs.Builder]):
        com.pulumi.azurenative.dashboard.inputs.GrafanaConfigurationsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dashboard.inputs.SmtpArgs.builder
      builder.smtp(args(argsBuilder).build)

    /**
     * @param snapshots Grafana Snapshots settings
     * @return builder
     */
    inline def snapshots(args: Endofunction[com.pulumi.azurenative.dashboard.inputs.SnapshotsArgs.Builder]):
        com.pulumi.azurenative.dashboard.inputs.GrafanaConfigurationsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dashboard.inputs.SnapshotsArgs.builder
      builder.snapshots(args(argsBuilder).build)

    /**
     * @param users Grafana users settings
     * @return builder
     */
    inline def users(args: Endofunction[com.pulumi.azurenative.dashboard.inputs.UsersArgs.Builder]):
        com.pulumi.azurenative.dashboard.inputs.GrafanaConfigurationsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dashboard.inputs.UsersArgs.builder
      builder.users(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.dashboard.inputs.GrafanaIntegrationsArgs.Builder)
    inline def azureMonitorWorkspaceIntegrations(args: Endofunction[com.pulumi.azurenative.dashboard.inputs.AzureMonitorWorkspaceIntegrationArgs.Builder]*):
        com.pulumi.azurenative.dashboard.inputs.GrafanaIntegrationsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.dashboard.inputs.AzureMonitorWorkspaceIntegrationArgs.builder
      builder.azureMonitorWorkspaceIntegrations(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.dashboard.inputs.ManagedGrafanaPropertiesArgs.Builder)
    /**
     * @param enterpriseConfigurations Enterprise settings of a Grafana instance
     * @return builder
     */
    inline def enterpriseConfigurations(args: Endofunction[com.pulumi.azurenative.dashboard.inputs.EnterpriseConfigurationsArgs.Builder]):
        com.pulumi.azurenative.dashboard.inputs.ManagedGrafanaPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dashboard.inputs.EnterpriseConfigurationsArgs.builder
      builder.enterpriseConfigurations(args(argsBuilder).build)

    /**
     * @param grafanaConfigurations Server configurations of a Grafana instance
     * @return builder
     */
    inline def grafanaConfigurations(args: Endofunction[com.pulumi.azurenative.dashboard.inputs.GrafanaConfigurationsArgs.Builder]):
        com.pulumi.azurenative.dashboard.inputs.ManagedGrafanaPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dashboard.inputs.GrafanaConfigurationsArgs.builder
      builder.grafanaConfigurations(args(argsBuilder).build)

    /**
     * @param grafanaIntegrations GrafanaIntegrations is a bundled observability experience (e.g. pre-configured data source, tailored Grafana dashboards, alerting defaults) for common monitoring scenarios.
     * @return builder
     */
    inline def grafanaIntegrations(args: Endofunction[com.pulumi.azurenative.dashboard.inputs.GrafanaIntegrationsArgs.Builder]):
        com.pulumi.azurenative.dashboard.inputs.ManagedGrafanaPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.dashboard.inputs.GrafanaIntegrationsArgs.builder
      builder.grafanaIntegrations(args(argsBuilder).build)
