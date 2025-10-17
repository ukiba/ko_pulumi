package org.ukiba.ko_pulumi
package gcp

object designcenter_ext:
  extension (builder: com.pulumi.gcp.designcenter.ApplicationArgs.Builder)
    /**
     * @param appParameters A list of parameters to attach to the deployment source object, which is
     * a catalog entry or an application template snapshot. When unset, the API
     * fills these in from the application template.
     * Structure is documented below.
     * @return builder
     */
    inline def appParameters(args: Endofunction[com.pulumi.gcp.designcenter.inputs.ApplicationAppParameterArgs.Builder]*):
        com.pulumi.gcp.designcenter.ApplicationArgs.Builder =
      def argsBuilder = com.pulumi.gcp.designcenter.inputs.ApplicationAppParameterArgs.builder
      builder.appParameters(args.map(_(argsBuilder).build)*)

    /**
     * @param attributes Attributes of the App Hub application.
     * Structure is documented below.
     * @return builder
     */
    inline def attributes(args: Endofunction[com.pulumi.gcp.designcenter.inputs.ApplicationAttributesArgs.Builder]):
        com.pulumi.gcp.designcenter.ApplicationArgs.Builder =
      val argsBuilder = com.pulumi.gcp.designcenter.inputs.ApplicationAttributesArgs.builder
      builder.attributes(args(argsBuilder).build)

    /**
     * @param componentParameters A list of component parameters to associate with the application. When
     * unset, the API fills these in from the application template.
     * Structure is documented below.
     * @return builder
     */
    inline def componentParameters(args: Endofunction[com.pulumi.gcp.designcenter.inputs.ApplicationComponentParameterArgs.Builder]*):
        com.pulumi.gcp.designcenter.ApplicationArgs.Builder =
      def argsBuilder = com.pulumi.gcp.designcenter.inputs.ApplicationComponentParameterArgs.builder
      builder.componentParameters(args.map(_(argsBuilder).build)*)

    /**
     * @param compositeApplicationParameters Parameters that are required for composite applications.
     * Structure is documented below.
     * @return builder
     */
    inline def compositeApplicationParameters(args: Endofunction[com.pulumi.gcp.designcenter.inputs.ApplicationCompositeApplicationParametersArgs.Builder]):
        com.pulumi.gcp.designcenter.ApplicationArgs.Builder =
      val argsBuilder = com.pulumi.gcp.designcenter.inputs.ApplicationCompositeApplicationParametersArgs.builder
      builder.compositeApplicationParameters(args(argsBuilder).build)

    /**
     * @param connectionConfigs Connection configurations for the application. When the application is
     * created or its source changes, the API sets these from the connections
     * in the application template.
     * Structure is documented below.
     * @return builder
     */
    inline def connectionConfigs(args: Endofunction[com.pulumi.gcp.designcenter.inputs.ApplicationConnectionConfigArgs.Builder]*):
        com.pulumi.gcp.designcenter.ApplicationArgs.Builder =
      def argsBuilder = com.pulumi.gcp.designcenter.inputs.ApplicationConnectionConfigArgs.builder
      builder.connectionConfigs(args.map(_(argsBuilder).build)*)

    /**
     * @param deploymentTarget The deployment target of the application.
     * Structure is documented below.
     * @return builder
     */
    inline def deploymentTarget(args: Endofunction[com.pulumi.gcp.designcenter.inputs.ApplicationDeploymentTargetArgs.Builder]):
        com.pulumi.gcp.designcenter.ApplicationArgs.Builder =
      val argsBuilder = com.pulumi.gcp.designcenter.inputs.ApplicationDeploymentTargetArgs.builder
      builder.deploymentTarget(args(argsBuilder).build)

    /**
     * @param rolesApisConfigs Project-specific configurations required to deploy the application,
     * including IAM roles and APIs. When unset, the API fills in the roles and
     * APIs that the deployment needs.
     * Structure is documented below.
     * @return builder
     */
    inline def rolesApisConfigs(args: Endofunction[com.pulumi.gcp.designcenter.inputs.ApplicationRolesApisConfigArgs.Builder]*):
        com.pulumi.gcp.designcenter.ApplicationArgs.Builder =
      def argsBuilder = com.pulumi.gcp.designcenter.inputs.ApplicationRolesApisConfigArgs.builder
      builder.rolesApisConfigs(args.map(_(argsBuilder).build)*)

    /**
     * @param scope AppHub Scope for the application.
     * Structure is documented below.
     * @return builder
     */
    inline def scope(args: Endofunction[com.pulumi.gcp.designcenter.inputs.ApplicationScopeArgs.Builder]):
        com.pulumi.gcp.designcenter.ApplicationArgs.Builder =
      val argsBuilder = com.pulumi.gcp.designcenter.inputs.ApplicationScopeArgs.builder
      builder.scope(args(argsBuilder).build)

    /**
     * @param source DeploymentSource for the application.
     * Structure is documented below.
     * @return builder
     */
    inline def source(args: Endofunction[com.pulumi.gcp.designcenter.inputs.ApplicationSourceArgs.Builder]):
        com.pulumi.gcp.designcenter.ApplicationArgs.Builder =
      val argsBuilder = com.pulumi.gcp.designcenter.inputs.ApplicationSourceArgs.builder
      builder.source(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.designcenter.SpaceIamBindingArgs.Builder)
    inline def condition(args: Endofunction[com.pulumi.gcp.designcenter.inputs.SpaceIamBindingConditionArgs.Builder]):
        com.pulumi.gcp.designcenter.SpaceIamBindingArgs.Builder =
      val argsBuilder = com.pulumi.gcp.designcenter.inputs.SpaceIamBindingConditionArgs.builder
      builder.condition(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.designcenter.SpaceIamMemberArgs.Builder)
    inline def condition(args: Endofunction[com.pulumi.gcp.designcenter.inputs.SpaceIamMemberConditionArgs.Builder]):
        com.pulumi.gcp.designcenter.SpaceIamMemberArgs.Builder =
      val argsBuilder = com.pulumi.gcp.designcenter.inputs.SpaceIamMemberConditionArgs.builder
      builder.condition(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.designcenter.inputs.ApplicationAttributesArgs.Builder)
    /**
     * @param businessOwners Business team that ensures user needs are met and value is delivered.
     * Structure is documented below.
     * @return builder
     */
    inline def businessOwners(args: Endofunction[com.pulumi.gcp.designcenter.inputs.ApplicationAttributesBusinessOwnerArgs.Builder]*):
        com.pulumi.gcp.designcenter.inputs.ApplicationAttributesArgs.Builder =
      def argsBuilder = com.pulumi.gcp.designcenter.inputs.ApplicationAttributesBusinessOwnerArgs.builder
      builder.businessOwners(args.map(_(argsBuilder).build)*)

    /**
     * @param criticality Criticality of the application.
     * Structure is documented below.
     * @return builder
     */
    inline def criticality(args: Endofunction[com.pulumi.gcp.designcenter.inputs.ApplicationAttributesCriticalityArgs.Builder]):
        com.pulumi.gcp.designcenter.inputs.ApplicationAttributesArgs.Builder =
      val argsBuilder = com.pulumi.gcp.designcenter.inputs.ApplicationAttributesCriticalityArgs.builder
      builder.criticality(args(argsBuilder).build)

    /**
     * @param developerOwners Developer team that owns development and coding.
     * Structure is documented below.
     * @return builder
     */
    inline def developerOwners(args: Endofunction[com.pulumi.gcp.designcenter.inputs.ApplicationAttributesDeveloperOwnerArgs.Builder]*):
        com.pulumi.gcp.designcenter.inputs.ApplicationAttributesArgs.Builder =
      def argsBuilder = com.pulumi.gcp.designcenter.inputs.ApplicationAttributesDeveloperOwnerArgs.builder
      builder.developerOwners(args.map(_(argsBuilder).build)*)

    /**
     * @param environment Environment of the application.
     * Structure is documented below.
     * @return builder
     */
    inline def environment(args: Endofunction[com.pulumi.gcp.designcenter.inputs.ApplicationAttributesEnvironmentArgs.Builder]):
        com.pulumi.gcp.designcenter.inputs.ApplicationAttributesArgs.Builder =
      val argsBuilder = com.pulumi.gcp.designcenter.inputs.ApplicationAttributesEnvironmentArgs.builder
      builder.environment(args(argsBuilder).build)

    /**
     * @param operatorOwners Operator team that ensures runtime and operations.
     * Structure is documented below.
     * @return builder
     */
    inline def operatorOwners(args: Endofunction[com.pulumi.gcp.designcenter.inputs.ApplicationAttributesOperatorOwnerArgs.Builder]*):
        com.pulumi.gcp.designcenter.inputs.ApplicationAttributesArgs.Builder =
      def argsBuilder = com.pulumi.gcp.designcenter.inputs.ApplicationAttributesOperatorOwnerArgs.builder
      builder.operatorOwners(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.gcp.designcenter.inputs.ApplicationComponentParameterArgs.Builder)
    /**
     * @param parameters A list of parameters associated with the component.
     * Structure is documented below.
     * @return builder
     */
    inline def parameters(args: Endofunction[com.pulumi.gcp.designcenter.inputs.ApplicationComponentParameterParameterArgs.Builder]*):
        com.pulumi.gcp.designcenter.inputs.ApplicationComponentParameterArgs.Builder =
      def argsBuilder = com.pulumi.gcp.designcenter.inputs.ApplicationComponentParameterParameterArgs.builder
      builder.parameters(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.gcp.designcenter.inputs.ApplicationConnectionConfigArgs.Builder)
    /**
     * @param destinationComponentParameters The parameters of the connection associated with the destination
     * component.
     * Structure is documented below.
     * @return builder
     */
    inline def destinationComponentParameters(args: Endofunction[com.pulumi.gcp.designcenter.inputs.ApplicationConnectionConfigDestinationComponentParameterArgs.Builder]*):
        com.pulumi.gcp.designcenter.inputs.ApplicationConnectionConfigArgs.Builder =
      def argsBuilder = com.pulumi.gcp.designcenter.inputs.ApplicationConnectionConfigDestinationComponentParameterArgs.builder
      builder.destinationComponentParameters(args.map(_(argsBuilder).build)*)

    /**
     * @param sourceComponentParameters The parameters of the connection associated with the source
     * component.
     * Structure is documented below.
     * @return builder
     */
    inline def sourceComponentParameters(args: Endofunction[com.pulumi.gcp.designcenter.inputs.ApplicationConnectionConfigSourceComponentParameterArgs.Builder]*):
        com.pulumi.gcp.designcenter.inputs.ApplicationConnectionConfigArgs.Builder =
      def argsBuilder = com.pulumi.gcp.designcenter.inputs.ApplicationConnectionConfigSourceComponentParameterArgs.builder
      builder.sourceComponentParameters(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.gcp.designcenter.inputs.ApplicationDeploymentMetadataArgs.Builder)
    /**
     * @param componentOutputParameters (Output)
     * The component output parameters of the deployment.
     * Structure is documented below.
     * @return builder
     */
    inline def componentOutputParameters(args: Endofunction[com.pulumi.gcp.designcenter.inputs.ApplicationDeploymentMetadataComponentOutputParameterArgs.Builder]*):
        com.pulumi.gcp.designcenter.inputs.ApplicationDeploymentMetadataArgs.Builder =
      def argsBuilder = com.pulumi.gcp.designcenter.inputs.ApplicationDeploymentMetadataComponentOutputParameterArgs.builder
      builder.componentOutputParameters(args.map(_(argsBuilder).build)*)

    /**
     * @param errors (Output)
     * The error associated with the deployment.
     * Structure is documented below.
     * @return builder
     */
    inline def errors(args: Endofunction[com.pulumi.gcp.designcenter.inputs.ApplicationDeploymentMetadataErrorArgs.Builder]*):
        com.pulumi.gcp.designcenter.inputs.ApplicationDeploymentMetadataArgs.Builder =
      def argsBuilder = com.pulumi.gcp.designcenter.inputs.ApplicationDeploymentMetadataErrorArgs.builder
      builder.errors(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.gcp.designcenter.inputs.ApplicationDeploymentMetadataComponentOutputParameterArgs.Builder)
    /**
     * @param parameters (Output)
     * The output parameters of the component.
     * Structure is documented below.
     * @return builder
     */
    inline def parameters(args: Endofunction[com.pulumi.gcp.designcenter.inputs.ApplicationDeploymentMetadataComponentOutputParameterParameterArgs.Builder]*):
        com.pulumi.gcp.designcenter.inputs.ApplicationDeploymentMetadataComponentOutputParameterArgs.Builder =
      def argsBuilder = com.pulumi.gcp.designcenter.inputs.ApplicationDeploymentMetadataComponentOutputParameterParameterArgs.builder
      builder.parameters(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.gcp.designcenter.inputs.ApplicationDeploymentTargetArgs.Builder)
    /**
     * @param gkeDeploymentTarget The GKE deployment target.
     * Structure is documented below.
     * @return builder
     */
    inline def gkeDeploymentTarget(args: Endofunction[com.pulumi.gcp.designcenter.inputs.ApplicationDeploymentTargetGkeDeploymentTargetArgs.Builder]):
        com.pulumi.gcp.designcenter.inputs.ApplicationDeploymentTargetArgs.Builder =
      val argsBuilder = com.pulumi.gcp.designcenter.inputs.ApplicationDeploymentTargetGkeDeploymentTargetArgs.builder
      builder.gkeDeploymentTarget(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.designcenter.inputs.ApplicationRolesApisConfigArgs.Builder)
    /**
     * @param apis APIs that must be enabled in this project before the application is
     * deployed, in the form of `*.googleapis.com`.
     * Structure is documented below.
     * @return builder
     */
    inline def apis(args: Endofunction[com.pulumi.gcp.designcenter.inputs.ApplicationRolesApisConfigApiArgs.Builder]*):
        com.pulumi.gcp.designcenter.inputs.ApplicationRolesApisConfigArgs.Builder =
      def argsBuilder = com.pulumi.gcp.designcenter.inputs.ApplicationRolesApisConfigApiArgs.builder
      builder.apis(args.map(_(argsBuilder).build)*)

    /**
     * @param roles IAM roles that the deployment service account needs to deploy the
     * application within this project.
     * Structure is documented below.
     * @return builder
     */
    inline def roles(args: Endofunction[com.pulumi.gcp.designcenter.inputs.ApplicationRolesApisConfigRoleArgs.Builder]*):
        com.pulumi.gcp.designcenter.inputs.ApplicationRolesApisConfigArgs.Builder =
      def argsBuilder = com.pulumi.gcp.designcenter.inputs.ApplicationRolesApisConfigRoleArgs.builder
      builder.roles(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.gcp.designcenter.inputs.ApplicationState.Builder)
    /**
     * @param appParameters A list of parameters to attach to the deployment source object, which is
     * a catalog entry or an application template snapshot. When unset, the API
     * fills these in from the application template.
     * Structure is documented below.
     * @return builder
     */
    inline def appParameters(args: Endofunction[com.pulumi.gcp.designcenter.inputs.ApplicationAppParameterArgs.Builder]*):
        com.pulumi.gcp.designcenter.inputs.ApplicationState.Builder =
      def argsBuilder = com.pulumi.gcp.designcenter.inputs.ApplicationAppParameterArgs.builder
      builder.appParameters(args.map(_(argsBuilder).build)*)

    /**
     * @param attributes Attributes of the App Hub application.
     * Structure is documented below.
     * @return builder
     */
    inline def attributes(args: Endofunction[com.pulumi.gcp.designcenter.inputs.ApplicationAttributesArgs.Builder]):
        com.pulumi.gcp.designcenter.inputs.ApplicationState.Builder =
      val argsBuilder = com.pulumi.gcp.designcenter.inputs.ApplicationAttributesArgs.builder
      builder.attributes(args(argsBuilder).build)

    /**
     * @param componentParameters A list of component parameters to associate with the application. When
     * unset, the API fills these in from the application template.
     * Structure is documented below.
     * @return builder
     */
    inline def componentParameters(args: Endofunction[com.pulumi.gcp.designcenter.inputs.ApplicationComponentParameterArgs.Builder]*):
        com.pulumi.gcp.designcenter.inputs.ApplicationState.Builder =
      def argsBuilder = com.pulumi.gcp.designcenter.inputs.ApplicationComponentParameterArgs.builder
      builder.componentParameters(args.map(_(argsBuilder).build)*)

    /**
     * @param compositeApplicationParameters Parameters that are required for composite applications.
     * Structure is documented below.
     * @return builder
     */
    inline def compositeApplicationParameters(args: Endofunction[com.pulumi.gcp.designcenter.inputs.ApplicationCompositeApplicationParametersArgs.Builder]):
        com.pulumi.gcp.designcenter.inputs.ApplicationState.Builder =
      val argsBuilder = com.pulumi.gcp.designcenter.inputs.ApplicationCompositeApplicationParametersArgs.builder
      builder.compositeApplicationParameters(args(argsBuilder).build)

    /**
     * @param connectionConfigs Connection configurations for the application. When the application is
     * created or its source changes, the API sets these from the connections
     * in the application template.
     * Structure is documented below.
     * @return builder
     */
    inline def connectionConfigs(args: Endofunction[com.pulumi.gcp.designcenter.inputs.ApplicationConnectionConfigArgs.Builder]*):
        com.pulumi.gcp.designcenter.inputs.ApplicationState.Builder =
      def argsBuilder = com.pulumi.gcp.designcenter.inputs.ApplicationConnectionConfigArgs.builder
      builder.connectionConfigs(args.map(_(argsBuilder).build)*)

    /**
     * @param deploymentMetadatas Deployment metadata of the application.
     * Structure is documented below.
     * @return builder
     */
    inline def deploymentMetadatas(args: Endofunction[com.pulumi.gcp.designcenter.inputs.ApplicationDeploymentMetadataArgs.Builder]*):
        com.pulumi.gcp.designcenter.inputs.ApplicationState.Builder =
      def argsBuilder = com.pulumi.gcp.designcenter.inputs.ApplicationDeploymentMetadataArgs.builder
      builder.deploymentMetadatas(args.map(_(argsBuilder).build)*)

    /**
     * @param deploymentTarget The deployment target of the application.
     * Structure is documented below.
     * @return builder
     */
    inline def deploymentTarget(args: Endofunction[com.pulumi.gcp.designcenter.inputs.ApplicationDeploymentTargetArgs.Builder]):
        com.pulumi.gcp.designcenter.inputs.ApplicationState.Builder =
      val argsBuilder = com.pulumi.gcp.designcenter.inputs.ApplicationDeploymentTargetArgs.builder
      builder.deploymentTarget(args(argsBuilder).build)

    /**
     * @param rolesApisConfigs Project-specific configurations required to deploy the application,
     * including IAM roles and APIs. When unset, the API fills in the roles and
     * APIs that the deployment needs.
     * Structure is documented below.
     * @return builder
     */
    inline def rolesApisConfigs(args: Endofunction[com.pulumi.gcp.designcenter.inputs.ApplicationRolesApisConfigArgs.Builder]*):
        com.pulumi.gcp.designcenter.inputs.ApplicationState.Builder =
      def argsBuilder = com.pulumi.gcp.designcenter.inputs.ApplicationRolesApisConfigArgs.builder
      builder.rolesApisConfigs(args.map(_(argsBuilder).build)*)

    /**
     * @param scope AppHub Scope for the application.
     * Structure is documented below.
     * @return builder
     */
    inline def scope(args: Endofunction[com.pulumi.gcp.designcenter.inputs.ApplicationScopeArgs.Builder]):
        com.pulumi.gcp.designcenter.inputs.ApplicationState.Builder =
      val argsBuilder = com.pulumi.gcp.designcenter.inputs.ApplicationScopeArgs.builder
      builder.scope(args(argsBuilder).build)

    /**
     * @param source DeploymentSource for the application.
     * Structure is documented below.
     * @return builder
     */
    inline def source(args: Endofunction[com.pulumi.gcp.designcenter.inputs.ApplicationSourceArgs.Builder]):
        com.pulumi.gcp.designcenter.inputs.ApplicationState.Builder =
      val argsBuilder = com.pulumi.gcp.designcenter.inputs.ApplicationSourceArgs.builder
      builder.source(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.designcenter.inputs.SpaceIamBindingState.Builder)
    inline def condition(args: Endofunction[com.pulumi.gcp.designcenter.inputs.SpaceIamBindingConditionArgs.Builder]):
        com.pulumi.gcp.designcenter.inputs.SpaceIamBindingState.Builder =
      val argsBuilder = com.pulumi.gcp.designcenter.inputs.SpaceIamBindingConditionArgs.builder
      builder.condition(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.designcenter.inputs.SpaceIamMemberState.Builder)
    inline def condition(args: Endofunction[com.pulumi.gcp.designcenter.inputs.SpaceIamMemberConditionArgs.Builder]):
        com.pulumi.gcp.designcenter.inputs.SpaceIamMemberState.Builder =
      val argsBuilder = com.pulumi.gcp.designcenter.inputs.SpaceIamMemberConditionArgs.builder
      builder.condition(args(argsBuilder).build)
