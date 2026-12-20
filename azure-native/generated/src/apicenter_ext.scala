package org.ukiba.ko_pulumi
package azurenative

object apicenter_ext:
  extension (builder: com.pulumi.azurenative.apicenter.ApiArgs.Builder)
    /**
     * @param contacts The set of contacts
     * @return builder
     */
    inline def contacts(args: Endofunction[com.pulumi.azurenative.apicenter.inputs.ContactArgs.Builder]*):
        com.pulumi.azurenative.apicenter.ApiArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.apicenter.inputs.ContactArgs.builder
      builder.contacts(args.map(_(argsBuilder).build)*)

    /**
     * @param externalDocumentation The set of external documentation
     * @return builder
     */
    inline def externalDocumentation(args: Endofunction[com.pulumi.azurenative.apicenter.inputs.ExternalDocumentationArgs.Builder]*):
        com.pulumi.azurenative.apicenter.ApiArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.apicenter.inputs.ExternalDocumentationArgs.builder
      builder.externalDocumentation(args.map(_(argsBuilder).build)*)

    /**
     * @param license The license information for the API.
     * @return builder
     */
    inline def license(args: Endofunction[com.pulumi.azurenative.apicenter.inputs.LicenseArgs.Builder]):
        com.pulumi.azurenative.apicenter.ApiArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.apicenter.inputs.LicenseArgs.builder
      builder.license(args(argsBuilder).build)

    /**
     * @param termsOfService Terms of service for the API.
     * @return builder
     */
    inline def termsOfService(args: Endofunction[com.pulumi.azurenative.apicenter.inputs.TermsOfServiceArgs.Builder]):
        com.pulumi.azurenative.apicenter.ApiArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.apicenter.inputs.TermsOfServiceArgs.builder
      builder.termsOfService(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.apicenter.ApiSourceArgs.Builder)
    /**
     * @param azureApiManagementSource API source configuration for Azure API Management.
     * @return builder
     */
    inline def azureApiManagementSource(args: Endofunction[com.pulumi.azurenative.apicenter.inputs.AzureApiManagementSourceArgs.Builder]):
        com.pulumi.azurenative.apicenter.ApiSourceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.apicenter.inputs.AzureApiManagementSourceArgs.builder
      builder.azureApiManagementSource(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.apicenter.DeploymentArgs.Builder)
    /**
     * @param server The deployment server
     * @return builder
     */
    inline def server(args: Endofunction[com.pulumi.azurenative.apicenter.inputs.DeploymentServerArgs.Builder]):
        com.pulumi.azurenative.apicenter.DeploymentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.apicenter.inputs.DeploymentServerArgs.builder
      builder.server(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.apicenter.EnvironmentArgs.Builder)
    /**
     * @param onboarding Environment onboarding information
     * @return builder
     */
    inline def onboarding(args: Endofunction[com.pulumi.azurenative.apicenter.inputs.OnboardingArgs.Builder]):
        com.pulumi.azurenative.apicenter.EnvironmentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.apicenter.inputs.OnboardingArgs.builder
      builder.onboarding(args(argsBuilder).build)

    /**
     * @param server Server information of the environment.
     * @return builder
     */
    inline def server(args: Endofunction[com.pulumi.azurenative.apicenter.inputs.EnvironmentServerArgs.Builder]):
        com.pulumi.azurenative.apicenter.EnvironmentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.apicenter.inputs.EnvironmentServerArgs.builder
      builder.server(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.apicenter.MetadataSchemaArgs.Builder)
    /**
     * @param assignedTo The assignees
     * @return builder
     */
    inline def assignedTo(args: Endofunction[com.pulumi.azurenative.apicenter.inputs.MetadataAssignmentArgs.Builder]*):
        com.pulumi.azurenative.apicenter.MetadataSchemaArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.apicenter.inputs.MetadataAssignmentArgs.builder
      builder.assignedTo(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.apicenter.ServiceArgs.Builder)
    /**
     * @param identity The managed service identities assigned to this resource.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.apicenter.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.apicenter.ServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.apicenter.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)
