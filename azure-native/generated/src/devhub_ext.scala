package org.ukiba.ko_pulumi
package azurenative

object devhub_ext:
  extension (builder: com.pulumi.azurenative.devhub.IacProfileArgs.Builder)
    inline def stages(args: Endofunction[com.pulumi.azurenative.devhub.inputs.StagePropertiesArgs.Builder]*):
        com.pulumi.azurenative.devhub.IacProfileArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.devhub.inputs.StagePropertiesArgs.builder
      builder.stages(args.map(_(argsBuilder).build)*)

    inline def templates(args: Endofunction[com.pulumi.azurenative.devhub.inputs.IacTemplatePropertiesArgs.Builder]*):
        com.pulumi.azurenative.devhub.IacProfileArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.devhub.inputs.IacTemplatePropertiesArgs.builder
      builder.templates(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.devhub.WorkflowArgs.Builder)
    /**
     * @param githubWorkflowProfile Profile of a github workflow.
     * @return builder
     */
    inline def githubWorkflowProfile(args: Endofunction[com.pulumi.azurenative.devhub.inputs.GitHubWorkflowProfileArgs.Builder]):
        com.pulumi.azurenative.devhub.WorkflowArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.devhub.inputs.GitHubWorkflowProfileArgs.builder
      builder.githubWorkflowProfile(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.devhub.inputs.GitHubWorkflowProfileArgs.Builder)
    /**
     * @param acr Information on the azure container registry
     * @return builder
     */
    inline def acr(args: Endofunction[com.pulumi.azurenative.devhub.inputs.ACRArgs.Builder]):
        com.pulumi.azurenative.devhub.inputs.GitHubWorkflowProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.devhub.inputs.ACRArgs.builder
      builder.acr(args(argsBuilder).build)

    inline def deploymentProperties(args: Endofunction[com.pulumi.azurenative.devhub.inputs.DeploymentPropertiesArgs.Builder]):
        com.pulumi.azurenative.devhub.inputs.GitHubWorkflowProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.devhub.inputs.DeploymentPropertiesArgs.builder
      builder.deploymentProperties(args(argsBuilder).build)

    inline def lastWorkflowRun(args: Endofunction[com.pulumi.azurenative.devhub.inputs.WorkflowRunArgs.Builder]):
        com.pulumi.azurenative.devhub.inputs.GitHubWorkflowProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.devhub.inputs.WorkflowRunArgs.builder
      builder.lastWorkflowRun(args(argsBuilder).build)

    /**
     * @param oidcCredentials The fields needed for OIDC with GitHub.
     * @return builder
     */
    inline def oidcCredentials(args: Endofunction[com.pulumi.azurenative.devhub.inputs.GitHubWorkflowProfileOidcCredentialsArgs.Builder]):
        com.pulumi.azurenative.devhub.inputs.GitHubWorkflowProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.devhub.inputs.GitHubWorkflowProfileOidcCredentialsArgs.builder
      builder.oidcCredentials(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.devhub.inputs.IacTemplatePropertiesArgs.Builder)
    inline def templateDetails(args: Endofunction[com.pulumi.azurenative.devhub.inputs.IacTemplateDetailsArgs.Builder]*):
        com.pulumi.azurenative.devhub.inputs.IacTemplatePropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.devhub.inputs.IacTemplateDetailsArgs.builder
      builder.templateDetails(args.map(_(argsBuilder).build)*)
