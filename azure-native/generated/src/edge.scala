package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object edge:
  /**
   * Config Template Resource. Contains configuration expressions using the predefined expression language.
   * 
   * Uses Azure REST API version 2025-06-01.
   * 
   * Other available API versions: 2025-08-01, 2025-08-15-preview, 2026-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native edge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ConfigTemplate(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.edge.ConfigTemplateArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.edge.ConfigTemplateArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.edge.ConfigTemplate(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Configuration Resource
   * 
   * Uses Azure REST API version 2025-06-01.
   * 
   * Other available API versions: 2025-08-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native edge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Configuration(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.edge.ConfigurationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.edge.ConfigurationArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.edge.Configuration(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * ConfigurationReference Resource
   * 
   * Uses Azure REST API version 2025-06-01.
   * 
   * Other available API versions: 2025-08-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native edge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ConfigurationReference(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.edge.ConfigurationReferenceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.edge.ConfigurationReferenceArgs.builder
    com.pulumi.azurenative.edge.ConfigurationReference(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Context Resource
   * 
   * Uses Azure REST API version 2025-06-01.
   * 
   * Other available API versions: 2025-08-01, 2025-08-15-preview, 2026-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native edge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Context(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.edge.ContextArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.edge.ContextArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.edge.Context(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Diagnostic resource.
   * 
   * Uses Azure REST API version 2025-06-01.
   * 
   * Other available API versions: 2025-08-01, 2025-08-15-preview, 2026-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native edge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Diagnostic(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.edge.DiagnosticArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.edge.DiagnosticArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.edge.Diagnostic(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Dynamic Configuration Resource
   * 
   * Uses Azure REST API version 2025-06-01.
   * 
   * Other available API versions: 2025-08-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native edge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def DynamicConfiguration(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.edge.DynamicConfigurationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.edge.DynamicConfigurationArgs.builder
    com.pulumi.azurenative.edge.DynamicConfiguration(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Dynamic Configuration Resource
   * 
   * Uses Azure REST API version 2025-06-01.
   * 
   * Other available API versions: 2025-08-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native edge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def DynamicConfigurationVersion(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.edge.DynamicConfigurationVersionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.edge.DynamicConfigurationVersionArgs.builder
    com.pulumi.azurenative.edge.DynamicConfigurationVersion(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * DynamicSchema Resource
   * 
   * Uses Azure REST API version 2025-06-01.
   * 
   * Other available API versions: 2025-08-01, 2025-08-15-preview, 2026-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native edge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def DynamicSchema(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.edge.DynamicSchemaArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.edge.DynamicSchemaArgs.builder
    com.pulumi.azurenative.edge.DynamicSchema(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Dynamic Schema Version Resource
   * 
   * Uses Azure REST API version 2025-06-01.
   * 
   * Other available API versions: 2025-08-01, 2025-08-15-preview, 2026-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native edge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def DynamicSchemaVersion(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.edge.DynamicSchemaVersionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.edge.DynamicSchemaVersionArgs.builder
    com.pulumi.azurenative.edge.DynamicSchemaVersion(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object EdgeFunctions:
    /**
     * Get a Config Template Resource
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2025-08-01, 2025-08-15-preview, 2026-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native edge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getConfigTemplate(args: Endofunction[com.pulumi.azurenative.edge.inputs.GetConfigTemplateArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.edge.outputs.GetConfigTemplateResult] =
      val argsBuilder = com.pulumi.azurenative.edge.inputs.GetConfigTemplateArgs.builder
      com.pulumi.azurenative.edge.EdgeFunctions.getConfigTemplate(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Config Template Resource
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2025-08-01, 2025-08-15-preview, 2026-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native edge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getConfigTemplatePlain(args: Endofunction[com.pulumi.azurenative.edge.inputs.GetConfigTemplatePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.edge.outputs.GetConfigTemplateResult] =
      val argsBuilder = com.pulumi.azurenative.edge.inputs.GetConfigTemplatePlainArgs.builder
      com.pulumi.azurenative.edge.EdgeFunctions.getConfigTemplatePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a Configuration Resource
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2025-08-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native edge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getConfiguration(args: Endofunction[com.pulumi.azurenative.edge.inputs.GetConfigurationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.edge.outputs.GetConfigurationResult] =
      val argsBuilder = com.pulumi.azurenative.edge.inputs.GetConfigurationArgs.builder
      com.pulumi.azurenative.edge.EdgeFunctions.getConfiguration(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Configuration Resource
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2025-08-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native edge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getConfigurationPlain(args: Endofunction[com.pulumi.azurenative.edge.inputs.GetConfigurationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.edge.outputs.GetConfigurationResult] =
      val argsBuilder = com.pulumi.azurenative.edge.inputs.GetConfigurationPlainArgs.builder
      com.pulumi.azurenative.edge.EdgeFunctions.getConfigurationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a ConfigurationReference
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2025-08-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native edge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getConfigurationReference(args: Endofunction[com.pulumi.azurenative.edge.inputs.GetConfigurationReferenceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.edge.outputs.GetConfigurationReferenceResult] =
      val argsBuilder = com.pulumi.azurenative.edge.inputs.GetConfigurationReferenceArgs.builder
      com.pulumi.azurenative.edge.EdgeFunctions.getConfigurationReference(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a ConfigurationReference
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2025-08-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native edge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getConfigurationReferencePlain(args: Endofunction[com.pulumi.azurenative.edge.inputs.GetConfigurationReferencePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.edge.outputs.GetConfigurationReferenceResult] =
      val argsBuilder = com.pulumi.azurenative.edge.inputs.GetConfigurationReferencePlainArgs.builder
      com.pulumi.azurenative.edge.EdgeFunctions.getConfigurationReferencePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get Context Resource
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2025-08-01, 2025-08-15-preview, 2026-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native edge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getContext(args: Endofunction[com.pulumi.azurenative.edge.inputs.GetContextArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.edge.outputs.GetContextResult] =
      val argsBuilder = com.pulumi.azurenative.edge.inputs.GetContextArgs.builder
      com.pulumi.azurenative.edge.EdgeFunctions.getContext(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get Context Resource
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2025-08-01, 2025-08-15-preview, 2026-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native edge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getContextPlain(args: Endofunction[com.pulumi.azurenative.edge.inputs.GetContextPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.edge.outputs.GetContextResult] =
      val argsBuilder = com.pulumi.azurenative.edge.inputs.GetContextPlainArgs.builder
      com.pulumi.azurenative.edge.EdgeFunctions.getContextPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Returns details of specified Diagnostic resource.
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2025-08-01, 2025-08-15-preview, 2026-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native edge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDiagnostic(args: Endofunction[com.pulumi.azurenative.edge.inputs.GetDiagnosticArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.edge.outputs.GetDiagnosticResult] =
      val argsBuilder = com.pulumi.azurenative.edge.inputs.GetDiagnosticArgs.builder
      com.pulumi.azurenative.edge.EdgeFunctions.getDiagnostic(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns details of specified Diagnostic resource.
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2025-08-01, 2025-08-15-preview, 2026-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native edge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDiagnosticPlain(args: Endofunction[com.pulumi.azurenative.edge.inputs.GetDiagnosticPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.edge.outputs.GetDiagnosticResult] =
      val argsBuilder = com.pulumi.azurenative.edge.inputs.GetDiagnosticPlainArgs.builder
      com.pulumi.azurenative.edge.EdgeFunctions.getDiagnosticPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a Dynamic Configuration Resource
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2025-08-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native edge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDynamicConfiguration(args: Endofunction[com.pulumi.azurenative.edge.inputs.GetDynamicConfigurationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.edge.outputs.GetDynamicConfigurationResult] =
      val argsBuilder = com.pulumi.azurenative.edge.inputs.GetDynamicConfigurationArgs.builder
      com.pulumi.azurenative.edge.EdgeFunctions.getDynamicConfiguration(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Dynamic Configuration Resource
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2025-08-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native edge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDynamicConfigurationPlain(args: Endofunction[com.pulumi.azurenative.edge.inputs.GetDynamicConfigurationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.edge.outputs.GetDynamicConfigurationResult] =
      val argsBuilder = com.pulumi.azurenative.edge.inputs.GetDynamicConfigurationPlainArgs.builder
      com.pulumi.azurenative.edge.EdgeFunctions.getDynamicConfigurationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a Dynamic Configuration Version Resource
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2025-08-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native edge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDynamicConfigurationVersion(args: Endofunction[com.pulumi.azurenative.edge.inputs.GetDynamicConfigurationVersionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.edge.outputs.GetDynamicConfigurationVersionResult] =
      val argsBuilder = com.pulumi.azurenative.edge.inputs.GetDynamicConfigurationVersionArgs.builder
      com.pulumi.azurenative.edge.EdgeFunctions.getDynamicConfigurationVersion(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Dynamic Configuration Version Resource
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2025-08-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native edge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDynamicConfigurationVersionPlain(args: Endofunction[com.pulumi.azurenative.edge.inputs.GetDynamicConfigurationVersionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.edge.outputs.GetDynamicConfigurationVersionResult] =
      val argsBuilder = com.pulumi.azurenative.edge.inputs.GetDynamicConfigurationVersionPlainArgs.builder
      com.pulumi.azurenative.edge.EdgeFunctions.getDynamicConfigurationVersionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a DynamicSchema Resource
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2025-08-01, 2025-08-15-preview, 2026-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native edge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDynamicSchema(args: Endofunction[com.pulumi.azurenative.edge.inputs.GetDynamicSchemaArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.edge.outputs.GetDynamicSchemaResult] =
      val argsBuilder = com.pulumi.azurenative.edge.inputs.GetDynamicSchemaArgs.builder
      com.pulumi.azurenative.edge.EdgeFunctions.getDynamicSchema(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a DynamicSchema Resource
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2025-08-01, 2025-08-15-preview, 2026-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native edge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDynamicSchemaPlain(args: Endofunction[com.pulumi.azurenative.edge.inputs.GetDynamicSchemaPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.edge.outputs.GetDynamicSchemaResult] =
      val argsBuilder = com.pulumi.azurenative.edge.inputs.GetDynamicSchemaPlainArgs.builder
      com.pulumi.azurenative.edge.EdgeFunctions.getDynamicSchemaPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a Dynamic Schema Version Resource
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2025-08-01, 2025-08-15-preview, 2026-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native edge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDynamicSchemaVersion(args: Endofunction[com.pulumi.azurenative.edge.inputs.GetDynamicSchemaVersionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.edge.outputs.GetDynamicSchemaVersionResult] =
      val argsBuilder = com.pulumi.azurenative.edge.inputs.GetDynamicSchemaVersionArgs.builder
      com.pulumi.azurenative.edge.EdgeFunctions.getDynamicSchemaVersion(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Dynamic Schema Version Resource
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2025-08-01, 2025-08-15-preview, 2026-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native edge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDynamicSchemaVersionPlain(args: Endofunction[com.pulumi.azurenative.edge.inputs.GetDynamicSchemaVersionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.edge.outputs.GetDynamicSchemaVersionResult] =
      val argsBuilder = com.pulumi.azurenative.edge.inputs.GetDynamicSchemaVersionPlainArgs.builder
      com.pulumi.azurenative.edge.EdgeFunctions.getDynamicSchemaVersionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get Execution Resource
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2025-08-01, 2025-08-15-preview, 2026-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native edge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getExecution(args: Endofunction[com.pulumi.azurenative.edge.inputs.GetExecutionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.edge.outputs.GetExecutionResult] =
      val argsBuilder = com.pulumi.azurenative.edge.inputs.GetExecutionArgs.builder
      com.pulumi.azurenative.edge.EdgeFunctions.getExecution(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get Execution Resource
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2025-08-01, 2025-08-15-preview, 2026-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native edge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getExecutionPlain(args: Endofunction[com.pulumi.azurenative.edge.inputs.GetExecutionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.edge.outputs.GetExecutionResult] =
      val argsBuilder = com.pulumi.azurenative.edge.inputs.GetExecutionPlainArgs.builder
      com.pulumi.azurenative.edge.EdgeFunctions.getExecutionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get ExecutionV2 Resource
     * 
     * Uses Azure REST API version 2025-08-15-preview.
     */
    inline def getExecutionV2(args: Endofunction[com.pulumi.azurenative.edge.inputs.GetExecutionV2Args.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.edge.outputs.GetExecutionV2Result] =
      val argsBuilder = com.pulumi.azurenative.edge.inputs.GetExecutionV2Args.builder
      com.pulumi.azurenative.edge.EdgeFunctions.getExecutionV2(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get ExecutionV2 Resource
     * 
     * Uses Azure REST API version 2025-08-15-preview.
     */
    inline def getExecutionV2Plain(args: Endofunction[com.pulumi.azurenative.edge.inputs.GetExecutionV2PlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.edge.outputs.GetExecutionV2Result] =
      val argsBuilder = com.pulumi.azurenative.edge.inputs.GetExecutionV2PlainArgs.builder
      com.pulumi.azurenative.edge.EdgeFunctions.getExecutionV2Plain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get Instance Resource
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2025-08-01, 2025-08-15-preview, 2026-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native edge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getInstance(args: Endofunction[com.pulumi.azurenative.edge.inputs.GetInstanceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.edge.outputs.GetInstanceResult] =
      val argsBuilder = com.pulumi.azurenative.edge.inputs.GetInstanceArgs.builder
      com.pulumi.azurenative.edge.EdgeFunctions.getInstance(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get Instance Resource
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2025-08-01, 2025-08-15-preview, 2026-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native edge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getInstancePlain(args: Endofunction[com.pulumi.azurenative.edge.inputs.GetInstancePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.edge.outputs.GetInstanceResult] =
      val argsBuilder = com.pulumi.azurenative.edge.inputs.GetInstancePlainArgs.builder
      com.pulumi.azurenative.edge.EdgeFunctions.getInstancePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a Schema Resource
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2025-08-01, 2025-08-15-preview, 2026-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native edge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSchema(args: Endofunction[com.pulumi.azurenative.edge.inputs.GetSchemaArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.edge.outputs.GetSchemaResult] =
      val argsBuilder = com.pulumi.azurenative.edge.inputs.GetSchemaArgs.builder
      com.pulumi.azurenative.edge.EdgeFunctions.getSchema(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Schema Resource
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2025-08-01, 2025-08-15-preview, 2026-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native edge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSchemaPlain(args: Endofunction[com.pulumi.azurenative.edge.inputs.GetSchemaPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.edge.outputs.GetSchemaResult] =
      val argsBuilder = com.pulumi.azurenative.edge.inputs.GetSchemaPlainArgs.builder
      com.pulumi.azurenative.edge.EdgeFunctions.getSchemaPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a Schema Reference Resource
     * 
     * Uses Azure REST API version 2025-08-01.
     * 
     * Other available API versions: 2025-06-01, 2025-08-15-preview, 2026-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native edge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSchemaReference(args: Endofunction[com.pulumi.azurenative.edge.inputs.GetSchemaReferenceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.edge.outputs.GetSchemaReferenceResult] =
      val argsBuilder = com.pulumi.azurenative.edge.inputs.GetSchemaReferenceArgs.builder
      com.pulumi.azurenative.edge.EdgeFunctions.getSchemaReference(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Schema Reference Resource
     * 
     * Uses Azure REST API version 2025-08-01.
     * 
     * Other available API versions: 2025-06-01, 2025-08-15-preview, 2026-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native edge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSchemaReferencePlain(args: Endofunction[com.pulumi.azurenative.edge.inputs.GetSchemaReferencePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.edge.outputs.GetSchemaReferenceResult] =
      val argsBuilder = com.pulumi.azurenative.edge.inputs.GetSchemaReferencePlainArgs.builder
      com.pulumi.azurenative.edge.EdgeFunctions.getSchemaReferencePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a Schema Version Resource
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2025-08-01, 2025-08-15-preview, 2026-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native edge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSchemaVersion(args: Endofunction[com.pulumi.azurenative.edge.inputs.GetSchemaVersionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.edge.outputs.GetSchemaVersionResult] =
      val argsBuilder = com.pulumi.azurenative.edge.inputs.GetSchemaVersionArgs.builder
      com.pulumi.azurenative.edge.EdgeFunctions.getSchemaVersion(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Schema Version Resource
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2025-08-01, 2025-08-15-preview, 2026-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native edge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSchemaVersionPlain(args: Endofunction[com.pulumi.azurenative.edge.inputs.GetSchemaVersionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.edge.outputs.GetSchemaVersionResult] =
      val argsBuilder = com.pulumi.azurenative.edge.inputs.GetSchemaVersionPlainArgs.builder
      com.pulumi.azurenative.edge.EdgeFunctions.getSchemaVersionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a Site
     * 
     * Uses Azure REST API version 2024-02-01-preview.
     * 
     * Other available API versions: 2025-03-01-preview, 2025-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native edge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSite(args: Endofunction[com.pulumi.azurenative.edge.inputs.GetSiteArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.edge.outputs.GetSiteResult] =
      val argsBuilder = com.pulumi.azurenative.edge.inputs.GetSiteArgs.builder
      com.pulumi.azurenative.edge.EdgeFunctions.getSite(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Site
     * 
     * Uses Azure REST API version 2024-02-01-preview.
     * 
     * Other available API versions: 2025-03-01-preview, 2025-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native edge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSitePlain(args: Endofunction[com.pulumi.azurenative.edge.inputs.GetSitePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.edge.outputs.GetSiteResult] =
      val argsBuilder = com.pulumi.azurenative.edge.inputs.GetSitePlainArgs.builder
      com.pulumi.azurenative.edge.EdgeFunctions.getSitePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get Site Reference Resource
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2025-08-01, 2025-08-15-preview, 2026-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native edge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSiteReference(args: Endofunction[com.pulumi.azurenative.edge.inputs.GetSiteReferenceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.edge.outputs.GetSiteReferenceResult] =
      val argsBuilder = com.pulumi.azurenative.edge.inputs.GetSiteReferenceArgs.builder
      com.pulumi.azurenative.edge.EdgeFunctions.getSiteReference(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get Site Reference Resource
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2025-08-01, 2025-08-15-preview, 2026-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native edge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSiteReferencePlain(args: Endofunction[com.pulumi.azurenative.edge.inputs.GetSiteReferencePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.edge.outputs.GetSiteReferenceResult] =
      val argsBuilder = com.pulumi.azurenative.edge.inputs.GetSiteReferencePlainArgs.builder
      com.pulumi.azurenative.edge.EdgeFunctions.getSiteReferencePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a Site
     * 
     * Uses Azure REST API version 2025-03-01-preview.
     * 
     * Other available API versions: 2025-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native edge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSitesByServiceGroup(args: Endofunction[com.pulumi.azurenative.edge.inputs.GetSitesByServiceGroupArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.edge.outputs.GetSitesByServiceGroupResult] =
      val argsBuilder = com.pulumi.azurenative.edge.inputs.GetSitesByServiceGroupArgs.builder
      com.pulumi.azurenative.edge.EdgeFunctions.getSitesByServiceGroup(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Site
     * 
     * Uses Azure REST API version 2025-03-01-preview.
     * 
     * Other available API versions: 2025-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native edge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSitesByServiceGroupPlain(args: Endofunction[com.pulumi.azurenative.edge.inputs.GetSitesByServiceGroupPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.edge.outputs.GetSitesByServiceGroupResult] =
      val argsBuilder = com.pulumi.azurenative.edge.inputs.GetSitesByServiceGroupPlainArgs.builder
      com.pulumi.azurenative.edge.EdgeFunctions.getSitesByServiceGroupPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a Site
     * 
     * Uses Azure REST API version 2024-02-01-preview.
     * 
     * Other available API versions: 2025-03-01-preview, 2025-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native edge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSitesBySubscription(args: Endofunction[com.pulumi.azurenative.edge.inputs.GetSitesBySubscriptionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.edge.outputs.GetSitesBySubscriptionResult] =
      val argsBuilder = com.pulumi.azurenative.edge.inputs.GetSitesBySubscriptionArgs.builder
      com.pulumi.azurenative.edge.EdgeFunctions.getSitesBySubscription(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Site
     * 
     * Uses Azure REST API version 2024-02-01-preview.
     * 
     * Other available API versions: 2025-03-01-preview, 2025-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native edge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSitesBySubscriptionPlain(args: Endofunction[com.pulumi.azurenative.edge.inputs.GetSitesBySubscriptionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.edge.outputs.GetSitesBySubscriptionResult] =
      val argsBuilder = com.pulumi.azurenative.edge.inputs.GetSitesBySubscriptionPlainArgs.builder
      com.pulumi.azurenative.edge.EdgeFunctions.getSitesBySubscriptionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a Solution resource
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2025-08-01, 2025-08-15-preview, 2026-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native edge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSolution(args: Endofunction[com.pulumi.azurenative.edge.inputs.GetSolutionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.edge.outputs.GetSolutionResult] =
      val argsBuilder = com.pulumi.azurenative.edge.inputs.GetSolutionArgs.builder
      com.pulumi.azurenative.edge.EdgeFunctions.getSolution(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Solution resource
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2025-08-01, 2025-08-15-preview, 2026-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native edge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSolutionPlain(args: Endofunction[com.pulumi.azurenative.edge.inputs.GetSolutionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.edge.outputs.GetSolutionResult] =
      val argsBuilder = com.pulumi.azurenative.edge.inputs.GetSolutionPlainArgs.builder
      com.pulumi.azurenative.edge.EdgeFunctions.getSolutionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a Solution Template Resource
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2025-08-01, 2025-08-15-preview, 2026-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native edge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSolutionTemplate(args: Endofunction[com.pulumi.azurenative.edge.inputs.GetSolutionTemplateArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.edge.outputs.GetSolutionTemplateResult] =
      val argsBuilder = com.pulumi.azurenative.edge.inputs.GetSolutionTemplateArgs.builder
      com.pulumi.azurenative.edge.EdgeFunctions.getSolutionTemplate(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Solution Template Resource
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2025-08-01, 2025-08-15-preview, 2026-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native edge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSolutionTemplatePlain(args: Endofunction[com.pulumi.azurenative.edge.inputs.GetSolutionTemplatePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.edge.outputs.GetSolutionTemplateResult] =
      val argsBuilder = com.pulumi.azurenative.edge.inputs.GetSolutionTemplatePlainArgs.builder
      com.pulumi.azurenative.edge.EdgeFunctions.getSolutionTemplatePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a Solution Version Resource
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2025-08-01, 2025-08-15-preview, 2026-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native edge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSolutionVersion(args: Endofunction[com.pulumi.azurenative.edge.inputs.GetSolutionVersionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.edge.outputs.GetSolutionVersionResult] =
      val argsBuilder = com.pulumi.azurenative.edge.inputs.GetSolutionVersionArgs.builder
      com.pulumi.azurenative.edge.EdgeFunctions.getSolutionVersion(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Solution Version Resource
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2025-08-01, 2025-08-15-preview, 2026-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native edge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSolutionVersionPlain(args: Endofunction[com.pulumi.azurenative.edge.inputs.GetSolutionVersionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.edge.outputs.GetSolutionVersionResult] =
      val argsBuilder = com.pulumi.azurenative.edge.inputs.GetSolutionVersionPlainArgs.builder
      com.pulumi.azurenative.edge.EdgeFunctions.getSolutionVersionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a Target Resource
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2025-08-01, 2025-08-15-preview, 2026-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native edge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getTarget(args: Endofunction[com.pulumi.azurenative.edge.inputs.GetTargetArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.edge.outputs.GetTargetResult] =
      val argsBuilder = com.pulumi.azurenative.edge.inputs.GetTargetArgs.builder
      com.pulumi.azurenative.edge.EdgeFunctions.getTarget(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Target Resource
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2025-08-01, 2025-08-15-preview, 2026-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native edge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getTargetPlain(args: Endofunction[com.pulumi.azurenative.edge.inputs.GetTargetPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.edge.outputs.GetTargetResult] =
      val argsBuilder = com.pulumi.azurenative.edge.inputs.GetTargetPlainArgs.builder
      com.pulumi.azurenative.edge.EdgeFunctions.getTargetPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a Workflow resource
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2025-08-01, 2025-08-15-preview, 2026-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native edge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkflow(args: Endofunction[com.pulumi.azurenative.edge.inputs.GetWorkflowArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.edge.outputs.GetWorkflowResult] =
      val argsBuilder = com.pulumi.azurenative.edge.inputs.GetWorkflowArgs.builder
      com.pulumi.azurenative.edge.EdgeFunctions.getWorkflow(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Workflow resource
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2025-08-01, 2025-08-15-preview, 2026-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native edge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkflowPlain(args: Endofunction[com.pulumi.azurenative.edge.inputs.GetWorkflowPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.edge.outputs.GetWorkflowResult] =
      val argsBuilder = com.pulumi.azurenative.edge.inputs.GetWorkflowPlainArgs.builder
      com.pulumi.azurenative.edge.EdgeFunctions.getWorkflowPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a Workflow resource
     * 
     * Uses Azure REST API version 2025-08-15-preview.
     */
    inline def getWorkflowV2(args: Endofunction[com.pulumi.azurenative.edge.inputs.GetWorkflowV2Args.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.edge.outputs.GetWorkflowV2Result] =
      val argsBuilder = com.pulumi.azurenative.edge.inputs.GetWorkflowV2Args.builder
      com.pulumi.azurenative.edge.EdgeFunctions.getWorkflowV2(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Workflow resource
     * 
     * Uses Azure REST API version 2025-08-15-preview.
     */
    inline def getWorkflowV2Plain(args: Endofunction[com.pulumi.azurenative.edge.inputs.GetWorkflowV2PlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.edge.outputs.GetWorkflowV2Result] =
      val argsBuilder = com.pulumi.azurenative.edge.inputs.GetWorkflowV2PlainArgs.builder
      com.pulumi.azurenative.edge.EdgeFunctions.getWorkflowV2Plain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a Workflow Version Resource
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2025-08-01, 2025-08-15-preview, 2026-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native edge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkflowVersion(args: Endofunction[com.pulumi.azurenative.edge.inputs.GetWorkflowVersionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.edge.outputs.GetWorkflowVersionResult] =
      val argsBuilder = com.pulumi.azurenative.edge.inputs.GetWorkflowVersionArgs.builder
      com.pulumi.azurenative.edge.EdgeFunctions.getWorkflowVersion(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Workflow Version Resource
     * 
     * Uses Azure REST API version 2025-06-01.
     * 
     * Other available API versions: 2025-08-01, 2025-08-15-preview, 2026-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native edge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getWorkflowVersionPlain(args: Endofunction[com.pulumi.azurenative.edge.inputs.GetWorkflowVersionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.edge.outputs.GetWorkflowVersionResult] =
      val argsBuilder = com.pulumi.azurenative.edge.inputs.GetWorkflowVersionPlainArgs.builder
      com.pulumi.azurenative.edge.EdgeFunctions.getWorkflowVersionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a Workflow Version Resource
     * 
     * Uses Azure REST API version 2025-08-15-preview.
     */
    inline def getWorkflowVersionV2(args: Endofunction[com.pulumi.azurenative.edge.inputs.GetWorkflowVersionV2Args.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.edge.outputs.GetWorkflowVersionV2Result] =
      val argsBuilder = com.pulumi.azurenative.edge.inputs.GetWorkflowVersionV2Args.builder
      com.pulumi.azurenative.edge.EdgeFunctions.getWorkflowVersionV2(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Workflow Version Resource
     * 
     * Uses Azure REST API version 2025-08-15-preview.
     */
    inline def getWorkflowVersionV2Plain(args: Endofunction[com.pulumi.azurenative.edge.inputs.GetWorkflowVersionV2PlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.edge.outputs.GetWorkflowVersionV2Result] =
      val argsBuilder = com.pulumi.azurenative.edge.inputs.GetWorkflowVersionV2PlainArgs.builder
      com.pulumi.azurenative.edge.EdgeFunctions.getWorkflowVersionV2Plain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * Execution Resource
   * 
   * Uses Azure REST API version 2025-06-01.
   * 
   * Other available API versions: 2025-08-01, 2025-08-15-preview, 2026-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native edge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Execution(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.edge.ExecutionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.edge.ExecutionArgs.builder
    com.pulumi.azurenative.edge.Execution(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * ExecutionV2 Resource
   * 
   * Uses Azure REST API version 2025-08-15-preview.
   */
  inline def ExecutionV2(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.edge.ExecutionV2Args.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.edge.ExecutionV2Args.builder
    com.pulumi.azurenative.edge.ExecutionV2(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Instance Resource. Represents a deployment object.
   * 
   * Uses Azure REST API version 2025-06-01.
   * 
   * Other available API versions: 2025-08-01, 2025-08-15-preview, 2026-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native edge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Instance(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.edge.InstanceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.edge.InstanceArgs.builder
    com.pulumi.azurenative.edge.Instance(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Schema Resource
   * 
   * Uses Azure REST API version 2025-06-01.
   * 
   * Other available API versions: 2025-08-01, 2025-08-15-preview, 2026-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native edge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Schema(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.edge.SchemaArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.edge.SchemaArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.edge.Schema(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Schema Reference Resource
   * 
   * Uses Azure REST API version 2025-08-01.
   * 
   * Other available API versions: 2025-06-01, 2025-08-15-preview, 2026-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native edge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def SchemaReference(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.edge.SchemaReferenceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.edge.SchemaReferenceArgs.builder
    com.pulumi.azurenative.edge.SchemaReference(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Schema Version Resource
   * 
   * Uses Azure REST API version 2025-06-01.
   * 
   * Other available API versions: 2025-08-01, 2025-08-15-preview, 2026-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native edge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def SchemaVersion(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.edge.SchemaVersionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.edge.SchemaVersionArgs.builder
    com.pulumi.azurenative.edge.SchemaVersion(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Site as Extension Resource
   * 
   * Uses Azure REST API version 2024-02-01-preview. In version 2.x of the Azure Native provider, it used API version 2024-02-01-preview.
   * 
   * Other available API versions: 2025-03-01-preview, 2025-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native edge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Site(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.edge.SiteArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.edge.SiteArgs.builder
    com.pulumi.azurenative.edge.Site(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Site Reference Resource
   * 
   * Uses Azure REST API version 2025-06-01.
   * 
   * Other available API versions: 2025-08-01, 2025-08-15-preview, 2026-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native edge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def SiteReference(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.edge.SiteReferenceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.edge.SiteReferenceArgs.builder
    com.pulumi.azurenative.edge.SiteReference(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Site as Extension Resource
   * 
   * Uses Azure REST API version 2025-03-01-preview.
   * 
   * Other available API versions: 2025-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native edge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def SitesByServiceGroup(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.edge.SitesByServiceGroupArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.edge.SitesByServiceGroupArgs.builder
    com.pulumi.azurenative.edge.SitesByServiceGroup(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Site as Extension Resource
   * 
   * Uses Azure REST API version 2024-02-01-preview. In version 2.x of the Azure Native provider, it used API version 2024-02-01-preview.
   * 
   * Other available API versions: 2025-03-01-preview, 2025-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native edge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def SitesBySubscription(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.edge.SitesBySubscriptionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.edge.SitesBySubscriptionArgs.builder
    com.pulumi.azurenative.edge.SitesBySubscription(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Solution Resource attached to a Target
   * 
   * Uses Azure REST API version 2025-06-01.
   * 
   * Other available API versions: 2025-08-01, 2025-08-15-preview, 2026-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native edge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Solution(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.edge.SolutionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.edge.SolutionArgs.builder
    com.pulumi.azurenative.edge.Solution(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Solution Template Resource. Contains capabilities and operations for creating versions.
   * 
   * Uses Azure REST API version 2025-06-01.
   * 
   * Other available API versions: 2025-08-01, 2025-08-15-preview, 2026-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native edge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def SolutionTemplate(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.edge.SolutionTemplateArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.edge.SolutionTemplateArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.edge.SolutionTemplate(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Solution Version Resource. It has the resolved configuration along with edge specification.
   * 
   * Uses Azure REST API version 2025-06-01.
   * 
   * Other available API versions: 2025-08-01, 2025-08-15-preview, 2026-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native edge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def SolutionVersion(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.edge.SolutionVersionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.edge.SolutionVersionArgs.builder
    com.pulumi.azurenative.edge.SolutionVersion(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Target Resource. Represents a resource to be deployed on the edge.
   * 
   * Uses Azure REST API version 2025-06-01.
   * 
   * Other available API versions: 2025-08-01, 2025-08-15-preview, 2026-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native edge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Target(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.edge.TargetArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.edge.TargetArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.edge.Target(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Workflow Resource
   * 
   * Uses Azure REST API version 2025-06-01.
   * 
   * Other available API versions: 2025-08-01, 2025-08-15-preview, 2026-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native edge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Workflow(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.edge.WorkflowArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.edge.WorkflowArgs.builder
    com.pulumi.azurenative.edge.Workflow(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * WorkflowV2 Resource
   * 
   * Uses Azure REST API version 2025-08-15-preview.
   */
  inline def WorkflowV2(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.edge.WorkflowV2Args.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.edge.WorkflowV2Args.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.edge.WorkflowV2(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Workflow Version Resource
   * 
   * Uses Azure REST API version 2025-06-01.
   * 
   * Other available API versions: 2025-08-01, 2025-08-15-preview, 2026-03-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native edge [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def WorkflowVersion(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.edge.WorkflowVersionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.edge.WorkflowVersionArgs.builder
    com.pulumi.azurenative.edge.WorkflowVersion(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Workflow Version Resource
   * 
   * Uses Azure REST API version 2025-08-15-preview.
   */
  inline def WorkflowVersionV2(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.edge.WorkflowVersionV2Args.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.edge.WorkflowVersionV2Args.builder
    com.pulumi.azurenative.edge.WorkflowVersionV2(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
