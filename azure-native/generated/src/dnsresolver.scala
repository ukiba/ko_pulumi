package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object dnsresolver:
  /**
   * Describes a DNS forwarding ruleset.
   * 
   * Uses Azure REST API version 2023-07-01-preview.
   * 
   * Other available API versions: 2020-04-01-preview, 2022-07-01, 2025-05-01, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dnsresolver [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def DnsForwardingRuleset(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.dnsresolver.DnsForwardingRulesetArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.dnsresolver.DnsForwardingRulesetArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.dnsresolver.DnsForwardingRuleset(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Describes a DNS resolver.
   * 
   * Uses Azure REST API version 2023-07-01-preview.
   * 
   * Other available API versions: 2020-04-01-preview, 2022-07-01, 2025-05-01, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dnsresolver [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def DnsResolver(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.dnsresolver.DnsResolverArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.dnsresolver.DnsResolverArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.dnsresolver.DnsResolver(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Describes a DNS resolver domain list.
   * 
   * Uses Azure REST API version 2023-07-01-preview.
   * 
   * Other available API versions: 2025-05-01, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dnsresolver [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def DnsResolverDomainList(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.dnsresolver.DnsResolverDomainListArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.dnsresolver.DnsResolverDomainListArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.dnsresolver.DnsResolverDomainList(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Describes a DNS resolver policy.
   * 
   * Uses Azure REST API version 2023-07-01-preview.
   * 
   * Other available API versions: 2025-05-01, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dnsresolver [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def DnsResolverPolicy(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.dnsresolver.DnsResolverPolicyArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.dnsresolver.DnsResolverPolicyArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.dnsresolver.DnsResolverPolicy(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Describes a DNS resolver policy virtual network link.
   * 
   * Uses Azure REST API version 2023-07-01-preview.
   * 
   * Other available API versions: 2025-05-01, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dnsresolver [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def DnsResolverPolicyVirtualNetworkLink(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.dnsresolver.DnsResolverPolicyVirtualNetworkLinkArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.dnsresolver.DnsResolverPolicyVirtualNetworkLinkArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.dnsresolver.DnsResolverPolicyVirtualNetworkLink(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Describes a DNS security rule.
   * 
   * Uses Azure REST API version 2023-07-01-preview.
   * 
   * Other available API versions: 2025-05-01, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dnsresolver [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def DnsSecurityRule(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.dnsresolver.DnsSecurityRuleArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.dnsresolver.DnsSecurityRuleArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.dnsresolver.DnsSecurityRule(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object DnsresolverFunctions:
    /**
     * Gets a DNS forwarding ruleset properties.
     * 
     * Uses Azure REST API version 2023-07-01-preview.
     * 
     * Other available API versions: 2020-04-01-preview, 2022-07-01, 2025-05-01, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dnsresolver [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDnsForwardingRuleset(args: Endofunction[com.pulumi.azurenative.dnsresolver.inputs.GetDnsForwardingRulesetArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.dnsresolver.outputs.GetDnsForwardingRulesetResult] =
      val argsBuilder = com.pulumi.azurenative.dnsresolver.inputs.GetDnsForwardingRulesetArgs.builder
      com.pulumi.azurenative.dnsresolver.DnsresolverFunctions.getDnsForwardingRuleset(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a DNS forwarding ruleset properties.
     * 
     * Uses Azure REST API version 2023-07-01-preview.
     * 
     * Other available API versions: 2020-04-01-preview, 2022-07-01, 2025-05-01, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dnsresolver [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDnsForwardingRulesetPlain(args: Endofunction[com.pulumi.azurenative.dnsresolver.inputs.GetDnsForwardingRulesetPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.dnsresolver.outputs.GetDnsForwardingRulesetResult] =
      val argsBuilder = com.pulumi.azurenative.dnsresolver.inputs.GetDnsForwardingRulesetPlainArgs.builder
      com.pulumi.azurenative.dnsresolver.DnsresolverFunctions.getDnsForwardingRulesetPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets properties of a DNS resolver.
     * 
     * Uses Azure REST API version 2023-07-01-preview.
     * 
     * Other available API versions: 2020-04-01-preview, 2022-07-01, 2025-05-01, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dnsresolver [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDnsResolver(args: Endofunction[com.pulumi.azurenative.dnsresolver.inputs.GetDnsResolverArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.dnsresolver.outputs.GetDnsResolverResult] =
      val argsBuilder = com.pulumi.azurenative.dnsresolver.inputs.GetDnsResolverArgs.builder
      com.pulumi.azurenative.dnsresolver.DnsresolverFunctions.getDnsResolver(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets properties of a DNS resolver.
     * 
     * Uses Azure REST API version 2023-07-01-preview.
     * 
     * Other available API versions: 2020-04-01-preview, 2022-07-01, 2025-05-01, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dnsresolver [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDnsResolverPlain(args: Endofunction[com.pulumi.azurenative.dnsresolver.inputs.GetDnsResolverPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.dnsresolver.outputs.GetDnsResolverResult] =
      val argsBuilder = com.pulumi.azurenative.dnsresolver.inputs.GetDnsResolverPlainArgs.builder
      com.pulumi.azurenative.dnsresolver.DnsresolverFunctions.getDnsResolverPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets properties of a DNS resolver domain list.
     * 
     * Uses Azure REST API version 2023-07-01-preview.
     * 
     * Other available API versions: 2025-05-01, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dnsresolver [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDnsResolverDomainList(args: Endofunction[com.pulumi.azurenative.dnsresolver.inputs.GetDnsResolverDomainListArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.dnsresolver.outputs.GetDnsResolverDomainListResult] =
      val argsBuilder = com.pulumi.azurenative.dnsresolver.inputs.GetDnsResolverDomainListArgs.builder
      com.pulumi.azurenative.dnsresolver.DnsresolverFunctions.getDnsResolverDomainList(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets properties of a DNS resolver domain list.
     * 
     * Uses Azure REST API version 2023-07-01-preview.
     * 
     * Other available API versions: 2025-05-01, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dnsresolver [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDnsResolverDomainListPlain(args: Endofunction[com.pulumi.azurenative.dnsresolver.inputs.GetDnsResolverDomainListPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.dnsresolver.outputs.GetDnsResolverDomainListResult] =
      val argsBuilder = com.pulumi.azurenative.dnsresolver.inputs.GetDnsResolverDomainListPlainArgs.builder
      com.pulumi.azurenative.dnsresolver.DnsresolverFunctions.getDnsResolverDomainListPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets properties of a DNS resolver policy.
     * 
     * Uses Azure REST API version 2023-07-01-preview.
     * 
     * Other available API versions: 2025-05-01, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dnsresolver [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDnsResolverPolicy(args: Endofunction[com.pulumi.azurenative.dnsresolver.inputs.GetDnsResolverPolicyArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.dnsresolver.outputs.GetDnsResolverPolicyResult] =
      val argsBuilder = com.pulumi.azurenative.dnsresolver.inputs.GetDnsResolverPolicyArgs.builder
      com.pulumi.azurenative.dnsresolver.DnsresolverFunctions.getDnsResolverPolicy(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets properties of a DNS resolver policy.
     * 
     * Uses Azure REST API version 2023-07-01-preview.
     * 
     * Other available API versions: 2025-05-01, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dnsresolver [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDnsResolverPolicyPlain(args: Endofunction[com.pulumi.azurenative.dnsresolver.inputs.GetDnsResolverPolicyPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.dnsresolver.outputs.GetDnsResolverPolicyResult] =
      val argsBuilder = com.pulumi.azurenative.dnsresolver.inputs.GetDnsResolverPolicyPlainArgs.builder
      com.pulumi.azurenative.dnsresolver.DnsresolverFunctions.getDnsResolverPolicyPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets properties of a DNS resolver policy virtual network link.
     * 
     * Uses Azure REST API version 2023-07-01-preview.
     * 
     * Other available API versions: 2025-05-01, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dnsresolver [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDnsResolverPolicyVirtualNetworkLink(args: Endofunction[com.pulumi.azurenative.dnsresolver.inputs.GetDnsResolverPolicyVirtualNetworkLinkArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.dnsresolver.outputs.GetDnsResolverPolicyVirtualNetworkLinkResult] =
      val argsBuilder = com.pulumi.azurenative.dnsresolver.inputs.GetDnsResolverPolicyVirtualNetworkLinkArgs.builder
      com.pulumi.azurenative.dnsresolver.DnsresolverFunctions.getDnsResolverPolicyVirtualNetworkLink(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets properties of a DNS resolver policy virtual network link.
     * 
     * Uses Azure REST API version 2023-07-01-preview.
     * 
     * Other available API versions: 2025-05-01, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dnsresolver [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDnsResolverPolicyVirtualNetworkLinkPlain(args: Endofunction[com.pulumi.azurenative.dnsresolver.inputs.GetDnsResolverPolicyVirtualNetworkLinkPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.dnsresolver.outputs.GetDnsResolverPolicyVirtualNetworkLinkResult] =
      val argsBuilder = com.pulumi.azurenative.dnsresolver.inputs.GetDnsResolverPolicyVirtualNetworkLinkPlainArgs.builder
      com.pulumi.azurenative.dnsresolver.DnsresolverFunctions.getDnsResolverPolicyVirtualNetworkLinkPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets properties of a DNS security rule for a DNS resolver policy.
     * 
     * Uses Azure REST API version 2023-07-01-preview.
     * 
     * Other available API versions: 2025-05-01, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dnsresolver [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDnsSecurityRule(args: Endofunction[com.pulumi.azurenative.dnsresolver.inputs.GetDnsSecurityRuleArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.dnsresolver.outputs.GetDnsSecurityRuleResult] =
      val argsBuilder = com.pulumi.azurenative.dnsresolver.inputs.GetDnsSecurityRuleArgs.builder
      com.pulumi.azurenative.dnsresolver.DnsresolverFunctions.getDnsSecurityRule(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets properties of a DNS security rule for a DNS resolver policy.
     * 
     * Uses Azure REST API version 2023-07-01-preview.
     * 
     * Other available API versions: 2025-05-01, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dnsresolver [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDnsSecurityRulePlain(args: Endofunction[com.pulumi.azurenative.dnsresolver.inputs.GetDnsSecurityRulePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.dnsresolver.outputs.GetDnsSecurityRuleResult] =
      val argsBuilder = com.pulumi.azurenative.dnsresolver.inputs.GetDnsSecurityRulePlainArgs.builder
      com.pulumi.azurenative.dnsresolver.DnsresolverFunctions.getDnsSecurityRulePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets properties of a forwarding rule in a DNS forwarding ruleset.
     * 
     * Uses Azure REST API version 2023-07-01-preview.
     * 
     * Other available API versions: 2020-04-01-preview, 2022-07-01, 2025-05-01, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dnsresolver [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getForwardingRule(args: Endofunction[com.pulumi.azurenative.dnsresolver.inputs.GetForwardingRuleArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.dnsresolver.outputs.GetForwardingRuleResult] =
      val argsBuilder = com.pulumi.azurenative.dnsresolver.inputs.GetForwardingRuleArgs.builder
      com.pulumi.azurenative.dnsresolver.DnsresolverFunctions.getForwardingRule(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets properties of a forwarding rule in a DNS forwarding ruleset.
     * 
     * Uses Azure REST API version 2023-07-01-preview.
     * 
     * Other available API versions: 2020-04-01-preview, 2022-07-01, 2025-05-01, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dnsresolver [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getForwardingRulePlain(args: Endofunction[com.pulumi.azurenative.dnsresolver.inputs.GetForwardingRulePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.dnsresolver.outputs.GetForwardingRuleResult] =
      val argsBuilder = com.pulumi.azurenative.dnsresolver.inputs.GetForwardingRulePlainArgs.builder
      com.pulumi.azurenative.dnsresolver.DnsresolverFunctions.getForwardingRulePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets properties of an inbound endpoint for a DNS resolver.
     * 
     * Uses Azure REST API version 2023-07-01-preview.
     * 
     * Other available API versions: 2020-04-01-preview, 2022-07-01, 2025-05-01, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dnsresolver [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getInboundEndpoint(args: Endofunction[com.pulumi.azurenative.dnsresolver.inputs.GetInboundEndpointArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.dnsresolver.outputs.GetInboundEndpointResult] =
      val argsBuilder = com.pulumi.azurenative.dnsresolver.inputs.GetInboundEndpointArgs.builder
      com.pulumi.azurenative.dnsresolver.DnsresolverFunctions.getInboundEndpoint(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets properties of an inbound endpoint for a DNS resolver.
     * 
     * Uses Azure REST API version 2023-07-01-preview.
     * 
     * Other available API versions: 2020-04-01-preview, 2022-07-01, 2025-05-01, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dnsresolver [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getInboundEndpointPlain(args: Endofunction[com.pulumi.azurenative.dnsresolver.inputs.GetInboundEndpointPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.dnsresolver.outputs.GetInboundEndpointResult] =
      val argsBuilder = com.pulumi.azurenative.dnsresolver.inputs.GetInboundEndpointPlainArgs.builder
      com.pulumi.azurenative.dnsresolver.DnsresolverFunctions.getInboundEndpointPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets properties of an outbound endpoint for a DNS resolver.
     * 
     * Uses Azure REST API version 2023-07-01-preview.
     * 
     * Other available API versions: 2020-04-01-preview, 2022-07-01, 2025-05-01, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dnsresolver [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getOutboundEndpoint(args: Endofunction[com.pulumi.azurenative.dnsresolver.inputs.GetOutboundEndpointArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.dnsresolver.outputs.GetOutboundEndpointResult] =
      val argsBuilder = com.pulumi.azurenative.dnsresolver.inputs.GetOutboundEndpointArgs.builder
      com.pulumi.azurenative.dnsresolver.DnsresolverFunctions.getOutboundEndpoint(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets properties of an outbound endpoint for a DNS resolver.
     * 
     * Uses Azure REST API version 2023-07-01-preview.
     * 
     * Other available API versions: 2020-04-01-preview, 2022-07-01, 2025-05-01, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dnsresolver [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getOutboundEndpointPlain(args: Endofunction[com.pulumi.azurenative.dnsresolver.inputs.GetOutboundEndpointPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.dnsresolver.outputs.GetOutboundEndpointResult] =
      val argsBuilder = com.pulumi.azurenative.dnsresolver.inputs.GetOutboundEndpointPlainArgs.builder
      com.pulumi.azurenative.dnsresolver.DnsresolverFunctions.getOutboundEndpointPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets properties of a virtual network link to a DNS forwarding ruleset.
     * 
     * Uses Azure REST API version 2023-07-01-preview.
     * 
     * Other available API versions: 2020-04-01-preview, 2022-07-01, 2025-05-01, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dnsresolver [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPrivateResolverVirtualNetworkLink(args: Endofunction[com.pulumi.azurenative.dnsresolver.inputs.GetPrivateResolverVirtualNetworkLinkArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.dnsresolver.outputs.GetPrivateResolverVirtualNetworkLinkResult] =
      val argsBuilder = com.pulumi.azurenative.dnsresolver.inputs.GetPrivateResolverVirtualNetworkLinkArgs.builder
      com.pulumi.azurenative.dnsresolver.DnsresolverFunctions.getPrivateResolverVirtualNetworkLink(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets properties of a virtual network link to a DNS forwarding ruleset.
     * 
     * Uses Azure REST API version 2023-07-01-preview.
     * 
     * Other available API versions: 2020-04-01-preview, 2022-07-01, 2025-05-01, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dnsresolver [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPrivateResolverVirtualNetworkLinkPlain(args: Endofunction[com.pulumi.azurenative.dnsresolver.inputs.GetPrivateResolverVirtualNetworkLinkPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.dnsresolver.outputs.GetPrivateResolverVirtualNetworkLinkResult] =
      val argsBuilder = com.pulumi.azurenative.dnsresolver.inputs.GetPrivateResolverVirtualNetworkLinkPlainArgs.builder
      com.pulumi.azurenative.dnsresolver.DnsresolverFunctions.getPrivateResolverVirtualNetworkLinkPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Lists DNS forwarding ruleset resource IDs attached to a virtual network.
     * 
     * Uses Azure REST API version 2023-07-01-preview.
     * 
     * Other available API versions: 2020-04-01-preview, 2022-07-01, 2025-05-01, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dnsresolver [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listDnsForwardingRulesetByVirtualNetwork(args: Endofunction[com.pulumi.azurenative.dnsresolver.inputs.ListDnsForwardingRulesetByVirtualNetworkArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.dnsresolver.outputs.ListDnsForwardingRulesetByVirtualNetworkResult] =
      val argsBuilder = com.pulumi.azurenative.dnsresolver.inputs.ListDnsForwardingRulesetByVirtualNetworkArgs.builder
      com.pulumi.azurenative.dnsresolver.DnsresolverFunctions.listDnsForwardingRulesetByVirtualNetwork(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Lists DNS forwarding ruleset resource IDs attached to a virtual network.
     * 
     * Uses Azure REST API version 2023-07-01-preview.
     * 
     * Other available API versions: 2020-04-01-preview, 2022-07-01, 2025-05-01, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dnsresolver [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listDnsForwardingRulesetByVirtualNetworkPlain(args: Endofunction[com.pulumi.azurenative.dnsresolver.inputs.ListDnsForwardingRulesetByVirtualNetworkPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.dnsresolver.outputs.ListDnsForwardingRulesetByVirtualNetworkResult] =
      val argsBuilder = com.pulumi.azurenative.dnsresolver.inputs.ListDnsForwardingRulesetByVirtualNetworkPlainArgs.builder
      com.pulumi.azurenative.dnsresolver.DnsresolverFunctions.listDnsForwardingRulesetByVirtualNetworkPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Lists DNS resolver resource IDs linked to a virtual network.
     * 
     * Uses Azure REST API version 2023-07-01-preview.
     * 
     * Other available API versions: 2020-04-01-preview, 2022-07-01, 2025-05-01, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dnsresolver [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listDnsResolverByVirtualNetwork(args: Endofunction[com.pulumi.azurenative.dnsresolver.inputs.ListDnsResolverByVirtualNetworkArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.dnsresolver.outputs.ListDnsResolverByVirtualNetworkResult] =
      val argsBuilder = com.pulumi.azurenative.dnsresolver.inputs.ListDnsResolverByVirtualNetworkArgs.builder
      com.pulumi.azurenative.dnsresolver.DnsresolverFunctions.listDnsResolverByVirtualNetwork(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Lists DNS resolver resource IDs linked to a virtual network.
     * 
     * Uses Azure REST API version 2023-07-01-preview.
     * 
     * Other available API versions: 2020-04-01-preview, 2022-07-01, 2025-05-01, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dnsresolver [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listDnsResolverByVirtualNetworkPlain(args: Endofunction[com.pulumi.azurenative.dnsresolver.inputs.ListDnsResolverByVirtualNetworkPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.dnsresolver.outputs.ListDnsResolverByVirtualNetworkResult] =
      val argsBuilder = com.pulumi.azurenative.dnsresolver.inputs.ListDnsResolverByVirtualNetworkPlainArgs.builder
      com.pulumi.azurenative.dnsresolver.DnsresolverFunctions.listDnsResolverByVirtualNetworkPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Lists DNS resolver policy resource IDs linked to a virtual network.
     * 
     * Uses Azure REST API version 2023-07-01-preview.
     * 
     * Other available API versions: 2025-05-01, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dnsresolver [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listDnsResolverPolicyByVirtualNetwork(args: Endofunction[com.pulumi.azurenative.dnsresolver.inputs.ListDnsResolverPolicyByVirtualNetworkArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.dnsresolver.outputs.ListDnsResolverPolicyByVirtualNetworkResult] =
      val argsBuilder = com.pulumi.azurenative.dnsresolver.inputs.ListDnsResolverPolicyByVirtualNetworkArgs.builder
      com.pulumi.azurenative.dnsresolver.DnsresolverFunctions.listDnsResolverPolicyByVirtualNetwork(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Lists DNS resolver policy resource IDs linked to a virtual network.
     * 
     * Uses Azure REST API version 2023-07-01-preview.
     * 
     * Other available API versions: 2025-05-01, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dnsresolver [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listDnsResolverPolicyByVirtualNetworkPlain(args: Endofunction[com.pulumi.azurenative.dnsresolver.inputs.ListDnsResolverPolicyByVirtualNetworkPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.dnsresolver.outputs.ListDnsResolverPolicyByVirtualNetworkResult] =
      val argsBuilder = com.pulumi.azurenative.dnsresolver.inputs.ListDnsResolverPolicyByVirtualNetworkPlainArgs.builder
      com.pulumi.azurenative.dnsresolver.DnsresolverFunctions.listDnsResolverPolicyByVirtualNetworkPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * Describes a forwarding rule within a DNS forwarding ruleset.
   * 
   * Uses Azure REST API version 2023-07-01-preview.
   * 
   * Other available API versions: 2020-04-01-preview, 2022-07-01, 2025-05-01, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dnsresolver [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ForwardingRule(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.dnsresolver.ForwardingRuleArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.dnsresolver.ForwardingRuleArgs.builder
    com.pulumi.azurenative.dnsresolver.ForwardingRule(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Describes an inbound endpoint for a DNS resolver.
   * 
   * Uses Azure REST API version 2023-07-01-preview.
   * 
   * Other available API versions: 2020-04-01-preview, 2022-07-01, 2025-05-01, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dnsresolver [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def InboundEndpoint(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.dnsresolver.InboundEndpointArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.dnsresolver.InboundEndpointArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.dnsresolver.InboundEndpoint(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Describes an outbound endpoint for a DNS resolver.
   * 
   * Uses Azure REST API version 2023-07-01-preview.
   * 
   * Other available API versions: 2020-04-01-preview, 2022-07-01, 2025-05-01, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dnsresolver [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def OutboundEndpoint(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.dnsresolver.OutboundEndpointArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.dnsresolver.OutboundEndpointArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.dnsresolver.OutboundEndpoint(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Describes a virtual network link.
   * 
   * Uses Azure REST API version 2023-07-01-preview.
   * 
   * Other available API versions: 2020-04-01-preview, 2022-07-01, 2025-05-01, 2025-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native dnsresolver [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def PrivateResolverVirtualNetworkLink(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.dnsresolver.PrivateResolverVirtualNetworkLinkArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.dnsresolver.PrivateResolverVirtualNetworkLinkArgs.builder
    com.pulumi.azurenative.dnsresolver.PrivateResolverVirtualNetworkLink(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
