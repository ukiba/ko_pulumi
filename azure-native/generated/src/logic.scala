package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object logic:
  /**
   * The integration account.
   * 
   * Uses Azure REST API version 2019-05-01. In version 2.x of the Azure Native provider, it used API version 2019-05-01.
   * 
   * Other available API versions: 2015-08-01-preview, 2016-06-01, 2018-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native logic [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def IntegrationAccount(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.logic.IntegrationAccountArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.logic.IntegrationAccountArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.logic.IntegrationAccount(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The integration account agreement.
   * 
   * Uses Azure REST API version 2019-05-01. In version 2.x of the Azure Native provider, it used API version 2019-05-01.
   * 
   * Other available API versions: 2015-08-01-preview, 2018-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native logic [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def IntegrationAccountAgreement(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.logic.IntegrationAccountAgreementArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.logic.IntegrationAccountAgreementArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.logic.IntegrationAccountAgreement(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The assembly definition.
   * 
   * Uses Azure REST API version 2019-05-01. In version 2.x of the Azure Native provider, it used API version 2019-05-01.
   * 
   * Other available API versions: 2016-06-01, 2018-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native logic [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def IntegrationAccountAssembly(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.logic.IntegrationAccountAssemblyArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.logic.IntegrationAccountAssemblyArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.logic.IntegrationAccountAssembly(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The batch configuration resource definition.
   * 
   * Uses Azure REST API version 2019-05-01. In version 2.x of the Azure Native provider, it used API version 2019-05-01.
   * 
   * Other available API versions: 2016-06-01, 2018-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native logic [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def IntegrationAccountBatchConfiguration(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.logic.IntegrationAccountBatchConfigurationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.logic.IntegrationAccountBatchConfigurationArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.logic.IntegrationAccountBatchConfiguration(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The integration account certificate.
   * 
   * Uses Azure REST API version 2019-05-01. In version 2.x of the Azure Native provider, it used API version 2019-05-01.
   * 
   * Other available API versions: 2015-08-01-preview, 2018-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native logic [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def IntegrationAccountCertificate(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.logic.IntegrationAccountCertificateArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.logic.IntegrationAccountCertificateArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.logic.IntegrationAccountCertificate(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The integration account map.
   * 
   * Uses Azure REST API version 2019-05-01. In version 2.x of the Azure Native provider, it used API version 2019-05-01.
   * 
   * Other available API versions: 2015-08-01-preview, 2018-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native logic [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def IntegrationAccountMap(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.logic.IntegrationAccountMapArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.logic.IntegrationAccountMapArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.logic.IntegrationAccountMap(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The integration account partner.
   * 
   * Uses Azure REST API version 2019-05-01. In version 2.x of the Azure Native provider, it used API version 2019-05-01.
   * 
   * Other available API versions: 2015-08-01-preview, 2018-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native logic [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def IntegrationAccountPartner(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.logic.IntegrationAccountPartnerArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.logic.IntegrationAccountPartnerArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.logic.IntegrationAccountPartner(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The integration account schema.
   * 
   * Uses Azure REST API version 2019-05-01. In version 2.x of the Azure Native provider, it used API version 2019-05-01.
   * 
   * Other available API versions: 2015-08-01-preview, 2018-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native logic [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def IntegrationAccountSchema(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.logic.IntegrationAccountSchemaArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.logic.IntegrationAccountSchemaArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.logic.IntegrationAccountSchema(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The integration account session.
   * 
   * Uses Azure REST API version 2019-05-01. In version 2.x of the Azure Native provider, it used API version 2019-05-01.
   * 
   * Other available API versions: 2018-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native logic [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def IntegrationAccountSession(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.logic.IntegrationAccountSessionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.logic.IntegrationAccountSessionArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.logic.IntegrationAccountSession(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The integration service environment.
   * 
   * Uses Azure REST API version 2019-05-01. In version 2.x of the Azure Native provider, it used API version 2019-05-01.
   */
  inline def IntegrationServiceEnvironment(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.logic.IntegrationServiceEnvironmentArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.logic.IntegrationServiceEnvironmentArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.logic.IntegrationServiceEnvironment(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The integration service environment managed api.
   * 
   * Uses Azure REST API version 2019-05-01. In version 2.x of the Azure Native provider, it used API version 2019-05-01.
   */
  inline def IntegrationServiceEnvironmentManagedApi(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.logic.IntegrationServiceEnvironmentManagedApiArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.logic.IntegrationServiceEnvironmentManagedApiArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.logic.IntegrationServiceEnvironmentManagedApi(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object LogicFunctions:
    /**
     * Gets an integration account.
     * 
     * Uses Azure REST API version 2019-05-01.
     * 
     * Other available API versions: 2015-08-01-preview, 2016-06-01, 2018-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native logic [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getIntegrationAccount(args: Endofunction[com.pulumi.azurenative.logic.inputs.GetIntegrationAccountArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.logic.outputs.GetIntegrationAccountResult] =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.GetIntegrationAccountArgs.builder
      com.pulumi.azurenative.logic.LogicFunctions.getIntegrationAccount(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets an integration account.
     * 
     * Uses Azure REST API version 2019-05-01.
     * 
     * Other available API versions: 2015-08-01-preview, 2016-06-01, 2018-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native logic [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getIntegrationAccountPlain(args: Endofunction[com.pulumi.azurenative.logic.inputs.GetIntegrationAccountPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.logic.outputs.GetIntegrationAccountResult] =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.GetIntegrationAccountPlainArgs.builder
      com.pulumi.azurenative.logic.LogicFunctions.getIntegrationAccountPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets an integration account agreement.
     * 
     * Uses Azure REST API version 2019-05-01.
     * 
     * Other available API versions: 2015-08-01-preview, 2018-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native logic [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getIntegrationAccountAgreement(args: Endofunction[com.pulumi.azurenative.logic.inputs.GetIntegrationAccountAgreementArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.logic.outputs.GetIntegrationAccountAgreementResult] =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.GetIntegrationAccountAgreementArgs.builder
      com.pulumi.azurenative.logic.LogicFunctions.getIntegrationAccountAgreement(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets an integration account agreement.
     * 
     * Uses Azure REST API version 2019-05-01.
     * 
     * Other available API versions: 2015-08-01-preview, 2018-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native logic [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getIntegrationAccountAgreementPlain(args: Endofunction[com.pulumi.azurenative.logic.inputs.GetIntegrationAccountAgreementPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.logic.outputs.GetIntegrationAccountAgreementResult] =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.GetIntegrationAccountAgreementPlainArgs.builder
      com.pulumi.azurenative.logic.LogicFunctions.getIntegrationAccountAgreementPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get an assembly for an integration account.
     * 
     * Uses Azure REST API version 2019-05-01.
     * 
     * Other available API versions: 2016-06-01, 2018-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native logic [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getIntegrationAccountAssembly(args: Endofunction[com.pulumi.azurenative.logic.inputs.GetIntegrationAccountAssemblyArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.logic.outputs.GetIntegrationAccountAssemblyResult] =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.GetIntegrationAccountAssemblyArgs.builder
      com.pulumi.azurenative.logic.LogicFunctions.getIntegrationAccountAssembly(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get an assembly for an integration account.
     * 
     * Uses Azure REST API version 2019-05-01.
     * 
     * Other available API versions: 2016-06-01, 2018-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native logic [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getIntegrationAccountAssemblyPlain(args: Endofunction[com.pulumi.azurenative.logic.inputs.GetIntegrationAccountAssemblyPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.logic.outputs.GetIntegrationAccountAssemblyResult] =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.GetIntegrationAccountAssemblyPlainArgs.builder
      com.pulumi.azurenative.logic.LogicFunctions.getIntegrationAccountAssemblyPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a batch configuration for an integration account.
     * 
     * Uses Azure REST API version 2019-05-01.
     * 
     * Other available API versions: 2016-06-01, 2018-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native logic [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getIntegrationAccountBatchConfiguration(args: Endofunction[com.pulumi.azurenative.logic.inputs.GetIntegrationAccountBatchConfigurationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.logic.outputs.GetIntegrationAccountBatchConfigurationResult] =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.GetIntegrationAccountBatchConfigurationArgs.builder
      com.pulumi.azurenative.logic.LogicFunctions.getIntegrationAccountBatchConfiguration(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a batch configuration for an integration account.
     * 
     * Uses Azure REST API version 2019-05-01.
     * 
     * Other available API versions: 2016-06-01, 2018-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native logic [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getIntegrationAccountBatchConfigurationPlain(args: Endofunction[com.pulumi.azurenative.logic.inputs.GetIntegrationAccountBatchConfigurationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.logic.outputs.GetIntegrationAccountBatchConfigurationResult] =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.GetIntegrationAccountBatchConfigurationPlainArgs.builder
      com.pulumi.azurenative.logic.LogicFunctions.getIntegrationAccountBatchConfigurationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets an integration account certificate.
     * 
     * Uses Azure REST API version 2019-05-01.
     * 
     * Other available API versions: 2015-08-01-preview, 2018-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native logic [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getIntegrationAccountCertificate(args: Endofunction[com.pulumi.azurenative.logic.inputs.GetIntegrationAccountCertificateArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.logic.outputs.GetIntegrationAccountCertificateResult] =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.GetIntegrationAccountCertificateArgs.builder
      com.pulumi.azurenative.logic.LogicFunctions.getIntegrationAccountCertificate(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets an integration account certificate.
     * 
     * Uses Azure REST API version 2019-05-01.
     * 
     * Other available API versions: 2015-08-01-preview, 2018-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native logic [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getIntegrationAccountCertificatePlain(args: Endofunction[com.pulumi.azurenative.logic.inputs.GetIntegrationAccountCertificatePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.logic.outputs.GetIntegrationAccountCertificateResult] =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.GetIntegrationAccountCertificatePlainArgs.builder
      com.pulumi.azurenative.logic.LogicFunctions.getIntegrationAccountCertificatePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets an integration account map.
     * 
     * Uses Azure REST API version 2019-05-01.
     * 
     * Other available API versions: 2015-08-01-preview, 2018-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native logic [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getIntegrationAccountMap(args: Endofunction[com.pulumi.azurenative.logic.inputs.GetIntegrationAccountMapArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.logic.outputs.GetIntegrationAccountMapResult] =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.GetIntegrationAccountMapArgs.builder
      com.pulumi.azurenative.logic.LogicFunctions.getIntegrationAccountMap(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets an integration account map.
     * 
     * Uses Azure REST API version 2019-05-01.
     * 
     * Other available API versions: 2015-08-01-preview, 2018-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native logic [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getIntegrationAccountMapPlain(args: Endofunction[com.pulumi.azurenative.logic.inputs.GetIntegrationAccountMapPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.logic.outputs.GetIntegrationAccountMapResult] =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.GetIntegrationAccountMapPlainArgs.builder
      com.pulumi.azurenative.logic.LogicFunctions.getIntegrationAccountMapPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets an integration account partner.
     * 
     * Uses Azure REST API version 2019-05-01.
     * 
     * Other available API versions: 2015-08-01-preview, 2018-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native logic [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getIntegrationAccountPartner(args: Endofunction[com.pulumi.azurenative.logic.inputs.GetIntegrationAccountPartnerArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.logic.outputs.GetIntegrationAccountPartnerResult] =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.GetIntegrationAccountPartnerArgs.builder
      com.pulumi.azurenative.logic.LogicFunctions.getIntegrationAccountPartner(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets an integration account partner.
     * 
     * Uses Azure REST API version 2019-05-01.
     * 
     * Other available API versions: 2015-08-01-preview, 2018-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native logic [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getIntegrationAccountPartnerPlain(args: Endofunction[com.pulumi.azurenative.logic.inputs.GetIntegrationAccountPartnerPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.logic.outputs.GetIntegrationAccountPartnerResult] =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.GetIntegrationAccountPartnerPlainArgs.builder
      com.pulumi.azurenative.logic.LogicFunctions.getIntegrationAccountPartnerPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets an integration account schema.
     * 
     * Uses Azure REST API version 2019-05-01.
     * 
     * Other available API versions: 2015-08-01-preview, 2018-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native logic [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getIntegrationAccountSchema(args: Endofunction[com.pulumi.azurenative.logic.inputs.GetIntegrationAccountSchemaArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.logic.outputs.GetIntegrationAccountSchemaResult] =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.GetIntegrationAccountSchemaArgs.builder
      com.pulumi.azurenative.logic.LogicFunctions.getIntegrationAccountSchema(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets an integration account schema.
     * 
     * Uses Azure REST API version 2019-05-01.
     * 
     * Other available API versions: 2015-08-01-preview, 2018-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native logic [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getIntegrationAccountSchemaPlain(args: Endofunction[com.pulumi.azurenative.logic.inputs.GetIntegrationAccountSchemaPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.logic.outputs.GetIntegrationAccountSchemaResult] =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.GetIntegrationAccountSchemaPlainArgs.builder
      com.pulumi.azurenative.logic.LogicFunctions.getIntegrationAccountSchemaPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets an integration account session.
     * 
     * Uses Azure REST API version 2019-05-01.
     * 
     * Other available API versions: 2018-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native logic [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getIntegrationAccountSession(args: Endofunction[com.pulumi.azurenative.logic.inputs.GetIntegrationAccountSessionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.logic.outputs.GetIntegrationAccountSessionResult] =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.GetIntegrationAccountSessionArgs.builder
      com.pulumi.azurenative.logic.LogicFunctions.getIntegrationAccountSession(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets an integration account session.
     * 
     * Uses Azure REST API version 2019-05-01.
     * 
     * Other available API versions: 2018-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native logic [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getIntegrationAccountSessionPlain(args: Endofunction[com.pulumi.azurenative.logic.inputs.GetIntegrationAccountSessionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.logic.outputs.GetIntegrationAccountSessionResult] =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.GetIntegrationAccountSessionPlainArgs.builder
      com.pulumi.azurenative.logic.LogicFunctions.getIntegrationAccountSessionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets an integration service environment.
     * 
     * Uses Azure REST API version 2019-05-01.
     */
    inline def getIntegrationServiceEnvironment(args: Endofunction[com.pulumi.azurenative.logic.inputs.GetIntegrationServiceEnvironmentArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.logic.outputs.GetIntegrationServiceEnvironmentResult] =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.GetIntegrationServiceEnvironmentArgs.builder
      com.pulumi.azurenative.logic.LogicFunctions.getIntegrationServiceEnvironment(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets an integration service environment.
     * 
     * Uses Azure REST API version 2019-05-01.
     */
    inline def getIntegrationServiceEnvironmentPlain(args: Endofunction[com.pulumi.azurenative.logic.inputs.GetIntegrationServiceEnvironmentPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.logic.outputs.GetIntegrationServiceEnvironmentResult] =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.GetIntegrationServiceEnvironmentPlainArgs.builder
      com.pulumi.azurenative.logic.LogicFunctions.getIntegrationServiceEnvironmentPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the integration service environment managed Api.
     * 
     * Uses Azure REST API version 2019-05-01.
     */
    inline def getIntegrationServiceEnvironmentManagedApi(args: Endofunction[com.pulumi.azurenative.logic.inputs.GetIntegrationServiceEnvironmentManagedApiArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.logic.outputs.GetIntegrationServiceEnvironmentManagedApiResult] =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.GetIntegrationServiceEnvironmentManagedApiArgs.builder
      com.pulumi.azurenative.logic.LogicFunctions.getIntegrationServiceEnvironmentManagedApi(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the integration service environment managed Api.
     * 
     * Uses Azure REST API version 2019-05-01.
     */
    inline def getIntegrationServiceEnvironmentManagedApiPlain(args: Endofunction[com.pulumi.azurenative.logic.inputs.GetIntegrationServiceEnvironmentManagedApiPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.logic.outputs.GetIntegrationServiceEnvironmentManagedApiResult] =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.GetIntegrationServiceEnvironmentManagedApiPlainArgs.builder
      com.pulumi.azurenative.logic.LogicFunctions.getIntegrationServiceEnvironmentManagedApiPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets an integration account RosettaNetProcessConfiguration.
     * 
     * Uses Azure REST API version 2016-06-01.
     */
    inline def getRosettaNetProcessConfiguration(args: Endofunction[com.pulumi.azurenative.logic.inputs.GetRosettaNetProcessConfigurationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.logic.outputs.GetRosettaNetProcessConfigurationResult] =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.GetRosettaNetProcessConfigurationArgs.builder
      com.pulumi.azurenative.logic.LogicFunctions.getRosettaNetProcessConfiguration(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets an integration account RosettaNetProcessConfiguration.
     * 
     * Uses Azure REST API version 2016-06-01.
     */
    inline def getRosettaNetProcessConfigurationPlain(args: Endofunction[com.pulumi.azurenative.logic.inputs.GetRosettaNetProcessConfigurationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.logic.outputs.GetRosettaNetProcessConfigurationResult] =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.GetRosettaNetProcessConfigurationPlainArgs.builder
      com.pulumi.azurenative.logic.LogicFunctions.getRosettaNetProcessConfigurationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a workflow.
     * 
     * Uses Azure REST API version 2019-05-01.
     * 
     * Other available API versions: 2015-02-01-preview, 2016-06-01, 2018-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native logic [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkflow(args: Endofunction[com.pulumi.azurenative.logic.inputs.GetWorkflowArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.logic.outputs.GetWorkflowResult] =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.GetWorkflowArgs.builder
      com.pulumi.azurenative.logic.LogicFunctions.getWorkflow(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a workflow.
     * 
     * Uses Azure REST API version 2019-05-01.
     * 
     * Other available API versions: 2015-02-01-preview, 2016-06-01, 2018-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native logic [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkflowPlain(args: Endofunction[com.pulumi.azurenative.logic.inputs.GetWorkflowPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.logic.outputs.GetWorkflowResult] =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.GetWorkflowPlainArgs.builder
      com.pulumi.azurenative.logic.LogicFunctions.getWorkflowPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a workflow access key.
     * 
     * Uses Azure REST API version 2015-02-01-preview.
     */
    inline def getWorkflowAccessKey(args: Endofunction[com.pulumi.azurenative.logic.inputs.GetWorkflowAccessKeyArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.logic.outputs.GetWorkflowAccessKeyResult] =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.GetWorkflowAccessKeyArgs.builder
      com.pulumi.azurenative.logic.LogicFunctions.getWorkflowAccessKey(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a workflow access key.
     * 
     * Uses Azure REST API version 2015-02-01-preview.
     */
    inline def getWorkflowAccessKeyPlain(args: Endofunction[com.pulumi.azurenative.logic.inputs.GetWorkflowAccessKeyPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.logic.outputs.GetWorkflowAccessKeyResult] =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.GetWorkflowAccessKeyPlainArgs.builder
      com.pulumi.azurenative.logic.LogicFunctions.getWorkflowAccessKeyPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the content callback url.
     * 
     * Uses Azure REST API version 2019-05-01.
     * 
     * Other available API versions: 2018-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native logic [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listIntegrationAccountAgreementContentCallbackUrl(args: Endofunction[com.pulumi.azurenative.logic.inputs.ListIntegrationAccountAgreementContentCallbackUrlArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.logic.outputs.ListIntegrationAccountAgreementContentCallbackUrlResult] =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.ListIntegrationAccountAgreementContentCallbackUrlArgs.builder
      com.pulumi.azurenative.logic.LogicFunctions.listIntegrationAccountAgreementContentCallbackUrl(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the content callback url.
     * 
     * Uses Azure REST API version 2019-05-01.
     * 
     * Other available API versions: 2018-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native logic [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listIntegrationAccountAgreementContentCallbackUrlPlain(args: Endofunction[com.pulumi.azurenative.logic.inputs.ListIntegrationAccountAgreementContentCallbackUrlPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.logic.outputs.ListIntegrationAccountAgreementContentCallbackUrlResult] =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.ListIntegrationAccountAgreementContentCallbackUrlPlainArgs.builder
      com.pulumi.azurenative.logic.LogicFunctions.listIntegrationAccountAgreementContentCallbackUrlPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the content callback url for an integration account assembly.
     * 
     * Uses Azure REST API version 2019-05-01.
     * 
     * Other available API versions: 2016-06-01, 2018-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native logic [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listIntegrationAccountAssemblyContentCallbackUrl(args: Endofunction[com.pulumi.azurenative.logic.inputs.ListIntegrationAccountAssemblyContentCallbackUrlArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.logic.outputs.ListIntegrationAccountAssemblyContentCallbackUrlResult] =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.ListIntegrationAccountAssemblyContentCallbackUrlArgs.builder
      com.pulumi.azurenative.logic.LogicFunctions.listIntegrationAccountAssemblyContentCallbackUrl(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the content callback url for an integration account assembly.
     * 
     * Uses Azure REST API version 2019-05-01.
     * 
     * Other available API versions: 2016-06-01, 2018-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native logic [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listIntegrationAccountAssemblyContentCallbackUrlPlain(args: Endofunction[com.pulumi.azurenative.logic.inputs.ListIntegrationAccountAssemblyContentCallbackUrlPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.logic.outputs.ListIntegrationAccountAssemblyContentCallbackUrlResult] =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.ListIntegrationAccountAssemblyContentCallbackUrlPlainArgs.builder
      com.pulumi.azurenative.logic.LogicFunctions.listIntegrationAccountAssemblyContentCallbackUrlPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the integration account callback URL.
     * 
     * Uses Azure REST API version 2019-05-01.
     * 
     * Other available API versions: 2015-08-01-preview, 2016-06-01, 2018-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native logic [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listIntegrationAccountCallbackUrl(args: Endofunction[com.pulumi.azurenative.logic.inputs.ListIntegrationAccountCallbackUrlArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.logic.outputs.ListIntegrationAccountCallbackUrlResult] =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.ListIntegrationAccountCallbackUrlArgs.builder
      com.pulumi.azurenative.logic.LogicFunctions.listIntegrationAccountCallbackUrl(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the integration account callback URL.
     * 
     * Uses Azure REST API version 2019-05-01.
     * 
     * Other available API versions: 2015-08-01-preview, 2016-06-01, 2018-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native logic [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listIntegrationAccountCallbackUrlPlain(args: Endofunction[com.pulumi.azurenative.logic.inputs.ListIntegrationAccountCallbackUrlPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.logic.outputs.ListIntegrationAccountCallbackUrlResult] =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.ListIntegrationAccountCallbackUrlPlainArgs.builder
      com.pulumi.azurenative.logic.LogicFunctions.listIntegrationAccountCallbackUrlPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the integration account&#39;s Key Vault keys.
     * 
     * Uses Azure REST API version 2019-05-01.
     * 
     * Other available API versions: 2016-06-01, 2018-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native logic [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listIntegrationAccountKeyVaultKeys(args: Endofunction[com.pulumi.azurenative.logic.inputs.ListIntegrationAccountKeyVaultKeysArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.logic.outputs.ListIntegrationAccountKeyVaultKeysResult] =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.ListIntegrationAccountKeyVaultKeysArgs.builder
      com.pulumi.azurenative.logic.LogicFunctions.listIntegrationAccountKeyVaultKeys(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the integration account&#39;s Key Vault keys.
     * 
     * Uses Azure REST API version 2019-05-01.
     * 
     * Other available API versions: 2016-06-01, 2018-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native logic [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listIntegrationAccountKeyVaultKeysPlain(args: Endofunction[com.pulumi.azurenative.logic.inputs.ListIntegrationAccountKeyVaultKeysPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.logic.outputs.ListIntegrationAccountKeyVaultKeysResult] =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.ListIntegrationAccountKeyVaultKeysPlainArgs.builder
      com.pulumi.azurenative.logic.LogicFunctions.listIntegrationAccountKeyVaultKeysPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the content callback url.
     * 
     * Uses Azure REST API version 2019-05-01.
     * 
     * Other available API versions: 2018-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native logic [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listIntegrationAccountMapContentCallbackUrl(args: Endofunction[com.pulumi.azurenative.logic.inputs.ListIntegrationAccountMapContentCallbackUrlArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.logic.outputs.ListIntegrationAccountMapContentCallbackUrlResult] =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.ListIntegrationAccountMapContentCallbackUrlArgs.builder
      com.pulumi.azurenative.logic.LogicFunctions.listIntegrationAccountMapContentCallbackUrl(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the content callback url.
     * 
     * Uses Azure REST API version 2019-05-01.
     * 
     * Other available API versions: 2018-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native logic [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listIntegrationAccountMapContentCallbackUrlPlain(args: Endofunction[com.pulumi.azurenative.logic.inputs.ListIntegrationAccountMapContentCallbackUrlPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.logic.outputs.ListIntegrationAccountMapContentCallbackUrlResult] =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.ListIntegrationAccountMapContentCallbackUrlPlainArgs.builder
      com.pulumi.azurenative.logic.LogicFunctions.listIntegrationAccountMapContentCallbackUrlPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the content callback url.
     * 
     * Uses Azure REST API version 2019-05-01.
     * 
     * Other available API versions: 2018-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native logic [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listIntegrationAccountPartnerContentCallbackUrl(args: Endofunction[com.pulumi.azurenative.logic.inputs.ListIntegrationAccountPartnerContentCallbackUrlArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.logic.outputs.ListIntegrationAccountPartnerContentCallbackUrlResult] =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.ListIntegrationAccountPartnerContentCallbackUrlArgs.builder
      com.pulumi.azurenative.logic.LogicFunctions.listIntegrationAccountPartnerContentCallbackUrl(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the content callback url.
     * 
     * Uses Azure REST API version 2019-05-01.
     * 
     * Other available API versions: 2018-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native logic [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listIntegrationAccountPartnerContentCallbackUrlPlain(args: Endofunction[com.pulumi.azurenative.logic.inputs.ListIntegrationAccountPartnerContentCallbackUrlPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.logic.outputs.ListIntegrationAccountPartnerContentCallbackUrlResult] =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.ListIntegrationAccountPartnerContentCallbackUrlPlainArgs.builder
      com.pulumi.azurenative.logic.LogicFunctions.listIntegrationAccountPartnerContentCallbackUrlPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the content callback url.
     * 
     * Uses Azure REST API version 2019-05-01.
     * 
     * Other available API versions: 2018-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native logic [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listIntegrationAccountSchemaContentCallbackUrl(args: Endofunction[com.pulumi.azurenative.logic.inputs.ListIntegrationAccountSchemaContentCallbackUrlArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.logic.outputs.ListIntegrationAccountSchemaContentCallbackUrlResult] =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.ListIntegrationAccountSchemaContentCallbackUrlArgs.builder
      com.pulumi.azurenative.logic.LogicFunctions.listIntegrationAccountSchemaContentCallbackUrl(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the content callback url.
     * 
     * Uses Azure REST API version 2019-05-01.
     * 
     * Other available API versions: 2018-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native logic [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listIntegrationAccountSchemaContentCallbackUrlPlain(args: Endofunction[com.pulumi.azurenative.logic.inputs.ListIntegrationAccountSchemaContentCallbackUrlPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.logic.outputs.ListIntegrationAccountSchemaContentCallbackUrlResult] =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.ListIntegrationAccountSchemaContentCallbackUrlPlainArgs.builder
      com.pulumi.azurenative.logic.LogicFunctions.listIntegrationAccountSchemaContentCallbackUrlPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Lists secret keys.
     * 
     * Uses Azure REST API version 2015-02-01-preview.
     */
    inline def listWorkflowAccessKeySecretKeys(args: Endofunction[com.pulumi.azurenative.logic.inputs.ListWorkflowAccessKeySecretKeysArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.logic.outputs.ListWorkflowAccessKeySecretKeysResult] =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.ListWorkflowAccessKeySecretKeysArgs.builder
      com.pulumi.azurenative.logic.LogicFunctions.listWorkflowAccessKeySecretKeys(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Lists secret keys.
     * 
     * Uses Azure REST API version 2015-02-01-preview.
     */
    inline def listWorkflowAccessKeySecretKeysPlain(args: Endofunction[com.pulumi.azurenative.logic.inputs.ListWorkflowAccessKeySecretKeysPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.logic.outputs.ListWorkflowAccessKeySecretKeysResult] =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.ListWorkflowAccessKeySecretKeysPlainArgs.builder
      com.pulumi.azurenative.logic.LogicFunctions.listWorkflowAccessKeySecretKeysPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the workflow callback Url.
     * 
     * Uses Azure REST API version 2019-05-01.
     * 
     * Other available API versions: 2016-06-01, 2018-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native logic [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listWorkflowCallbackUrl(args: Endofunction[com.pulumi.azurenative.logic.inputs.ListWorkflowCallbackUrlArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.logic.outputs.ListWorkflowCallbackUrlResult] =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.ListWorkflowCallbackUrlArgs.builder
      com.pulumi.azurenative.logic.LogicFunctions.listWorkflowCallbackUrl(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the workflow callback Url.
     * 
     * Uses Azure REST API version 2019-05-01.
     * 
     * Other available API versions: 2016-06-01, 2018-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native logic [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listWorkflowCallbackUrlPlain(args: Endofunction[com.pulumi.azurenative.logic.inputs.ListWorkflowCallbackUrlPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.logic.outputs.ListWorkflowCallbackUrlResult] =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.ListWorkflowCallbackUrlPlainArgs.builder
      com.pulumi.azurenative.logic.LogicFunctions.listWorkflowCallbackUrlPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Lists a workflow run expression trace.
     * 
     * Uses Azure REST API version 2019-05-01.
     * 
     * Other available API versions: 2016-06-01, 2018-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native logic [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listWorkflowRunActionExpressionTraces(args: Endofunction[com.pulumi.azurenative.logic.inputs.ListWorkflowRunActionExpressionTracesArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.logic.outputs.ListWorkflowRunActionExpressionTracesResult] =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.ListWorkflowRunActionExpressionTracesArgs.builder
      com.pulumi.azurenative.logic.LogicFunctions.listWorkflowRunActionExpressionTraces(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Lists a workflow run expression trace.
     * 
     * Uses Azure REST API version 2019-05-01.
     * 
     * Other available API versions: 2016-06-01, 2018-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native logic [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listWorkflowRunActionExpressionTracesPlain(args: Endofunction[com.pulumi.azurenative.logic.inputs.ListWorkflowRunActionExpressionTracesPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.logic.outputs.ListWorkflowRunActionExpressionTracesResult] =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.ListWorkflowRunActionExpressionTracesPlainArgs.builder
      com.pulumi.azurenative.logic.LogicFunctions.listWorkflowRunActionExpressionTracesPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Lists a workflow run expression trace.
     * 
     * Uses Azure REST API version 2019-05-01.
     * 
     * Other available API versions: 2016-06-01, 2018-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native logic [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listWorkflowRunActionRepetitionExpressionTraces(args: Endofunction[com.pulumi.azurenative.logic.inputs.ListWorkflowRunActionRepetitionExpressionTracesArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.logic.outputs.ListWorkflowRunActionRepetitionExpressionTracesResult] =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.ListWorkflowRunActionRepetitionExpressionTracesArgs.builder
      com.pulumi.azurenative.logic.LogicFunctions.listWorkflowRunActionRepetitionExpressionTraces(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Lists a workflow run expression trace.
     * 
     * Uses Azure REST API version 2019-05-01.
     * 
     * Other available API versions: 2016-06-01, 2018-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native logic [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listWorkflowRunActionRepetitionExpressionTracesPlain(args: Endofunction[com.pulumi.azurenative.logic.inputs.ListWorkflowRunActionRepetitionExpressionTracesPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.logic.outputs.ListWorkflowRunActionRepetitionExpressionTracesResult] =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.ListWorkflowRunActionRepetitionExpressionTracesPlainArgs.builder
      com.pulumi.azurenative.logic.LogicFunctions.listWorkflowRunActionRepetitionExpressionTracesPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the callback URL for a workflow trigger.
     * 
     * Uses Azure REST API version 2019-05-01.
     * 
     * Other available API versions: 2016-06-01, 2018-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native logic [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listWorkflowTriggerCallbackUrl(args: Endofunction[com.pulumi.azurenative.logic.inputs.ListWorkflowTriggerCallbackUrlArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.logic.outputs.ListWorkflowTriggerCallbackUrlResult] =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.ListWorkflowTriggerCallbackUrlArgs.builder
      com.pulumi.azurenative.logic.LogicFunctions.listWorkflowTriggerCallbackUrl(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the callback URL for a workflow trigger.
     * 
     * Uses Azure REST API version 2019-05-01.
     * 
     * Other available API versions: 2016-06-01, 2018-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native logic [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listWorkflowTriggerCallbackUrlPlain(args: Endofunction[com.pulumi.azurenative.logic.inputs.ListWorkflowTriggerCallbackUrlPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.logic.outputs.ListWorkflowTriggerCallbackUrlResult] =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.ListWorkflowTriggerCallbackUrlPlainArgs.builder
      com.pulumi.azurenative.logic.LogicFunctions.listWorkflowTriggerCallbackUrlPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the callback url for a trigger of a workflow version.
     * 
     * Uses Azure REST API version 2016-06-01.
     */
    inline def listWorkflowVersionCallbackUrl(args: Endofunction[com.pulumi.azurenative.logic.inputs.ListWorkflowVersionCallbackUrlArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.logic.outputs.ListWorkflowVersionCallbackUrlResult] =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.ListWorkflowVersionCallbackUrlArgs.builder
      com.pulumi.azurenative.logic.LogicFunctions.listWorkflowVersionCallbackUrl(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the callback url for a trigger of a workflow version.
     * 
     * Uses Azure REST API version 2016-06-01.
     */
    inline def listWorkflowVersionCallbackUrlPlain(args: Endofunction[com.pulumi.azurenative.logic.inputs.ListWorkflowVersionCallbackUrlPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.logic.outputs.ListWorkflowVersionCallbackUrlResult] =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.ListWorkflowVersionCallbackUrlPlainArgs.builder
      com.pulumi.azurenative.logic.LogicFunctions.listWorkflowVersionCallbackUrlPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the callback url for a trigger of a workflow version.
     * 
     * Uses Azure REST API version 2019-05-01.
     * 
     * Other available API versions: 2018-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native logic [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listWorkflowVersionTriggerCallbackUrl(args: Endofunction[com.pulumi.azurenative.logic.inputs.ListWorkflowVersionTriggerCallbackUrlArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.logic.outputs.ListWorkflowVersionTriggerCallbackUrlResult] =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.ListWorkflowVersionTriggerCallbackUrlArgs.builder
      com.pulumi.azurenative.logic.LogicFunctions.listWorkflowVersionTriggerCallbackUrl(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the callback url for a trigger of a workflow version.
     * 
     * Uses Azure REST API version 2019-05-01.
     * 
     * Other available API versions: 2018-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native logic [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listWorkflowVersionTriggerCallbackUrlPlain(args: Endofunction[com.pulumi.azurenative.logic.inputs.ListWorkflowVersionTriggerCallbackUrlPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.logic.outputs.ListWorkflowVersionTriggerCallbackUrlResult] =
      val argsBuilder = com.pulumi.azurenative.logic.inputs.ListWorkflowVersionTriggerCallbackUrlPlainArgs.builder
      com.pulumi.azurenative.logic.LogicFunctions.listWorkflowVersionTriggerCallbackUrlPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * The integration account RosettaNet process configuration.
   * 
   * Uses Azure REST API version 2016-06-01. In version 2.x of the Azure Native provider, it used API version 2016-06-01.
   */
  inline def RosettaNetProcessConfiguration(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.logic.RosettaNetProcessConfigurationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.logic.RosettaNetProcessConfigurationArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.logic.RosettaNetProcessConfiguration(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The workflow type.
   * 
   * Uses Azure REST API version 2019-05-01. In version 2.x of the Azure Native provider, it used API version 2019-05-01.
   * 
   * Other available API versions: 2015-02-01-preview, 2016-06-01, 2018-07-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native logic [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Workflow(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.logic.WorkflowArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.logic.WorkflowArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.logic.Workflow(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Uses Azure REST API version 2015-02-01-preview. In version 2.x of the Azure Native provider, it used API version 2015-02-01-preview.
   * ## Import
   * 
   * An existing resource can be imported using its type token, name, and identifier, e.g.
   * 
   * ```sh
   * \$ pulumi import azure-native:logic:WorkflowAccessKey myresource1 /subscriptions/{subscriptionId}/resourceGroups/{resourceGroupName}/providers/Microsoft.Logic/workflows/{workflowName}/accessKeys/{accessKeyName}
   * ```
   */
  inline def WorkflowAccessKey(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.logic.WorkflowAccessKeyArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.logic.WorkflowAccessKeyArgs.builder
    com.pulumi.azurenative.logic.WorkflowAccessKey(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
