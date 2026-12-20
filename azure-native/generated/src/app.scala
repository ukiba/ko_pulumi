package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object app:
  /**
   * Site Reliability Engineer (SRE) Agent resource
   * 
   * Uses Azure REST API version 2026-01-01.
   */
  inline def Agent(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.app.AgentArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.app.AgentArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.app.Agent(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * SRE Agent Space resource
   * 
   * Uses Azure REST API version 2026-01-01.
   */
  inline def AgentSpace(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.app.AgentSpaceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.app.AgentSpaceArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.app.AgentSpace(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Agent Space Connector used to connect to data sources
   * 
   * Uses Azure REST API version 2026-01-01.
   */
  inline def AgentSpacesConnector(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.app.AgentSpacesConnectorArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.app.AgentSpacesConnectorArgs.builder
    com.pulumi.azurenative.app.AgentSpacesConnector(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Agent Connector used to connect to data sources
   * 
   * Uses Azure REST API version 2026-01-01.
   */
  inline def AgentsConnector(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.app.AgentsConnectorArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.app.AgentsConnectorArgs.builder
    com.pulumi.azurenative.app.AgentsConnector(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object AppFunctions:
    /**
     * Get the properties of an Agent
     * 
     * Uses Azure REST API version 2026-01-01.
     */
    inline def getAgent(args: Endofunction[com.pulumi.azurenative.app.inputs.GetAgentArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.app.outputs.GetAgentResult] =
      val argsBuilder = com.pulumi.azurenative.app.inputs.GetAgentArgs.builder
      com.pulumi.azurenative.app.AppFunctions.getAgent(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the properties of an Agent
     * 
     * Uses Azure REST API version 2026-01-01.
     */
    inline def getAgentPlain(args: Endofunction[com.pulumi.azurenative.app.inputs.GetAgentPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.app.outputs.GetAgentResult] =
      val argsBuilder = com.pulumi.azurenative.app.inputs.GetAgentPlainArgs.builder
      com.pulumi.azurenative.app.AppFunctions.getAgentPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the properties of an Agent Space
     * 
     * Uses Azure REST API version 2026-01-01.
     */
    inline def getAgentSpace(args: Endofunction[com.pulumi.azurenative.app.inputs.GetAgentSpaceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.app.outputs.GetAgentSpaceResult] =
      val argsBuilder = com.pulumi.azurenative.app.inputs.GetAgentSpaceArgs.builder
      com.pulumi.azurenative.app.AppFunctions.getAgentSpace(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the properties of an Agent Space
     * 
     * Uses Azure REST API version 2026-01-01.
     */
    inline def getAgentSpacePlain(args: Endofunction[com.pulumi.azurenative.app.inputs.GetAgentSpacePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.app.outputs.GetAgentSpaceResult] =
      val argsBuilder = com.pulumi.azurenative.app.inputs.GetAgentSpacePlainArgs.builder
      com.pulumi.azurenative.app.AppFunctions.getAgentSpacePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the properties of an Agent Space Connector
     * 
     * Uses Azure REST API version 2026-01-01.
     */
    inline def getAgentSpacesConnector(args: Endofunction[com.pulumi.azurenative.app.inputs.GetAgentSpacesConnectorArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.app.outputs.GetAgentSpacesConnectorResult] =
      val argsBuilder = com.pulumi.azurenative.app.inputs.GetAgentSpacesConnectorArgs.builder
      com.pulumi.azurenative.app.AppFunctions.getAgentSpacesConnector(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the properties of an Agent Space Connector
     * 
     * Uses Azure REST API version 2026-01-01.
     */
    inline def getAgentSpacesConnectorPlain(args: Endofunction[com.pulumi.azurenative.app.inputs.GetAgentSpacesConnectorPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.app.outputs.GetAgentSpacesConnectorResult] =
      val argsBuilder = com.pulumi.azurenative.app.inputs.GetAgentSpacesConnectorPlainArgs.builder
      com.pulumi.azurenative.app.AppFunctions.getAgentSpacesConnectorPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the properties of an Agent Connector
     * 
     * Uses Azure REST API version 2026-01-01.
     */
    inline def getAgentsConnector(args: Endofunction[com.pulumi.azurenative.app.inputs.GetAgentsConnectorArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.app.outputs.GetAgentsConnectorResult] =
      val argsBuilder = com.pulumi.azurenative.app.inputs.GetAgentsConnectorArgs.builder
      com.pulumi.azurenative.app.AppFunctions.getAgentsConnector(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the properties of an Agent Connector
     * 
     * Uses Azure REST API version 2026-01-01.
     */
    inline def getAgentsConnectorPlain(args: Endofunction[com.pulumi.azurenative.app.inputs.GetAgentsConnectorPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.app.outputs.GetAgentsConnectorResult] =
      val argsBuilder = com.pulumi.azurenative.app.inputs.GetAgentsConnectorPlainArgs.builder
      com.pulumi.azurenative.app.AppFunctions.getAgentsConnectorPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get container app resiliency policy.
     * 
     * Uses Azure REST API version 2025-02-02-preview.
     * 
     * Other available API versions: 2023-08-01-preview, 2023-11-02-preview, 2024-02-02-preview, 2024-08-02-preview, 2024-10-02-preview, 2025-10-02-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native app [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAppResiliency(args: Endofunction[com.pulumi.azurenative.app.inputs.GetAppResiliencyArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.app.outputs.GetAppResiliencyResult] =
      val argsBuilder = com.pulumi.azurenative.app.inputs.GetAppResiliencyArgs.builder
      com.pulumi.azurenative.app.AppFunctions.getAppResiliency(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get container app resiliency policy.
     * 
     * Uses Azure REST API version 2025-02-02-preview.
     * 
     * Other available API versions: 2023-08-01-preview, 2023-11-02-preview, 2024-02-02-preview, 2024-08-02-preview, 2024-10-02-preview, 2025-10-02-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native app [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAppResiliencyPlain(args: Endofunction[com.pulumi.azurenative.app.inputs.GetAppResiliencyPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.app.outputs.GetAppResiliencyResult] =
      val argsBuilder = com.pulumi.azurenative.app.inputs.GetAppResiliencyPlainArgs.builder
      com.pulumi.azurenative.app.AppFunctions.getAppResiliencyPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a BuildResource
     * 
     * Uses Azure REST API version 2025-02-02-preview.
     * 
     * Other available API versions: 2023-08-01-preview, 2023-11-02-preview, 2024-02-02-preview, 2024-08-02-preview, 2024-10-02-preview, 2025-10-02-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native app [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getBuild(args: Endofunction[com.pulumi.azurenative.app.inputs.GetBuildArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.app.outputs.GetBuildResult] =
      val argsBuilder = com.pulumi.azurenative.app.inputs.GetBuildArgs.builder
      com.pulumi.azurenative.app.AppFunctions.getBuild(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a BuildResource
     * 
     * Uses Azure REST API version 2025-02-02-preview.
     * 
     * Other available API versions: 2023-08-01-preview, 2023-11-02-preview, 2024-02-02-preview, 2024-08-02-preview, 2024-10-02-preview, 2025-10-02-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native app [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getBuildPlain(args: Endofunction[com.pulumi.azurenative.app.inputs.GetBuildPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.app.outputs.GetBuildResult] =
      val argsBuilder = com.pulumi.azurenative.app.inputs.GetBuildPlainArgs.builder
      com.pulumi.azurenative.app.AppFunctions.getBuildPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a BuilderResource
     * 
     * Uses Azure REST API version 2025-02-02-preview.
     * 
     * Other available API versions: 2023-08-01-preview, 2023-11-02-preview, 2024-02-02-preview, 2024-08-02-preview, 2024-10-02-preview, 2025-10-02-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native app [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getBuilder(args: Endofunction[com.pulumi.azurenative.app.inputs.GetBuilderArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.app.outputs.GetBuilderResult] =
      val argsBuilder = com.pulumi.azurenative.app.inputs.GetBuilderArgs.builder
      com.pulumi.azurenative.app.AppFunctions.getBuilder(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a BuilderResource
     * 
     * Uses Azure REST API version 2025-02-02-preview.
     * 
     * Other available API versions: 2023-08-01-preview, 2023-11-02-preview, 2024-02-02-preview, 2024-08-02-preview, 2024-10-02-preview, 2025-10-02-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native app [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getBuilderPlain(args: Endofunction[com.pulumi.azurenative.app.inputs.GetBuilderPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.app.outputs.GetBuilderResult] =
      val argsBuilder = com.pulumi.azurenative.app.inputs.GetBuilderPlainArgs.builder
      com.pulumi.azurenative.app.AppFunctions.getBuilderPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Certificate used for Custom Domain bindings of Container Apps in a Managed Environment
     * 
     * Uses Azure REST API version 2025-02-02-preview.
     * 
     * Other available API versions: 2022-10-01, 2022-11-01-preview, 2023-04-01-preview, 2023-05-01, 2023-05-02-preview, 2023-08-01-preview, 2023-11-02-preview, 2024-02-02-preview, 2024-03-01, 2024-08-02-preview, 2024-10-02-preview, 2025-01-01, 2025-07-01, 2025-10-02-preview, 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native app [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getCertificate(args: Endofunction[com.pulumi.azurenative.app.inputs.GetCertificateArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.app.outputs.GetCertificateResult] =
      val argsBuilder = com.pulumi.azurenative.app.inputs.GetCertificateArgs.builder
      com.pulumi.azurenative.app.AppFunctions.getCertificate(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Certificate used for Custom Domain bindings of Container Apps in a Managed Environment
     * 
     * Uses Azure REST API version 2025-02-02-preview.
     * 
     * Other available API versions: 2022-10-01, 2022-11-01-preview, 2023-04-01-preview, 2023-05-01, 2023-05-02-preview, 2023-08-01-preview, 2023-11-02-preview, 2024-02-02-preview, 2024-03-01, 2024-08-02-preview, 2024-10-02-preview, 2025-01-01, 2025-07-01, 2025-10-02-preview, 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native app [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getCertificatePlain(args: Endofunction[com.pulumi.azurenative.app.inputs.GetCertificatePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.app.outputs.GetCertificateResult] =
      val argsBuilder = com.pulumi.azurenative.app.inputs.GetCertificatePlainArgs.builder
      com.pulumi.azurenative.app.AppFunctions.getCertificatePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the properties of an connectedEnvironment.
     * 
     * Uses Azure REST API version 2025-02-02-preview.
     * 
     * Other available API versions: 2022-10-01, 2022-11-01-preview, 2023-04-01-preview, 2023-05-01, 2023-05-02-preview, 2023-08-01-preview, 2023-11-02-preview, 2024-02-02-preview, 2024-03-01, 2024-08-02-preview, 2024-10-02-preview, 2025-01-01, 2025-07-01, 2025-10-02-preview, 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native app [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getConnectedEnvironment(args: Endofunction[com.pulumi.azurenative.app.inputs.GetConnectedEnvironmentArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.app.outputs.GetConnectedEnvironmentResult] =
      val argsBuilder = com.pulumi.azurenative.app.inputs.GetConnectedEnvironmentArgs.builder
      com.pulumi.azurenative.app.AppFunctions.getConnectedEnvironment(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the properties of an connectedEnvironment.
     * 
     * Uses Azure REST API version 2025-02-02-preview.
     * 
     * Other available API versions: 2022-10-01, 2022-11-01-preview, 2023-04-01-preview, 2023-05-01, 2023-05-02-preview, 2023-08-01-preview, 2023-11-02-preview, 2024-02-02-preview, 2024-03-01, 2024-08-02-preview, 2024-10-02-preview, 2025-01-01, 2025-07-01, 2025-10-02-preview, 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native app [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getConnectedEnvironmentPlain(args: Endofunction[com.pulumi.azurenative.app.inputs.GetConnectedEnvironmentPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.app.outputs.GetConnectedEnvironmentResult] =
      val argsBuilder = com.pulumi.azurenative.app.inputs.GetConnectedEnvironmentPlainArgs.builder
      com.pulumi.azurenative.app.AppFunctions.getConnectedEnvironmentPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Certificate used for Custom Domain bindings of Container Apps in a Managed Environment
     * 
     * Uses Azure REST API version 2025-02-02-preview.
     * 
     * Other available API versions: 2022-10-01, 2022-11-01-preview, 2023-04-01-preview, 2023-05-01, 2023-05-02-preview, 2023-08-01-preview, 2023-11-02-preview, 2024-02-02-preview, 2024-03-01, 2024-08-02-preview, 2024-10-02-preview, 2025-01-01, 2025-07-01, 2025-10-02-preview, 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native app [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getConnectedEnvironmentsCertificate(args: Endofunction[com.pulumi.azurenative.app.inputs.GetConnectedEnvironmentsCertificateArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.app.outputs.GetConnectedEnvironmentsCertificateResult] =
      val argsBuilder = com.pulumi.azurenative.app.inputs.GetConnectedEnvironmentsCertificateArgs.builder
      com.pulumi.azurenative.app.AppFunctions.getConnectedEnvironmentsCertificate(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Certificate used for Custom Domain bindings of Container Apps in a Managed Environment
     * 
     * Uses Azure REST API version 2025-02-02-preview.
     * 
     * Other available API versions: 2022-10-01, 2022-11-01-preview, 2023-04-01-preview, 2023-05-01, 2023-05-02-preview, 2023-08-01-preview, 2023-11-02-preview, 2024-02-02-preview, 2024-03-01, 2024-08-02-preview, 2024-10-02-preview, 2025-01-01, 2025-07-01, 2025-10-02-preview, 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native app [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getConnectedEnvironmentsCertificatePlain(args: Endofunction[com.pulumi.azurenative.app.inputs.GetConnectedEnvironmentsCertificatePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.app.outputs.GetConnectedEnvironmentsCertificateResult] =
      val argsBuilder = com.pulumi.azurenative.app.inputs.GetConnectedEnvironmentsCertificatePlainArgs.builder
      com.pulumi.azurenative.app.AppFunctions.getConnectedEnvironmentsCertificatePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Dapr Component.
     * 
     * Uses Azure REST API version 2025-02-02-preview.
     * 
     * Other available API versions: 2022-10-01, 2022-11-01-preview, 2023-04-01-preview, 2023-05-01, 2023-05-02-preview, 2023-08-01-preview, 2023-11-02-preview, 2024-02-02-preview, 2024-03-01, 2024-08-02-preview, 2024-10-02-preview, 2025-01-01, 2025-07-01, 2025-10-02-preview, 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native app [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getConnectedEnvironmentsDaprComponent(args: Endofunction[com.pulumi.azurenative.app.inputs.GetConnectedEnvironmentsDaprComponentArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.app.outputs.GetConnectedEnvironmentsDaprComponentResult] =
      val argsBuilder = com.pulumi.azurenative.app.inputs.GetConnectedEnvironmentsDaprComponentArgs.builder
      com.pulumi.azurenative.app.AppFunctions.getConnectedEnvironmentsDaprComponent(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Dapr Component.
     * 
     * Uses Azure REST API version 2025-02-02-preview.
     * 
     * Other available API versions: 2022-10-01, 2022-11-01-preview, 2023-04-01-preview, 2023-05-01, 2023-05-02-preview, 2023-08-01-preview, 2023-11-02-preview, 2024-02-02-preview, 2024-03-01, 2024-08-02-preview, 2024-10-02-preview, 2025-01-01, 2025-07-01, 2025-10-02-preview, 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native app [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getConnectedEnvironmentsDaprComponentPlain(args: Endofunction[com.pulumi.azurenative.app.inputs.GetConnectedEnvironmentsDaprComponentPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.app.outputs.GetConnectedEnvironmentsDaprComponentResult] =
      val argsBuilder = com.pulumi.azurenative.app.inputs.GetConnectedEnvironmentsDaprComponentPlainArgs.builder
      com.pulumi.azurenative.app.AppFunctions.getConnectedEnvironmentsDaprComponentPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get storage for a connectedEnvironment.
     * 
     * Uses Azure REST API version 2025-02-02-preview.
     * 
     * Other available API versions: 2022-10-01, 2022-11-01-preview, 2023-04-01-preview, 2023-05-01, 2023-05-02-preview, 2023-08-01-preview, 2023-11-02-preview, 2024-02-02-preview, 2024-03-01, 2024-08-02-preview, 2024-10-02-preview, 2025-01-01, 2025-07-01, 2025-10-02-preview, 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native app [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getConnectedEnvironmentsStorage(args: Endofunction[com.pulumi.azurenative.app.inputs.GetConnectedEnvironmentsStorageArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.app.outputs.GetConnectedEnvironmentsStorageResult] =
      val argsBuilder = com.pulumi.azurenative.app.inputs.GetConnectedEnvironmentsStorageArgs.builder
      com.pulumi.azurenative.app.AppFunctions.getConnectedEnvironmentsStorage(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get storage for a connectedEnvironment.
     * 
     * Uses Azure REST API version 2025-02-02-preview.
     * 
     * Other available API versions: 2022-10-01, 2022-11-01-preview, 2023-04-01-preview, 2023-05-01, 2023-05-02-preview, 2023-08-01-preview, 2023-11-02-preview, 2024-02-02-preview, 2024-03-01, 2024-08-02-preview, 2024-10-02-preview, 2025-01-01, 2025-07-01, 2025-10-02-preview, 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native app [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getConnectedEnvironmentsStoragePlain(args: Endofunction[com.pulumi.azurenative.app.inputs.GetConnectedEnvironmentsStoragePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.app.outputs.GetConnectedEnvironmentsStorageResult] =
      val argsBuilder = com.pulumi.azurenative.app.inputs.GetConnectedEnvironmentsStoragePlainArgs.builder
      com.pulumi.azurenative.app.AppFunctions.getConnectedEnvironmentsStoragePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Container App.
     * 
     * Uses Azure REST API version 2025-02-02-preview.
     * 
     * Other available API versions: 2022-10-01, 2022-11-01-preview, 2023-04-01-preview, 2023-05-01, 2023-05-02-preview, 2023-08-01-preview, 2023-11-02-preview, 2024-02-02-preview, 2024-03-01, 2024-08-02-preview, 2024-10-02-preview, 2025-01-01, 2025-07-01, 2025-10-02-preview, 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native app [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getContainerApp(args: Endofunction[com.pulumi.azurenative.app.inputs.GetContainerAppArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.app.outputs.GetContainerAppResult] =
      val argsBuilder = com.pulumi.azurenative.app.inputs.GetContainerAppArgs.builder
      com.pulumi.azurenative.app.AppFunctions.getContainerApp(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Container App.
     * 
     * Uses Azure REST API version 2025-02-02-preview.
     * 
     * Other available API versions: 2022-10-01, 2022-11-01-preview, 2023-04-01-preview, 2023-05-01, 2023-05-02-preview, 2023-08-01-preview, 2023-11-02-preview, 2024-02-02-preview, 2024-03-01, 2024-08-02-preview, 2024-10-02-preview, 2025-01-01, 2025-07-01, 2025-10-02-preview, 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native app [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getContainerAppPlain(args: Endofunction[com.pulumi.azurenative.app.inputs.GetContainerAppPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.app.outputs.GetContainerAppResult] =
      val argsBuilder = com.pulumi.azurenative.app.inputs.GetContainerAppPlainArgs.builder
      com.pulumi.azurenative.app.AppFunctions.getContainerAppPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Container App Auth Token.
     * 
     * Uses Azure REST API version 2025-02-02-preview.
     * 
     * Other available API versions: 2022-10-01, 2022-11-01-preview, 2023-04-01-preview, 2023-05-01, 2023-05-02-preview, 2023-08-01-preview, 2023-11-02-preview, 2024-02-02-preview, 2024-03-01, 2024-08-02-preview, 2024-10-02-preview, 2025-01-01, 2025-07-01, 2025-10-02-preview, 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native app [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getContainerAppAuthToken(args: Endofunction[com.pulumi.azurenative.app.inputs.GetContainerAppAuthTokenArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.app.outputs.GetContainerAppAuthTokenResult] =
      val argsBuilder = com.pulumi.azurenative.app.inputs.GetContainerAppAuthTokenArgs.builder
      com.pulumi.azurenative.app.AppFunctions.getContainerAppAuthToken(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Container App Auth Token.
     * 
     * Uses Azure REST API version 2025-02-02-preview.
     * 
     * Other available API versions: 2022-10-01, 2022-11-01-preview, 2023-04-01-preview, 2023-05-01, 2023-05-02-preview, 2023-08-01-preview, 2023-11-02-preview, 2024-02-02-preview, 2024-03-01, 2024-08-02-preview, 2024-10-02-preview, 2025-01-01, 2025-07-01, 2025-10-02-preview, 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native app [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getContainerAppAuthTokenPlain(args: Endofunction[com.pulumi.azurenative.app.inputs.GetContainerAppAuthTokenPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.app.outputs.GetContainerAppAuthTokenResult] =
      val argsBuilder = com.pulumi.azurenative.app.inputs.GetContainerAppAuthTokenPlainArgs.builder
      com.pulumi.azurenative.app.AppFunctions.getContainerAppAuthTokenPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Configuration settings for the Azure ContainerApp Service Authentication / Authorization feature.
     * 
     * Uses Azure REST API version 2025-02-02-preview.
     * 
     * Other available API versions: 2022-10-01, 2022-11-01-preview, 2023-04-01-preview, 2023-05-01, 2023-05-02-preview, 2023-08-01-preview, 2023-11-02-preview, 2024-02-02-preview, 2024-03-01, 2024-08-02-preview, 2024-10-02-preview, 2025-01-01, 2025-07-01, 2025-10-02-preview, 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native app [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getContainerAppsAuthConfig(args: Endofunction[com.pulumi.azurenative.app.inputs.GetContainerAppsAuthConfigArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.app.outputs.GetContainerAppsAuthConfigResult] =
      val argsBuilder = com.pulumi.azurenative.app.inputs.GetContainerAppsAuthConfigArgs.builder
      com.pulumi.azurenative.app.AppFunctions.getContainerAppsAuthConfig(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Configuration settings for the Azure ContainerApp Service Authentication / Authorization feature.
     * 
     * Uses Azure REST API version 2025-02-02-preview.
     * 
     * Other available API versions: 2022-10-01, 2022-11-01-preview, 2023-04-01-preview, 2023-05-01, 2023-05-02-preview, 2023-08-01-preview, 2023-11-02-preview, 2024-02-02-preview, 2024-03-01, 2024-08-02-preview, 2024-10-02-preview, 2025-01-01, 2025-07-01, 2025-10-02-preview, 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native app [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getContainerAppsAuthConfigPlain(args: Endofunction[com.pulumi.azurenative.app.inputs.GetContainerAppsAuthConfigPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.app.outputs.GetContainerAppsAuthConfigResult] =
      val argsBuilder = com.pulumi.azurenative.app.inputs.GetContainerAppsAuthConfigPlainArgs.builder
      com.pulumi.azurenative.app.AppFunctions.getContainerAppsAuthConfigPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Container App session pool.
     * 
     * Uses Azure REST API version 2025-02-02-preview.
     * 
     * Other available API versions: 2024-02-02-preview, 2024-08-02-preview, 2024-10-02-preview, 2025-01-01, 2025-07-01, 2025-10-02-preview, 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native app [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getContainerAppsSessionPool(args: Endofunction[com.pulumi.azurenative.app.inputs.GetContainerAppsSessionPoolArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.app.outputs.GetContainerAppsSessionPoolResult] =
      val argsBuilder = com.pulumi.azurenative.app.inputs.GetContainerAppsSessionPoolArgs.builder
      com.pulumi.azurenative.app.AppFunctions.getContainerAppsSessionPool(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Container App session pool.
     * 
     * Uses Azure REST API version 2025-02-02-preview.
     * 
     * Other available API versions: 2024-02-02-preview, 2024-08-02-preview, 2024-10-02-preview, 2025-01-01, 2025-07-01, 2025-10-02-preview, 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native app [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getContainerAppsSessionPoolPlain(args: Endofunction[com.pulumi.azurenative.app.inputs.GetContainerAppsSessionPoolPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.app.outputs.GetContainerAppsSessionPoolResult] =
      val argsBuilder = com.pulumi.azurenative.app.inputs.GetContainerAppsSessionPoolPlainArgs.builder
      com.pulumi.azurenative.app.AppFunctions.getContainerAppsSessionPoolPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Container App SourceControl.
     * 
     * Uses Azure REST API version 2025-02-02-preview.
     * 
     * Other available API versions: 2022-10-01, 2022-11-01-preview, 2023-04-01-preview, 2023-05-01, 2023-05-02-preview, 2023-08-01-preview, 2023-11-02-preview, 2024-02-02-preview, 2024-03-01, 2024-08-02-preview, 2024-10-02-preview, 2025-01-01, 2025-07-01, 2025-10-02-preview, 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native app [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getContainerAppsSourceControl(args: Endofunction[com.pulumi.azurenative.app.inputs.GetContainerAppsSourceControlArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.app.outputs.GetContainerAppsSourceControlResult] =
      val argsBuilder = com.pulumi.azurenative.app.inputs.GetContainerAppsSourceControlArgs.builder
      com.pulumi.azurenative.app.AppFunctions.getContainerAppsSourceControl(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Container App SourceControl.
     * 
     * Uses Azure REST API version 2025-02-02-preview.
     * 
     * Other available API versions: 2022-10-01, 2022-11-01-preview, 2023-04-01-preview, 2023-05-01, 2023-05-02-preview, 2023-08-01-preview, 2023-11-02-preview, 2024-02-02-preview, 2024-03-01, 2024-08-02-preview, 2024-10-02-preview, 2025-01-01, 2025-07-01, 2025-10-02-preview, 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native app [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getContainerAppsSourceControlPlain(args: Endofunction[com.pulumi.azurenative.app.inputs.GetContainerAppsSourceControlPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.app.outputs.GetContainerAppsSourceControlResult] =
      val argsBuilder = com.pulumi.azurenative.app.inputs.GetContainerAppsSourceControlPlainArgs.builder
      com.pulumi.azurenative.app.AppFunctions.getContainerAppsSourceControlPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the verification id of a subscription used for verifying custom domains
     * 
     * Uses Azure REST API version 2025-02-02-preview.
     * 
     * Other available API versions: 2023-05-02-preview, 2023-08-01-preview, 2023-11-02-preview, 2024-02-02-preview, 2024-03-01, 2024-08-02-preview, 2024-10-02-preview, 2025-01-01, 2025-07-01, 2025-10-02-preview, 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native app [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getCustomDomainVerificationId(args: Endofunction[com.pulumi.azurenative.app.inputs.GetCustomDomainVerificationIdArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.app.outputs.GetCustomDomainVerificationIdResult] =
      val argsBuilder = com.pulumi.azurenative.app.inputs.GetCustomDomainVerificationIdArgs.builder
      com.pulumi.azurenative.app.AppFunctions.getCustomDomainVerificationId(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the verification id of a subscription used for verifying custom domains
     * 
     * Uses Azure REST API version 2025-02-02-preview.
     * 
     * Other available API versions: 2023-05-02-preview, 2023-08-01-preview, 2023-11-02-preview, 2024-02-02-preview, 2024-03-01, 2024-08-02-preview, 2024-10-02-preview, 2025-01-01, 2025-07-01, 2025-10-02-preview, 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native app [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getCustomDomainVerificationIdPlain(args: Endofunction[com.pulumi.azurenative.app.inputs.GetCustomDomainVerificationIdPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.app.outputs.GetCustomDomainVerificationIdResult] =
      val argsBuilder = com.pulumi.azurenative.app.inputs.GetCustomDomainVerificationIdPlainArgs.builder
      com.pulumi.azurenative.app.AppFunctions.getCustomDomainVerificationIdPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Dapr Component.
     * 
     * Uses Azure REST API version 2025-02-02-preview.
     * 
     * Other available API versions: 2022-10-01, 2022-11-01-preview, 2023-04-01-preview, 2023-05-01, 2023-05-02-preview, 2023-08-01-preview, 2023-11-02-preview, 2024-02-02-preview, 2024-03-01, 2024-08-02-preview, 2024-10-02-preview, 2025-01-01, 2025-07-01, 2025-10-02-preview, 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native app [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDaprComponent(args: Endofunction[com.pulumi.azurenative.app.inputs.GetDaprComponentArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.app.outputs.GetDaprComponentResult] =
      val argsBuilder = com.pulumi.azurenative.app.inputs.GetDaprComponentArgs.builder
      com.pulumi.azurenative.app.AppFunctions.getDaprComponent(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Dapr Component.
     * 
     * Uses Azure REST API version 2025-02-02-preview.
     * 
     * Other available API versions: 2022-10-01, 2022-11-01-preview, 2023-04-01-preview, 2023-05-01, 2023-05-02-preview, 2023-08-01-preview, 2023-11-02-preview, 2024-02-02-preview, 2024-03-01, 2024-08-02-preview, 2024-10-02-preview, 2025-01-01, 2025-07-01, 2025-10-02-preview, 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native app [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDaprComponentPlain(args: Endofunction[com.pulumi.azurenative.app.inputs.GetDaprComponentPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.app.outputs.GetDaprComponentResult] =
      val argsBuilder = com.pulumi.azurenative.app.inputs.GetDaprComponentPlainArgs.builder
      com.pulumi.azurenative.app.AppFunctions.getDaprComponentPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Dapr Component Resiliency Policy.
     * 
     * Uses Azure REST API version 2025-02-02-preview.
     * 
     * Other available API versions: 2023-08-01-preview, 2023-11-02-preview, 2024-02-02-preview, 2024-08-02-preview, 2024-10-02-preview, 2025-10-02-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native app [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDaprComponentResiliencyPolicy(args: Endofunction[com.pulumi.azurenative.app.inputs.GetDaprComponentResiliencyPolicyArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.app.outputs.GetDaprComponentResiliencyPolicyResult] =
      val argsBuilder = com.pulumi.azurenative.app.inputs.GetDaprComponentResiliencyPolicyArgs.builder
      com.pulumi.azurenative.app.AppFunctions.getDaprComponentResiliencyPolicy(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Dapr Component Resiliency Policy.
     * 
     * Uses Azure REST API version 2025-02-02-preview.
     * 
     * Other available API versions: 2023-08-01-preview, 2023-11-02-preview, 2024-02-02-preview, 2024-08-02-preview, 2024-10-02-preview, 2025-10-02-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native app [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDaprComponentResiliencyPolicyPlain(args: Endofunction[com.pulumi.azurenative.app.inputs.GetDaprComponentResiliencyPolicyPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.app.outputs.GetDaprComponentResiliencyPolicyResult] =
      val argsBuilder = com.pulumi.azurenative.app.inputs.GetDaprComponentResiliencyPolicyPlainArgs.builder
      com.pulumi.azurenative.app.AppFunctions.getDaprComponentResiliencyPolicyPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Dapr PubSub Event Subscription.
     * 
     * Uses Azure REST API version 2025-02-02-preview.
     * 
     * Other available API versions: 2023-08-01-preview, 2023-11-02-preview, 2024-02-02-preview, 2024-08-02-preview, 2024-10-02-preview, 2025-10-02-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native app [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDaprSubscription(args: Endofunction[com.pulumi.azurenative.app.inputs.GetDaprSubscriptionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.app.outputs.GetDaprSubscriptionResult] =
      val argsBuilder = com.pulumi.azurenative.app.inputs.GetDaprSubscriptionArgs.builder
      com.pulumi.azurenative.app.AppFunctions.getDaprSubscription(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Dapr PubSub Event Subscription.
     * 
     * Uses Azure REST API version 2025-02-02-preview.
     * 
     * Other available API versions: 2023-08-01-preview, 2023-11-02-preview, 2024-02-02-preview, 2024-08-02-preview, 2024-10-02-preview, 2025-10-02-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native app [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDaprSubscriptionPlain(args: Endofunction[com.pulumi.azurenative.app.inputs.GetDaprSubscriptionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.app.outputs.GetDaprSubscriptionResult] =
      val argsBuilder = com.pulumi.azurenative.app.inputs.GetDaprSubscriptionPlainArgs.builder
      com.pulumi.azurenative.app.AppFunctions.getDaprSubscriptionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * .NET Component.
     * 
     * Uses Azure REST API version 2025-02-02-preview.
     * 
     * Other available API versions: 2023-11-02-preview, 2024-02-02-preview, 2024-08-02-preview, 2024-10-02-preview, 2025-10-02-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native app [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDotNetComponent(args: Endofunction[com.pulumi.azurenative.app.inputs.GetDotNetComponentArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.app.outputs.GetDotNetComponentResult] =
      val argsBuilder = com.pulumi.azurenative.app.inputs.GetDotNetComponentArgs.builder
      com.pulumi.azurenative.app.AppFunctions.getDotNetComponent(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * .NET Component.
     * 
     * Uses Azure REST API version 2025-02-02-preview.
     * 
     * Other available API versions: 2023-11-02-preview, 2024-02-02-preview, 2024-08-02-preview, 2024-10-02-preview, 2025-10-02-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native app [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDotNetComponentPlain(args: Endofunction[com.pulumi.azurenative.app.inputs.GetDotNetComponentPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.app.outputs.GetDotNetComponentResult] =
      val argsBuilder = com.pulumi.azurenative.app.inputs.GetDotNetComponentPlainArgs.builder
      com.pulumi.azurenative.app.AppFunctions.getDotNetComponentPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Advanced Ingress routing for path/header based routing for a Container App Environment
     * 
     * Uses Azure REST API version 2025-02-02-preview.
     * 
     * Other available API versions: 2024-10-02-preview, 2025-07-01, 2025-10-02-preview, 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native app [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getHttpRouteConfig(args: Endofunction[com.pulumi.azurenative.app.inputs.GetHttpRouteConfigArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.app.outputs.GetHttpRouteConfigResult] =
      val argsBuilder = com.pulumi.azurenative.app.inputs.GetHttpRouteConfigArgs.builder
      com.pulumi.azurenative.app.AppFunctions.getHttpRouteConfig(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Advanced Ingress routing for path/header based routing for a Container App Environment
     * 
     * Uses Azure REST API version 2025-02-02-preview.
     * 
     * Other available API versions: 2024-10-02-preview, 2025-07-01, 2025-10-02-preview, 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native app [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getHttpRouteConfigPlain(args: Endofunction[com.pulumi.azurenative.app.inputs.GetHttpRouteConfigPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.app.outputs.GetHttpRouteConfigResult] =
      val argsBuilder = com.pulumi.azurenative.app.inputs.GetHttpRouteConfigPlainArgs.builder
      com.pulumi.azurenative.app.AppFunctions.getHttpRouteConfigPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Java Component.
     * 
     * Uses Azure REST API version 2025-02-02-preview.
     * 
     * Other available API versions: 2023-11-02-preview, 2024-02-02-preview, 2024-08-02-preview, 2024-10-02-preview, 2025-01-01, 2025-07-01, 2025-10-02-preview, 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native app [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getJavaComponent(args: Endofunction[com.pulumi.azurenative.app.inputs.GetJavaComponentArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.app.outputs.GetJavaComponentResult] =
      val argsBuilder = com.pulumi.azurenative.app.inputs.GetJavaComponentArgs.builder
      com.pulumi.azurenative.app.AppFunctions.getJavaComponent(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Java Component.
     * 
     * Uses Azure REST API version 2025-02-02-preview.
     * 
     * Other available API versions: 2023-11-02-preview, 2024-02-02-preview, 2024-08-02-preview, 2024-10-02-preview, 2025-01-01, 2025-07-01, 2025-10-02-preview, 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native app [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getJavaComponentPlain(args: Endofunction[com.pulumi.azurenative.app.inputs.GetJavaComponentPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.app.outputs.GetJavaComponentResult] =
      val argsBuilder = com.pulumi.azurenative.app.inputs.GetJavaComponentPlainArgs.builder
      com.pulumi.azurenative.app.AppFunctions.getJavaComponentPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Container App Job
     * 
     * Uses Azure REST API version 2025-02-02-preview.
     * 
     * Other available API versions: 2022-11-01-preview, 2023-04-01-preview, 2023-05-01, 2023-05-02-preview, 2023-08-01-preview, 2023-11-02-preview, 2024-02-02-preview, 2024-03-01, 2024-08-02-preview, 2024-10-02-preview, 2025-01-01, 2025-07-01, 2025-10-02-preview, 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native app [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getJob(args: Endofunction[com.pulumi.azurenative.app.inputs.GetJobArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.app.outputs.GetJobResult] =
      val argsBuilder = com.pulumi.azurenative.app.inputs.GetJobArgs.builder
      com.pulumi.azurenative.app.AppFunctions.getJob(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Container App Job
     * 
     * Uses Azure REST API version 2025-02-02-preview.
     * 
     * Other available API versions: 2022-11-01-preview, 2023-04-01-preview, 2023-05-01, 2023-05-02-preview, 2023-08-01-preview, 2023-11-02-preview, 2024-02-02-preview, 2024-03-01, 2024-08-02-preview, 2024-10-02-preview, 2025-01-01, 2025-07-01, 2025-10-02-preview, 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native app [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getJobPlain(args: Endofunction[com.pulumi.azurenative.app.inputs.GetJobPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.app.outputs.GetJobResult] =
      val argsBuilder = com.pulumi.azurenative.app.inputs.GetJobPlainArgs.builder
      com.pulumi.azurenative.app.AppFunctions.getJobPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * A logic app extension resource
     * 
     * Uses Azure REST API version 2025-02-02-preview.
     * 
     * Other available API versions: 2024-02-02-preview, 2024-08-02-preview, 2024-10-02-preview, 2025-07-01, 2025-10-02-preview, 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native app [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getLogicApp(args: Endofunction[com.pulumi.azurenative.app.inputs.GetLogicAppArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.app.outputs.GetLogicAppResult] =
      val argsBuilder = com.pulumi.azurenative.app.inputs.GetLogicAppArgs.builder
      com.pulumi.azurenative.app.AppFunctions.getLogicApp(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * A logic app extension resource
     * 
     * Uses Azure REST API version 2025-02-02-preview.
     * 
     * Other available API versions: 2024-02-02-preview, 2024-08-02-preview, 2024-10-02-preview, 2025-07-01, 2025-10-02-preview, 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native app [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getLogicAppPlain(args: Endofunction[com.pulumi.azurenative.app.inputs.GetLogicAppPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.app.outputs.GetLogicAppResult] =
      val argsBuilder = com.pulumi.azurenative.app.inputs.GetLogicAppPlainArgs.builder
      com.pulumi.azurenative.app.AppFunctions.getLogicAppPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the maintenance configuration of a ManagedEnvironment .
     * 
     * Uses Azure REST API version 2025-02-02-preview.
     * 
     * Other available API versions: 2024-10-02-preview, 2025-07-01, 2025-10-02-preview, 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native app [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getMaintenanceConfiguration(args: Endofunction[com.pulumi.azurenative.app.inputs.GetMaintenanceConfigurationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.app.outputs.GetMaintenanceConfigurationResult] =
      val argsBuilder = com.pulumi.azurenative.app.inputs.GetMaintenanceConfigurationArgs.builder
      com.pulumi.azurenative.app.AppFunctions.getMaintenanceConfiguration(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the maintenance configuration of a ManagedEnvironment .
     * 
     * Uses Azure REST API version 2025-02-02-preview.
     * 
     * Other available API versions: 2024-10-02-preview, 2025-07-01, 2025-10-02-preview, 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native app [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getMaintenanceConfigurationPlain(args: Endofunction[com.pulumi.azurenative.app.inputs.GetMaintenanceConfigurationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.app.outputs.GetMaintenanceConfigurationResult] =
      val argsBuilder = com.pulumi.azurenative.app.inputs.GetMaintenanceConfigurationPlainArgs.builder
      com.pulumi.azurenative.app.AppFunctions.getMaintenanceConfigurationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Managed certificates used for Custom Domain bindings of Container Apps in a Managed Environment
     * 
     * Uses Azure REST API version 2025-02-02-preview.
     * 
     * Other available API versions: 2022-11-01-preview, 2023-04-01-preview, 2023-05-01, 2023-05-02-preview, 2023-08-01-preview, 2023-11-02-preview, 2024-02-02-preview, 2024-03-01, 2024-08-02-preview, 2024-10-02-preview, 2025-01-01, 2025-07-01, 2025-10-02-preview, 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native app [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getManagedCertificate(args: Endofunction[com.pulumi.azurenative.app.inputs.GetManagedCertificateArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.app.outputs.GetManagedCertificateResult] =
      val argsBuilder = com.pulumi.azurenative.app.inputs.GetManagedCertificateArgs.builder
      com.pulumi.azurenative.app.AppFunctions.getManagedCertificate(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Managed certificates used for Custom Domain bindings of Container Apps in a Managed Environment
     * 
     * Uses Azure REST API version 2025-02-02-preview.
     * 
     * Other available API versions: 2022-11-01-preview, 2023-04-01-preview, 2023-05-01, 2023-05-02-preview, 2023-08-01-preview, 2023-11-02-preview, 2024-02-02-preview, 2024-03-01, 2024-08-02-preview, 2024-10-02-preview, 2025-01-01, 2025-07-01, 2025-10-02-preview, 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native app [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getManagedCertificatePlain(args: Endofunction[com.pulumi.azurenative.app.inputs.GetManagedCertificatePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.app.outputs.GetManagedCertificateResult] =
      val argsBuilder = com.pulumi.azurenative.app.inputs.GetManagedCertificatePlainArgs.builder
      com.pulumi.azurenative.app.AppFunctions.getManagedCertificatePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the properties of a Managed Environment used to host container apps.
     * 
     * Uses Azure REST API version 2025-02-02-preview.
     * 
     * Other available API versions: 2022-10-01, 2022-11-01-preview, 2023-04-01-preview, 2023-05-01, 2023-05-02-preview, 2023-08-01-preview, 2023-11-02-preview, 2024-02-02-preview, 2024-03-01, 2024-08-02-preview, 2024-10-02-preview, 2025-01-01, 2025-07-01, 2025-10-02-preview, 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native app [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getManagedEnvironment(args: Endofunction[com.pulumi.azurenative.app.inputs.GetManagedEnvironmentArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.app.outputs.GetManagedEnvironmentResult] =
      val argsBuilder = com.pulumi.azurenative.app.inputs.GetManagedEnvironmentArgs.builder
      com.pulumi.azurenative.app.AppFunctions.getManagedEnvironment(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the properties of a Managed Environment used to host container apps.
     * 
     * Uses Azure REST API version 2025-02-02-preview.
     * 
     * Other available API versions: 2022-10-01, 2022-11-01-preview, 2023-04-01-preview, 2023-05-01, 2023-05-02-preview, 2023-08-01-preview, 2023-11-02-preview, 2024-02-02-preview, 2024-03-01, 2024-08-02-preview, 2024-10-02-preview, 2025-01-01, 2025-07-01, 2025-10-02-preview, 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native app [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getManagedEnvironmentPlain(args: Endofunction[com.pulumi.azurenative.app.inputs.GetManagedEnvironmentPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.app.outputs.GetManagedEnvironmentResult] =
      val argsBuilder = com.pulumi.azurenative.app.inputs.GetManagedEnvironmentPlainArgs.builder
      com.pulumi.azurenative.app.AppFunctions.getManagedEnvironmentPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Checks if resource name is available.
     * 
     * Uses Azure REST API version 2025-02-02-preview.
     * 
     * Other available API versions: 2022-10-01, 2022-11-01-preview, 2023-04-01-preview, 2023-05-01, 2023-05-02-preview, 2023-08-01-preview, 2023-11-02-preview, 2024-02-02-preview, 2024-03-01, 2024-08-02-preview, 2024-10-02-preview, 2025-01-01, 2025-07-01, 2025-10-02-preview, 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native app [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getManagedEnvironmentAuthToken(args: Endofunction[com.pulumi.azurenative.app.inputs.GetManagedEnvironmentAuthTokenArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.app.outputs.GetManagedEnvironmentAuthTokenResult] =
      val argsBuilder = com.pulumi.azurenative.app.inputs.GetManagedEnvironmentAuthTokenArgs.builder
      com.pulumi.azurenative.app.AppFunctions.getManagedEnvironmentAuthToken(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Checks if resource name is available.
     * 
     * Uses Azure REST API version 2025-02-02-preview.
     * 
     * Other available API versions: 2022-10-01, 2022-11-01-preview, 2023-04-01-preview, 2023-05-01, 2023-05-02-preview, 2023-08-01-preview, 2023-11-02-preview, 2024-02-02-preview, 2024-03-01, 2024-08-02-preview, 2024-10-02-preview, 2025-01-01, 2025-07-01, 2025-10-02-preview, 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native app [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getManagedEnvironmentAuthTokenPlain(args: Endofunction[com.pulumi.azurenative.app.inputs.GetManagedEnvironmentAuthTokenPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.app.outputs.GetManagedEnvironmentAuthTokenResult] =
      val argsBuilder = com.pulumi.azurenative.app.inputs.GetManagedEnvironmentAuthTokenPlainArgs.builder
      com.pulumi.azurenative.app.AppFunctions.getManagedEnvironmentAuthTokenPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * The Private Endpoint Connection resource.
     * 
     * Uses Azure REST API version 2025-02-02-preview.
     * 
     * Other available API versions: 2024-02-02-preview, 2024-08-02-preview, 2024-10-02-preview, 2025-07-01, 2025-10-02-preview, 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native app [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getManagedEnvironmentPrivateEndpointConnection(args: Endofunction[com.pulumi.azurenative.app.inputs.GetManagedEnvironmentPrivateEndpointConnectionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.app.outputs.GetManagedEnvironmentPrivateEndpointConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.app.inputs.GetManagedEnvironmentPrivateEndpointConnectionArgs.builder
      com.pulumi.azurenative.app.AppFunctions.getManagedEnvironmentPrivateEndpointConnection(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * The Private Endpoint Connection resource.
     * 
     * Uses Azure REST API version 2025-02-02-preview.
     * 
     * Other available API versions: 2024-02-02-preview, 2024-08-02-preview, 2024-10-02-preview, 2025-07-01, 2025-10-02-preview, 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native app [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getManagedEnvironmentPrivateEndpointConnectionPlain(args: Endofunction[com.pulumi.azurenative.app.inputs.GetManagedEnvironmentPrivateEndpointConnectionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.app.outputs.GetManagedEnvironmentPrivateEndpointConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.app.inputs.GetManagedEnvironmentPrivateEndpointConnectionPlainArgs.builder
      com.pulumi.azurenative.app.AppFunctions.getManagedEnvironmentPrivateEndpointConnectionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get storage for a managedEnvironment.
     * 
     * Uses Azure REST API version 2025-02-02-preview.
     * 
     * Other available API versions: 2022-10-01, 2022-11-01-preview, 2023-04-01-preview, 2023-05-01, 2023-05-02-preview, 2023-08-01-preview, 2023-11-02-preview, 2024-02-02-preview, 2024-03-01, 2024-08-02-preview, 2024-10-02-preview, 2025-01-01, 2025-07-01, 2025-10-02-preview, 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native app [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getManagedEnvironmentsStorage(args: Endofunction[com.pulumi.azurenative.app.inputs.GetManagedEnvironmentsStorageArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.app.outputs.GetManagedEnvironmentsStorageResult] =
      val argsBuilder = com.pulumi.azurenative.app.inputs.GetManagedEnvironmentsStorageArgs.builder
      com.pulumi.azurenative.app.AppFunctions.getManagedEnvironmentsStorage(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get storage for a managedEnvironment.
     * 
     * Uses Azure REST API version 2025-02-02-preview.
     * 
     * Other available API versions: 2022-10-01, 2022-11-01-preview, 2023-04-01-preview, 2023-05-01, 2023-05-02-preview, 2023-08-01-preview, 2023-11-02-preview, 2024-02-02-preview, 2024-03-01, 2024-08-02-preview, 2024-10-02-preview, 2025-01-01, 2025-07-01, 2025-10-02-preview, 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native app [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getManagedEnvironmentsStoragePlain(args: Endofunction[com.pulumi.azurenative.app.inputs.GetManagedEnvironmentsStoragePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.app.outputs.GetManagedEnvironmentsStorageResult] =
      val argsBuilder = com.pulumi.azurenative.app.inputs.GetManagedEnvironmentsStoragePlainArgs.builder
      com.pulumi.azurenative.app.AppFunctions.getManagedEnvironmentsStoragePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * List all secrets for AgentSpace Connectors
     * 
     * Uses Azure REST API version 2026-01-01.
     */
    inline def listAgentSpacesConnectorAllSecrets(args: Endofunction[com.pulumi.azurenative.app.inputs.ListAgentSpacesConnectorAllSecretsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.app.outputs.ListAgentSpacesConnectorAllSecretsResult] =
      val argsBuilder = com.pulumi.azurenative.app.inputs.ListAgentSpacesConnectorAllSecretsArgs.builder
      com.pulumi.azurenative.app.AppFunctions.listAgentSpacesConnectorAllSecrets(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * List all secrets for AgentSpace Connectors
     * 
     * Uses Azure REST API version 2026-01-01.
     */
    inline def listAgentSpacesConnectorAllSecretsPlain(args: Endofunction[com.pulumi.azurenative.app.inputs.ListAgentSpacesConnectorAllSecretsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.app.outputs.ListAgentSpacesConnectorAllSecretsResult] =
      val argsBuilder = com.pulumi.azurenative.app.inputs.ListAgentSpacesConnectorAllSecretsPlainArgs.builder
      com.pulumi.azurenative.app.AppFunctions.listAgentSpacesConnectorAllSecretsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * List secrets for an Agent Space Connector
     * 
     * Uses Azure REST API version 2026-01-01.
     */
    inline def listAgentSpacesConnectorSecrets(args: Endofunction[com.pulumi.azurenative.app.inputs.ListAgentSpacesConnectorSecretsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.app.outputs.ListAgentSpacesConnectorSecretsResult] =
      val argsBuilder = com.pulumi.azurenative.app.inputs.ListAgentSpacesConnectorSecretsArgs.builder
      com.pulumi.azurenative.app.AppFunctions.listAgentSpacesConnectorSecrets(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * List secrets for an Agent Space Connector
     * 
     * Uses Azure REST API version 2026-01-01.
     */
    inline def listAgentSpacesConnectorSecretsPlain(args: Endofunction[com.pulumi.azurenative.app.inputs.ListAgentSpacesConnectorSecretsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.app.outputs.ListAgentSpacesConnectorSecretsResult] =
      val argsBuilder = com.pulumi.azurenative.app.inputs.ListAgentSpacesConnectorSecretsPlainArgs.builder
      com.pulumi.azurenative.app.AppFunctions.listAgentSpacesConnectorSecretsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a Data Connector with secrets from an Agent
     * 
     * Uses Azure REST API version 2026-01-01.
     */
    inline def listAgentsConnectorSecrets(args: Endofunction[com.pulumi.azurenative.app.inputs.ListAgentsConnectorSecretsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.app.outputs.ListAgentsConnectorSecretsResult] =
      val argsBuilder = com.pulumi.azurenative.app.inputs.ListAgentsConnectorSecretsArgs.builder
      com.pulumi.azurenative.app.AppFunctions.listAgentsConnectorSecrets(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Data Connector with secrets from an Agent
     * 
     * Uses Azure REST API version 2026-01-01.
     */
    inline def listAgentsConnectorSecretsPlain(args: Endofunction[com.pulumi.azurenative.app.inputs.ListAgentsConnectorSecretsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.app.outputs.ListAgentsConnectorSecretsResult] =
      val argsBuilder = com.pulumi.azurenative.app.inputs.ListAgentsConnectorSecretsPlainArgs.builder
      com.pulumi.azurenative.app.AppFunctions.listAgentsConnectorSecretsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * List all Data Connectors with secrets from an Agent
     * 
     * Uses Azure REST API version 2026-01-01.
     */
    inline def listAgentsConnectorWithSecretsByAgent(args: Endofunction[com.pulumi.azurenative.app.inputs.ListAgentsConnectorWithSecretsByAgentArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.app.outputs.ListAgentsConnectorWithSecretsByAgentResult] =
      val argsBuilder = com.pulumi.azurenative.app.inputs.ListAgentsConnectorWithSecretsByAgentArgs.builder
      com.pulumi.azurenative.app.AppFunctions.listAgentsConnectorWithSecretsByAgent(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * List all Data Connectors with secrets from an Agent
     * 
     * Uses Azure REST API version 2026-01-01.
     */
    inline def listAgentsConnectorWithSecretsByAgentPlain(args: Endofunction[com.pulumi.azurenative.app.inputs.ListAgentsConnectorWithSecretsByAgentPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.app.outputs.ListAgentsConnectorWithSecretsByAgentResult] =
      val argsBuilder = com.pulumi.azurenative.app.inputs.ListAgentsConnectorWithSecretsByAgentPlainArgs.builder
      com.pulumi.azurenative.app.AppFunctions.listAgentsConnectorWithSecretsByAgentPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the token used to connect to the endpoint where source code can be uploaded for a build.
     * 
     * Uses Azure REST API version 2025-02-02-preview.
     * 
     * Other available API versions: 2023-08-01-preview, 2023-11-02-preview, 2024-02-02-preview, 2024-08-02-preview, 2024-10-02-preview, 2025-10-02-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native app [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listBuildAuthToken(args: Endofunction[com.pulumi.azurenative.app.inputs.ListBuildAuthTokenArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.app.outputs.ListBuildAuthTokenResult] =
      val argsBuilder = com.pulumi.azurenative.app.inputs.ListBuildAuthTokenArgs.builder
      com.pulumi.azurenative.app.AppFunctions.listBuildAuthToken(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the token used to connect to the endpoint where source code can be uploaded for a build.
     * 
     * Uses Azure REST API version 2025-02-02-preview.
     * 
     * Other available API versions: 2023-08-01-preview, 2023-11-02-preview, 2024-02-02-preview, 2024-08-02-preview, 2024-10-02-preview, 2025-10-02-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native app [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listBuildAuthTokenPlain(args: Endofunction[com.pulumi.azurenative.app.inputs.ListBuildAuthTokenPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.app.outputs.ListBuildAuthTokenResult] =
      val argsBuilder = com.pulumi.azurenative.app.inputs.ListBuildAuthTokenPlainArgs.builder
      com.pulumi.azurenative.app.AppFunctions.listBuildAuthTokenPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Dapr component Secrets Collection for ListSecrets Action.
     * 
     * Uses Azure REST API version 2025-02-02-preview.
     * 
     * Other available API versions: 2022-10-01, 2022-11-01-preview, 2023-04-01-preview, 2023-05-01, 2023-05-02-preview, 2023-08-01-preview, 2023-11-02-preview, 2024-02-02-preview, 2024-03-01, 2024-08-02-preview, 2024-10-02-preview, 2025-01-01, 2025-07-01, 2025-10-02-preview, 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native app [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listConnectedEnvironmentsDaprComponentSecrets(args: Endofunction[com.pulumi.azurenative.app.inputs.ListConnectedEnvironmentsDaprComponentSecretsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.app.outputs.ListConnectedEnvironmentsDaprComponentSecretsResult] =
      val argsBuilder = com.pulumi.azurenative.app.inputs.ListConnectedEnvironmentsDaprComponentSecretsArgs.builder
      com.pulumi.azurenative.app.AppFunctions.listConnectedEnvironmentsDaprComponentSecrets(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Dapr component Secrets Collection for ListSecrets Action.
     * 
     * Uses Azure REST API version 2025-02-02-preview.
     * 
     * Other available API versions: 2022-10-01, 2022-11-01-preview, 2023-04-01-preview, 2023-05-01, 2023-05-02-preview, 2023-08-01-preview, 2023-11-02-preview, 2024-02-02-preview, 2024-03-01, 2024-08-02-preview, 2024-10-02-preview, 2025-01-01, 2025-07-01, 2025-10-02-preview, 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native app [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listConnectedEnvironmentsDaprComponentSecretsPlain(args: Endofunction[com.pulumi.azurenative.app.inputs.ListConnectedEnvironmentsDaprComponentSecretsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.app.outputs.ListConnectedEnvironmentsDaprComponentSecretsResult] =
      val argsBuilder = com.pulumi.azurenative.app.inputs.ListConnectedEnvironmentsDaprComponentSecretsPlainArgs.builder
      com.pulumi.azurenative.app.AppFunctions.listConnectedEnvironmentsDaprComponentSecretsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Custom domain analysis.
     * 
     * Uses Azure REST API version 2025-02-02-preview.
     * 
     * Other available API versions: 2022-10-01, 2022-11-01-preview, 2023-04-01-preview, 2023-05-01, 2023-05-02-preview, 2023-08-01-preview, 2023-11-02-preview, 2024-02-02-preview, 2024-03-01, 2024-08-02-preview, 2024-10-02-preview, 2025-01-01, 2025-07-01, 2025-10-02-preview, 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native app [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listContainerAppCustomHostNameAnalysis(args: Endofunction[com.pulumi.azurenative.app.inputs.ListContainerAppCustomHostNameAnalysisArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.app.outputs.ListContainerAppCustomHostNameAnalysisResult] =
      val argsBuilder = com.pulumi.azurenative.app.inputs.ListContainerAppCustomHostNameAnalysisArgs.builder
      com.pulumi.azurenative.app.AppFunctions.listContainerAppCustomHostNameAnalysis(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Custom domain analysis.
     * 
     * Uses Azure REST API version 2025-02-02-preview.
     * 
     * Other available API versions: 2022-10-01, 2022-11-01-preview, 2023-04-01-preview, 2023-05-01, 2023-05-02-preview, 2023-08-01-preview, 2023-11-02-preview, 2024-02-02-preview, 2024-03-01, 2024-08-02-preview, 2024-10-02-preview, 2025-01-01, 2025-07-01, 2025-10-02-preview, 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native app [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listContainerAppCustomHostNameAnalysisPlain(args: Endofunction[com.pulumi.azurenative.app.inputs.ListContainerAppCustomHostNameAnalysisPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.app.outputs.ListContainerAppCustomHostNameAnalysisResult] =
      val argsBuilder = com.pulumi.azurenative.app.inputs.ListContainerAppCustomHostNameAnalysisPlainArgs.builder
      com.pulumi.azurenative.app.AppFunctions.listContainerAppCustomHostNameAnalysisPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Container App Secrets Collection ARM resource.
     * 
     * Uses Azure REST API version 2025-02-02-preview.
     * 
     * Other available API versions: 2022-10-01, 2022-11-01-preview, 2023-04-01-preview, 2023-05-01, 2023-05-02-preview, 2023-08-01-preview, 2023-11-02-preview, 2024-02-02-preview, 2024-03-01, 2024-08-02-preview, 2024-10-02-preview, 2025-01-01, 2025-07-01, 2025-10-02-preview, 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native app [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listContainerAppSecrets(args: Endofunction[com.pulumi.azurenative.app.inputs.ListContainerAppSecretsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.app.outputs.ListContainerAppSecretsResult] =
      val argsBuilder = com.pulumi.azurenative.app.inputs.ListContainerAppSecretsArgs.builder
      com.pulumi.azurenative.app.AppFunctions.listContainerAppSecrets(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Container App Secrets Collection ARM resource.
     * 
     * Uses Azure REST API version 2025-02-02-preview.
     * 
     * Other available API versions: 2022-10-01, 2022-11-01-preview, 2023-04-01-preview, 2023-05-01, 2023-05-02-preview, 2023-08-01-preview, 2023-11-02-preview, 2024-02-02-preview, 2024-03-01, 2024-08-02-preview, 2024-10-02-preview, 2025-01-01, 2025-07-01, 2025-10-02-preview, 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native app [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listContainerAppSecretsPlain(args: Endofunction[com.pulumi.azurenative.app.inputs.ListContainerAppSecretsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.app.outputs.ListContainerAppSecretsResult] =
      val argsBuilder = com.pulumi.azurenative.app.inputs.ListContainerAppSecretsPlainArgs.builder
      com.pulumi.azurenative.app.AppFunctions.listContainerAppSecretsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Dapr component Secrets Collection for ListSecrets Action.
     * 
     * Uses Azure REST API version 2025-02-02-preview.
     * 
     * Other available API versions: 2022-10-01, 2022-11-01-preview, 2023-04-01-preview, 2023-05-01, 2023-05-02-preview, 2023-08-01-preview, 2023-11-02-preview, 2024-02-02-preview, 2024-03-01, 2024-08-02-preview, 2024-10-02-preview, 2025-01-01, 2025-07-01, 2025-10-02-preview, 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native app [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listDaprComponentSecrets(args: Endofunction[com.pulumi.azurenative.app.inputs.ListDaprComponentSecretsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.app.outputs.ListDaprComponentSecretsResult] =
      val argsBuilder = com.pulumi.azurenative.app.inputs.ListDaprComponentSecretsArgs.builder
      com.pulumi.azurenative.app.AppFunctions.listDaprComponentSecrets(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Dapr component Secrets Collection for ListSecrets Action.
     * 
     * Uses Azure REST API version 2025-02-02-preview.
     * 
     * Other available API versions: 2022-10-01, 2022-11-01-preview, 2023-04-01-preview, 2023-05-01, 2023-05-02-preview, 2023-08-01-preview, 2023-11-02-preview, 2024-02-02-preview, 2024-03-01, 2024-08-02-preview, 2024-10-02-preview, 2025-01-01, 2025-07-01, 2025-10-02-preview, 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native app [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listDaprComponentSecretsPlain(args: Endofunction[com.pulumi.azurenative.app.inputs.ListDaprComponentSecretsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.app.outputs.ListDaprComponentSecretsResult] =
      val argsBuilder = com.pulumi.azurenative.app.inputs.ListDaprComponentSecretsPlainArgs.builder
      com.pulumi.azurenative.app.AppFunctions.listDaprComponentSecretsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Container Apps Job Secrets Collection ARM resource.
     * 
     * Uses Azure REST API version 2025-02-02-preview.
     * 
     * Other available API versions: 2022-11-01-preview, 2023-04-01-preview, 2023-05-01, 2023-05-02-preview, 2023-08-01-preview, 2023-11-02-preview, 2024-02-02-preview, 2024-03-01, 2024-08-02-preview, 2024-10-02-preview, 2025-01-01, 2025-07-01, 2025-10-02-preview, 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native app [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listJobSecrets(args: Endofunction[com.pulumi.azurenative.app.inputs.ListJobSecretsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.app.outputs.ListJobSecretsResult] =
      val argsBuilder = com.pulumi.azurenative.app.inputs.ListJobSecretsArgs.builder
      com.pulumi.azurenative.app.AppFunctions.listJobSecrets(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Container Apps Job Secrets Collection ARM resource.
     * 
     * Uses Azure REST API version 2025-02-02-preview.
     * 
     * Other available API versions: 2022-11-01-preview, 2023-04-01-preview, 2023-05-01, 2023-05-02-preview, 2023-08-01-preview, 2023-11-02-preview, 2024-02-02-preview, 2024-03-01, 2024-08-02-preview, 2024-10-02-preview, 2025-01-01, 2025-07-01, 2025-10-02-preview, 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native app [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listJobSecretsPlain(args: Endofunction[com.pulumi.azurenative.app.inputs.ListJobSecretsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.app.outputs.ListJobSecretsResult] =
      val argsBuilder = com.pulumi.azurenative.app.inputs.ListJobSecretsPlainArgs.builder
      com.pulumi.azurenative.app.AppFunctions.listJobSecretsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Workflow properties definition.
     * 
     * Uses Azure REST API version 2025-02-02-preview.
     * 
     * Other available API versions: 2024-02-02-preview, 2024-08-02-preview, 2024-10-02-preview, 2025-07-01, 2025-10-02-preview, 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native app [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listLogicAppWorkflowsConnections(args: Endofunction[com.pulumi.azurenative.app.inputs.ListLogicAppWorkflowsConnectionsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.app.outputs.ListLogicAppWorkflowsConnectionsResult] =
      val argsBuilder = com.pulumi.azurenative.app.inputs.ListLogicAppWorkflowsConnectionsArgs.builder
      com.pulumi.azurenative.app.AppFunctions.listLogicAppWorkflowsConnections(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Workflow properties definition.
     * 
     * Uses Azure REST API version 2025-02-02-preview.
     * 
     * Other available API versions: 2024-02-02-preview, 2024-08-02-preview, 2024-10-02-preview, 2025-07-01, 2025-10-02-preview, 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native app [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listLogicAppWorkflowsConnectionsPlain(args: Endofunction[com.pulumi.azurenative.app.inputs.ListLogicAppWorkflowsConnectionsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.app.outputs.ListLogicAppWorkflowsConnectionsResult] =
      val argsBuilder = com.pulumi.azurenative.app.inputs.ListLogicAppWorkflowsConnectionsPlainArgs.builder
      com.pulumi.azurenative.app.AppFunctions.listLogicAppWorkflowsConnectionsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * Configuration to setup App Resiliency
   * 
   * Uses Azure REST API version 2025-02-02-preview. In version 2.x of the Azure Native provider, it used API version 2023-08-01-preview.
   * 
   * Other available API versions: 2023-08-01-preview, 2023-11-02-preview, 2024-02-02-preview, 2024-08-02-preview, 2024-10-02-preview, 2025-10-02-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native app [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def AppResiliency(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.app.AppResiliencyArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.app.AppResiliencyArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    com.pulumi.azurenative.app.AppResiliency(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Information pertaining to an individual build.
   * 
   * Uses Azure REST API version 2025-02-02-preview. In version 2.x of the Azure Native provider, it used API version 2023-08-01-preview.
   * 
   * Other available API versions: 2023-08-01-preview, 2023-11-02-preview, 2024-02-02-preview, 2024-08-02-preview, 2024-10-02-preview, 2025-10-02-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native app [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Build(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.app.BuildArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.app.BuildArgs.builder
    com.pulumi.azurenative.app.Build(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Information about the SourceToCloud builder resource.
   * 
   * Uses Azure REST API version 2025-02-02-preview. In version 2.x of the Azure Native provider, it used API version 2023-08-01-preview.
   * 
   * Other available API versions: 2023-08-01-preview, 2023-11-02-preview, 2024-02-02-preview, 2024-08-02-preview, 2024-10-02-preview, 2025-10-02-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native app [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   * ## Import
   * 
   * An existing resource can be imported using its type token, name, and identifier, e.g.
   * 
   * ```sh
   * \$ pulumi import azure-native:app:Builder testBuilder /subscriptions/{subscriptionId}/resourceGroups/{resourceGroupName}/providers/Microsoft.App/builders/{builderName}
   * ```
   */
  inline def Builder(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.app.BuilderArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.app.BuilderArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.app.Builder(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Certificate used for Custom Domain bindings of Container Apps in a Managed Environment
   * 
   * Uses Azure REST API version 2025-02-02-preview. In version 2.x of the Azure Native provider, it used API version 2022-10-01.
   * 
   * Other available API versions: 2022-10-01, 2022-11-01-preview, 2023-04-01-preview, 2023-05-01, 2023-05-02-preview, 2023-08-01-preview, 2023-11-02-preview, 2024-02-02-preview, 2024-03-01, 2024-08-02-preview, 2024-10-02-preview, 2025-01-01, 2025-07-01, 2025-10-02-preview, 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native app [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Certificate(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.app.CertificateArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.app.CertificateArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.app.Certificate(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * An environment for Kubernetes cluster specialized for web workloads by Azure App Service
   * 
   * Uses Azure REST API version 2025-02-02-preview. In version 2.x of the Azure Native provider, it used API version 2022-10-01.
   * 
   * Other available API versions: 2022-10-01, 2022-11-01-preview, 2023-04-01-preview, 2023-05-01, 2023-05-02-preview, 2023-08-01-preview, 2023-11-02-preview, 2024-02-02-preview, 2024-03-01, 2024-08-02-preview, 2024-10-02-preview, 2025-01-01, 2025-07-01, 2025-10-02-preview, 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native app [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ConnectedEnvironment(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.app.ConnectedEnvironmentArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.app.ConnectedEnvironmentArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.app.ConnectedEnvironment(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Certificate used for Custom Domain bindings of Container Apps in a Managed Environment
   * 
   * Uses Azure REST API version 2025-02-02-preview. In version 2.x of the Azure Native provider, it used API version 2022-10-01.
   * 
   * Other available API versions: 2022-10-01, 2022-11-01-preview, 2023-04-01-preview, 2023-05-01, 2023-05-02-preview, 2023-08-01-preview, 2023-11-02-preview, 2024-02-02-preview, 2024-03-01, 2024-08-02-preview, 2024-10-02-preview, 2025-01-01, 2025-07-01, 2025-10-02-preview, 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native app [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ConnectedEnvironmentsCertificate(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.app.ConnectedEnvironmentsCertificateArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.app.ConnectedEnvironmentsCertificateArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.app.ConnectedEnvironmentsCertificate(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Dapr Component.
   * 
   * Uses Azure REST API version 2025-02-02-preview. In version 2.x of the Azure Native provider, it used API version 2022-10-01.
   * 
   * Other available API versions: 2022-10-01, 2022-11-01-preview, 2023-04-01-preview, 2023-05-01, 2023-05-02-preview, 2023-08-01-preview, 2023-11-02-preview, 2024-02-02-preview, 2024-03-01, 2024-08-02-preview, 2024-10-02-preview, 2025-01-01, 2025-07-01, 2025-10-02-preview, 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native app [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ConnectedEnvironmentsDaprComponent(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.app.ConnectedEnvironmentsDaprComponentArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.app.ConnectedEnvironmentsDaprComponentArgs.builder
    com.pulumi.azurenative.app.ConnectedEnvironmentsDaprComponent(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Storage resource for connectedEnvironment.
   * 
   * Uses Azure REST API version 2025-02-02-preview. In version 2.x of the Azure Native provider, it used API version 2022-10-01.
   * 
   * Other available API versions: 2022-10-01, 2022-11-01-preview, 2023-04-01-preview, 2023-05-01, 2023-05-02-preview, 2023-08-01-preview, 2023-11-02-preview, 2024-02-02-preview, 2024-03-01, 2024-08-02-preview, 2024-10-02-preview, 2025-01-01, 2025-07-01, 2025-10-02-preview, 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native app [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ConnectedEnvironmentsStorage(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.app.ConnectedEnvironmentsStorageArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.app.ConnectedEnvironmentsStorageArgs.builder
    com.pulumi.azurenative.app.ConnectedEnvironmentsStorage(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Container App.
   * 
   * Uses Azure REST API version 2025-02-02-preview. In version 2.x of the Azure Native provider, it used API version 2022-10-01.
   * 
   * Other available API versions: 2022-10-01, 2022-11-01-preview, 2023-04-01-preview, 2023-05-01, 2023-05-02-preview, 2023-08-01-preview, 2023-11-02-preview, 2024-02-02-preview, 2024-03-01, 2024-08-02-preview, 2024-10-02-preview, 2025-01-01, 2025-07-01, 2025-10-02-preview, 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native app [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ContainerApp(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.app.ContainerAppArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.app.ContainerAppArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.app.ContainerApp(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Configuration settings for the Azure ContainerApp Service Authentication / Authorization feature.
   * 
   * Uses Azure REST API version 2025-02-02-preview. In version 2.x of the Azure Native provider, it used API version 2022-10-01.
   * 
   * Other available API versions: 2022-10-01, 2022-11-01-preview, 2023-04-01-preview, 2023-05-01, 2023-05-02-preview, 2023-08-01-preview, 2023-11-02-preview, 2024-02-02-preview, 2024-03-01, 2024-08-02-preview, 2024-10-02-preview, 2025-01-01, 2025-07-01, 2025-10-02-preview, 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native app [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ContainerAppsAuthConfig(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.app.ContainerAppsAuthConfigArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.app.ContainerAppsAuthConfigArgs.builder
    com.pulumi.azurenative.app.ContainerAppsAuthConfig(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Container App session pool.
   * 
   * Uses Azure REST API version 2025-02-02-preview. In version 2.x of the Azure Native provider, it used API version 2024-02-02-preview.
   * 
   * Other available API versions: 2024-02-02-preview, 2024-08-02-preview, 2024-10-02-preview, 2025-01-01, 2025-07-01, 2025-10-02-preview, 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native app [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ContainerAppsSessionPool(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.app.ContainerAppsSessionPoolArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.app.ContainerAppsSessionPoolArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.app.ContainerAppsSessionPool(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Container App SourceControl.
   * 
   * Uses Azure REST API version 2025-02-02-preview. In version 2.x of the Azure Native provider, it used API version 2022-10-01.
   * 
   * Other available API versions: 2022-10-01, 2022-11-01-preview, 2023-04-01-preview, 2023-05-01, 2023-05-02-preview, 2023-08-01-preview, 2023-11-02-preview, 2024-02-02-preview, 2024-03-01, 2024-08-02-preview, 2024-10-02-preview, 2025-01-01, 2025-07-01, 2025-10-02-preview, 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native app [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ContainerAppsSourceControl(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.app.ContainerAppsSourceControlArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.app.ContainerAppsSourceControlArgs.builder
    com.pulumi.azurenative.app.ContainerAppsSourceControl(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Dapr Component.
   * 
   * Uses Azure REST API version 2025-02-02-preview. In version 2.x of the Azure Native provider, it used API version 2022-10-01.
   * 
   * Other available API versions: 2022-10-01, 2022-11-01-preview, 2023-04-01-preview, 2023-05-01, 2023-05-02-preview, 2023-08-01-preview, 2023-11-02-preview, 2024-02-02-preview, 2024-03-01, 2024-08-02-preview, 2024-10-02-preview, 2025-01-01, 2025-07-01, 2025-10-02-preview, 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native app [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def DaprComponent(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.app.DaprComponentArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.app.DaprComponentArgs.builder
    com.pulumi.azurenative.app.DaprComponent(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Dapr Component Resiliency Policy.
   * 
   * Uses Azure REST API version 2025-02-02-preview. In version 2.x of the Azure Native provider, it used API version 2023-08-01-preview.
   * 
   * Other available API versions: 2023-08-01-preview, 2023-11-02-preview, 2024-02-02-preview, 2024-08-02-preview, 2024-10-02-preview, 2025-10-02-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native app [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def DaprComponentResiliencyPolicy(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.app.DaprComponentResiliencyPolicyArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.app.DaprComponentResiliencyPolicyArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    com.pulumi.azurenative.app.DaprComponentResiliencyPolicy(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Dapr PubSub Event Subscription.
   * 
   * Uses Azure REST API version 2025-02-02-preview. In version 2.x of the Azure Native provider, it used API version 2023-08-01-preview.
   * 
   * Other available API versions: 2023-08-01-preview, 2023-11-02-preview, 2024-02-02-preview, 2024-08-02-preview, 2024-10-02-preview, 2025-10-02-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native app [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def DaprSubscription(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.app.DaprSubscriptionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.app.DaprSubscriptionArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    com.pulumi.azurenative.app.DaprSubscription(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * .NET Component.
   * 
   * Uses Azure REST API version 2025-02-02-preview. In version 2.x of the Azure Native provider, it used API version 2023-11-02-preview.
   * 
   * Other available API versions: 2023-11-02-preview, 2024-02-02-preview, 2024-08-02-preview, 2024-10-02-preview, 2025-10-02-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native app [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def DotNetComponent(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.app.DotNetComponentArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.app.DotNetComponentArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    com.pulumi.azurenative.app.DotNetComponent(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Advanced Ingress routing for path/header based routing for a Container App Environment
   * 
   * Uses Azure REST API version 2025-02-02-preview. In version 2.x of the Azure Native provider, it used API version 2024-10-02-preview.
   * 
   * Other available API versions: 2024-10-02-preview, 2025-07-01, 2025-10-02-preview, 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native app [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def HttpRouteConfig(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.app.HttpRouteConfigArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.app.HttpRouteConfigArgs.builder
    com.pulumi.azurenative.app.HttpRouteConfig(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Java Component.
   * 
   * Uses Azure REST API version 2025-02-02-preview. In version 2.x of the Azure Native provider, it used API version 2023-11-02-preview.
   * 
   * Other available API versions: 2023-11-02-preview, 2024-02-02-preview, 2024-08-02-preview, 2024-10-02-preview, 2025-01-01, 2025-07-01, 2025-10-02-preview, 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native app [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def JavaComponent(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.app.JavaComponentArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.app.JavaComponentArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    com.pulumi.azurenative.app.JavaComponent(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Container App Job
   * 
   * Uses Azure REST API version 2025-02-02-preview. In version 2.x of the Azure Native provider, it used API version 2023-04-01-preview.
   * 
   * Other available API versions: 2022-11-01-preview, 2023-04-01-preview, 2023-05-01, 2023-05-02-preview, 2023-08-01-preview, 2023-11-02-preview, 2024-02-02-preview, 2024-03-01, 2024-08-02-preview, 2024-10-02-preview, 2025-01-01, 2025-07-01, 2025-10-02-preview, 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native app [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Job(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.app.JobArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.app.JobArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.app.Job(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A logic app extension resource
   * 
   * Uses Azure REST API version 2025-02-02-preview. In version 2.x of the Azure Native provider, it used API version 2024-02-02-preview.
   * 
   * Other available API versions: 2024-02-02-preview, 2024-08-02-preview, 2024-10-02-preview, 2025-07-01, 2025-10-02-preview, 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native app [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def LogicApp(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.app.LogicAppArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.app.LogicAppArgs.builder
    com.pulumi.azurenative.app.LogicApp(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Information about the Maintenance Configuration resource.
   * 
   * Uses Azure REST API version 2025-02-02-preview. In version 2.x of the Azure Native provider, it used API version 2024-10-02-preview.
   * 
   * Other available API versions: 2024-10-02-preview, 2025-07-01, 2025-10-02-preview, 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native app [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def MaintenanceConfiguration(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.app.MaintenanceConfigurationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.app.MaintenanceConfigurationArgs.builder
    com.pulumi.azurenative.app.MaintenanceConfiguration(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Managed certificates used for Custom Domain bindings of Container Apps in a Managed Environment
   * 
   * Uses Azure REST API version 2025-02-02-preview. In version 2.x of the Azure Native provider, it used API version 2023-04-01-preview.
   * 
   * Other available API versions: 2022-11-01-preview, 2023-04-01-preview, 2023-05-01, 2023-05-02-preview, 2023-08-01-preview, 2023-11-02-preview, 2024-02-02-preview, 2024-03-01, 2024-08-02-preview, 2024-10-02-preview, 2025-01-01, 2025-07-01, 2025-10-02-preview, 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native app [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ManagedCertificate(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.app.ManagedCertificateArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.app.ManagedCertificateArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.app.ManagedCertificate(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * An environment for hosting container apps
   * 
   * Uses Azure REST API version 2025-02-02-preview. In version 2.x of the Azure Native provider, it used API version 2022-10-01.
   * 
   * Other available API versions: 2022-10-01, 2022-11-01-preview, 2023-04-01-preview, 2023-05-01, 2023-05-02-preview, 2023-08-01-preview, 2023-11-02-preview, 2024-02-02-preview, 2024-03-01, 2024-08-02-preview, 2024-10-02-preview, 2025-01-01, 2025-07-01, 2025-10-02-preview, 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native app [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ManagedEnvironment(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.app.ManagedEnvironmentArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.app.ManagedEnvironmentArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.app.ManagedEnvironment(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The Private Endpoint Connection resource.
   * 
   * Uses Azure REST API version 2025-02-02-preview. In version 2.x of the Azure Native provider, it used API version 2024-02-02-preview.
   * 
   * Other available API versions: 2024-02-02-preview, 2024-08-02-preview, 2024-10-02-preview, 2025-07-01, 2025-10-02-preview, 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native app [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ManagedEnvironmentPrivateEndpointConnection(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.app.ManagedEnvironmentPrivateEndpointConnectionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.app.ManagedEnvironmentPrivateEndpointConnectionArgs.builder
    com.pulumi.azurenative.app.ManagedEnvironmentPrivateEndpointConnection(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Storage resource for managedEnvironment.
   * 
   * Uses Azure REST API version 2025-02-02-preview. In version 2.x of the Azure Native provider, it used API version 2022-10-01.
   * 
   * Other available API versions: 2022-10-01, 2022-11-01-preview, 2023-04-01-preview, 2023-05-01, 2023-05-02-preview, 2023-08-01-preview, 2023-11-02-preview, 2024-02-02-preview, 2024-03-01, 2024-08-02-preview, 2024-10-02-preview, 2025-01-01, 2025-07-01, 2025-10-02-preview, 2026-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native app [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ManagedEnvironmentsStorage(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.app.ManagedEnvironmentsStorageArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.app.ManagedEnvironmentsStorageArgs.builder
    com.pulumi.azurenative.app.ManagedEnvironmentsStorage(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
