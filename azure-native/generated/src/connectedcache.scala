package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object connectedcache:
  /**
   * Concrete tracked resource types can be created by aliasing this type using a specific property type.
   * 
   * Uses Azure REST API version 2023-05-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-05-01-preview.
   */
  inline def CacheNodesOperation(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.connectedcache.CacheNodesOperationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.connectedcache.CacheNodesOperationArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.connectedcache.CacheNodesOperation(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object ConnectedcacheFunctions:
    /**
     * Retrieves the properties of a cacheNodes
     * 
     * Uses Azure REST API version 2023-05-01-preview.
     */
    inline def getCacheNodesOperation(args: Endofunction[com.pulumi.azurenative.connectedcache.inputs.GetCacheNodesOperationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.connectedcache.outputs.GetCacheNodesOperationResult] =
      val argsBuilder = com.pulumi.azurenative.connectedcache.inputs.GetCacheNodesOperationArgs.builder
      com.pulumi.azurenative.connectedcache.ConnectedcacheFunctions.getCacheNodesOperation(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Retrieves the properties of a cacheNodes
     * 
     * Uses Azure REST API version 2023-05-01-preview.
     */
    inline def getCacheNodesOperationPlain(args: Endofunction[com.pulumi.azurenative.connectedcache.inputs.GetCacheNodesOperationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.connectedcache.outputs.GetCacheNodesOperationResult] =
      val argsBuilder = com.pulumi.azurenative.connectedcache.inputs.GetCacheNodesOperationPlainArgs.builder
      com.pulumi.azurenative.connectedcache.ConnectedcacheFunctions.getCacheNodesOperationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Retrieves the properties of a Enterprise customer
     * 
     * Uses Azure REST API version 2023-05-01-preview.
     */
    inline def getEnterpriseCustomerOperation(args: Endofunction[com.pulumi.azurenative.connectedcache.inputs.GetEnterpriseCustomerOperationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.connectedcache.outputs.GetEnterpriseCustomerOperationResult] =
      val argsBuilder = com.pulumi.azurenative.connectedcache.inputs.GetEnterpriseCustomerOperationArgs.builder
      com.pulumi.azurenative.connectedcache.ConnectedcacheFunctions.getEnterpriseCustomerOperation(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Retrieves the properties of a Enterprise customer
     * 
     * Uses Azure REST API version 2023-05-01-preview.
     */
    inline def getEnterpriseCustomerOperationPlain(args: Endofunction[com.pulumi.azurenative.connectedcache.inputs.GetEnterpriseCustomerOperationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.connectedcache.outputs.GetEnterpriseCustomerOperationResult] =
      val argsBuilder = com.pulumi.azurenative.connectedcache.inputs.GetEnterpriseCustomerOperationPlainArgs.builder
      com.pulumi.azurenative.connectedcache.ConnectedcacheFunctions.getEnterpriseCustomerOperationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * This api gets ispCacheNode resource information
     * 
     * Uses Azure REST API version 2023-05-01-preview.
     * 
     * Other available API versions: 2024-11-30-preview, 2026-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native connectedcache [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getEnterpriseMccCacheNodesOperation(args: Endofunction[com.pulumi.azurenative.connectedcache.inputs.GetEnterpriseMccCacheNodesOperationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.connectedcache.outputs.GetEnterpriseMccCacheNodesOperationResult] =
      val argsBuilder = com.pulumi.azurenative.connectedcache.inputs.GetEnterpriseMccCacheNodesOperationArgs.builder
      com.pulumi.azurenative.connectedcache.ConnectedcacheFunctions.getEnterpriseMccCacheNodesOperation(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * This api gets ispCacheNode resource information
     * 
     * Uses Azure REST API version 2023-05-01-preview.
     * 
     * Other available API versions: 2024-11-30-preview, 2026-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native connectedcache [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getEnterpriseMccCacheNodesOperationPlain(args: Endofunction[com.pulumi.azurenative.connectedcache.inputs.GetEnterpriseMccCacheNodesOperationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.connectedcache.outputs.GetEnterpriseMccCacheNodesOperationResult] =
      val argsBuilder = com.pulumi.azurenative.connectedcache.inputs.GetEnterpriseMccCacheNodesOperationPlainArgs.builder
      com.pulumi.azurenative.connectedcache.ConnectedcacheFunctions.getEnterpriseMccCacheNodesOperationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * This api gets ispCacheNode resource auto update histrory information
     * 
     * Uses Azure REST API version 2024-11-30-preview.
     * 
     * Other available API versions: 2026-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native connectedcache [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getEnterpriseMccCacheNodesOperationCacheNodeAutoUpdateHistory(args: Endofunction[com.pulumi.azurenative.connectedcache.inputs.GetEnterpriseMccCacheNodesOperationCacheNodeAutoUpdateHistoryArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.connectedcache.outputs.GetEnterpriseMccCacheNodesOperationCacheNodeAutoUpdateHistoryResult] =
      val argsBuilder = com.pulumi.azurenative.connectedcache.inputs.GetEnterpriseMccCacheNodesOperationCacheNodeAutoUpdateHistoryArgs.builder
      com.pulumi.azurenative.connectedcache.ConnectedcacheFunctions.getEnterpriseMccCacheNodesOperationCacheNodeAutoUpdateHistory(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * This api gets ispCacheNode resource auto update histrory information
     * 
     * Uses Azure REST API version 2024-11-30-preview.
     * 
     * Other available API versions: 2026-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native connectedcache [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getEnterpriseMccCacheNodesOperationCacheNodeAutoUpdateHistoryPlain(args: Endofunction[com.pulumi.azurenative.connectedcache.inputs.GetEnterpriseMccCacheNodesOperationCacheNodeAutoUpdateHistoryPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.connectedcache.outputs.GetEnterpriseMccCacheNodesOperationCacheNodeAutoUpdateHistoryResult] =
      val argsBuilder = com.pulumi.azurenative.connectedcache.inputs.GetEnterpriseMccCacheNodesOperationCacheNodeAutoUpdateHistoryPlainArgs.builder
      com.pulumi.azurenative.connectedcache.ConnectedcacheFunctions.getEnterpriseMccCacheNodesOperationCacheNodeAutoUpdateHistoryPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * This api gets secrets of the ispCacheNode resource install details
     * 
     * Uses Azure REST API version 2023-05-01-preview.
     * 
     * Other available API versions: 2024-11-30-preview, 2026-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native connectedcache [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getEnterpriseMccCacheNodesOperationCacheNodeInstallDetails(args: Endofunction[com.pulumi.azurenative.connectedcache.inputs.GetEnterpriseMccCacheNodesOperationCacheNodeInstallDetailsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.connectedcache.outputs.GetEnterpriseMccCacheNodesOperationCacheNodeInstallDetailsResult] =
      val argsBuilder = com.pulumi.azurenative.connectedcache.inputs.GetEnterpriseMccCacheNodesOperationCacheNodeInstallDetailsArgs.builder
      com.pulumi.azurenative.connectedcache.ConnectedcacheFunctions.getEnterpriseMccCacheNodesOperationCacheNodeInstallDetails(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * This api gets secrets of the ispCacheNode resource install details
     * 
     * Uses Azure REST API version 2023-05-01-preview.
     * 
     * Other available API versions: 2024-11-30-preview, 2026-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native connectedcache [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getEnterpriseMccCacheNodesOperationCacheNodeInstallDetailsPlain(args: Endofunction[com.pulumi.azurenative.connectedcache.inputs.GetEnterpriseMccCacheNodesOperationCacheNodeInstallDetailsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.connectedcache.outputs.GetEnterpriseMccCacheNodesOperationCacheNodeInstallDetailsResult] =
      val argsBuilder = com.pulumi.azurenative.connectedcache.inputs.GetEnterpriseMccCacheNodesOperationCacheNodeInstallDetailsPlainArgs.builder
      com.pulumi.azurenative.connectedcache.ConnectedcacheFunctions.getEnterpriseMccCacheNodesOperationCacheNodeInstallDetailsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * This api gets ispCacheNode resource issues details histrory information
     * 
     * Uses Azure REST API version 2024-11-30-preview.
     * 
     * Other available API versions: 2026-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native connectedcache [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getEnterpriseMccCacheNodesOperationCacheNodeMccIssueDetailsHistory(args: Endofunction[com.pulumi.azurenative.connectedcache.inputs.GetEnterpriseMccCacheNodesOperationCacheNodeMccIssueDetailsHistoryArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.connectedcache.outputs.GetEnterpriseMccCacheNodesOperationCacheNodeMccIssueDetailsHistoryResult] =
      val argsBuilder = com.pulumi.azurenative.connectedcache.inputs.GetEnterpriseMccCacheNodesOperationCacheNodeMccIssueDetailsHistoryArgs.builder
      com.pulumi.azurenative.connectedcache.ConnectedcacheFunctions.getEnterpriseMccCacheNodesOperationCacheNodeMccIssueDetailsHistory(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * This api gets ispCacheNode resource issues details histrory information
     * 
     * Uses Azure REST API version 2024-11-30-preview.
     * 
     * Other available API versions: 2026-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native connectedcache [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getEnterpriseMccCacheNodesOperationCacheNodeMccIssueDetailsHistoryPlain(args: Endofunction[com.pulumi.azurenative.connectedcache.inputs.GetEnterpriseMccCacheNodesOperationCacheNodeMccIssueDetailsHistoryPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.connectedcache.outputs.GetEnterpriseMccCacheNodesOperationCacheNodeMccIssueDetailsHistoryResult] =
      val argsBuilder = com.pulumi.azurenative.connectedcache.inputs.GetEnterpriseMccCacheNodesOperationCacheNodeMccIssueDetailsHistoryPlainArgs.builder
      com.pulumi.azurenative.connectedcache.ConnectedcacheFunctions.getEnterpriseMccCacheNodesOperationCacheNodeMccIssueDetailsHistoryPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * This api gets ispCacheNode resource tls certificate histrory information
     * 
     * Uses Azure REST API version 2024-11-30-preview.
     * 
     * Other available API versions: 2026-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native connectedcache [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getEnterpriseMccCacheNodesOperationCacheNodeTlsCertificateHistory(args: Endofunction[com.pulumi.azurenative.connectedcache.inputs.GetEnterpriseMccCacheNodesOperationCacheNodeTlsCertificateHistoryArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.connectedcache.outputs.GetEnterpriseMccCacheNodesOperationCacheNodeTlsCertificateHistoryResult] =
      val argsBuilder = com.pulumi.azurenative.connectedcache.inputs.GetEnterpriseMccCacheNodesOperationCacheNodeTlsCertificateHistoryArgs.builder
      com.pulumi.azurenative.connectedcache.ConnectedcacheFunctions.getEnterpriseMccCacheNodesOperationCacheNodeTlsCertificateHistory(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * This api gets ispCacheNode resource tls certificate histrory information
     * 
     * Uses Azure REST API version 2024-11-30-preview.
     * 
     * Other available API versions: 2026-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native connectedcache [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getEnterpriseMccCacheNodesOperationCacheNodeTlsCertificateHistoryPlain(args: Endofunction[com.pulumi.azurenative.connectedcache.inputs.GetEnterpriseMccCacheNodesOperationCacheNodeTlsCertificateHistoryPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.connectedcache.outputs.GetEnterpriseMccCacheNodesOperationCacheNodeTlsCertificateHistoryResult] =
      val argsBuilder = com.pulumi.azurenative.connectedcache.inputs.GetEnterpriseMccCacheNodesOperationCacheNodeTlsCertificateHistoryPlainArgs.builder
      com.pulumi.azurenative.connectedcache.ConnectedcacheFunctions.getEnterpriseMccCacheNodesOperationCacheNodeTlsCertificateHistoryPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the enterprise mcc customer resource information using this get call
     * 
     * Uses Azure REST API version 2023-05-01-preview.
     * 
     * Other available API versions: 2024-11-30-preview, 2026-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native connectedcache [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getEnterpriseMccCustomer(args: Endofunction[com.pulumi.azurenative.connectedcache.inputs.GetEnterpriseMccCustomerArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.connectedcache.outputs.GetEnterpriseMccCustomerResult] =
      val argsBuilder = com.pulumi.azurenative.connectedcache.inputs.GetEnterpriseMccCustomerArgs.builder
      com.pulumi.azurenative.connectedcache.ConnectedcacheFunctions.getEnterpriseMccCustomer(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the enterprise mcc customer resource information using this get call
     * 
     * Uses Azure REST API version 2023-05-01-preview.
     * 
     * Other available API versions: 2024-11-30-preview, 2026-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native connectedcache [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getEnterpriseMccCustomerPlain(args: Endofunction[com.pulumi.azurenative.connectedcache.inputs.GetEnterpriseMccCustomerPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.connectedcache.outputs.GetEnterpriseMccCustomerResult] =
      val argsBuilder = com.pulumi.azurenative.connectedcache.inputs.GetEnterpriseMccCustomerPlainArgs.builder
      com.pulumi.azurenative.connectedcache.ConnectedcacheFunctions.getEnterpriseMccCustomerPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * This api gets ispCacheNode resource information
     * 
     * Uses Azure REST API version 2023-05-01-preview.
     * 
     * Other available API versions: 2024-11-30-preview, 2026-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native connectedcache [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getIspCacheNodesOperation(args: Endofunction[com.pulumi.azurenative.connectedcache.inputs.GetIspCacheNodesOperationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.connectedcache.outputs.GetIspCacheNodesOperationResult] =
      val argsBuilder = com.pulumi.azurenative.connectedcache.inputs.GetIspCacheNodesOperationArgs.builder
      com.pulumi.azurenative.connectedcache.ConnectedcacheFunctions.getIspCacheNodesOperation(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * This api gets ispCacheNode resource information
     * 
     * Uses Azure REST API version 2023-05-01-preview.
     * 
     * Other available API versions: 2024-11-30-preview, 2026-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native connectedcache [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getIspCacheNodesOperationPlain(args: Endofunction[com.pulumi.azurenative.connectedcache.inputs.GetIspCacheNodesOperationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.connectedcache.outputs.GetIspCacheNodesOperationResult] =
      val argsBuilder = com.pulumi.azurenative.connectedcache.inputs.GetIspCacheNodesOperationPlainArgs.builder
      com.pulumi.azurenative.connectedcache.ConnectedcacheFunctions.getIspCacheNodesOperationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * This api gets ispCacheNode resource information
     * 
     * Uses Azure REST API version 2023-05-01-preview.
     * 
     * Other available API versions: 2024-11-30-preview, 2026-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native connectedcache [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getIspCacheNodesOperationBgpCidrs(args: Endofunction[com.pulumi.azurenative.connectedcache.inputs.GetIspCacheNodesOperationBgpCidrsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.connectedcache.outputs.GetIspCacheNodesOperationBgpCidrsResult] =
      val argsBuilder = com.pulumi.azurenative.connectedcache.inputs.GetIspCacheNodesOperationBgpCidrsArgs.builder
      com.pulumi.azurenative.connectedcache.ConnectedcacheFunctions.getIspCacheNodesOperationBgpCidrs(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * This api gets ispCacheNode resource information
     * 
     * Uses Azure REST API version 2023-05-01-preview.
     * 
     * Other available API versions: 2024-11-30-preview, 2026-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native connectedcache [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getIspCacheNodesOperationBgpCidrsPlain(args: Endofunction[com.pulumi.azurenative.connectedcache.inputs.GetIspCacheNodesOperationBgpCidrsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.connectedcache.outputs.GetIspCacheNodesOperationBgpCidrsResult] =
      val argsBuilder = com.pulumi.azurenative.connectedcache.inputs.GetIspCacheNodesOperationBgpCidrsPlainArgs.builder
      com.pulumi.azurenative.connectedcache.ConnectedcacheFunctions.getIspCacheNodesOperationBgpCidrsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * This api gets ispCacheNode resource auto update histrory information
     * 
     * Uses Azure REST API version 2024-11-30-preview.
     * 
     * Other available API versions: 2026-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native connectedcache [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getIspCacheNodesOperationCacheNodeAutoUpdateHistory(args: Endofunction[com.pulumi.azurenative.connectedcache.inputs.GetIspCacheNodesOperationCacheNodeAutoUpdateHistoryArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.connectedcache.outputs.GetIspCacheNodesOperationCacheNodeAutoUpdateHistoryResult] =
      val argsBuilder = com.pulumi.azurenative.connectedcache.inputs.GetIspCacheNodesOperationCacheNodeAutoUpdateHistoryArgs.builder
      com.pulumi.azurenative.connectedcache.ConnectedcacheFunctions.getIspCacheNodesOperationCacheNodeAutoUpdateHistory(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * This api gets ispCacheNode resource auto update histrory information
     * 
     * Uses Azure REST API version 2024-11-30-preview.
     * 
     * Other available API versions: 2026-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native connectedcache [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getIspCacheNodesOperationCacheNodeAutoUpdateHistoryPlain(args: Endofunction[com.pulumi.azurenative.connectedcache.inputs.GetIspCacheNodesOperationCacheNodeAutoUpdateHistoryPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.connectedcache.outputs.GetIspCacheNodesOperationCacheNodeAutoUpdateHistoryResult] =
      val argsBuilder = com.pulumi.azurenative.connectedcache.inputs.GetIspCacheNodesOperationCacheNodeAutoUpdateHistoryPlainArgs.builder
      com.pulumi.azurenative.connectedcache.ConnectedcacheFunctions.getIspCacheNodesOperationCacheNodeAutoUpdateHistoryPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * This api gets secrets of the ispCacheNode resource install details
     * 
     * Uses Azure REST API version 2023-05-01-preview.
     * 
     * Other available API versions: 2024-11-30-preview, 2026-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native connectedcache [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getIspCacheNodesOperationCacheNodeInstallDetails(args: Endofunction[com.pulumi.azurenative.connectedcache.inputs.GetIspCacheNodesOperationCacheNodeInstallDetailsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.connectedcache.outputs.GetIspCacheNodesOperationCacheNodeInstallDetailsResult] =
      val argsBuilder = com.pulumi.azurenative.connectedcache.inputs.GetIspCacheNodesOperationCacheNodeInstallDetailsArgs.builder
      com.pulumi.azurenative.connectedcache.ConnectedcacheFunctions.getIspCacheNodesOperationCacheNodeInstallDetails(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * This api gets secrets of the ispCacheNode resource install details
     * 
     * Uses Azure REST API version 2023-05-01-preview.
     * 
     * Other available API versions: 2024-11-30-preview, 2026-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native connectedcache [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getIspCacheNodesOperationCacheNodeInstallDetailsPlain(args: Endofunction[com.pulumi.azurenative.connectedcache.inputs.GetIspCacheNodesOperationCacheNodeInstallDetailsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.connectedcache.outputs.GetIspCacheNodesOperationCacheNodeInstallDetailsResult] =
      val argsBuilder = com.pulumi.azurenative.connectedcache.inputs.GetIspCacheNodesOperationCacheNodeInstallDetailsPlainArgs.builder
      com.pulumi.azurenative.connectedcache.ConnectedcacheFunctions.getIspCacheNodesOperationCacheNodeInstallDetailsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * This api gets ispCacheNode resource issues details histrory information
     * 
     * Uses Azure REST API version 2024-11-30-preview.
     * 
     * Other available API versions: 2026-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native connectedcache [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getIspCacheNodesOperationCacheNodeMccIssueDetailsHistory(args: Endofunction[com.pulumi.azurenative.connectedcache.inputs.GetIspCacheNodesOperationCacheNodeMccIssueDetailsHistoryArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.connectedcache.outputs.GetIspCacheNodesOperationCacheNodeMccIssueDetailsHistoryResult] =
      val argsBuilder = com.pulumi.azurenative.connectedcache.inputs.GetIspCacheNodesOperationCacheNodeMccIssueDetailsHistoryArgs.builder
      com.pulumi.azurenative.connectedcache.ConnectedcacheFunctions.getIspCacheNodesOperationCacheNodeMccIssueDetailsHistory(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * This api gets ispCacheNode resource issues details histrory information
     * 
     * Uses Azure REST API version 2024-11-30-preview.
     * 
     * Other available API versions: 2026-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native connectedcache [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getIspCacheNodesOperationCacheNodeMccIssueDetailsHistoryPlain(args: Endofunction[com.pulumi.azurenative.connectedcache.inputs.GetIspCacheNodesOperationCacheNodeMccIssueDetailsHistoryPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.connectedcache.outputs.GetIspCacheNodesOperationCacheNodeMccIssueDetailsHistoryResult] =
      val argsBuilder = com.pulumi.azurenative.connectedcache.inputs.GetIspCacheNodesOperationCacheNodeMccIssueDetailsHistoryPlainArgs.builder
      com.pulumi.azurenative.connectedcache.ConnectedcacheFunctions.getIspCacheNodesOperationCacheNodeMccIssueDetailsHistoryPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the ispCustomer resource information using this get call
     * 
     * Uses Azure REST API version 2023-05-01-preview.
     * 
     * Other available API versions: 2024-11-30-preview, 2026-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native connectedcache [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getIspCustomer(args: Endofunction[com.pulumi.azurenative.connectedcache.inputs.GetIspCustomerArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.connectedcache.outputs.GetIspCustomerResult] =
      val argsBuilder = com.pulumi.azurenative.connectedcache.inputs.GetIspCustomerArgs.builder
      com.pulumi.azurenative.connectedcache.ConnectedcacheFunctions.getIspCustomer(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the ispCustomer resource information using this get call
     * 
     * Uses Azure REST API version 2023-05-01-preview.
     * 
     * Other available API versions: 2024-11-30-preview, 2026-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native connectedcache [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getIspCustomerPlain(args: Endofunction[com.pulumi.azurenative.connectedcache.inputs.GetIspCustomerPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.connectedcache.outputs.GetIspCustomerResult] =
      val argsBuilder = com.pulumi.azurenative.connectedcache.inputs.GetIspCustomerPlainArgs.builder
      com.pulumi.azurenative.connectedcache.ConnectedcacheFunctions.getIspCustomerPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * ConnectedCache Resource. Represents the high level Nodes needed to provision CacheNode and customer resources used in private preview
   * 
   * Uses Azure REST API version 2023-05-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-05-01-preview.
   */
  inline def EnterpriseCustomerOperation(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.connectedcache.EnterpriseCustomerOperationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.connectedcache.EnterpriseCustomerOperationArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.connectedcache.EnterpriseCustomerOperation(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Represents the high level Nodes needed to provision cache node resources
   * 
   * Uses Azure REST API version 2023-05-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-05-01-preview.
   * 
   * Other available API versions: 2024-11-30-preview, 2026-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native connectedcache [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def EnterpriseMccCacheNodesOperation(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.connectedcache.EnterpriseMccCacheNodesOperationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.connectedcache.EnterpriseMccCacheNodesOperationArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.connectedcache.EnterpriseMccCacheNodesOperation(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Represents the high level Nodes needed to provision customer resources
   * 
   * Uses Azure REST API version 2023-05-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-05-01-preview.
   * 
   * Other available API versions: 2024-11-30-preview, 2026-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native connectedcache [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def EnterpriseMccCustomer(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.connectedcache.EnterpriseMccCustomerArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.connectedcache.EnterpriseMccCustomerArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.connectedcache.EnterpriseMccCustomer(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Represents the high level Nodes needed to provision cache node resources
   * 
   * Uses Azure REST API version 2023-05-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-05-01-preview.
   * 
   * Other available API versions: 2024-11-30-preview, 2026-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native connectedcache [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def IspCacheNodesOperation(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.connectedcache.IspCacheNodesOperationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.connectedcache.IspCacheNodesOperationArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.connectedcache.IspCacheNodesOperation(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Represents the high level Nodes needed to provision isp customer resources
   * 
   * Uses Azure REST API version 2023-05-01-preview. In version 2.x of the Azure Native provider, it used API version 2023-05-01-preview.
   * 
   * Other available API versions: 2024-11-30-preview, 2026-06-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native connectedcache [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def IspCustomer(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.connectedcache.IspCustomerArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.connectedcache.IspCustomerArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.connectedcache.IspCustomer(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
