package org.ukiba.ko_pulumi
package aws

object continuum_ext:
  extension (builder: com.pulumi.aws.continuum.CollectorArgs.Builder)
    /**
     * @param kubernetesClusterRole IAM role configuration that Continuum uses to read Kubernetes cluster context. See `kubernetesClusterRole` below.
     * @return builder
     */
    inline def kubernetesClusterRole(args: Endofunction[com.pulumi.aws.continuum.inputs.CollectorKubernetesClusterRoleArgs.Builder]):
        com.pulumi.aws.continuum.CollectorArgs.Builder =
      val argsBuilder = com.pulumi.aws.continuum.inputs.CollectorKubernetesClusterRoleArgs.builder
      builder.kubernetesClusterRole(args(argsBuilder).build)

    inline def timeouts(args: Endofunction[com.pulumi.aws.continuum.inputs.CollectorTimeoutsArgs.Builder]):
        com.pulumi.aws.continuum.CollectorArgs.Builder =
      val argsBuilder = com.pulumi.aws.continuum.inputs.CollectorTimeoutsArgs.builder
      builder.timeouts(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.continuum.IntegrationArgs.Builder)
    /**
     * @param providerConfiguration Code source configuration. See `providerConfiguration` below.
     * 
     * The following arguments are optional:
     * @return builder
     */
    inline def providerConfiguration(args: Endofunction[com.pulumi.aws.continuum.inputs.IntegrationProviderConfigurationArgs.Builder]):
        com.pulumi.aws.continuum.IntegrationArgs.Builder =
      val argsBuilder = com.pulumi.aws.continuum.inputs.IntegrationProviderConfigurationArgs.builder
      builder.providerConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.continuum.inputs.CollectorState.Builder)
    /**
     * @param kubernetesClusterRole IAM role configuration that Continuum uses to read Kubernetes cluster context. See `kubernetesClusterRole` below.
     * @return builder
     */
    inline def kubernetesClusterRole(args: Endofunction[com.pulumi.aws.continuum.inputs.CollectorKubernetesClusterRoleArgs.Builder]):
        com.pulumi.aws.continuum.inputs.CollectorState.Builder =
      val argsBuilder = com.pulumi.aws.continuum.inputs.CollectorKubernetesClusterRoleArgs.builder
      builder.kubernetesClusterRole(args(argsBuilder).build)

    inline def timeouts(args: Endofunction[com.pulumi.aws.continuum.inputs.CollectorTimeoutsArgs.Builder]):
        com.pulumi.aws.continuum.inputs.CollectorState.Builder =
      val argsBuilder = com.pulumi.aws.continuum.inputs.CollectorTimeoutsArgs.builder
      builder.timeouts(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.continuum.inputs.IntegrationProviderConfigurationArgs.Builder)
    /**
     * @param github GitHub configuration. See `github` below.
     * @return builder
     */
    inline def github(args: Endofunction[com.pulumi.aws.continuum.inputs.IntegrationProviderConfigurationGithubArgs.Builder]):
        com.pulumi.aws.continuum.inputs.IntegrationProviderConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.aws.continuum.inputs.IntegrationProviderConfigurationGithubArgs.builder
      builder.github(args(argsBuilder).build)

    /**
     * @param gitlab GitLab configuration. See `gitlab` below.
     * @return builder
     */
    inline def gitlab(args: Endofunction[com.pulumi.aws.continuum.inputs.IntegrationProviderConfigurationGitlabArgs.Builder]):
        com.pulumi.aws.continuum.inputs.IntegrationProviderConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.aws.continuum.inputs.IntegrationProviderConfigurationGitlabArgs.builder
      builder.gitlab(args(argsBuilder).build)

    /**
     * @param s3 Amazon S3 configuration. See `s3` below.
     * @return builder
     */
    inline def s3(args: Endofunction[com.pulumi.aws.continuum.inputs.IntegrationProviderConfigurationS3Args.Builder]):
        com.pulumi.aws.continuum.inputs.IntegrationProviderConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.aws.continuum.inputs.IntegrationProviderConfigurationS3Args.builder
      builder.s3(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.continuum.inputs.IntegrationProviderConfigurationGithubArgs.Builder)
    /**
     * @param authorization OAuth authorization used to create the integration. See `authorization` below.
     * @return builder
     */
    inline def authorization(args: Endofunction[com.pulumi.aws.continuum.inputs.IntegrationProviderConfigurationGithubAuthorizationArgs.Builder]):
        com.pulumi.aws.continuum.inputs.IntegrationProviderConfigurationGithubArgs.Builder =
      val argsBuilder = com.pulumi.aws.continuum.inputs.IntegrationProviderConfigurationGithubAuthorizationArgs.builder
      builder.authorization(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.continuum.inputs.IntegrationState.Builder)
    /**
     * @param providerConfiguration Code source configuration. See `providerConfiguration` below.
     * 
     * The following arguments are optional:
     * @return builder
     */
    inline def providerConfiguration(args: Endofunction[com.pulumi.aws.continuum.inputs.IntegrationProviderConfigurationArgs.Builder]):
        com.pulumi.aws.continuum.inputs.IntegrationState.Builder =
      val argsBuilder = com.pulumi.aws.continuum.inputs.IntegrationProviderConfigurationArgs.builder
      builder.providerConfiguration(args(argsBuilder).build)
