package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object management:
  /**
   * Settings defined at the Management Group scope.
   * 
   * Uses Azure REST API version 2023-04-01. In version 2.x of the Azure Native provider, it used API version 2021-04-01.
   * 
   * Other available API versions: 2021-04-01, 2024-02-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native management [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def HierarchySetting(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.management.HierarchySettingArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.management.HierarchySettingArgs.builder
    com.pulumi.azurenative.management.HierarchySetting(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object ManagementFunctions:
    /**
     * List all entities (Management Groups, Subscriptions, etc.) for the authenticated user.
     * 
     * Uses Azure REST API version 2023-04-01.
     * 
     * Other available API versions: 2021-04-01, 2024-02-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native management [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getEntity(args: Endofunction[com.pulumi.azurenative.management.inputs.GetEntityArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.management.outputs.GetEntityResult] =
      val argsBuilder = com.pulumi.azurenative.management.inputs.GetEntityArgs.builder
      com.pulumi.azurenative.management.ManagementFunctions.getEntity(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * List all entities (Management Groups, Subscriptions, etc.) for the authenticated user.
     * 
     * Uses Azure REST API version 2023-04-01.
     * 
     * Other available API versions: 2021-04-01, 2024-02-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native management [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getEntityPlain(args: Endofunction[com.pulumi.azurenative.management.inputs.GetEntityPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.management.outputs.GetEntityResult] =
      val argsBuilder = com.pulumi.azurenative.management.inputs.GetEntityPlainArgs.builder
      com.pulumi.azurenative.management.ManagementFunctions.getEntityPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the hierarchy settings defined at the Management Group level. Settings can only be set on the root Management Group of the hierarchy.
     * 
     * Uses Azure REST API version 2023-04-01.
     * 
     * Other available API versions: 2021-04-01, 2024-02-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native management [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getHierarchySetting(args: Endofunction[com.pulumi.azurenative.management.inputs.GetHierarchySettingArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.management.outputs.GetHierarchySettingResult] =
      val argsBuilder = com.pulumi.azurenative.management.inputs.GetHierarchySettingArgs.builder
      com.pulumi.azurenative.management.ManagementFunctions.getHierarchySetting(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the hierarchy settings defined at the Management Group level. Settings can only be set on the root Management Group of the hierarchy.
     * 
     * Uses Azure REST API version 2023-04-01.
     * 
     * Other available API versions: 2021-04-01, 2024-02-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native management [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getHierarchySettingPlain(args: Endofunction[com.pulumi.azurenative.management.inputs.GetHierarchySettingPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.management.outputs.GetHierarchySettingResult] =
      val argsBuilder = com.pulumi.azurenative.management.inputs.GetHierarchySettingPlainArgs.builder
      com.pulumi.azurenative.management.ManagementFunctions.getHierarchySettingPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the details of the management group.
     * 
     * Uses Azure REST API version 2023-04-01.
     * 
     * Other available API versions: 2021-04-01, 2024-02-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native management [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getManagementGroup(args: Endofunction[com.pulumi.azurenative.management.inputs.GetManagementGroupArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.management.outputs.GetManagementGroupResult] =
      val argsBuilder = com.pulumi.azurenative.management.inputs.GetManagementGroupArgs.builder
      com.pulumi.azurenative.management.ManagementFunctions.getManagementGroup(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the details of the management group.
     * 
     * Uses Azure REST API version 2023-04-01.
     * 
     * Other available API versions: 2021-04-01, 2024-02-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native management [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getManagementGroupPlain(args: Endofunction[com.pulumi.azurenative.management.inputs.GetManagementGroupPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.management.outputs.GetManagementGroupResult] =
      val argsBuilder = com.pulumi.azurenative.management.inputs.GetManagementGroupPlainArgs.builder
      com.pulumi.azurenative.management.ManagementFunctions.getManagementGroupPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Retrieves details about given subscription which is associated with the management group.
     * 
     * Uses Azure REST API version 2023-04-01.
     * 
     * Other available API versions: 2021-04-01, 2024-02-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native management [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getManagementGroupSubscription(args: Endofunction[com.pulumi.azurenative.management.inputs.GetManagementGroupSubscriptionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.management.outputs.GetManagementGroupSubscriptionResult] =
      val argsBuilder = com.pulumi.azurenative.management.inputs.GetManagementGroupSubscriptionArgs.builder
      com.pulumi.azurenative.management.ManagementFunctions.getManagementGroupSubscription(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Retrieves details about given subscription which is associated with the management group.
     * 
     * Uses Azure REST API version 2023-04-01.
     * 
     * Other available API versions: 2021-04-01, 2024-02-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native management [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getManagementGroupSubscriptionPlain(args: Endofunction[com.pulumi.azurenative.management.inputs.GetManagementGroupSubscriptionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.management.outputs.GetManagementGroupSubscriptionResult] =
      val argsBuilder = com.pulumi.azurenative.management.inputs.GetManagementGroupSubscriptionPlainArgs.builder
      com.pulumi.azurenative.management.ManagementFunctions.getManagementGroupSubscriptionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the details of the serviceGroup
     * 
     * Uses Azure REST API version 2024-02-01-preview.
     */
    inline def getServiceGroup(args: Endofunction[com.pulumi.azurenative.management.inputs.GetServiceGroupArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.management.outputs.GetServiceGroupResult] =
      val argsBuilder = com.pulumi.azurenative.management.inputs.GetServiceGroupArgs.builder
      com.pulumi.azurenative.management.ManagementFunctions.getServiceGroup(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the details of the serviceGroup
     * 
     * Uses Azure REST API version 2024-02-01-preview.
     */
    inline def getServiceGroupPlain(args: Endofunction[com.pulumi.azurenative.management.inputs.GetServiceGroupPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.management.outputs.GetServiceGroupResult] =
      val argsBuilder = com.pulumi.azurenative.management.inputs.GetServiceGroupPlainArgs.builder
      com.pulumi.azurenative.management.ManagementFunctions.getServiceGroupPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the details of the serviceGroup&#39;s ancestors
     * 
     * Uses Azure REST API version 2024-02-01-preview.
     */
    inline def listServiceGroupAncestors(args: Endofunction[com.pulumi.azurenative.management.inputs.ListServiceGroupAncestorsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.management.outputs.ListServiceGroupAncestorsResult] =
      val argsBuilder = com.pulumi.azurenative.management.inputs.ListServiceGroupAncestorsArgs.builder
      com.pulumi.azurenative.management.ManagementFunctions.listServiceGroupAncestors(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the details of the serviceGroup&#39;s ancestors
     * 
     * Uses Azure REST API version 2024-02-01-preview.
     */
    inline def listServiceGroupAncestorsPlain(args: Endofunction[com.pulumi.azurenative.management.inputs.ListServiceGroupAncestorsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.management.outputs.ListServiceGroupAncestorsResult] =
      val argsBuilder = com.pulumi.azurenative.management.inputs.ListServiceGroupAncestorsPlainArgs.builder
      com.pulumi.azurenative.management.ManagementFunctions.listServiceGroupAncestorsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * The management group details.
   * 
   * Uses Azure REST API version 2023-04-01. In version 2.x of the Azure Native provider, it used API version 2021-04-01.
   * 
   * Other available API versions: 2021-04-01, 2024-02-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native management [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ManagementGroup(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.management.ManagementGroupArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.management.ManagementGroupArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    com.pulumi.azurenative.management.ManagementGroup(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The details of subscription under management group.
   * 
   * Uses Azure REST API version 2023-04-01. In version 2.x of the Azure Native provider, it used API version 2021-04-01.
   * 
   * Other available API versions: 2021-04-01, 2024-02-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native management [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ManagementGroupSubscription(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.management.ManagementGroupSubscriptionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.management.ManagementGroupSubscriptionArgs.builder
    com.pulumi.azurenative.management.ManagementGroupSubscription(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The serviceGroup details.
   * 
   * Uses Azure REST API version 2024-02-01-preview.
   */
  inline def ServiceGroup(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.management.ServiceGroupArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.management.ServiceGroupArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.management.ServiceGroup(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
