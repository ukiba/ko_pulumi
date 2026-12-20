package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object domainregistration:
  /**
   * Information about a domain.
   * 
   * Uses Azure REST API version 2024-04-01. In version 2.x of the Azure Native provider, it used API version 2022-09-01.
   * 
   * Other available API versions: 2022-09-01, 2023-01-01, 2023-12-01, 2024-11-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native domainregistration [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Domain(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.domainregistration.DomainArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.domainregistration.DomainArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.domainregistration.Domain(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Domain ownership Identifier.
   * 
   * Uses Azure REST API version 2024-04-01. In version 2.x of the Azure Native provider, it used API version 2022-09-01.
   * 
   * Other available API versions: 2022-09-01, 2023-01-01, 2023-12-01, 2024-11-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native domainregistration [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def DomainOwnershipIdentifier(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.domainregistration.DomainOwnershipIdentifierArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.domainregistration.DomainOwnershipIdentifierArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    com.pulumi.azurenative.domainregistration.DomainOwnershipIdentifier(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object DomainregistrationFunctions:
    /**
     * Description for Get a domain.
     * 
     * Uses Azure REST API version 2024-04-01.
     * 
     * Other available API versions: 2022-09-01, 2023-01-01, 2023-12-01, 2024-11-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native domainregistration [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDomain(args: Endofunction[com.pulumi.azurenative.domainregistration.inputs.GetDomainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.domainregistration.outputs.GetDomainResult] =
      val argsBuilder = com.pulumi.azurenative.domainregistration.inputs.GetDomainArgs.builder
      com.pulumi.azurenative.domainregistration.DomainregistrationFunctions.getDomain(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Description for Get a domain.
     * 
     * Uses Azure REST API version 2024-04-01.
     * 
     * Other available API versions: 2022-09-01, 2023-01-01, 2023-12-01, 2024-11-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native domainregistration [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDomainPlain(args: Endofunction[com.pulumi.azurenative.domainregistration.inputs.GetDomainPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.domainregistration.outputs.GetDomainResult] =
      val argsBuilder = com.pulumi.azurenative.domainregistration.inputs.GetDomainPlainArgs.builder
      com.pulumi.azurenative.domainregistration.DomainregistrationFunctions.getDomainPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Description for Get ownership identifier for domain
     * 
     * Uses Azure REST API version 2024-04-01.
     * 
     * Other available API versions: 2022-09-01, 2023-01-01, 2023-12-01, 2024-11-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native domainregistration [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDomainOwnershipIdentifier(args: Endofunction[com.pulumi.azurenative.domainregistration.inputs.GetDomainOwnershipIdentifierArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.domainregistration.outputs.GetDomainOwnershipIdentifierResult] =
      val argsBuilder = com.pulumi.azurenative.domainregistration.inputs.GetDomainOwnershipIdentifierArgs.builder
      com.pulumi.azurenative.domainregistration.DomainregistrationFunctions.getDomainOwnershipIdentifier(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Description for Get ownership identifier for domain
     * 
     * Uses Azure REST API version 2024-04-01.
     * 
     * Other available API versions: 2022-09-01, 2023-01-01, 2023-12-01, 2024-11-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native domainregistration [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDomainOwnershipIdentifierPlain(args: Endofunction[com.pulumi.azurenative.domainregistration.inputs.GetDomainOwnershipIdentifierPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.domainregistration.outputs.GetDomainOwnershipIdentifierResult] =
      val argsBuilder = com.pulumi.azurenative.domainregistration.inputs.GetDomainOwnershipIdentifierPlainArgs.builder
      com.pulumi.azurenative.domainregistration.DomainregistrationFunctions.getDomainOwnershipIdentifierPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Description for Get domain name recommendations based on keywords.
     * 
     * Uses Azure REST API version 2024-04-01.
     * 
     * Other available API versions: 2022-09-01, 2023-01-01, 2023-12-01, 2024-11-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native domainregistration [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listDomainRecommendations(args: Endofunction[com.pulumi.azurenative.domainregistration.inputs.ListDomainRecommendationsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.domainregistration.outputs.ListDomainRecommendationsResult] =
      val argsBuilder = com.pulumi.azurenative.domainregistration.inputs.ListDomainRecommendationsArgs.builder
      com.pulumi.azurenative.domainregistration.DomainregistrationFunctions.listDomainRecommendations(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Description for Get domain name recommendations based on keywords.
     * 
     * Uses Azure REST API version 2024-04-01.
     * 
     * Other available API versions: 2022-09-01, 2023-01-01, 2023-12-01, 2024-11-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native domainregistration [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listDomainRecommendationsPlain(args: Endofunction[com.pulumi.azurenative.domainregistration.inputs.ListDomainRecommendationsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.domainregistration.outputs.ListDomainRecommendationsResult] =
      val argsBuilder = com.pulumi.azurenative.domainregistration.inputs.ListDomainRecommendationsPlainArgs.builder
      com.pulumi.azurenative.domainregistration.DomainregistrationFunctions.listDomainRecommendationsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Description for Gets all legal agreements that user needs to accept before purchasing a domain.
     * 
     * Uses Azure REST API version 2024-04-01.
     * 
     * Other available API versions: 2022-09-01, 2023-01-01, 2023-12-01, 2024-11-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native domainregistration [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listTopLevelDomainAgreements(args: Endofunction[com.pulumi.azurenative.domainregistration.inputs.ListTopLevelDomainAgreementsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.domainregistration.outputs.ListTopLevelDomainAgreementsResult] =
      val argsBuilder = com.pulumi.azurenative.domainregistration.inputs.ListTopLevelDomainAgreementsArgs.builder
      com.pulumi.azurenative.domainregistration.DomainregistrationFunctions.listTopLevelDomainAgreements(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Description for Gets all legal agreements that user needs to accept before purchasing a domain.
     * 
     * Uses Azure REST API version 2024-04-01.
     * 
     * Other available API versions: 2022-09-01, 2023-01-01, 2023-12-01, 2024-11-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native domainregistration [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listTopLevelDomainAgreementsPlain(args: Endofunction[com.pulumi.azurenative.domainregistration.inputs.ListTopLevelDomainAgreementsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.domainregistration.outputs.ListTopLevelDomainAgreementsResult] =
      val argsBuilder = com.pulumi.azurenative.domainregistration.inputs.ListTopLevelDomainAgreementsPlainArgs.builder
      com.pulumi.azurenative.domainregistration.DomainregistrationFunctions.listTopLevelDomainAgreementsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)
