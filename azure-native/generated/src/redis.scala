package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object redis:
  /**
   * Response to get/put access policy.
   * 
   * Uses Azure REST API version 2024-11-01.
   * 
   * Other available API versions: 2023-05-01-preview, 2023-08-01, 2024-03-01, 2024-04-01-preview, 2025-08-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native redis [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def AccessPolicy(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.redis.AccessPolicyArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.redis.AccessPolicyArgs.builder
    com.pulumi.azurenative.redis.AccessPolicy(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Response to an operation on access policy assignment
   * 
   * Uses Azure REST API version 2024-11-01.
   * 
   * Other available API versions: 2023-05-01-preview, 2023-08-01, 2024-03-01, 2024-04-01-preview, 2025-08-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native redis [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def AccessPolicyAssignment(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.redis.AccessPolicyAssignmentArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.redis.AccessPolicyAssignmentArgs.builder
    com.pulumi.azurenative.redis.AccessPolicyAssignment(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A firewall rule on a redis cache has a name, and describes a contiguous range of IP addresses permitted to connect
   * 
   * Uses Azure REST API version 2024-11-01.
   * 
   * Other available API versions: 2017-02-01, 2017-10-01, 2018-03-01, 2019-07-01, 2020-06-01, 2020-12-01, 2021-06-01, 2022-05-01, 2022-06-01, 2023-04-01, 2023-05-01-preview, 2023-08-01, 2024-03-01, 2024-04-01-preview, 2025-08-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native redis [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def FirewallRule(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.redis.FirewallRuleArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.redis.FirewallRuleArgs.builder
    com.pulumi.azurenative.redis.FirewallRule(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Response to put/get linked server (with properties) for Redis cache.
   * 
   * Uses Azure REST API version 2024-11-01.
   * 
   * Other available API versions: 2017-10-01, 2018-03-01, 2019-07-01, 2020-06-01, 2020-12-01, 2021-06-01, 2022-05-01, 2022-06-01, 2023-04-01, 2023-05-01-preview, 2023-08-01, 2024-03-01, 2024-04-01-preview, 2025-08-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native redis [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def LinkedServer(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.redis.LinkedServerArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.redis.LinkedServerArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    com.pulumi.azurenative.redis.LinkedServer(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Response to put/get patch schedules for Redis cache.
   * 
   * Uses Azure REST API version 2024-11-01.
   * 
   * Other available API versions: 2016-04-01, 2017-02-01, 2017-10-01, 2018-03-01, 2019-07-01, 2020-06-01, 2020-12-01, 2021-06-01, 2022-05-01, 2022-06-01, 2023-04-01, 2023-05-01-preview, 2023-08-01, 2024-03-01, 2024-04-01-preview, 2025-08-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native redis [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def PatchSchedule(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.redis.PatchScheduleArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.redis.PatchScheduleArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    com.pulumi.azurenative.redis.PatchSchedule(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The private endpoint connection resource.
   * 
   * Uses Azure REST API version 2024-11-01.
   * 
   * Other available API versions: 2020-06-01, 2020-12-01, 2021-06-01, 2022-05-01, 2022-06-01, 2023-04-01, 2023-05-01-preview, 2023-08-01, 2024-03-01, 2024-04-01-preview, 2025-08-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native redis [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def PrivateEndpointConnection(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.redis.PrivateEndpointConnectionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.redis.PrivateEndpointConnectionArgs.builder
    com.pulumi.azurenative.redis.PrivateEndpointConnection(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A single Redis item in List or Get Operation.
   * 
   * Uses Azure REST API version 2024-11-01.
   * 
   * Other available API versions: 2015-08-01, 2016-04-01, 2017-02-01, 2017-10-01, 2018-03-01, 2019-07-01, 2020-06-01, 2020-12-01, 2021-06-01, 2022-05-01, 2022-06-01, 2023-04-01, 2023-05-01-preview, 2023-08-01, 2024-03-01, 2024-04-01-preview, 2025-08-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native redis [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Redis(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.redis.RedisArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.redis.RedisArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.redis.Redis(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A firewall rule on a redis cache has a name, and describes a contiguous range of IP addresses permitted to connect
   * 
   * Uses Azure REST API version 2016-04-01.
   */
  inline def RedisFirewallRule(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.redis.RedisFirewallRuleArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.redis.RedisFirewallRuleArgs.builder
    com.pulumi.azurenative.redis.RedisFirewallRule(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object RedisFunctions:
    /**
     * Gets the detailed information about an access policy of a redis cache
     * 
     * Uses Azure REST API version 2024-11-01.
     * 
     * Other available API versions: 2023-05-01-preview, 2023-08-01, 2024-03-01, 2024-04-01-preview, 2025-08-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native redis [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAccessPolicy(args: Endofunction[com.pulumi.azurenative.redis.inputs.GetAccessPolicyArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.redis.outputs.GetAccessPolicyResult] =
      val argsBuilder = com.pulumi.azurenative.redis.inputs.GetAccessPolicyArgs.builder
      com.pulumi.azurenative.redis.RedisFunctions.getAccessPolicy(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the detailed information about an access policy of a redis cache
     * 
     * Uses Azure REST API version 2024-11-01.
     * 
     * Other available API versions: 2023-05-01-preview, 2023-08-01, 2024-03-01, 2024-04-01-preview, 2025-08-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native redis [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAccessPolicyPlain(args: Endofunction[com.pulumi.azurenative.redis.inputs.GetAccessPolicyPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.redis.outputs.GetAccessPolicyResult] =
      val argsBuilder = com.pulumi.azurenative.redis.inputs.GetAccessPolicyPlainArgs.builder
      com.pulumi.azurenative.redis.RedisFunctions.getAccessPolicyPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the list of assignments for an access policy of a redis cache
     * 
     * Uses Azure REST API version 2024-11-01.
     * 
     * Other available API versions: 2023-05-01-preview, 2023-08-01, 2024-03-01, 2024-04-01-preview, 2025-08-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native redis [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAccessPolicyAssignment(args: Endofunction[com.pulumi.azurenative.redis.inputs.GetAccessPolicyAssignmentArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.redis.outputs.GetAccessPolicyAssignmentResult] =
      val argsBuilder = com.pulumi.azurenative.redis.inputs.GetAccessPolicyAssignmentArgs.builder
      com.pulumi.azurenative.redis.RedisFunctions.getAccessPolicyAssignment(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the list of assignments for an access policy of a redis cache
     * 
     * Uses Azure REST API version 2024-11-01.
     * 
     * Other available API versions: 2023-05-01-preview, 2023-08-01, 2024-03-01, 2024-04-01-preview, 2025-08-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native redis [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAccessPolicyAssignmentPlain(args: Endofunction[com.pulumi.azurenative.redis.inputs.GetAccessPolicyAssignmentPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.redis.outputs.GetAccessPolicyAssignmentResult] =
      val argsBuilder = com.pulumi.azurenative.redis.inputs.GetAccessPolicyAssignmentPlainArgs.builder
      com.pulumi.azurenative.redis.RedisFunctions.getAccessPolicyAssignmentPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a single firewall rule in a specified redis cache.
     * 
     * Uses Azure REST API version 2024-11-01.
     * 
     * Other available API versions: 2017-02-01, 2017-10-01, 2018-03-01, 2019-07-01, 2020-06-01, 2020-12-01, 2021-06-01, 2022-05-01, 2022-06-01, 2023-04-01, 2023-05-01-preview, 2023-08-01, 2024-03-01, 2024-04-01-preview, 2025-08-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native redis [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getFirewallRule(args: Endofunction[com.pulumi.azurenative.redis.inputs.GetFirewallRuleArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.redis.outputs.GetFirewallRuleResult] =
      val argsBuilder = com.pulumi.azurenative.redis.inputs.GetFirewallRuleArgs.builder
      com.pulumi.azurenative.redis.RedisFunctions.getFirewallRule(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a single firewall rule in a specified redis cache.
     * 
     * Uses Azure REST API version 2024-11-01.
     * 
     * Other available API versions: 2017-02-01, 2017-10-01, 2018-03-01, 2019-07-01, 2020-06-01, 2020-12-01, 2021-06-01, 2022-05-01, 2022-06-01, 2023-04-01, 2023-05-01-preview, 2023-08-01, 2024-03-01, 2024-04-01-preview, 2025-08-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native redis [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getFirewallRulePlain(args: Endofunction[com.pulumi.azurenative.redis.inputs.GetFirewallRulePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.redis.outputs.GetFirewallRuleResult] =
      val argsBuilder = com.pulumi.azurenative.redis.inputs.GetFirewallRulePlainArgs.builder
      com.pulumi.azurenative.redis.RedisFunctions.getFirewallRulePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the detailed information about a linked server of a redis cache (requires Premium SKU).
     * 
     * Uses Azure REST API version 2024-11-01.
     * 
     * Other available API versions: 2017-10-01, 2018-03-01, 2019-07-01, 2020-06-01, 2020-12-01, 2021-06-01, 2022-05-01, 2022-06-01, 2023-04-01, 2023-05-01-preview, 2023-08-01, 2024-03-01, 2024-04-01-preview, 2025-08-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native redis [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getLinkedServer(args: Endofunction[com.pulumi.azurenative.redis.inputs.GetLinkedServerArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.redis.outputs.GetLinkedServerResult] =
      val argsBuilder = com.pulumi.azurenative.redis.inputs.GetLinkedServerArgs.builder
      com.pulumi.azurenative.redis.RedisFunctions.getLinkedServer(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the detailed information about a linked server of a redis cache (requires Premium SKU).
     * 
     * Uses Azure REST API version 2024-11-01.
     * 
     * Other available API versions: 2017-10-01, 2018-03-01, 2019-07-01, 2020-06-01, 2020-12-01, 2021-06-01, 2022-05-01, 2022-06-01, 2023-04-01, 2023-05-01-preview, 2023-08-01, 2024-03-01, 2024-04-01-preview, 2025-08-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native redis [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getLinkedServerPlain(args: Endofunction[com.pulumi.azurenative.redis.inputs.GetLinkedServerPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.redis.outputs.GetLinkedServerResult] =
      val argsBuilder = com.pulumi.azurenative.redis.inputs.GetLinkedServerPlainArgs.builder
      com.pulumi.azurenative.redis.RedisFunctions.getLinkedServerPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the patching schedule of a redis cache.
     * 
     * Uses Azure REST API version 2024-11-01.
     * 
     * Other available API versions: 2016-04-01, 2017-02-01, 2017-10-01, 2018-03-01, 2019-07-01, 2020-06-01, 2020-12-01, 2021-06-01, 2022-05-01, 2022-06-01, 2023-04-01, 2023-05-01-preview, 2023-08-01, 2024-03-01, 2024-04-01-preview, 2025-08-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native redis [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPatchSchedule(args: Endofunction[com.pulumi.azurenative.redis.inputs.GetPatchScheduleArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.redis.outputs.GetPatchScheduleResult] =
      val argsBuilder = com.pulumi.azurenative.redis.inputs.GetPatchScheduleArgs.builder
      com.pulumi.azurenative.redis.RedisFunctions.getPatchSchedule(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the patching schedule of a redis cache.
     * 
     * Uses Azure REST API version 2024-11-01.
     * 
     * Other available API versions: 2016-04-01, 2017-02-01, 2017-10-01, 2018-03-01, 2019-07-01, 2020-06-01, 2020-12-01, 2021-06-01, 2022-05-01, 2022-06-01, 2023-04-01, 2023-05-01-preview, 2023-08-01, 2024-03-01, 2024-04-01-preview, 2025-08-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native redis [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPatchSchedulePlain(args: Endofunction[com.pulumi.azurenative.redis.inputs.GetPatchSchedulePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.redis.outputs.GetPatchScheduleResult] =
      val argsBuilder = com.pulumi.azurenative.redis.inputs.GetPatchSchedulePlainArgs.builder
      com.pulumi.azurenative.redis.RedisFunctions.getPatchSchedulePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the specified private endpoint connection associated with the redis cache.
     * 
     * Uses Azure REST API version 2024-11-01.
     * 
     * Other available API versions: 2020-06-01, 2020-12-01, 2021-06-01, 2022-05-01, 2022-06-01, 2023-04-01, 2023-05-01-preview, 2023-08-01, 2024-03-01, 2024-04-01-preview, 2025-08-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native redis [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPrivateEndpointConnection(args: Endofunction[com.pulumi.azurenative.redis.inputs.GetPrivateEndpointConnectionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.redis.outputs.GetPrivateEndpointConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.redis.inputs.GetPrivateEndpointConnectionArgs.builder
      com.pulumi.azurenative.redis.RedisFunctions.getPrivateEndpointConnection(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the specified private endpoint connection associated with the redis cache.
     * 
     * Uses Azure REST API version 2024-11-01.
     * 
     * Other available API versions: 2020-06-01, 2020-12-01, 2021-06-01, 2022-05-01, 2022-06-01, 2023-04-01, 2023-05-01-preview, 2023-08-01, 2024-03-01, 2024-04-01-preview, 2025-08-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native redis [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPrivateEndpointConnectionPlain(args: Endofunction[com.pulumi.azurenative.redis.inputs.GetPrivateEndpointConnectionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.redis.outputs.GetPrivateEndpointConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.redis.inputs.GetPrivateEndpointConnectionPlainArgs.builder
      com.pulumi.azurenative.redis.RedisFunctions.getPrivateEndpointConnectionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a Redis cache (resource description).
     * 
     * Uses Azure REST API version 2024-11-01.
     * 
     * Other available API versions: 2015-08-01, 2016-04-01, 2017-02-01, 2017-10-01, 2018-03-01, 2019-07-01, 2020-06-01, 2020-12-01, 2021-06-01, 2022-05-01, 2022-06-01, 2023-04-01, 2023-05-01-preview, 2023-08-01, 2024-03-01, 2024-04-01-preview, 2025-08-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native redis [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getRedis(args: Endofunction[com.pulumi.azurenative.redis.inputs.GetRedisArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.redis.outputs.GetRedisResult] =
      val argsBuilder = com.pulumi.azurenative.redis.inputs.GetRedisArgs.builder
      com.pulumi.azurenative.redis.RedisFunctions.getRedis(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a Redis cache (resource description).
     * 
     * Uses Azure REST API version 2024-11-01.
     * 
     * Other available API versions: 2015-08-01, 2016-04-01, 2017-02-01, 2017-10-01, 2018-03-01, 2019-07-01, 2020-06-01, 2020-12-01, 2021-06-01, 2022-05-01, 2022-06-01, 2023-04-01, 2023-05-01-preview, 2023-08-01, 2024-03-01, 2024-04-01-preview, 2025-08-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native redis [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getRedisPlain(args: Endofunction[com.pulumi.azurenative.redis.inputs.GetRedisPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.redis.outputs.GetRedisResult] =
      val argsBuilder = com.pulumi.azurenative.redis.inputs.GetRedisPlainArgs.builder
      com.pulumi.azurenative.redis.RedisFunctions.getRedisPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a single firewall rule in a specified redis cache.
     * 
     * Uses Azure REST API version 2016-04-01.
     */
    inline def getRedisFirewallRule(args: Endofunction[com.pulumi.azurenative.redis.inputs.GetRedisFirewallRuleArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.redis.outputs.GetRedisFirewallRuleResult] =
      val argsBuilder = com.pulumi.azurenative.redis.inputs.GetRedisFirewallRuleArgs.builder
      com.pulumi.azurenative.redis.RedisFunctions.getRedisFirewallRule(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a single firewall rule in a specified redis cache.
     * 
     * Uses Azure REST API version 2016-04-01.
     */
    inline def getRedisFirewallRulePlain(args: Endofunction[com.pulumi.azurenative.redis.inputs.GetRedisFirewallRulePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.redis.outputs.GetRedisFirewallRuleResult] =
      val argsBuilder = com.pulumi.azurenative.redis.inputs.GetRedisFirewallRulePlainArgs.builder
      com.pulumi.azurenative.redis.RedisFunctions.getRedisFirewallRulePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the detailed information about a linked server of a redis cache (requires Premium SKU).
     * 
     * Uses Azure REST API version 2017-02-01.
     */
    inline def getRedisLinkedServer(args: Endofunction[com.pulumi.azurenative.redis.inputs.GetRedisLinkedServerArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.redis.outputs.GetRedisLinkedServerResult] =
      val argsBuilder = com.pulumi.azurenative.redis.inputs.GetRedisLinkedServerArgs.builder
      com.pulumi.azurenative.redis.RedisFunctions.getRedisLinkedServer(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the detailed information about a linked server of a redis cache (requires Premium SKU).
     * 
     * Uses Azure REST API version 2017-02-01.
     */
    inline def getRedisLinkedServerPlain(args: Endofunction[com.pulumi.azurenative.redis.inputs.GetRedisLinkedServerPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.redis.outputs.GetRedisLinkedServerResult] =
      val argsBuilder = com.pulumi.azurenative.redis.inputs.GetRedisLinkedServerPlainArgs.builder
      com.pulumi.azurenative.redis.RedisFunctions.getRedisLinkedServerPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Retrieve a Redis cache&#39;s access keys. This operation requires write permission to the cache resource.
     * 
     * Uses Azure REST API version 2024-11-01.
     * 
     * Other available API versions: 2015-08-01, 2016-04-01, 2017-02-01, 2017-10-01, 2018-03-01, 2019-07-01, 2020-06-01, 2020-12-01, 2021-06-01, 2022-05-01, 2022-06-01, 2023-04-01, 2023-05-01-preview, 2023-08-01, 2024-03-01, 2024-04-01-preview, 2025-08-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native redis [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listRedisKeys(args: Endofunction[com.pulumi.azurenative.redis.inputs.ListRedisKeysArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.redis.outputs.ListRedisKeysResult] =
      val argsBuilder = com.pulumi.azurenative.redis.inputs.ListRedisKeysArgs.builder
      com.pulumi.azurenative.redis.RedisFunctions.listRedisKeys(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Retrieve a Redis cache&#39;s access keys. This operation requires write permission to the cache resource.
     * 
     * Uses Azure REST API version 2024-11-01.
     * 
     * Other available API versions: 2015-08-01, 2016-04-01, 2017-02-01, 2017-10-01, 2018-03-01, 2019-07-01, 2020-06-01, 2020-12-01, 2021-06-01, 2022-05-01, 2022-06-01, 2023-04-01, 2023-05-01-preview, 2023-08-01, 2024-03-01, 2024-04-01-preview, 2025-08-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native redis [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listRedisKeysPlain(args: Endofunction[com.pulumi.azurenative.redis.inputs.ListRedisKeysPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.redis.outputs.ListRedisKeysResult] =
      val argsBuilder = com.pulumi.azurenative.redis.inputs.ListRedisKeysPlainArgs.builder
      com.pulumi.azurenative.redis.RedisFunctions.listRedisKeysPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * Response to put/get linked server (with properties) for Redis cache.
   * 
   * Uses Azure REST API version 2017-02-01.
   */
  inline def RedisLinkedServer(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.redis.RedisLinkedServerArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.redis.RedisLinkedServerArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    com.pulumi.azurenative.redis.RedisLinkedServer(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
