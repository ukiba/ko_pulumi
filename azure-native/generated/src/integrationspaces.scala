package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object integrationspaces:
  /**
   * An integration application under space.
   * 
   * Uses Azure REST API version 2023-11-14-preview. In version 2.x of the Azure Native provider, it used API version 2023-11-14-preview.
   */
  inline def Application(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.integrationspaces.ApplicationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.integrationspaces.ApplicationArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.integrationspaces.Application(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A resource under application.
   * 
   * Uses Azure REST API version 2023-11-14-preview. In version 2.x of the Azure Native provider, it used API version 2023-11-14-preview.
   */
  inline def ApplicationResource(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.integrationspaces.ApplicationResourceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.integrationspaces.ApplicationResourceArgs.builder
    com.pulumi.azurenative.integrationspaces.ApplicationResource(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A business process under application.
   * 
   * Uses Azure REST API version 2023-11-14-preview. In version 2.x of the Azure Native provider, it used API version 2023-11-14-preview.
   */
  inline def BusinessProcess(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.integrationspaces.BusinessProcessArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.integrationspaces.BusinessProcessArgs.builder
    com.pulumi.azurenative.integrationspaces.BusinessProcess(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * An infrastructure resource under Space.
   * 
   * Uses Azure REST API version 2023-11-14-preview. In version 2.x of the Azure Native provider, it used API version 2023-11-14-preview.
   */
  inline def InfrastructureResource(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.integrationspaces.InfrastructureResourceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.integrationspaces.InfrastructureResourceArgs.builder
    com.pulumi.azurenative.integrationspaces.InfrastructureResource(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object IntegrationspacesFunctions:
    /**
     * Get a Application
     * 
     * Uses Azure REST API version 2023-11-14-preview.
     */
    inline def getApplication(args: Endofunction[com.pulumi.azurenative.integrationspaces.inputs.GetApplicationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.integrationspaces.outputs.GetApplicationResult] =
      val argsBuilder = com.pulumi.azurenative.integrationspaces.inputs.GetApplicationArgs.builder
      com.pulumi.azurenative.integrationspaces.IntegrationspacesFunctions.getApplication(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Application
     * 
     * Uses Azure REST API version 2023-11-14-preview.
     */
    inline def getApplicationPlain(args: Endofunction[com.pulumi.azurenative.integrationspaces.inputs.GetApplicationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.integrationspaces.outputs.GetApplicationResult] =
      val argsBuilder = com.pulumi.azurenative.integrationspaces.inputs.GetApplicationPlainArgs.builder
      com.pulumi.azurenative.integrationspaces.IntegrationspacesFunctions.getApplicationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * The get business process development artifact action.
     * 
     * Uses Azure REST API version 2023-11-14-preview.
     */
    inline def getApplicationBusinessProcessDevelopmentArtifact(args: Endofunction[com.pulumi.azurenative.integrationspaces.inputs.GetApplicationBusinessProcessDevelopmentArtifactArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.integrationspaces.outputs.GetApplicationBusinessProcessDevelopmentArtifactResult] =
      val argsBuilder = com.pulumi.azurenative.integrationspaces.inputs.GetApplicationBusinessProcessDevelopmentArtifactArgs.builder
      com.pulumi.azurenative.integrationspaces.IntegrationspacesFunctions.getApplicationBusinessProcessDevelopmentArtifact(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * The get business process development artifact action.
     * 
     * Uses Azure REST API version 2023-11-14-preview.
     */
    inline def getApplicationBusinessProcessDevelopmentArtifactPlain(args: Endofunction[com.pulumi.azurenative.integrationspaces.inputs.GetApplicationBusinessProcessDevelopmentArtifactPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.integrationspaces.outputs.GetApplicationBusinessProcessDevelopmentArtifactResult] =
      val argsBuilder = com.pulumi.azurenative.integrationspaces.inputs.GetApplicationBusinessProcessDevelopmentArtifactPlainArgs.builder
      com.pulumi.azurenative.integrationspaces.IntegrationspacesFunctions.getApplicationBusinessProcessDevelopmentArtifactPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a ApplicationResource
     * 
     * Uses Azure REST API version 2023-11-14-preview.
     */
    inline def getApplicationResource(args: Endofunction[com.pulumi.azurenative.integrationspaces.inputs.GetApplicationResourceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.integrationspaces.outputs.GetApplicationResourceResult] =
      val argsBuilder = com.pulumi.azurenative.integrationspaces.inputs.GetApplicationResourceArgs.builder
      com.pulumi.azurenative.integrationspaces.IntegrationspacesFunctions.getApplicationResource(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a ApplicationResource
     * 
     * Uses Azure REST API version 2023-11-14-preview.
     */
    inline def getApplicationResourcePlain(args: Endofunction[com.pulumi.azurenative.integrationspaces.inputs.GetApplicationResourcePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.integrationspaces.outputs.GetApplicationResourceResult] =
      val argsBuilder = com.pulumi.azurenative.integrationspaces.inputs.GetApplicationResourcePlainArgs.builder
      com.pulumi.azurenative.integrationspaces.IntegrationspacesFunctions.getApplicationResourcePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a BusinessProcess
     * 
     * Uses Azure REST API version 2023-11-14-preview.
     */
    inline def getBusinessProcess(args: Endofunction[com.pulumi.azurenative.integrationspaces.inputs.GetBusinessProcessArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.integrationspaces.outputs.GetBusinessProcessResult] =
      val argsBuilder = com.pulumi.azurenative.integrationspaces.inputs.GetBusinessProcessArgs.builder
      com.pulumi.azurenative.integrationspaces.IntegrationspacesFunctions.getBusinessProcess(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a BusinessProcess
     * 
     * Uses Azure REST API version 2023-11-14-preview.
     */
    inline def getBusinessProcessPlain(args: Endofunction[com.pulumi.azurenative.integrationspaces.inputs.GetBusinessProcessPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.integrationspaces.outputs.GetBusinessProcessResult] =
      val argsBuilder = com.pulumi.azurenative.integrationspaces.inputs.GetBusinessProcessPlainArgs.builder
      com.pulumi.azurenative.integrationspaces.IntegrationspacesFunctions.getBusinessProcessPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a InfrastructureResource
     * 
     * Uses Azure REST API version 2023-11-14-preview.
     */
    inline def getInfrastructureResource(args: Endofunction[com.pulumi.azurenative.integrationspaces.inputs.GetInfrastructureResourceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.integrationspaces.outputs.GetInfrastructureResourceResult] =
      val argsBuilder = com.pulumi.azurenative.integrationspaces.inputs.GetInfrastructureResourceArgs.builder
      com.pulumi.azurenative.integrationspaces.IntegrationspacesFunctions.getInfrastructureResource(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a InfrastructureResource
     * 
     * Uses Azure REST API version 2023-11-14-preview.
     */
    inline def getInfrastructureResourcePlain(args: Endofunction[com.pulumi.azurenative.integrationspaces.inputs.GetInfrastructureResourcePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.integrationspaces.outputs.GetInfrastructureResourceResult] =
      val argsBuilder = com.pulumi.azurenative.integrationspaces.inputs.GetInfrastructureResourcePlainArgs.builder
      com.pulumi.azurenative.integrationspaces.IntegrationspacesFunctions.getInfrastructureResourcePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a Space
     * 
     * Uses Azure REST API version 2023-11-14-preview.
     */
    inline def getSpace(args: Endofunction[com.pulumi.azurenative.integrationspaces.inputs.GetSpaceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.integrationspaces.outputs.GetSpaceResult] =
      val argsBuilder = com.pulumi.azurenative.integrationspaces.inputs.GetSpaceArgs.builder
      com.pulumi.azurenative.integrationspaces.IntegrationspacesFunctions.getSpace(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Space
     * 
     * Uses Azure REST API version 2023-11-14-preview.
     */
    inline def getSpacePlain(args: Endofunction[com.pulumi.azurenative.integrationspaces.inputs.GetSpacePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.integrationspaces.outputs.GetSpaceResult] =
      val argsBuilder = com.pulumi.azurenative.integrationspaces.inputs.GetSpacePlainArgs.builder
      com.pulumi.azurenative.integrationspaces.IntegrationspacesFunctions.getSpacePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * The list business process development artifacts action.
     * 
     * Uses Azure REST API version 2023-11-14-preview.
     */
    inline def listApplicationBusinessProcessDevelopmentArtifacts(args: Endofunction[com.pulumi.azurenative.integrationspaces.inputs.ListApplicationBusinessProcessDevelopmentArtifactsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.integrationspaces.outputs.ListApplicationBusinessProcessDevelopmentArtifactsResult] =
      val argsBuilder = com.pulumi.azurenative.integrationspaces.inputs.ListApplicationBusinessProcessDevelopmentArtifactsArgs.builder
      com.pulumi.azurenative.integrationspaces.IntegrationspacesFunctions.listApplicationBusinessProcessDevelopmentArtifacts(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * The list business process development artifacts action.
     * 
     * Uses Azure REST API version 2023-11-14-preview.
     */
    inline def listApplicationBusinessProcessDevelopmentArtifactsPlain(args: Endofunction[com.pulumi.azurenative.integrationspaces.inputs.ListApplicationBusinessProcessDevelopmentArtifactsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.integrationspaces.outputs.ListApplicationBusinessProcessDevelopmentArtifactsResult] =
      val argsBuilder = com.pulumi.azurenative.integrationspaces.inputs.ListApplicationBusinessProcessDevelopmentArtifactsPlainArgs.builder
      com.pulumi.azurenative.integrationspaces.IntegrationspacesFunctions.listApplicationBusinessProcessDevelopmentArtifactsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * An integration space.
   * 
   * Uses Azure REST API version 2023-11-14-preview. In version 2.x of the Azure Native provider, it used API version 2023-11-14-preview.
   */
  inline def Space(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.integrationspaces.SpaceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.integrationspaces.SpaceArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.integrationspaces.Space(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
