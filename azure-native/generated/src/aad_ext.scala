package org.ukiba.ko_pulumi
package azurenative

object aad_ext:
  extension (builder: com.pulumi.azurenative.aad.DomainServiceArgs.Builder)
    /**
     * @param configDiagnostics Configuration diagnostics data containing latest execution from client.
     * @return builder
     */
    inline def configDiagnostics(args: Endofunction[com.pulumi.azurenative.aad.inputs.ConfigDiagnosticsArgs.Builder]):
        com.pulumi.azurenative.aad.DomainServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.aad.inputs.ConfigDiagnosticsArgs.builder
      builder.configDiagnostics(args(argsBuilder).build)

    /**
     * @param domainSecuritySettings DomainSecurity Settings
     * @return builder
     */
    inline def domainSecuritySettings(args: Endofunction[com.pulumi.azurenative.aad.inputs.DomainSecuritySettingsArgs.Builder]):
        com.pulumi.azurenative.aad.DomainServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.aad.inputs.DomainSecuritySettingsArgs.builder
      builder.domainSecuritySettings(args(argsBuilder).build)

    /**
     * @param ldapsSettings Secure LDAP Settings
     * @return builder
     */
    inline def ldapsSettings(args: Endofunction[com.pulumi.azurenative.aad.inputs.LdapsSettingsArgs.Builder]):
        com.pulumi.azurenative.aad.DomainServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.aad.inputs.LdapsSettingsArgs.builder
      builder.ldapsSettings(args(argsBuilder).build)

    /**
     * @param notificationSettings Notification Settings
     * @return builder
     */
    inline def notificationSettings(args: Endofunction[com.pulumi.azurenative.aad.inputs.NotificationSettingsArgs.Builder]):
        com.pulumi.azurenative.aad.DomainServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.aad.inputs.NotificationSettingsArgs.builder
      builder.notificationSettings(args(argsBuilder).build)

    /**
     * @param replicaSets List of ReplicaSets
     * @return builder
     */
    inline def replicaSets(args: Endofunction[com.pulumi.azurenative.aad.inputs.ReplicaSetArgs.Builder]*):
        com.pulumi.azurenative.aad.DomainServiceArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.aad.inputs.ReplicaSetArgs.builder
      builder.replicaSets(args.map(_(argsBuilder).build)*)

    /**
     * @param resourceForestSettings Resource Forest Settings
     * @return builder
     */
    inline def resourceForestSettings(args: Endofunction[com.pulumi.azurenative.aad.inputs.ResourceForestSettingsArgs.Builder]):
        com.pulumi.azurenative.aad.DomainServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.aad.inputs.ResourceForestSettingsArgs.builder
      builder.resourceForestSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.aad.inputs.ConfigDiagnosticsArgs.Builder)
    /**
     * @param validatorResults List of Configuration Diagnostics validator results.
     * @return builder
     */
    inline def validatorResults(args: Endofunction[com.pulumi.azurenative.aad.inputs.ConfigDiagnosticsValidatorResultArgs.Builder]*):
        com.pulumi.azurenative.aad.inputs.ConfigDiagnosticsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.aad.inputs.ConfigDiagnosticsValidatorResultArgs.builder
      builder.validatorResults(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.aad.inputs.ConfigDiagnosticsValidatorResultArgs.Builder)
    /**
     * @param issues List of resource config validation issues.
     * @return builder
     */
    inline def issues(args: Endofunction[com.pulumi.azurenative.aad.inputs.ConfigDiagnosticsValidatorResultIssueArgs.Builder]*):
        com.pulumi.azurenative.aad.inputs.ConfigDiagnosticsValidatorResultArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.aad.inputs.ConfigDiagnosticsValidatorResultIssueArgs.builder
      builder.issues(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.aad.inputs.ResourceForestSettingsArgs.Builder)
    /**
     * @param settings List of settings for Resource Forest
     * @return builder
     */
    inline def settings(args: Endofunction[com.pulumi.azurenative.aad.inputs.ForestTrustArgs.Builder]*):
        com.pulumi.azurenative.aad.inputs.ResourceForestSettingsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.aad.inputs.ForestTrustArgs.builder
      builder.settings(args.map(_(argsBuilder).build)*)
