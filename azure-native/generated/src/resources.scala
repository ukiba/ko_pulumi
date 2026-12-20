package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object resources:
  /**
   * Object model for the Azure CLI script.
   * 
   * Uses Azure REST API version 2023-08-01. In version 2.x of the Azure Native provider, it used API version 2020-10-01.
   */
  inline def AzureCliScript(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.resources.AzureCliScriptArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.resources.AzureCliScriptArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.resources.AzureCliScript(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Object model for the Azure PowerShell script.
   * 
   * Uses Azure REST API version 2023-08-01. In version 2.x of the Azure Native provider, it used API version 2020-10-01.
   */
  inline def AzurePowerShellScript(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.resources.AzurePowerShellScriptArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.resources.AzurePowerShellScriptArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.resources.AzurePowerShellScript(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Deployment information.
   * 
   * Uses Azure REST API version 2024-03-01. In version 2.x of the Azure Native provider, it used API version 2022-09-01.
   * 
   * Other available API versions: 2020-10-01, 2021-01-01, 2021-04-01, 2022-09-01, 2023-07-01, 2024-07-01, 2024-11-01, 2025-03-01, 2025-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native resources [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Deployment(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.resources.DeploymentArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.resources.DeploymentArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.resources.Deployment(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Deployment information.
   * 
   * Uses Azure REST API version 2024-03-01. In version 2.x of the Azure Native provider, it used API version 2022-09-01.
   * 
   * Other available API versions: 2020-10-01, 2021-01-01, 2021-04-01, 2022-09-01, 2023-07-01, 2024-07-01, 2024-11-01, 2025-03-01, 2025-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native resources [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def DeploymentAtManagementGroupScope(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.resources.DeploymentAtManagementGroupScopeArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.resources.DeploymentAtManagementGroupScopeArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.resources.DeploymentAtManagementGroupScope(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Deployment information.
   * 
   * Uses Azure REST API version 2024-03-01. In version 2.x of the Azure Native provider, it used API version 2022-09-01.
   * 
   * Other available API versions: 2020-10-01, 2021-01-01, 2021-04-01, 2022-09-01, 2023-07-01, 2024-07-01, 2024-11-01, 2025-03-01, 2025-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native resources [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def DeploymentAtScope(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.resources.DeploymentAtScopeArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.resources.DeploymentAtScopeArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.resources.DeploymentAtScope(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Deployment information.
   * 
   * Uses Azure REST API version 2024-03-01. In version 2.x of the Azure Native provider, it used API version 2022-09-01.
   * 
   * Other available API versions: 2020-10-01, 2021-01-01, 2021-04-01, 2022-09-01, 2023-07-01, 2024-07-01, 2024-11-01, 2025-03-01, 2025-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native resources [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def DeploymentAtSubscriptionScope(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.resources.DeploymentAtSubscriptionScopeArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.resources.DeploymentAtSubscriptionScopeArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.resources.DeploymentAtSubscriptionScope(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Deployment information.
   * 
   * Uses Azure REST API version 2024-03-01. In version 2.x of the Azure Native provider, it used API version 2022-09-01.
   * 
   * Other available API versions: 2020-10-01, 2021-01-01, 2021-04-01, 2022-09-01, 2023-07-01, 2024-07-01, 2024-11-01, 2025-03-01, 2025-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native resources [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def DeploymentAtTenantScope(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.resources.DeploymentAtTenantScopeArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.resources.DeploymentAtTenantScopeArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.resources.DeploymentAtTenantScope(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Deployment stack object.
   * 
   * Uses Azure REST API version 2024-03-01. In version 2.x of the Azure Native provider, it used API version 2022-08-01-preview.
   * 
   * Other available API versions: 2022-08-01-preview, 2025-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native resources [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def DeploymentStackAtManagementGroup(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.resources.DeploymentStackAtManagementGroupArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.resources.DeploymentStackAtManagementGroupArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.resources.DeploymentStackAtManagementGroup(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Deployment stack object.
   * 
   * Uses Azure REST API version 2024-03-01. In version 2.x of the Azure Native provider, it used API version 2022-08-01-preview.
   * 
   * Other available API versions: 2022-08-01-preview, 2025-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native resources [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def DeploymentStackAtResourceGroup(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.resources.DeploymentStackAtResourceGroupArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.resources.DeploymentStackAtResourceGroupArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.resources.DeploymentStackAtResourceGroup(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Deployment stack object.
   * 
   * Uses Azure REST API version 2024-03-01. In version 2.x of the Azure Native provider, it used API version 2022-08-01-preview.
   * 
   * Other available API versions: 2022-08-01-preview, 2025-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native resources [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def DeploymentStackAtSubscription(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.resources.DeploymentStackAtSubscriptionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.resources.DeploymentStackAtSubscriptionArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.resources.DeploymentStackAtSubscription(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Deployment stack object.
   * 
   * Uses Azure REST API version 2025-07-01.
   */
  inline def DeploymentStacksWhatIfResultsAtManagementGroup(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.resources.DeploymentStacksWhatIfResultsAtManagementGroupArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.resources.DeploymentStacksWhatIfResultsAtManagementGroupArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.resources.DeploymentStacksWhatIfResultsAtManagementGroup(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Deployment stack object.
   * 
   * Uses Azure REST API version 2025-07-01.
   */
  inline def DeploymentStacksWhatIfResultsAtResourceGroup(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.resources.DeploymentStacksWhatIfResultsAtResourceGroupArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.resources.DeploymentStacksWhatIfResultsAtResourceGroupArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.resources.DeploymentStacksWhatIfResultsAtResourceGroup(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Deployment stack object.
   * 
   * Uses Azure REST API version 2025-07-01.
   */
  inline def DeploymentStacksWhatIfResultsAtSubscription(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.resources.DeploymentStacksWhatIfResultsAtSubscriptionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.resources.DeploymentStacksWhatIfResultsAtSubscriptionArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.resources.DeploymentStacksWhatIfResultsAtSubscription(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Resource information.
   * 
   * Uses Azure REST API version 2024-03-01. In version 2.x of the Azure Native provider, it used API version 2022-09-01.
   * 
   * Other available API versions: 2020-10-01, 2021-01-01, 2021-04-01, 2022-09-01, 2023-07-01, 2024-07-01, 2024-11-01, 2025-03-01, 2025-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native resources [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   * ## Import
   * 
   * An existing resource can be imported using its type token, name, and identifier, e.g.
   * 
   * ```sh
   * \$ pulumi import azure-native:resources:Resource myresource1 /subscriptions/{subscriptionId}/resourcegroups/{resourceGroupName}/providers/{resourceProviderNamespace}/{parentResourcePath}/{resourceType}/{resourceName}
   * ```
   */
  inline def Resource(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.resources.ResourceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.resources.ResourceArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.resources.Resource(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Resource group information.
   * 
   * Uses Azure REST API version 2024-03-01. In version 2.x of the Azure Native provider, it used API version 2022-09-01.
   * 
   * Other available API versions: 2020-10-01, 2021-01-01, 2021-04-01, 2022-09-01, 2023-07-01, 2024-07-01, 2024-11-01, 2025-03-01, 2025-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native resources [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ResourceGroup(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.resources.ResourceGroupArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.resources.ResourceGroupArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.resources.ResourceGroup(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object ResourcesFunctions:
    /**
     * Gets a deployment script with a given name.
     * 
     * Uses Azure REST API version 2023-08-01.
     */
    inline def getAzureCliScript(args: Endofunction[com.pulumi.azurenative.resources.inputs.GetAzureCliScriptArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.resources.outputs.GetAzureCliScriptResult] =
      val argsBuilder = com.pulumi.azurenative.resources.inputs.GetAzureCliScriptArgs.builder
      com.pulumi.azurenative.resources.ResourcesFunctions.getAzureCliScript(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a deployment script with a given name.
     * 
     * Uses Azure REST API version 2023-08-01.
     */
    inline def getAzureCliScriptPlain(args: Endofunction[com.pulumi.azurenative.resources.inputs.GetAzureCliScriptPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.resources.outputs.GetAzureCliScriptResult] =
      val argsBuilder = com.pulumi.azurenative.resources.inputs.GetAzureCliScriptPlainArgs.builder
      com.pulumi.azurenative.resources.ResourcesFunctions.getAzureCliScriptPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a deployment script with a given name.
     * 
     * Uses Azure REST API version 2023-08-01.
     */
    inline def getAzurePowerShellScript(args: Endofunction[com.pulumi.azurenative.resources.inputs.GetAzurePowerShellScriptArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.resources.outputs.GetAzurePowerShellScriptResult] =
      val argsBuilder = com.pulumi.azurenative.resources.inputs.GetAzurePowerShellScriptArgs.builder
      com.pulumi.azurenative.resources.ResourcesFunctions.getAzurePowerShellScript(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a deployment script with a given name.
     * 
     * Uses Azure REST API version 2023-08-01.
     */
    inline def getAzurePowerShellScriptPlain(args: Endofunction[com.pulumi.azurenative.resources.inputs.GetAzurePowerShellScriptPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.resources.outputs.GetAzurePowerShellScriptResult] =
      val argsBuilder = com.pulumi.azurenative.resources.inputs.GetAzurePowerShellScriptPlainArgs.builder
      com.pulumi.azurenative.resources.ResourcesFunctions.getAzurePowerShellScriptPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a deployment.
     * 
     * Uses Azure REST API version 2024-03-01.
     * 
     * Other available API versions: 2020-10-01, 2021-01-01, 2021-04-01, 2022-09-01, 2023-07-01, 2024-07-01, 2024-11-01, 2025-03-01, 2025-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native resources [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDeployment(args: Endofunction[com.pulumi.azurenative.resources.inputs.GetDeploymentArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.resources.outputs.GetDeploymentResult] =
      val argsBuilder = com.pulumi.azurenative.resources.inputs.GetDeploymentArgs.builder
      com.pulumi.azurenative.resources.ResourcesFunctions.getDeployment(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a deployment.
     * 
     * Uses Azure REST API version 2024-03-01.
     * 
     * Other available API versions: 2020-10-01, 2021-01-01, 2021-04-01, 2022-09-01, 2023-07-01, 2024-07-01, 2024-11-01, 2025-03-01, 2025-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native resources [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDeploymentPlain(args: Endofunction[com.pulumi.azurenative.resources.inputs.GetDeploymentPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.resources.outputs.GetDeploymentResult] =
      val argsBuilder = com.pulumi.azurenative.resources.inputs.GetDeploymentPlainArgs.builder
      com.pulumi.azurenative.resources.ResourcesFunctions.getDeploymentPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a deployment.
     * 
     * Uses Azure REST API version 2024-03-01.
     * 
     * Other available API versions: 2020-10-01, 2021-01-01, 2021-04-01, 2022-09-01, 2023-07-01, 2024-07-01, 2024-11-01, 2025-03-01, 2025-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native resources [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDeploymentAtManagementGroupScope(args: Endofunction[com.pulumi.azurenative.resources.inputs.GetDeploymentAtManagementGroupScopeArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.resources.outputs.GetDeploymentAtManagementGroupScopeResult] =
      val argsBuilder = com.pulumi.azurenative.resources.inputs.GetDeploymentAtManagementGroupScopeArgs.builder
      com.pulumi.azurenative.resources.ResourcesFunctions.getDeploymentAtManagementGroupScope(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a deployment.
     * 
     * Uses Azure REST API version 2024-03-01.
     * 
     * Other available API versions: 2020-10-01, 2021-01-01, 2021-04-01, 2022-09-01, 2023-07-01, 2024-07-01, 2024-11-01, 2025-03-01, 2025-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native resources [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDeploymentAtManagementGroupScopePlain(args: Endofunction[com.pulumi.azurenative.resources.inputs.GetDeploymentAtManagementGroupScopePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.resources.outputs.GetDeploymentAtManagementGroupScopeResult] =
      val argsBuilder = com.pulumi.azurenative.resources.inputs.GetDeploymentAtManagementGroupScopePlainArgs.builder
      com.pulumi.azurenative.resources.ResourcesFunctions.getDeploymentAtManagementGroupScopePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a deployment.
     * 
     * Uses Azure REST API version 2024-03-01.
     * 
     * Other available API versions: 2020-10-01, 2021-01-01, 2021-04-01, 2022-09-01, 2023-07-01, 2024-07-01, 2024-11-01, 2025-03-01, 2025-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native resources [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDeploymentAtScope(args: Endofunction[com.pulumi.azurenative.resources.inputs.GetDeploymentAtScopeArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.resources.outputs.GetDeploymentAtScopeResult] =
      val argsBuilder = com.pulumi.azurenative.resources.inputs.GetDeploymentAtScopeArgs.builder
      com.pulumi.azurenative.resources.ResourcesFunctions.getDeploymentAtScope(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a deployment.
     * 
     * Uses Azure REST API version 2024-03-01.
     * 
     * Other available API versions: 2020-10-01, 2021-01-01, 2021-04-01, 2022-09-01, 2023-07-01, 2024-07-01, 2024-11-01, 2025-03-01, 2025-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native resources [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDeploymentAtScopePlain(args: Endofunction[com.pulumi.azurenative.resources.inputs.GetDeploymentAtScopePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.resources.outputs.GetDeploymentAtScopeResult] =
      val argsBuilder = com.pulumi.azurenative.resources.inputs.GetDeploymentAtScopePlainArgs.builder
      com.pulumi.azurenative.resources.ResourcesFunctions.getDeploymentAtScopePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a deployment.
     * 
     * Uses Azure REST API version 2024-03-01.
     * 
     * Other available API versions: 2020-10-01, 2021-01-01, 2021-04-01, 2022-09-01, 2023-07-01, 2024-07-01, 2024-11-01, 2025-03-01, 2025-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native resources [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDeploymentAtSubscriptionScope(args: Endofunction[com.pulumi.azurenative.resources.inputs.GetDeploymentAtSubscriptionScopeArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.resources.outputs.GetDeploymentAtSubscriptionScopeResult] =
      val argsBuilder = com.pulumi.azurenative.resources.inputs.GetDeploymentAtSubscriptionScopeArgs.builder
      com.pulumi.azurenative.resources.ResourcesFunctions.getDeploymentAtSubscriptionScope(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a deployment.
     * 
     * Uses Azure REST API version 2024-03-01.
     * 
     * Other available API versions: 2020-10-01, 2021-01-01, 2021-04-01, 2022-09-01, 2023-07-01, 2024-07-01, 2024-11-01, 2025-03-01, 2025-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native resources [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDeploymentAtSubscriptionScopePlain(args: Endofunction[com.pulumi.azurenative.resources.inputs.GetDeploymentAtSubscriptionScopePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.resources.outputs.GetDeploymentAtSubscriptionScopeResult] =
      val argsBuilder = com.pulumi.azurenative.resources.inputs.GetDeploymentAtSubscriptionScopePlainArgs.builder
      com.pulumi.azurenative.resources.ResourcesFunctions.getDeploymentAtSubscriptionScopePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a deployment.
     * 
     * Uses Azure REST API version 2024-03-01.
     * 
     * Other available API versions: 2020-10-01, 2021-01-01, 2021-04-01, 2022-09-01, 2023-07-01, 2024-07-01, 2024-11-01, 2025-03-01, 2025-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native resources [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDeploymentAtTenantScope(args: Endofunction[com.pulumi.azurenative.resources.inputs.GetDeploymentAtTenantScopeArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.resources.outputs.GetDeploymentAtTenantScopeResult] =
      val argsBuilder = com.pulumi.azurenative.resources.inputs.GetDeploymentAtTenantScopeArgs.builder
      com.pulumi.azurenative.resources.ResourcesFunctions.getDeploymentAtTenantScope(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a deployment.
     * 
     * Uses Azure REST API version 2024-03-01.
     * 
     * Other available API versions: 2020-10-01, 2021-01-01, 2021-04-01, 2022-09-01, 2023-07-01, 2024-07-01, 2024-11-01, 2025-03-01, 2025-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native resources [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDeploymentAtTenantScopePlain(args: Endofunction[com.pulumi.azurenative.resources.inputs.GetDeploymentAtTenantScopePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.resources.outputs.GetDeploymentAtTenantScopeResult] =
      val argsBuilder = com.pulumi.azurenative.resources.inputs.GetDeploymentAtTenantScopePlainArgs.builder
      com.pulumi.azurenative.resources.ResourcesFunctions.getDeploymentAtTenantScopePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the Deployment stack with the given name.
     * 
     * Uses Azure REST API version 2024-03-01.
     * 
     * Other available API versions: 2022-08-01-preview, 2025-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native resources [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDeploymentStackAtManagementGroup(args: Endofunction[com.pulumi.azurenative.resources.inputs.GetDeploymentStackAtManagementGroupArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.resources.outputs.GetDeploymentStackAtManagementGroupResult] =
      val argsBuilder = com.pulumi.azurenative.resources.inputs.GetDeploymentStackAtManagementGroupArgs.builder
      com.pulumi.azurenative.resources.ResourcesFunctions.getDeploymentStackAtManagementGroup(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the Deployment stack with the given name.
     * 
     * Uses Azure REST API version 2024-03-01.
     * 
     * Other available API versions: 2022-08-01-preview, 2025-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native resources [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDeploymentStackAtManagementGroupPlain(args: Endofunction[com.pulumi.azurenative.resources.inputs.GetDeploymentStackAtManagementGroupPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.resources.outputs.GetDeploymentStackAtManagementGroupResult] =
      val argsBuilder = com.pulumi.azurenative.resources.inputs.GetDeploymentStackAtManagementGroupPlainArgs.builder
      com.pulumi.azurenative.resources.ResourcesFunctions.getDeploymentStackAtManagementGroupPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the Deployment stack with the given name.
     * 
     * Uses Azure REST API version 2024-03-01.
     * 
     * Other available API versions: 2022-08-01-preview, 2025-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native resources [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDeploymentStackAtResourceGroup(args: Endofunction[com.pulumi.azurenative.resources.inputs.GetDeploymentStackAtResourceGroupArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.resources.outputs.GetDeploymentStackAtResourceGroupResult] =
      val argsBuilder = com.pulumi.azurenative.resources.inputs.GetDeploymentStackAtResourceGroupArgs.builder
      com.pulumi.azurenative.resources.ResourcesFunctions.getDeploymentStackAtResourceGroup(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the Deployment stack with the given name.
     * 
     * Uses Azure REST API version 2024-03-01.
     * 
     * Other available API versions: 2022-08-01-preview, 2025-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native resources [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDeploymentStackAtResourceGroupPlain(args: Endofunction[com.pulumi.azurenative.resources.inputs.GetDeploymentStackAtResourceGroupPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.resources.outputs.GetDeploymentStackAtResourceGroupResult] =
      val argsBuilder = com.pulumi.azurenative.resources.inputs.GetDeploymentStackAtResourceGroupPlainArgs.builder
      com.pulumi.azurenative.resources.ResourcesFunctions.getDeploymentStackAtResourceGroupPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the Deployment stack with the given name.
     * 
     * Uses Azure REST API version 2024-03-01.
     * 
     * Other available API versions: 2022-08-01-preview, 2025-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native resources [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDeploymentStackAtSubscription(args: Endofunction[com.pulumi.azurenative.resources.inputs.GetDeploymentStackAtSubscriptionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.resources.outputs.GetDeploymentStackAtSubscriptionResult] =
      val argsBuilder = com.pulumi.azurenative.resources.inputs.GetDeploymentStackAtSubscriptionArgs.builder
      com.pulumi.azurenative.resources.ResourcesFunctions.getDeploymentStackAtSubscription(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the Deployment stack with the given name.
     * 
     * Uses Azure REST API version 2024-03-01.
     * 
     * Other available API versions: 2022-08-01-preview, 2025-07-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native resources [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDeploymentStackAtSubscriptionPlain(args: Endofunction[com.pulumi.azurenative.resources.inputs.GetDeploymentStackAtSubscriptionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.resources.outputs.GetDeploymentStackAtSubscriptionResult] =
      val argsBuilder = com.pulumi.azurenative.resources.inputs.GetDeploymentStackAtSubscriptionPlainArgs.builder
      com.pulumi.azurenative.resources.ResourcesFunctions.getDeploymentStackAtSubscriptionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the Deployment stack with the given name.
     * 
     * Uses Azure REST API version 2025-07-01.
     */
    inline def getDeploymentStacksWhatIfResultsAtManagementGroup(args: Endofunction[com.pulumi.azurenative.resources.inputs.GetDeploymentStacksWhatIfResultsAtManagementGroupArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.resources.outputs.GetDeploymentStacksWhatIfResultsAtManagementGroupResult] =
      val argsBuilder = com.pulumi.azurenative.resources.inputs.GetDeploymentStacksWhatIfResultsAtManagementGroupArgs.builder
      com.pulumi.azurenative.resources.ResourcesFunctions.getDeploymentStacksWhatIfResultsAtManagementGroup(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the Deployment stack with the given name.
     * 
     * Uses Azure REST API version 2025-07-01.
     */
    inline def getDeploymentStacksWhatIfResultsAtManagementGroupPlain(args: Endofunction[com.pulumi.azurenative.resources.inputs.GetDeploymentStacksWhatIfResultsAtManagementGroupPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.resources.outputs.GetDeploymentStacksWhatIfResultsAtManagementGroupResult] =
      val argsBuilder = com.pulumi.azurenative.resources.inputs.GetDeploymentStacksWhatIfResultsAtManagementGroupPlainArgs.builder
      com.pulumi.azurenative.resources.ResourcesFunctions.getDeploymentStacksWhatIfResultsAtManagementGroupPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the Deployment stack with the given name.
     * 
     * Uses Azure REST API version 2025-07-01.
     */
    inline def getDeploymentStacksWhatIfResultsAtResourceGroup(args: Endofunction[com.pulumi.azurenative.resources.inputs.GetDeploymentStacksWhatIfResultsAtResourceGroupArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.resources.outputs.GetDeploymentStacksWhatIfResultsAtResourceGroupResult] =
      val argsBuilder = com.pulumi.azurenative.resources.inputs.GetDeploymentStacksWhatIfResultsAtResourceGroupArgs.builder
      com.pulumi.azurenative.resources.ResourcesFunctions.getDeploymentStacksWhatIfResultsAtResourceGroup(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the Deployment stack with the given name.
     * 
     * Uses Azure REST API version 2025-07-01.
     */
    inline def getDeploymentStacksWhatIfResultsAtResourceGroupPlain(args: Endofunction[com.pulumi.azurenative.resources.inputs.GetDeploymentStacksWhatIfResultsAtResourceGroupPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.resources.outputs.GetDeploymentStacksWhatIfResultsAtResourceGroupResult] =
      val argsBuilder = com.pulumi.azurenative.resources.inputs.GetDeploymentStacksWhatIfResultsAtResourceGroupPlainArgs.builder
      com.pulumi.azurenative.resources.ResourcesFunctions.getDeploymentStacksWhatIfResultsAtResourceGroupPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the Deployment stack with the given name.
     * 
     * Uses Azure REST API version 2025-07-01.
     */
    inline def getDeploymentStacksWhatIfResultsAtSubscription(args: Endofunction[com.pulumi.azurenative.resources.inputs.GetDeploymentStacksWhatIfResultsAtSubscriptionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.resources.outputs.GetDeploymentStacksWhatIfResultsAtSubscriptionResult] =
      val argsBuilder = com.pulumi.azurenative.resources.inputs.GetDeploymentStacksWhatIfResultsAtSubscriptionArgs.builder
      com.pulumi.azurenative.resources.ResourcesFunctions.getDeploymentStacksWhatIfResultsAtSubscription(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the Deployment stack with the given name.
     * 
     * Uses Azure REST API version 2025-07-01.
     */
    inline def getDeploymentStacksWhatIfResultsAtSubscriptionPlain(args: Endofunction[com.pulumi.azurenative.resources.inputs.GetDeploymentStacksWhatIfResultsAtSubscriptionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.resources.outputs.GetDeploymentStacksWhatIfResultsAtSubscriptionResult] =
      val argsBuilder = com.pulumi.azurenative.resources.inputs.GetDeploymentStacksWhatIfResultsAtSubscriptionPlainArgs.builder
      com.pulumi.azurenative.resources.ResourcesFunctions.getDeploymentStacksWhatIfResultsAtSubscriptionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a resource.
     * 
     * Uses Azure REST API version 2024-03-01.
     * 
     * Other available API versions: 2020-10-01, 2021-01-01, 2021-04-01, 2022-09-01, 2023-07-01, 2024-07-01, 2024-11-01, 2025-03-01, 2025-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native resources [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getResource(args: Endofunction[com.pulumi.azurenative.resources.inputs.GetResourceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.resources.outputs.GetResourceResult] =
      val argsBuilder = com.pulumi.azurenative.resources.inputs.GetResourceArgs.builder
      com.pulumi.azurenative.resources.ResourcesFunctions.getResource(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a resource.
     * 
     * Uses Azure REST API version 2024-03-01.
     * 
     * Other available API versions: 2020-10-01, 2021-01-01, 2021-04-01, 2022-09-01, 2023-07-01, 2024-07-01, 2024-11-01, 2025-03-01, 2025-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native resources [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getResourcePlain(args: Endofunction[com.pulumi.azurenative.resources.inputs.GetResourcePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.resources.outputs.GetResourceResult] =
      val argsBuilder = com.pulumi.azurenative.resources.inputs.GetResourcePlainArgs.builder
      com.pulumi.azurenative.resources.ResourcesFunctions.getResourcePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a resource group.
     * 
     * Uses Azure REST API version 2024-03-01.
     * 
     * Other available API versions: 2020-10-01, 2021-01-01, 2021-04-01, 2022-09-01, 2023-07-01, 2024-07-01, 2024-11-01, 2025-03-01, 2025-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native resources [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getResourceGroup(args: Endofunction[com.pulumi.azurenative.resources.inputs.GetResourceGroupArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.resources.outputs.GetResourceGroupResult] =
      val argsBuilder = com.pulumi.azurenative.resources.inputs.GetResourceGroupArgs.builder
      com.pulumi.azurenative.resources.ResourcesFunctions.getResourceGroup(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a resource group.
     * 
     * Uses Azure REST API version 2024-03-01.
     * 
     * Other available API versions: 2020-10-01, 2021-01-01, 2021-04-01, 2022-09-01, 2023-07-01, 2024-07-01, 2024-11-01, 2025-03-01, 2025-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native resources [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getResourceGroupPlain(args: Endofunction[com.pulumi.azurenative.resources.inputs.GetResourceGroupPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.resources.outputs.GetResourceGroupResult] =
      val argsBuilder = com.pulumi.azurenative.resources.inputs.GetResourceGroupPlainArgs.builder
      com.pulumi.azurenative.resources.ResourcesFunctions.getResourceGroupPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Wrapper resource for tags API requests and responses.
     * 
     * Uses Azure REST API version 2024-03-01.
     * 
     * Other available API versions: 2020-10-01, 2021-01-01, 2021-04-01, 2022-09-01, 2023-07-01, 2024-07-01, 2024-11-01, 2025-03-01, 2025-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native resources [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getTagAtScope(args: Endofunction[com.pulumi.azurenative.resources.inputs.GetTagAtScopeArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.resources.outputs.GetTagAtScopeResult] =
      val argsBuilder = com.pulumi.azurenative.resources.inputs.GetTagAtScopeArgs.builder
      com.pulumi.azurenative.resources.ResourcesFunctions.getTagAtScope(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Wrapper resource for tags API requests and responses.
     * 
     * Uses Azure REST API version 2024-03-01.
     * 
     * Other available API versions: 2020-10-01, 2021-01-01, 2021-04-01, 2022-09-01, 2023-07-01, 2024-07-01, 2024-11-01, 2025-03-01, 2025-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native resources [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getTagAtScopePlain(args: Endofunction[com.pulumi.azurenative.resources.inputs.GetTagAtScopePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.resources.outputs.GetTagAtScopeResult] =
      val argsBuilder = com.pulumi.azurenative.resources.inputs.GetTagAtScopePlainArgs.builder
      com.pulumi.azurenative.resources.ResourcesFunctions.getTagAtScopePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a Template Spec with a given name.
     * 
     * Uses Azure REST API version 2022-02-01.
     * 
     * Other available API versions: 2021-03-01-preview, 2021-05-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native resources [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getTemplateSpec(args: Endofunction[com.pulumi.azurenative.resources.inputs.GetTemplateSpecArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.resources.outputs.GetTemplateSpecResult] =
      val argsBuilder = com.pulumi.azurenative.resources.inputs.GetTemplateSpecArgs.builder
      com.pulumi.azurenative.resources.ResourcesFunctions.getTemplateSpec(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a Template Spec with a given name.
     * 
     * Uses Azure REST API version 2022-02-01.
     * 
     * Other available API versions: 2021-03-01-preview, 2021-05-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native resources [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getTemplateSpecPlain(args: Endofunction[com.pulumi.azurenative.resources.inputs.GetTemplateSpecPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.resources.outputs.GetTemplateSpecResult] =
      val argsBuilder = com.pulumi.azurenative.resources.inputs.GetTemplateSpecPlainArgs.builder
      com.pulumi.azurenative.resources.ResourcesFunctions.getTemplateSpecPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a Template Spec version from a specific Template Spec.
     * 
     * Uses Azure REST API version 2022-02-01.
     * 
     * Other available API versions: 2021-03-01-preview, 2021-05-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native resources [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getTemplateSpecVersion(args: Endofunction[com.pulumi.azurenative.resources.inputs.GetTemplateSpecVersionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.resources.outputs.GetTemplateSpecVersionResult] =
      val argsBuilder = com.pulumi.azurenative.resources.inputs.GetTemplateSpecVersionArgs.builder
      com.pulumi.azurenative.resources.ResourcesFunctions.getTemplateSpecVersion(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a Template Spec version from a specific Template Spec.
     * 
     * Uses Azure REST API version 2022-02-01.
     * 
     * Other available API versions: 2021-03-01-preview, 2021-05-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native resources [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getTemplateSpecVersionPlain(args: Endofunction[com.pulumi.azurenative.resources.inputs.GetTemplateSpecVersionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.resources.outputs.GetTemplateSpecVersionResult] =
      val argsBuilder = com.pulumi.azurenative.resources.inputs.GetTemplateSpecVersionPlainArgs.builder
      com.pulumi.azurenative.resources.ResourcesFunctions.getTemplateSpecVersionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * Wrapper resource for tags API requests and responses.
   * 
   * Uses Azure REST API version 2024-03-01. In version 2.x of the Azure Native provider, it used API version 2022-09-01.
   * 
   * Other available API versions: 2020-10-01, 2021-01-01, 2021-04-01, 2022-09-01, 2023-07-01, 2024-07-01, 2024-11-01, 2025-03-01, 2025-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native resources [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def TagAtScope(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.resources.TagAtScopeArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.resources.TagAtScopeArgs.builder
    com.pulumi.azurenative.resources.TagAtScope(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Template Spec object.
   * 
   * Uses Azure REST API version 2022-02-01. In version 2.x of the Azure Native provider, it used API version 2022-02-01.
   * 
   * Other available API versions: 2021-03-01-preview, 2021-05-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native resources [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def TemplateSpec(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.resources.TemplateSpecArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.resources.TemplateSpecArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.resources.TemplateSpec(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Template Spec Version object.
   * 
   * Uses Azure REST API version 2022-02-01. In version 2.x of the Azure Native provider, it used API version 2022-02-01.
   * 
   * Other available API versions: 2021-03-01-preview, 2021-05-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native resources [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def TemplateSpecVersion(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.resources.TemplateSpecVersionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.resources.TemplateSpecVersionArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.resources.TemplateSpecVersion(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
