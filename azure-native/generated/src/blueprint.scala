package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object blueprint:
  /**
   * Represents a blueprint assignment.
   * 
   * Uses Azure REST API version 2018-11-01-preview. In version 2.x of the Azure Native provider, it used API version 2018-11-01-preview.
   */
  inline def Assignment(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.blueprint.AssignmentArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.blueprint.AssignmentArgs.builder
    com.pulumi.azurenative.blueprint.Assignment(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Represents a Blueprint definition.
   * 
   * Uses Azure REST API version 2018-11-01-preview. In version 2.x of the Azure Native provider, it used API version 2018-11-01-preview.
   */
  inline def Blueprint(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.blueprint.BlueprintArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.blueprint.BlueprintArgs.builder
    com.pulumi.azurenative.blueprint.Blueprint(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object BlueprintFunctions:
    /**
     * Get a blueprint assignment.
     * 
     * Uses Azure REST API version 2018-11-01-preview.
     */
    inline def getAssignment(args: Endofunction[com.pulumi.azurenative.blueprint.inputs.GetAssignmentArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.blueprint.outputs.GetAssignmentResult] =
      val argsBuilder = com.pulumi.azurenative.blueprint.inputs.GetAssignmentArgs.builder
      com.pulumi.azurenative.blueprint.BlueprintFunctions.getAssignment(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a blueprint assignment.
     * 
     * Uses Azure REST API version 2018-11-01-preview.
     */
    inline def getAssignmentPlain(args: Endofunction[com.pulumi.azurenative.blueprint.inputs.GetAssignmentPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.blueprint.outputs.GetAssignmentResult] =
      val argsBuilder = com.pulumi.azurenative.blueprint.inputs.GetAssignmentPlainArgs.builder
      com.pulumi.azurenative.blueprint.BlueprintFunctions.getAssignmentPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a blueprint definition.
     * 
     * Uses Azure REST API version 2018-11-01-preview.
     */
    inline def getBlueprint(args: Endofunction[com.pulumi.azurenative.blueprint.inputs.GetBlueprintArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.blueprint.outputs.GetBlueprintResult] =
      val argsBuilder = com.pulumi.azurenative.blueprint.inputs.GetBlueprintArgs.builder
      com.pulumi.azurenative.blueprint.BlueprintFunctions.getBlueprint(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a blueprint definition.
     * 
     * Uses Azure REST API version 2018-11-01-preview.
     */
    inline def getBlueprintPlain(args: Endofunction[com.pulumi.azurenative.blueprint.inputs.GetBlueprintPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.blueprint.outputs.GetBlueprintResult] =
      val argsBuilder = com.pulumi.azurenative.blueprint.inputs.GetBlueprintPlainArgs.builder
      com.pulumi.azurenative.blueprint.BlueprintFunctions.getBlueprintPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a blueprint artifact.
     * 
     * Uses Azure REST API version 2018-11-01-preview.
     */
    inline def getPolicyAssignmentArtifact(args: Endofunction[com.pulumi.azurenative.blueprint.inputs.GetPolicyAssignmentArtifactArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.blueprint.outputs.GetPolicyAssignmentArtifactResult] =
      val argsBuilder = com.pulumi.azurenative.blueprint.inputs.GetPolicyAssignmentArtifactArgs.builder
      com.pulumi.azurenative.blueprint.BlueprintFunctions.getPolicyAssignmentArtifact(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a blueprint artifact.
     * 
     * Uses Azure REST API version 2018-11-01-preview.
     */
    inline def getPolicyAssignmentArtifactPlain(args: Endofunction[com.pulumi.azurenative.blueprint.inputs.GetPolicyAssignmentArtifactPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.blueprint.outputs.GetPolicyAssignmentArtifactResult] =
      val argsBuilder = com.pulumi.azurenative.blueprint.inputs.GetPolicyAssignmentArtifactPlainArgs.builder
      com.pulumi.azurenative.blueprint.BlueprintFunctions.getPolicyAssignmentArtifactPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a published version of a blueprint definition.
     * 
     * Uses Azure REST API version 2018-11-01-preview.
     */
    inline def getPublishedBlueprint(args: Endofunction[com.pulumi.azurenative.blueprint.inputs.GetPublishedBlueprintArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.blueprint.outputs.GetPublishedBlueprintResult] =
      val argsBuilder = com.pulumi.azurenative.blueprint.inputs.GetPublishedBlueprintArgs.builder
      com.pulumi.azurenative.blueprint.BlueprintFunctions.getPublishedBlueprint(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a published version of a blueprint definition.
     * 
     * Uses Azure REST API version 2018-11-01-preview.
     */
    inline def getPublishedBlueprintPlain(args: Endofunction[com.pulumi.azurenative.blueprint.inputs.GetPublishedBlueprintPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.blueprint.outputs.GetPublishedBlueprintResult] =
      val argsBuilder = com.pulumi.azurenative.blueprint.inputs.GetPublishedBlueprintPlainArgs.builder
      com.pulumi.azurenative.blueprint.BlueprintFunctions.getPublishedBlueprintPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a blueprint artifact.
     * 
     * Uses Azure REST API version 2018-11-01-preview.
     */
    inline def getRoleAssignmentArtifact(args: Endofunction[com.pulumi.azurenative.blueprint.inputs.GetRoleAssignmentArtifactArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.blueprint.outputs.GetRoleAssignmentArtifactResult] =
      val argsBuilder = com.pulumi.azurenative.blueprint.inputs.GetRoleAssignmentArtifactArgs.builder
      com.pulumi.azurenative.blueprint.BlueprintFunctions.getRoleAssignmentArtifact(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a blueprint artifact.
     * 
     * Uses Azure REST API version 2018-11-01-preview.
     */
    inline def getRoleAssignmentArtifactPlain(args: Endofunction[com.pulumi.azurenative.blueprint.inputs.GetRoleAssignmentArtifactPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.blueprint.outputs.GetRoleAssignmentArtifactResult] =
      val argsBuilder = com.pulumi.azurenative.blueprint.inputs.GetRoleAssignmentArtifactPlainArgs.builder
      com.pulumi.azurenative.blueprint.BlueprintFunctions.getRoleAssignmentArtifactPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a blueprint artifact.
     * 
     * Uses Azure REST API version 2018-11-01-preview.
     */
    inline def getTemplateArtifact(args: Endofunction[com.pulumi.azurenative.blueprint.inputs.GetTemplateArtifactArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.blueprint.outputs.GetTemplateArtifactResult] =
      val argsBuilder = com.pulumi.azurenative.blueprint.inputs.GetTemplateArtifactArgs.builder
      com.pulumi.azurenative.blueprint.BlueprintFunctions.getTemplateArtifact(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a blueprint artifact.
     * 
     * Uses Azure REST API version 2018-11-01-preview.
     */
    inline def getTemplateArtifactPlain(args: Endofunction[com.pulumi.azurenative.blueprint.inputs.GetTemplateArtifactPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.blueprint.outputs.GetTemplateArtifactResult] =
      val argsBuilder = com.pulumi.azurenative.blueprint.inputs.GetTemplateArtifactPlainArgs.builder
      com.pulumi.azurenative.blueprint.BlueprintFunctions.getTemplateArtifactPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * Blueprint artifact that applies a Policy assignment.
   * 
   * Uses Azure REST API version 2018-11-01-preview. In version 2.x of the Azure Native provider, it used API version 2018-11-01-preview.
   */
  inline def PolicyAssignmentArtifact(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.blueprint.PolicyAssignmentArtifactArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.blueprint.PolicyAssignmentArtifactArgs.builder
    com.pulumi.azurenative.blueprint.PolicyAssignmentArtifact(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Represents a published blueprint.
   * 
   * Uses Azure REST API version 2018-11-01-preview. In version 2.x of the Azure Native provider, it used API version 2018-11-01-preview.
   */
  inline def PublishedBlueprint(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.blueprint.PublishedBlueprintArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.blueprint.PublishedBlueprintArgs.builder
    com.pulumi.azurenative.blueprint.PublishedBlueprint(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Blueprint artifact that applies a Role assignment.
   * 
   * Uses Azure REST API version 2018-11-01-preview. In version 2.x of the Azure Native provider, it used API version 2018-11-01-preview.
   */
  inline def RoleAssignmentArtifact(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.blueprint.RoleAssignmentArtifactArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.blueprint.RoleAssignmentArtifactArgs.builder
    com.pulumi.azurenative.blueprint.RoleAssignmentArtifact(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Blueprint artifact that deploys a Resource Manager template.
   * 
   * Uses Azure REST API version 2018-11-01-preview. In version 2.x of the Azure Native provider, it used API version 2018-11-01-preview.
   */
  inline def TemplateArtifact(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.blueprint.TemplateArtifactArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.blueprint.TemplateArtifactArgs.builder
    com.pulumi.azurenative.blueprint.TemplateArtifact(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
