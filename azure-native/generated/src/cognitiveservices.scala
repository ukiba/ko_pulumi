package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object cognitiveservices:
  /**
   * Cognitive Services account is an Azure resource representing the provisioned account, it&#39;s type, location and SKU.
   * 
   * Uses Azure REST API version 2025-06-01. In version 2.x of the Azure Native provider, it used API version 2023-05-01.
   * 
   * Other available API versions: 2023-05-01, 2023-10-01-preview, 2024-04-01-preview, 2024-06-01-preview, 2024-10-01, 2025-04-01-preview, 2025-07-01-preview, 2025-09-01, 2025-10-01-preview, 2025-12-01, 2026-01-15-preview, 2026-03-01, 2026-03-15-preview, 2026-05-01, 2026-05-15-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cognitiveservices [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Account(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.cognitiveservices.AccountArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.cognitiveservices.AccountArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.cognitiveservices.Account(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Azure Resource Manager resource envelope.
   * 
   * Uses Azure REST API version 2025-06-01.
   * 
   * Other available API versions: 2025-04-01-preview, 2025-07-01-preview, 2025-09-01, 2025-10-01-preview, 2025-12-01, 2026-01-15-preview, 2026-03-01, 2026-03-15-preview, 2026-05-01, 2026-05-15-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cognitiveservices [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def AccountCapabilityHost(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.cognitiveservices.AccountCapabilityHostArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.cognitiveservices.AccountCapabilityHostArgs.builder
    com.pulumi.azurenative.cognitiveservices.AccountCapabilityHost(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Connection base resource schema.
   * 
   * Uses Azure REST API version 2025-06-01.
   * 
   * Other available API versions: 2025-04-01-preview, 2025-07-01-preview, 2025-09-01, 2025-10-01-preview, 2025-12-01, 2026-01-15-preview, 2026-03-01, 2026-03-15-preview, 2026-05-01, 2026-05-15-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cognitiveservices [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def AccountConnection(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.cognitiveservices.AccountConnectionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.cognitiveservices.AccountConnectionArgs.builder
    com.pulumi.azurenative.cognitiveservices.AccountConnection(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Agent Application resource
   * 
   * Uses Azure REST API version 2025-10-01-preview.
   * 
   * Other available API versions: 2025-12-01, 2026-01-15-preview, 2026-03-01, 2026-03-15-preview, 2026-05-01, 2026-05-15-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cognitiveservices [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def AgentApplication(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.cognitiveservices.AgentApplicationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.cognitiveservices.AgentApplicationArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    com.pulumi.azurenative.cognitiveservices.AgentApplication(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Agent Deployment resource
   * 
   * Uses Azure REST API version 2025-10-01-preview.
   * 
   * Other available API versions: 2025-12-01, 2026-01-15-preview, 2026-03-01, 2026-03-15-preview, 2026-05-01, 2026-05-15-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cognitiveservices [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def AgentDeployment(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.cognitiveservices.AgentDeploymentArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.cognitiveservices.AgentDeploymentArgs.builder
    com.pulumi.azurenative.cognitiveservices.AgentDeployment(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object CognitiveservicesFunctions:
    /**
     * Returns a Cognitive Services account specified by the parameters.
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2023-05-01, 2023-10-01-preview, 2024-04-01-preview, 2024-06-01-preview, 2024-10-01, 2025-04-01-preview, 2025-07-01-preview, 2025-09-01, 2025-10-01-preview, 2025-12-01, 2026-01-15-preview, 2026-03-01, 2026-03-15-preview, 2026-05-01, 2026-05-15-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cognitiveservices [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAccount(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.GetAccountArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.cognitiveservices.outputs.GetAccountResult] =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.GetAccountArgs.builder
      com.pulumi.azurenative.cognitiveservices.CognitiveservicesFunctions.getAccount(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns a Cognitive Services account specified by the parameters.
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2023-05-01, 2023-10-01-preview, 2024-04-01-preview, 2024-06-01-preview, 2024-10-01, 2025-04-01-preview, 2025-07-01-preview, 2025-09-01, 2025-10-01-preview, 2025-12-01, 2026-01-15-preview, 2026-03-01, 2026-03-15-preview, 2026-05-01, 2026-05-15-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cognitiveservices [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAccountPlain(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.GetAccountPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.cognitiveservices.outputs.GetAccountResult] =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.GetAccountPlainArgs.builder
      com.pulumi.azurenative.cognitiveservices.CognitiveservicesFunctions.getAccountPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Azure Resource Manager resource envelope.
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2025-04-01-preview, 2025-07-01-preview, 2025-09-01, 2025-10-01-preview, 2025-12-01, 2026-01-15-preview, 2026-03-01, 2026-03-15-preview, 2026-05-01, 2026-05-15-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cognitiveservices [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAccountCapabilityHost(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.GetAccountCapabilityHostArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.cognitiveservices.outputs.GetAccountCapabilityHostResult] =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.GetAccountCapabilityHostArgs.builder
      com.pulumi.azurenative.cognitiveservices.CognitiveservicesFunctions.getAccountCapabilityHost(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Azure Resource Manager resource envelope.
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2025-04-01-preview, 2025-07-01-preview, 2025-09-01, 2025-10-01-preview, 2025-12-01, 2026-01-15-preview, 2026-03-01, 2026-03-15-preview, 2026-05-01, 2026-05-15-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cognitiveservices [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAccountCapabilityHostPlain(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.GetAccountCapabilityHostPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.cognitiveservices.outputs.GetAccountCapabilityHostResult] =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.GetAccountCapabilityHostPlainArgs.builder
      com.pulumi.azurenative.cognitiveservices.CognitiveservicesFunctions.getAccountCapabilityHostPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Connection base resource schema.
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2025-04-01-preview, 2025-07-01-preview, 2025-09-01, 2025-10-01-preview, 2025-12-01, 2026-01-15-preview, 2026-03-01, 2026-03-15-preview, 2026-05-01, 2026-05-15-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cognitiveservices [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAccountConnection(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.GetAccountConnectionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.cognitiveservices.outputs.GetAccountConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.GetAccountConnectionArgs.builder
      com.pulumi.azurenative.cognitiveservices.CognitiveservicesFunctions.getAccountConnection(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Connection base resource schema.
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2025-04-01-preview, 2025-07-01-preview, 2025-09-01, 2025-10-01-preview, 2025-12-01, 2026-01-15-preview, 2026-03-01, 2026-03-15-preview, 2026-05-01, 2026-05-15-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cognitiveservices [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAccountConnectionPlain(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.GetAccountConnectionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.cognitiveservices.outputs.GetAccountConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.GetAccountConnectionPlainArgs.builder
      com.pulumi.azurenative.cognitiveservices.CognitiveservicesFunctions.getAccountConnectionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets an Agent Application by name.
     * 
     * Uses Azure REST API version 2025-10-01-preview.
     * 
     * Other available API versions: 2025-12-01, 2026-01-15-preview, 2026-03-01, 2026-03-15-preview, 2026-05-01, 2026-05-15-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cognitiveservices [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAgentApplication(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.GetAgentApplicationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.cognitiveservices.outputs.GetAgentApplicationResult] =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.GetAgentApplicationArgs.builder
      com.pulumi.azurenative.cognitiveservices.CognitiveservicesFunctions.getAgentApplication(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets an Agent Application by name.
     * 
     * Uses Azure REST API version 2025-10-01-preview.
     * 
     * Other available API versions: 2025-12-01, 2026-01-15-preview, 2026-03-01, 2026-03-15-preview, 2026-05-01, 2026-05-15-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cognitiveservices [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAgentApplicationPlain(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.GetAgentApplicationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.cognitiveservices.outputs.GetAgentApplicationResult] =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.GetAgentApplicationPlainArgs.builder
      com.pulumi.azurenative.cognitiveservices.CognitiveservicesFunctions.getAgentApplicationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets an Agent Deployment by name.
     * 
     * Uses Azure REST API version 2025-10-01-preview.
     * 
     * Other available API versions: 2025-12-01, 2026-01-15-preview, 2026-03-01, 2026-03-15-preview, 2026-05-01, 2026-05-15-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cognitiveservices [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAgentDeployment(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.GetAgentDeploymentArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.cognitiveservices.outputs.GetAgentDeploymentResult] =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.GetAgentDeploymentArgs.builder
      com.pulumi.azurenative.cognitiveservices.CognitiveservicesFunctions.getAgentDeployment(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets an Agent Deployment by name.
     * 
     * Uses Azure REST API version 2025-10-01-preview.
     * 
     * Other available API versions: 2025-12-01, 2026-01-15-preview, 2026-03-01, 2026-03-15-preview, 2026-05-01, 2026-05-15-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cognitiveservices [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAgentDeploymentPlain(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.GetAgentDeploymentPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.cognitiveservices.outputs.GetAgentDeploymentResult] =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.GetAgentDeploymentPlainArgs.builder
      com.pulumi.azurenative.cognitiveservices.CognitiveservicesFunctions.getAgentDeploymentPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the specified commitmentPlans associated with the Cognitive Services account.
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2023-05-01, 2023-10-01-preview, 2024-04-01-preview, 2024-06-01-preview, 2024-10-01, 2025-04-01-preview, 2025-07-01-preview, 2025-09-01, 2025-10-01-preview, 2025-12-01, 2026-01-15-preview, 2026-03-01, 2026-03-15-preview, 2026-05-01, 2026-05-15-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cognitiveservices [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getCommitmentPlan(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.GetCommitmentPlanArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.cognitiveservices.outputs.GetCommitmentPlanResult] =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.GetCommitmentPlanArgs.builder
      com.pulumi.azurenative.cognitiveservices.CognitiveservicesFunctions.getCommitmentPlan(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the specified commitmentPlans associated with the Cognitive Services account.
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2023-05-01, 2023-10-01-preview, 2024-04-01-preview, 2024-06-01-preview, 2024-10-01, 2025-04-01-preview, 2025-07-01-preview, 2025-09-01, 2025-10-01-preview, 2025-12-01, 2026-01-15-preview, 2026-03-01, 2026-03-15-preview, 2026-05-01, 2026-05-15-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cognitiveservices [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getCommitmentPlanPlain(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.GetCommitmentPlanPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.cognitiveservices.outputs.GetCommitmentPlanResult] =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.GetCommitmentPlanPlainArgs.builder
      com.pulumi.azurenative.cognitiveservices.CognitiveservicesFunctions.getCommitmentPlanPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the association of the Cognitive Services commitment plan.
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2023-05-01, 2023-10-01-preview, 2024-04-01-preview, 2024-06-01-preview, 2024-10-01, 2025-04-01-preview, 2025-07-01-preview, 2025-09-01, 2025-10-01-preview, 2025-12-01, 2026-01-15-preview, 2026-03-01, 2026-03-15-preview, 2026-05-01, 2026-05-15-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cognitiveservices [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getCommitmentPlanAssociation(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.GetCommitmentPlanAssociationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.cognitiveservices.outputs.GetCommitmentPlanAssociationResult] =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.GetCommitmentPlanAssociationArgs.builder
      com.pulumi.azurenative.cognitiveservices.CognitiveservicesFunctions.getCommitmentPlanAssociation(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the association of the Cognitive Services commitment plan.
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2023-05-01, 2023-10-01-preview, 2024-04-01-preview, 2024-06-01-preview, 2024-10-01, 2025-04-01-preview, 2025-07-01-preview, 2025-09-01, 2025-10-01-preview, 2025-12-01, 2026-01-15-preview, 2026-03-01, 2026-03-15-preview, 2026-05-01, 2026-05-15-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cognitiveservices [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getCommitmentPlanAssociationPlain(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.GetCommitmentPlanAssociationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.cognitiveservices.outputs.GetCommitmentPlanAssociationResult] =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.GetCommitmentPlanAssociationPlainArgs.builder
      com.pulumi.azurenative.cognitiveservices.CognitiveservicesFunctions.getCommitmentPlanAssociationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the specified deployments associated with the Cognitive Services account.
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2023-05-01, 2023-10-01-preview, 2024-04-01-preview, 2024-06-01-preview, 2024-10-01, 2025-04-01-preview, 2025-07-01-preview, 2025-09-01, 2025-10-01-preview, 2025-12-01, 2026-01-15-preview, 2026-03-01, 2026-03-15-preview, 2026-05-01, 2026-05-15-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cognitiveservices [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDeployment(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.GetDeploymentArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.cognitiveservices.outputs.GetDeploymentResult] =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.GetDeploymentArgs.builder
      com.pulumi.azurenative.cognitiveservices.CognitiveservicesFunctions.getDeployment(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the specified deployments associated with the Cognitive Services account.
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2023-05-01, 2023-10-01-preview, 2024-04-01-preview, 2024-06-01-preview, 2024-10-01, 2025-04-01-preview, 2025-07-01-preview, 2025-09-01, 2025-10-01-preview, 2025-12-01, 2026-01-15-preview, 2026-03-01, 2026-03-15-preview, 2026-05-01, 2026-05-15-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cognitiveservices [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDeploymentPlain(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.GetDeploymentPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.cognitiveservices.outputs.GetDeploymentResult] =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.GetDeploymentPlainArgs.builder
      com.pulumi.azurenative.cognitiveservices.CognitiveservicesFunctions.getDeploymentPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the specified EncryptionScope associated with the Cognitive Services account.
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2023-10-01-preview, 2024-04-01-preview, 2024-06-01-preview, 2024-10-01, 2025-04-01-preview, 2025-07-01-preview, 2025-09-01, 2025-10-01-preview, 2025-12-01, 2026-01-15-preview, 2026-03-01, 2026-03-15-preview, 2026-05-01, 2026-05-15-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cognitiveservices [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getEncryptionScope(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.GetEncryptionScopeArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.cognitiveservices.outputs.GetEncryptionScopeResult] =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.GetEncryptionScopeArgs.builder
      com.pulumi.azurenative.cognitiveservices.CognitiveservicesFunctions.getEncryptionScope(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the specified EncryptionScope associated with the Cognitive Services account.
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2023-10-01-preview, 2024-04-01-preview, 2024-06-01-preview, 2024-10-01, 2025-04-01-preview, 2025-07-01-preview, 2025-09-01, 2025-10-01-preview, 2025-12-01, 2026-01-15-preview, 2026-03-01, 2026-03-15-preview, 2026-05-01, 2026-05-15-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cognitiveservices [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getEncryptionScopePlain(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.GetEncryptionScopePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.cognitiveservices.outputs.GetEncryptionScopeResult] =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.GetEncryptionScopePlainArgs.builder
      com.pulumi.azurenative.cognitiveservices.CognitiveservicesFunctions.getEncryptionScopePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get API for managed network settings of a cognitive services account.
     * 
     * Uses Azure REST API version 2026-01-15-preview.
     * 
     * Other available API versions: 2026-03-01, 2026-03-15-preview, 2026-05-01, 2026-05-15-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cognitiveservices [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getManagedNetworkSetting(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.GetManagedNetworkSettingArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.cognitiveservices.outputs.GetManagedNetworkSettingResult] =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.GetManagedNetworkSettingArgs.builder
      com.pulumi.azurenative.cognitiveservices.CognitiveservicesFunctions.getManagedNetworkSetting(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get API for managed network settings of a cognitive services account.
     * 
     * Uses Azure REST API version 2026-01-15-preview.
     * 
     * Other available API versions: 2026-03-01, 2026-03-15-preview, 2026-05-01, 2026-05-15-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cognitiveservices [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getManagedNetworkSettingPlain(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.GetManagedNetworkSettingPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.cognitiveservices.outputs.GetManagedNetworkSettingResult] =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.GetManagedNetworkSettingPlainArgs.builder
      com.pulumi.azurenative.cognitiveservices.CognitiveservicesFunctions.getManagedNetworkSettingPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * The GET API for retrieving a single outbound rule of the managed network associated with the cognitive services account.
     * 
     * Uses Azure REST API version 2025-10-01-preview.
     * 
     * Other available API versions: 2025-12-01, 2026-01-15-preview, 2026-03-01, 2026-03-15-preview, 2026-05-01, 2026-05-15-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cognitiveservices [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getOutboundRule(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.GetOutboundRuleArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.cognitiveservices.outputs.GetOutboundRuleResult] =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.GetOutboundRuleArgs.builder
      com.pulumi.azurenative.cognitiveservices.CognitiveservicesFunctions.getOutboundRule(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * The GET API for retrieving a single outbound rule of the managed network associated with the cognitive services account.
     * 
     * Uses Azure REST API version 2025-10-01-preview.
     * 
     * Other available API versions: 2025-12-01, 2026-01-15-preview, 2026-03-01, 2026-03-15-preview, 2026-05-01, 2026-05-15-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cognitiveservices [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getOutboundRulePlain(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.GetOutboundRulePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.cognitiveservices.outputs.GetOutboundRuleResult] =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.GetOutboundRulePlainArgs.builder
      com.pulumi.azurenative.cognitiveservices.CognitiveservicesFunctions.getOutboundRulePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the specified private endpoint connection associated with the Cognitive Services account.
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2023-05-01, 2023-10-01-preview, 2024-04-01-preview, 2024-06-01-preview, 2024-10-01, 2025-04-01-preview, 2025-07-01-preview, 2025-09-01, 2025-10-01-preview, 2025-12-01, 2026-01-15-preview, 2026-03-01, 2026-03-15-preview, 2026-05-01, 2026-05-15-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cognitiveservices [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPrivateEndpointConnection(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.GetPrivateEndpointConnectionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.cognitiveservices.outputs.GetPrivateEndpointConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.GetPrivateEndpointConnectionArgs.builder
      com.pulumi.azurenative.cognitiveservices.CognitiveservicesFunctions.getPrivateEndpointConnection(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the specified private endpoint connection associated with the Cognitive Services account.
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2023-05-01, 2023-10-01-preview, 2024-04-01-preview, 2024-06-01-preview, 2024-10-01, 2025-04-01-preview, 2025-07-01-preview, 2025-09-01, 2025-10-01-preview, 2025-12-01, 2026-01-15-preview, 2026-03-01, 2026-03-15-preview, 2026-05-01, 2026-05-15-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cognitiveservices [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPrivateEndpointConnectionPlain(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.GetPrivateEndpointConnectionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.cognitiveservices.outputs.GetPrivateEndpointConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.GetPrivateEndpointConnectionPlainArgs.builder
      com.pulumi.azurenative.cognitiveservices.CognitiveservicesFunctions.getPrivateEndpointConnectionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Returns a Cognitive Services project specified by the parameters.
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2025-04-01-preview, 2025-07-01-preview, 2025-09-01, 2025-10-01-preview, 2025-12-01, 2026-01-15-preview, 2026-03-01, 2026-03-15-preview, 2026-05-01, 2026-05-15-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cognitiveservices [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getProject(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.GetProjectArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.cognitiveservices.outputs.GetProjectResult] =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.GetProjectArgs.builder
      com.pulumi.azurenative.cognitiveservices.CognitiveservicesFunctions.getProject(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns a Cognitive Services project specified by the parameters.
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2025-04-01-preview, 2025-07-01-preview, 2025-09-01, 2025-10-01-preview, 2025-12-01, 2026-01-15-preview, 2026-03-01, 2026-03-15-preview, 2026-05-01, 2026-05-15-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cognitiveservices [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getProjectPlain(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.GetProjectPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.cognitiveservices.outputs.GetProjectResult] =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.GetProjectPlainArgs.builder
      com.pulumi.azurenative.cognitiveservices.CognitiveservicesFunctions.getProjectPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Azure Resource Manager resource envelope for Project CapabilityHost.
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2025-04-01-preview, 2025-07-01-preview, 2025-09-01, 2025-10-01-preview, 2025-12-01, 2026-01-15-preview, 2026-03-01, 2026-03-15-preview, 2026-05-01, 2026-05-15-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cognitiveservices [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getProjectCapabilityHost(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.GetProjectCapabilityHostArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.cognitiveservices.outputs.GetProjectCapabilityHostResult] =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.GetProjectCapabilityHostArgs.builder
      com.pulumi.azurenative.cognitiveservices.CognitiveservicesFunctions.getProjectCapabilityHost(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Azure Resource Manager resource envelope for Project CapabilityHost.
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2025-04-01-preview, 2025-07-01-preview, 2025-09-01, 2025-10-01-preview, 2025-12-01, 2026-01-15-preview, 2026-03-01, 2026-03-15-preview, 2026-05-01, 2026-05-15-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cognitiveservices [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getProjectCapabilityHostPlain(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.GetProjectCapabilityHostPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.cognitiveservices.outputs.GetProjectCapabilityHostResult] =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.GetProjectCapabilityHostPlainArgs.builder
      com.pulumi.azurenative.cognitiveservices.CognitiveservicesFunctions.getProjectCapabilityHostPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Connection base resource schema.
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2025-04-01-preview, 2025-07-01-preview, 2025-09-01, 2025-10-01-preview, 2025-12-01, 2026-01-15-preview, 2026-03-01, 2026-03-15-preview, 2026-05-01, 2026-05-15-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cognitiveservices [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getProjectConnection(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.GetProjectConnectionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.cognitiveservices.outputs.GetProjectConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.GetProjectConnectionArgs.builder
      com.pulumi.azurenative.cognitiveservices.CognitiveservicesFunctions.getProjectConnection(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Connection base resource schema.
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2025-04-01-preview, 2025-07-01-preview, 2025-09-01, 2025-10-01-preview, 2025-12-01, 2026-01-15-preview, 2026-03-01, 2026-03-15-preview, 2026-05-01, 2026-05-15-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cognitiveservices [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getProjectConnectionPlain(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.GetProjectConnectionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.cognitiveservices.outputs.GetProjectConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.GetProjectConnectionPlainArgs.builder
      com.pulumi.azurenative.cognitiveservices.CognitiveservicesFunctions.getProjectConnectionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the specified custom blocklist associated with the Azure OpenAI account.
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2023-10-01-preview, 2024-04-01-preview, 2024-06-01-preview, 2024-10-01, 2025-04-01-preview, 2025-07-01-preview, 2025-09-01, 2025-10-01-preview, 2025-12-01, 2026-01-15-preview, 2026-03-01, 2026-03-15-preview, 2026-05-01, 2026-05-15-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cognitiveservices [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getRaiBlocklist(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.GetRaiBlocklistArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.cognitiveservices.outputs.GetRaiBlocklistResult] =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.GetRaiBlocklistArgs.builder
      com.pulumi.azurenative.cognitiveservices.CognitiveservicesFunctions.getRaiBlocklist(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the specified custom blocklist associated with the Azure OpenAI account.
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2023-10-01-preview, 2024-04-01-preview, 2024-06-01-preview, 2024-10-01, 2025-04-01-preview, 2025-07-01-preview, 2025-09-01, 2025-10-01-preview, 2025-12-01, 2026-01-15-preview, 2026-03-01, 2026-03-15-preview, 2026-05-01, 2026-05-15-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cognitiveservices [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getRaiBlocklistPlain(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.GetRaiBlocklistPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.cognitiveservices.outputs.GetRaiBlocklistResult] =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.GetRaiBlocklistPlainArgs.builder
      com.pulumi.azurenative.cognitiveservices.CognitiveservicesFunctions.getRaiBlocklistPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the specified custom blocklist Item associated with the custom blocklist.
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2023-10-01-preview, 2024-04-01-preview, 2024-06-01-preview, 2024-10-01, 2025-04-01-preview, 2025-07-01-preview, 2025-09-01, 2025-10-01-preview, 2025-12-01, 2026-01-15-preview, 2026-03-01, 2026-03-15-preview, 2026-05-01, 2026-05-15-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cognitiveservices [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getRaiBlocklistItem(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.GetRaiBlocklistItemArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.cognitiveservices.outputs.GetRaiBlocklistItemResult] =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.GetRaiBlocklistItemArgs.builder
      com.pulumi.azurenative.cognitiveservices.CognitiveservicesFunctions.getRaiBlocklistItem(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the specified custom blocklist Item associated with the custom blocklist.
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2023-10-01-preview, 2024-04-01-preview, 2024-06-01-preview, 2024-10-01, 2025-04-01-preview, 2025-07-01-preview, 2025-09-01, 2025-10-01-preview, 2025-12-01, 2026-01-15-preview, 2026-03-01, 2026-03-15-preview, 2026-05-01, 2026-05-15-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cognitiveservices [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getRaiBlocklistItemPlain(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.GetRaiBlocklistItemPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.cognitiveservices.outputs.GetRaiBlocklistItemResult] =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.GetRaiBlocklistItemPlainArgs.builder
      com.pulumi.azurenative.cognitiveservices.CognitiveservicesFunctions.getRaiBlocklistItemPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the specified external safety provider associated with the Subscription
     * 
     * Uses Azure REST API version 2025-10-01-preview.
     * 
     * Other available API versions: 2025-12-01, 2026-01-15-preview, 2026-03-01, 2026-03-15-preview, 2026-05-01, 2026-05-15-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cognitiveservices [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getRaiExternalSafetyProvider(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.GetRaiExternalSafetyProviderArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.cognitiveservices.outputs.GetRaiExternalSafetyProviderResult] =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.GetRaiExternalSafetyProviderArgs.builder
      com.pulumi.azurenative.cognitiveservices.CognitiveservicesFunctions.getRaiExternalSafetyProvider(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the specified external safety provider associated with the Subscription
     * 
     * Uses Azure REST API version 2025-10-01-preview.
     * 
     * Other available API versions: 2025-12-01, 2026-01-15-preview, 2026-03-01, 2026-03-15-preview, 2026-05-01, 2026-05-15-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cognitiveservices [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getRaiExternalSafetyProviderPlain(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.GetRaiExternalSafetyProviderPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.cognitiveservices.outputs.GetRaiExternalSafetyProviderResult] =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.GetRaiExternalSafetyProviderPlainArgs.builder
      com.pulumi.azurenative.cognitiveservices.CognitiveservicesFunctions.getRaiExternalSafetyProviderPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the specified Content Filters associated with the Azure OpenAI account.
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2023-10-01-preview, 2024-04-01-preview, 2024-06-01-preview, 2024-10-01, 2025-04-01-preview, 2025-07-01-preview, 2025-09-01, 2025-10-01-preview, 2025-12-01, 2026-01-15-preview, 2026-03-01, 2026-03-15-preview, 2026-05-01, 2026-05-15-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cognitiveservices [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getRaiPolicy(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.GetRaiPolicyArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.cognitiveservices.outputs.GetRaiPolicyResult] =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.GetRaiPolicyArgs.builder
      com.pulumi.azurenative.cognitiveservices.CognitiveservicesFunctions.getRaiPolicy(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the specified Content Filters associated with the Azure OpenAI account.
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2023-10-01-preview, 2024-04-01-preview, 2024-06-01-preview, 2024-10-01, 2025-04-01-preview, 2025-07-01-preview, 2025-09-01, 2025-10-01-preview, 2025-12-01, 2026-01-15-preview, 2026-03-01, 2026-03-15-preview, 2026-05-01, 2026-05-15-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cognitiveservices [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getRaiPolicyPlain(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.GetRaiPolicyPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.cognitiveservices.outputs.GetRaiPolicyResult] =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.GetRaiPolicyPlainArgs.builder
      com.pulumi.azurenative.cognitiveservices.CognitiveservicesFunctions.getRaiPolicyPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the specified RAI Tool Label associated with the Azure OpenAI account.
     * 
     * Uses Azure REST API version 2025-10-01-preview.
     * 
     * Other available API versions: 2025-12-01, 2026-01-15-preview, 2026-03-01, 2026-03-15-preview, 2026-05-01, 2026-05-15-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cognitiveservices [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getRaiToolLabel(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.GetRaiToolLabelArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.cognitiveservices.outputs.GetRaiToolLabelResult] =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.GetRaiToolLabelArgs.builder
      com.pulumi.azurenative.cognitiveservices.CognitiveservicesFunctions.getRaiToolLabel(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the specified RAI Tool Label associated with the Azure OpenAI account.
     * 
     * Uses Azure REST API version 2025-10-01-preview.
     * 
     * Other available API versions: 2025-12-01, 2026-01-15-preview, 2026-03-01, 2026-03-15-preview, 2026-05-01, 2026-05-15-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cognitiveservices [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getRaiToolLabelPlain(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.GetRaiToolLabelPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.cognitiveservices.outputs.GetRaiToolLabelResult] =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.GetRaiToolLabelPlainArgs.builder
      com.pulumi.azurenative.cognitiveservices.CognitiveservicesFunctions.getRaiToolLabelPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the specified custom topic associated with the Azure OpenAI account.
     * 
     * Uses Azure REST API version 2025-07-01-preview.
     * 
     * Other available API versions: 2025-09-01, 2025-10-01-preview, 2025-12-01, 2026-01-15-preview, 2026-03-01, 2026-03-15-preview, 2026-05-01, 2026-05-15-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cognitiveservices [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getRaiTopic(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.GetRaiTopicArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.cognitiveservices.outputs.GetRaiTopicResult] =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.GetRaiTopicArgs.builder
      com.pulumi.azurenative.cognitiveservices.CognitiveservicesFunctions.getRaiTopic(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the specified custom topic associated with the Azure OpenAI account.
     * 
     * Uses Azure REST API version 2025-07-01-preview.
     * 
     * Other available API versions: 2025-09-01, 2025-10-01-preview, 2025-12-01, 2026-01-15-preview, 2026-03-01, 2026-03-15-preview, 2026-05-01, 2026-05-15-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cognitiveservices [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getRaiTopicPlain(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.GetRaiTopicPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.cognitiveservices.outputs.GetRaiTopicResult] =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.GetRaiTopicPlainArgs.builder
      com.pulumi.azurenative.cognitiveservices.CognitiveservicesFunctions.getRaiTopicPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Returns a Cognitive Services commitment plan specified by the parameters.
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2023-05-01, 2023-10-01-preview, 2024-04-01-preview, 2024-06-01-preview, 2024-10-01, 2025-04-01-preview, 2025-07-01-preview, 2025-09-01, 2025-10-01-preview, 2025-12-01, 2026-01-15-preview, 2026-03-01, 2026-03-15-preview, 2026-05-01, 2026-05-15-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cognitiveservices [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSharedCommitmentPlan(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.GetSharedCommitmentPlanArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.cognitiveservices.outputs.GetSharedCommitmentPlanResult] =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.GetSharedCommitmentPlanArgs.builder
      com.pulumi.azurenative.cognitiveservices.CognitiveservicesFunctions.getSharedCommitmentPlan(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns a Cognitive Services commitment plan specified by the parameters.
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2023-05-01, 2023-10-01-preview, 2024-04-01-preview, 2024-06-01-preview, 2024-10-01, 2025-04-01-preview, 2025-07-01-preview, 2025-09-01, 2025-10-01-preview, 2025-12-01, 2026-01-15-preview, 2026-03-01, 2026-03-15-preview, 2026-05-01, 2026-05-15-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cognitiveservices [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSharedCommitmentPlanPlain(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.GetSharedCommitmentPlanPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.cognitiveservices.outputs.GetSharedCommitmentPlanResult] =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.GetSharedCommitmentPlanPlainArgs.builder
      com.pulumi.azurenative.cognitiveservices.CognitiveservicesFunctions.getSharedCommitmentPlanPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the specified Content Filters associated with the Subscription.
     * 
     * Uses Azure REST API version 2025-10-01-preview.
     * 
     * Other available API versions: 2025-12-01, 2026-01-15-preview, 2026-03-01, 2026-03-15-preview, 2026-05-01, 2026-05-15-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cognitiveservices [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSubscriptionRaiPolicy(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.GetSubscriptionRaiPolicyArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.cognitiveservices.outputs.GetSubscriptionRaiPolicyResult] =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.GetSubscriptionRaiPolicyArgs.builder
      com.pulumi.azurenative.cognitiveservices.CognitiveservicesFunctions.getSubscriptionRaiPolicy(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the specified Content Filters associated with the Subscription.
     * 
     * Uses Azure REST API version 2025-10-01-preview.
     * 
     * Other available API versions: 2025-12-01, 2026-01-15-preview, 2026-03-01, 2026-03-15-preview, 2026-05-01, 2026-05-15-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cognitiveservices [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSubscriptionRaiPolicyPlain(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.GetSubscriptionRaiPolicyPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.cognitiveservices.outputs.GetSubscriptionRaiPolicyResult] =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.GetSubscriptionRaiPolicyPlainArgs.builder
      com.pulumi.azurenative.cognitiveservices.CognitiveservicesFunctions.getSubscriptionRaiPolicyPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Lists the account keys for the specified Cognitive Services account.
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2023-05-01, 2023-10-01-preview, 2024-04-01-preview, 2024-06-01-preview, 2024-10-01, 2025-04-01-preview, 2025-07-01-preview, 2025-09-01, 2025-10-01-preview, 2025-12-01, 2026-01-15-preview, 2026-03-01, 2026-03-15-preview, 2026-05-01, 2026-05-15-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cognitiveservices [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listAccountKeys(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.ListAccountKeysArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.cognitiveservices.outputs.ListAccountKeysResult] =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.ListAccountKeysArgs.builder
      com.pulumi.azurenative.cognitiveservices.CognitiveservicesFunctions.listAccountKeys(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Lists the account keys for the specified Cognitive Services account.
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2023-05-01, 2023-10-01-preview, 2024-04-01-preview, 2024-06-01-preview, 2024-10-01, 2025-04-01-preview, 2025-07-01-preview, 2025-09-01, 2025-10-01-preview, 2025-12-01, 2026-01-15-preview, 2026-03-01, 2026-03-15-preview, 2026-05-01, 2026-05-15-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cognitiveservices [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listAccountKeysPlain(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.ListAccountKeysPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.cognitiveservices.outputs.ListAccountKeysResult] =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.ListAccountKeysPlainArgs.builder
      com.pulumi.azurenative.cognitiveservices.CognitiveservicesFunctions.listAccountKeysPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Lists agents for an Agent Application.
     * 
     * Uses Azure REST API version 2025-10-01-preview.
     * 
     * Other available API versions: 2025-12-01, 2026-01-15-preview, 2026-03-01, 2026-03-15-preview, 2026-05-01, 2026-05-15-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cognitiveservices [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listAgentApplicationAgents(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.ListAgentApplicationAgentsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.cognitiveservices.outputs.ListAgentApplicationAgentsResult] =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.ListAgentApplicationAgentsArgs.builder
      com.pulumi.azurenative.cognitiveservices.CognitiveservicesFunctions.listAgentApplicationAgents(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Lists agents for an Agent Application.
     * 
     * Uses Azure REST API version 2025-10-01-preview.
     * 
     * Other available API versions: 2025-12-01, 2026-01-15-preview, 2026-03-01, 2026-03-15-preview, 2026-05-01, 2026-05-15-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cognitiveservices [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listAgentApplicationAgentsPlain(args: Endofunction[com.pulumi.azurenative.cognitiveservices.inputs.ListAgentApplicationAgentsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.cognitiveservices.outputs.ListAgentApplicationAgentsResult] =
      val argsBuilder = com.pulumi.azurenative.cognitiveservices.inputs.ListAgentApplicationAgentsPlainArgs.builder
      com.pulumi.azurenative.cognitiveservices.CognitiveservicesFunctions.listAgentApplicationAgentsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * Cognitive Services account commitment plan.
   * 
   * Uses Azure REST API version 2025-06-01. In version 2.x of the Azure Native provider, it used API version 2023-05-01.
   * 
   * Other available API versions: 2023-05-01, 2023-10-01-preview, 2024-04-01-preview, 2024-06-01-preview, 2024-10-01, 2025-04-01-preview, 2025-07-01-preview, 2025-09-01, 2025-10-01-preview, 2025-12-01, 2026-01-15-preview, 2026-03-01, 2026-03-15-preview, 2026-05-01, 2026-05-15-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cognitiveservices [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def CommitmentPlan(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.cognitiveservices.CommitmentPlanArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.cognitiveservices.CommitmentPlanArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.cognitiveservices.CommitmentPlan(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The commitment plan association.
   * 
   * Uses Azure REST API version 2025-06-01. In version 2.x of the Azure Native provider, it used API version 2023-05-01.
   * 
   * Other available API versions: 2023-05-01, 2023-10-01-preview, 2024-04-01-preview, 2024-06-01-preview, 2024-10-01, 2025-04-01-preview, 2025-07-01-preview, 2025-09-01, 2025-10-01-preview, 2025-12-01, 2026-01-15-preview, 2026-03-01, 2026-03-15-preview, 2026-05-01, 2026-05-15-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cognitiveservices [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def CommitmentPlanAssociation(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.cognitiveservices.CommitmentPlanAssociationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.cognitiveservices.CommitmentPlanAssociationArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.cognitiveservices.CommitmentPlanAssociation(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Cognitive Services account deployment.
   * 
   * Uses Azure REST API version 2025-06-01. In version 2.x of the Azure Native provider, it used API version 2023-05-01.
   * 
   * Other available API versions: 2023-05-01, 2023-10-01-preview, 2024-04-01-preview, 2024-06-01-preview, 2024-10-01, 2025-04-01-preview, 2025-07-01-preview, 2025-09-01, 2025-10-01-preview, 2025-12-01, 2026-01-15-preview, 2026-03-01, 2026-03-15-preview, 2026-05-01, 2026-05-15-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cognitiveservices [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Deployment(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.cognitiveservices.DeploymentArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.cognitiveservices.DeploymentArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.cognitiveservices.Deployment(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Cognitive Services EncryptionScope
   * 
   * Uses Azure REST API version 2025-06-01. In version 2.x of the Azure Native provider, it used API version 2023-10-01-preview.
   * 
   * Other available API versions: 2023-10-01-preview, 2024-04-01-preview, 2024-06-01-preview, 2024-10-01, 2025-04-01-preview, 2025-07-01-preview, 2025-09-01, 2025-10-01-preview, 2025-12-01, 2026-01-15-preview, 2026-03-01, 2026-03-15-preview, 2026-05-01, 2026-05-15-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cognitiveservices [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def EncryptionScope(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.cognitiveservices.EncryptionScopeArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.cognitiveservices.EncryptionScopeArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.cognitiveservices.EncryptionScope(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Concrete proxy resource types can be created by aliasing this type using a specific property type.
   * 
   * Uses Azure REST API version 2026-01-15-preview.
   * 
   * Other available API versions: 2026-03-01, 2026-03-15-preview, 2026-05-01, 2026-05-15-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cognitiveservices [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ManagedNetworkSetting(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.cognitiveservices.ManagedNetworkSettingArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.cognitiveservices.ManagedNetworkSettingArgs.builder
    com.pulumi.azurenative.cognitiveservices.ManagedNetworkSetting(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Concrete proxy resource types can be created by aliasing this type using a specific property type.
   * 
   * Uses Azure REST API version 2025-10-01-preview.
   * 
   * Other available API versions: 2025-12-01, 2026-01-15-preview, 2026-03-01, 2026-03-15-preview, 2026-05-01, 2026-05-15-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cognitiveservices [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def OutboundRule(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.cognitiveservices.OutboundRuleArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.cognitiveservices.OutboundRuleArgs.builder
    com.pulumi.azurenative.cognitiveservices.OutboundRule(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The Private Endpoint Connection resource.
   * 
   * Uses Azure REST API version 2025-06-01. In version 2.x of the Azure Native provider, it used API version 2023-05-01.
   * 
   * Other available API versions: 2023-05-01, 2023-10-01-preview, 2024-04-01-preview, 2024-06-01-preview, 2024-10-01, 2025-04-01-preview, 2025-07-01-preview, 2025-09-01, 2025-10-01-preview, 2025-12-01, 2026-01-15-preview, 2026-03-01, 2026-03-15-preview, 2026-05-01, 2026-05-15-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cognitiveservices [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def PrivateEndpointConnection(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.cognitiveservices.PrivateEndpointConnectionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.cognitiveservices.PrivateEndpointConnectionArgs.builder
    com.pulumi.azurenative.cognitiveservices.PrivateEndpointConnection(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Cognitive Services project is an Azure resource representing the provisioned account&#39;s project, it&#39;s type, location and SKU.
   * 
   * Uses Azure REST API version 2025-06-01.
   * 
   * Other available API versions: 2025-04-01-preview, 2025-07-01-preview, 2025-09-01, 2025-10-01-preview, 2025-12-01, 2026-01-15-preview, 2026-03-01, 2026-03-15-preview, 2026-05-01, 2026-05-15-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cognitiveservices [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Project(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.cognitiveservices.ProjectArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.cognitiveservices.ProjectArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.cognitiveservices.Project(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Azure Resource Manager resource envelope for Project CapabilityHost.
   * 
   * Uses Azure REST API version 2025-06-01.
   * 
   * Other available API versions: 2025-04-01-preview, 2025-07-01-preview, 2025-09-01, 2025-10-01-preview, 2025-12-01, 2026-01-15-preview, 2026-03-01, 2026-03-15-preview, 2026-05-01, 2026-05-15-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cognitiveservices [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ProjectCapabilityHost(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.cognitiveservices.ProjectCapabilityHostArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.cognitiveservices.ProjectCapabilityHostArgs.builder
    com.pulumi.azurenative.cognitiveservices.ProjectCapabilityHost(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Connection base resource schema.
   * 
   * Uses Azure REST API version 2025-06-01.
   * 
   * Other available API versions: 2025-04-01-preview, 2025-07-01-preview, 2025-09-01, 2025-10-01-preview, 2025-12-01, 2026-01-15-preview, 2026-03-01, 2026-03-15-preview, 2026-05-01, 2026-05-15-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cognitiveservices [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ProjectConnection(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.cognitiveservices.ProjectConnectionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.cognitiveservices.ProjectConnectionArgs.builder
    com.pulumi.azurenative.cognitiveservices.ProjectConnection(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Cognitive Services RaiBlocklist.
   * 
   * Uses Azure REST API version 2025-06-01. In version 2.x of the Azure Native provider, it used API version 2023-10-01-preview.
   * 
   * Other available API versions: 2023-10-01-preview, 2024-04-01-preview, 2024-06-01-preview, 2024-10-01, 2025-04-01-preview, 2025-07-01-preview, 2025-09-01, 2025-10-01-preview, 2025-12-01, 2026-01-15-preview, 2026-03-01, 2026-03-15-preview, 2026-05-01, 2026-05-15-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cognitiveservices [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def RaiBlocklist(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.cognitiveservices.RaiBlocklistArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.cognitiveservices.RaiBlocklistArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.cognitiveservices.RaiBlocklist(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Cognitive Services RaiBlocklist Item.
   * 
   * Uses Azure REST API version 2025-06-01. In version 2.x of the Azure Native provider, it used API version 2023-10-01-preview.
   * 
   * Other available API versions: 2023-10-01-preview, 2024-04-01-preview, 2024-06-01-preview, 2024-10-01, 2025-04-01-preview, 2025-07-01-preview, 2025-09-01, 2025-10-01-preview, 2025-12-01, 2026-01-15-preview, 2026-03-01, 2026-03-15-preview, 2026-05-01, 2026-05-15-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cognitiveservices [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def RaiBlocklistItem(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.cognitiveservices.RaiBlocklistItemArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.cognitiveservices.RaiBlocklistItemArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.cognitiveservices.RaiBlocklistItem(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Cognitive Services Rai External Safety provider Schema.
   * 
   * Uses Azure REST API version 2025-10-01-preview.
   * 
   * Other available API versions: 2025-12-01, 2026-01-15-preview, 2026-03-01, 2026-03-15-preview, 2026-05-01, 2026-05-15-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cognitiveservices [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def RaiExternalSafetyProvider(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.cognitiveservices.RaiExternalSafetyProviderArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.cognitiveservices.RaiExternalSafetyProviderArgs.builder
    com.pulumi.azurenative.cognitiveservices.RaiExternalSafetyProvider(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Cognitive Services RaiPolicy.
   * 
   * Uses Azure REST API version 2025-06-01. In version 2.x of the Azure Native provider, it used API version 2023-10-01-preview.
   * 
   * Other available API versions: 2023-10-01-preview, 2024-04-01-preview, 2024-06-01-preview, 2024-10-01, 2025-04-01-preview, 2025-07-01-preview, 2025-09-01, 2025-10-01-preview, 2025-12-01, 2026-01-15-preview, 2026-03-01, 2026-03-15-preview, 2026-05-01, 2026-05-15-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cognitiveservices [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def RaiPolicy(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.cognitiveservices.RaiPolicyArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.cognitiveservices.RaiPolicyArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.cognitiveservices.RaiPolicy(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Cognitive Services RAI Tool Label resource.
   * 
   * Uses Azure REST API version 2025-10-01-preview.
   * 
   * Other available API versions: 2025-12-01, 2026-01-15-preview, 2026-03-01, 2026-03-15-preview, 2026-05-01, 2026-05-15-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cognitiveservices [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def RaiToolLabel(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.cognitiveservices.RaiToolLabelArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.cognitiveservices.RaiToolLabelArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.cognitiveservices.RaiToolLabel(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Cognitive Services Rai Topic.
   * 
   * Uses Azure REST API version 2025-07-01-preview.
   * 
   * Other available API versions: 2025-09-01, 2025-10-01-preview, 2025-12-01, 2026-01-15-preview, 2026-03-01, 2026-03-15-preview, 2026-05-01, 2026-05-15-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cognitiveservices [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def RaiTopic(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.cognitiveservices.RaiTopicArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.cognitiveservices.RaiTopicArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.cognitiveservices.RaiTopic(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Cognitive Services account commitment plan.
   * 
   * Uses Azure REST API version 2025-06-01. In version 2.x of the Azure Native provider, it used API version 2023-05-01.
   * 
   * Other available API versions: 2023-05-01, 2023-10-01-preview, 2024-04-01-preview, 2024-06-01-preview, 2024-10-01, 2025-04-01-preview, 2025-07-01-preview, 2025-09-01, 2025-10-01-preview, 2025-12-01, 2026-01-15-preview, 2026-03-01, 2026-03-15-preview, 2026-05-01, 2026-05-15-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cognitiveservices [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def SharedCommitmentPlan(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.cognitiveservices.SharedCommitmentPlanArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.cognitiveservices.SharedCommitmentPlanArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.cognitiveservices.SharedCommitmentPlan(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Cognitive Services RaiPolicy.
   * 
   * Uses Azure REST API version 2025-10-01-preview.
   * 
   * Other available API versions: 2025-12-01, 2026-01-15-preview, 2026-03-01, 2026-03-15-preview, 2026-05-01, 2026-05-15-preview, 2026-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native cognitiveservices [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def SubscriptionRaiPolicy(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.cognitiveservices.SubscriptionRaiPolicyArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.cognitiveservices.SubscriptionRaiPolicyArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.cognitiveservices.SubscriptionRaiPolicy(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
