package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object storage:
  /**
   * Manages a Blob within a Storage Container. For the supported combinations of properties and features please see [here](https://learn.microsoft.com/en-us/azure/storage/blobs/storage-feature-support-in-storage-accounts).
   * ## Import
   * 
   * An existing resource can be imported using its type token, name, and identifier, e.g.
   * 
   * ```sh
   * \$ pulumi import azure-native:storage:Blob myresource1 /subscriptions/{subscriptionId}/resourceGroups/{resourceGroupName}/providers/Microsoft.Storage/storageAccounts/{accountName}/blobServices/default/containers/{containerName}/blobs/{blobName}
   * ```
   */
  inline def Blob(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.storage.BlobArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.storage.BlobArgs.builder
    com.pulumi.azurenative.storage.Blob(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Properties of the blob container, including Id, resource name, resource type, Etag.
   * 
   * Uses Azure REST API version 2024-01-01. In version 2.x of the Azure Native provider, it used API version 2022-09-01.
   * 
   * Other available API versions: 2022-09-01, 2023-01-01, 2023-04-01, 2023-05-01, 2025-01-01, 2025-06-01, 2025-08-01, 2026-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storage [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def BlobContainer(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.storage.BlobContainerArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.storage.BlobContainerArgs.builder
    com.pulumi.azurenative.storage.BlobContainer(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The ImmutabilityPolicy property of a blob container, including Id, resource name, resource type, Etag.
   * 
   * Uses Azure REST API version 2024-01-01. In version 2.x of the Azure Native provider, it used API version 2022-09-01.
   * 
   * Other available API versions: 2022-09-01, 2023-01-01, 2023-04-01, 2023-05-01, 2025-01-01, 2025-06-01, 2025-08-01, 2026-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storage [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def BlobContainerImmutabilityPolicy(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.storage.BlobContainerImmutabilityPolicyArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.storage.BlobContainerImmutabilityPolicyArgs.builder
    com.pulumi.azurenative.storage.BlobContainerImmutabilityPolicy(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * .
   * ## Import
   * 
   * An existing resource can be imported using its type token, name, and identifier, e.g.
   * 
   * ```sh
   * \$ pulumi import azure-native:storage:BlobContainerLegalHold myresource1 /subscriptions/{subscriptionId}/resourceGroups/{resourceGroupName}/providers/Microsoft.Storage/storageAccounts/{accountName}/blobServices/default/containers/{containerName}/legalHold
   * ```
   */
  inline def BlobContainerLegalHold(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.storage.BlobContainerLegalHoldArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.storage.BlobContainerLegalHoldArgs.builder
    com.pulumi.azurenative.storage.BlobContainerLegalHold(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The storage account blob inventory policy.
   * 
   * Uses Azure REST API version 2024-01-01. In version 2.x of the Azure Native provider, it used API version 2022-09-01.
   * 
   * Other available API versions: 2022-09-01, 2023-01-01, 2023-04-01, 2023-05-01, 2025-01-01, 2025-06-01, 2025-08-01, 2026-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storage [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def BlobInventoryPolicy(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.storage.BlobInventoryPolicyArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.storage.BlobInventoryPolicyArgs.builder
    com.pulumi.azurenative.storage.BlobInventoryPolicy(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The properties of a storage account\u2019s Blob service.
   * 
   * Uses Azure REST API version 2024-01-01. In version 2.x of the Azure Native provider, it used API version 2022-09-01.
   * 
   * Other available API versions: 2022-09-01, 2023-01-01, 2023-04-01, 2023-05-01, 2025-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storage [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def BlobServiceProperties(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.storage.BlobServicePropertiesArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.storage.BlobServicePropertiesArgs.builder
    com.pulumi.azurenative.storage.BlobServiceProperties(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Connector is a tracked ARM resource modeled as a sub-resource of a Storage Account.
   * 
   * Uses Azure REST API version 2025-08-01.
   * 
   * Other available API versions: 2026-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storage [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Connector(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.storage.ConnectorArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.storage.ConnectorArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.storage.Connector(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A DataShare is a tracked ARM resource modeled as a sub-resource of a Storage Account.
   * 
   * Uses Azure REST API version 2025-08-01.
   * 
   * Other available API versions: 2026-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storage [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def DataShare(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.storage.DataShareArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.storage.DataShareArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.storage.DataShare(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The Encryption Scope resource.
   * 
   * Uses Azure REST API version 2024-01-01. In version 2.x of the Azure Native provider, it used API version 2022-09-01.
   * 
   * Other available API versions: 2022-09-01, 2023-01-01, 2023-04-01, 2023-05-01, 2025-01-01, 2025-06-01, 2025-08-01, 2026-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storage [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def EncryptionScope(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.storage.EncryptionScopeArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.storage.EncryptionScopeArgs.builder
    com.pulumi.azurenative.storage.EncryptionScope(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The properties of File services in storage account.
   * 
   * Uses Azure REST API version 2024-01-01. In version 2.x of the Azure Native provider, it used API version 2022-09-01.
   * 
   * Other available API versions: 2022-09-01, 2023-01-01, 2023-04-01, 2023-05-01, 2025-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storage [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def FileServiceProperties(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.storage.FileServicePropertiesArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.storage.FileServicePropertiesArgs.builder
    com.pulumi.azurenative.storage.FileServiceProperties(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Properties of the file share, including Id, resource name, resource type, Etag.
   * 
   * Uses Azure REST API version 2024-01-01. In version 2.x of the Azure Native provider, it used API version 2022-09-01.
   * 
   * Other available API versions: 2022-09-01, 2023-01-01, 2023-04-01, 2023-05-01, 2025-01-01, 2025-06-01, 2025-08-01, 2026-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storage [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def FileShare(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.storage.FileShareArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.storage.FileShareArgs.builder
    com.pulumi.azurenative.storage.FileShare(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The local user associated with the storage accounts.
   * 
   * Uses Azure REST API version 2024-01-01. In version 2.x of the Azure Native provider, it used API version 2022-09-01.
   * 
   * Other available API versions: 2022-09-01, 2023-01-01, 2023-04-01, 2023-05-01, 2025-01-01, 2025-06-01, 2025-08-01, 2026-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storage [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def LocalUser(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.storage.LocalUserArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.storage.LocalUserArgs.builder
    com.pulumi.azurenative.storage.LocalUser(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The Get Storage Account ManagementPolicies operation response.
   * 
   * Uses Azure REST API version 2024-01-01. In version 2.x of the Azure Native provider, it used API version 2022-09-01.
   * 
   * Other available API versions: 2022-09-01, 2023-01-01, 2023-04-01, 2023-05-01, 2025-01-01, 2025-06-01, 2025-08-01, 2026-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storage [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ManagementPolicy(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.storage.ManagementPolicyArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.storage.ManagementPolicyArgs.builder
    com.pulumi.azurenative.storage.ManagementPolicy(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The replication policy between two storage accounts. Multiple rules can be defined in one policy.
   * 
   * Uses Azure REST API version 2024-01-01. In version 2.x of the Azure Native provider, it used API version 2022-09-01.
   * 
   * Other available API versions: 2022-09-01, 2023-01-01, 2023-04-01, 2023-05-01, 2025-01-01, 2025-06-01, 2025-08-01, 2026-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storage [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def ObjectReplicationPolicy(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.storage.ObjectReplicationPolicyArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.storage.ObjectReplicationPolicyArgs.builder
    com.pulumi.azurenative.storage.ObjectReplicationPolicy(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The Private Endpoint Connection resource.
   * 
   * Uses Azure REST API version 2024-01-01. In version 2.x of the Azure Native provider, it used API version 2022-09-01.
   * 
   * Other available API versions: 2022-09-01, 2023-01-01, 2023-04-01, 2023-05-01, 2025-01-01, 2025-06-01, 2025-08-01, 2026-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storage [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def PrivateEndpointConnection(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.storage.PrivateEndpointConnectionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.storage.PrivateEndpointConnectionArgs.builder
    com.pulumi.azurenative.storage.PrivateEndpointConnection(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Uses Azure REST API version 2024-01-01. In version 2.x of the Azure Native provider, it used API version 2022-09-01.
   * 
   * Other available API versions: 2022-09-01, 2023-01-01, 2023-04-01, 2023-05-01, 2025-01-01, 2025-06-01, 2025-08-01, 2026-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storage [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Queue(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.storage.QueueArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.storage.QueueArgs.builder
    com.pulumi.azurenative.storage.Queue(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The properties of a storage account\u2019s Queue service.
   * 
   * Uses Azure REST API version 2024-01-01. In version 2.x of the Azure Native provider, it used API version 2022-09-01.
   * 
   * Other available API versions: 2022-09-01, 2023-01-01, 2023-04-01, 2023-05-01, 2025-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storage [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def QueueServiceProperties(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.storage.QueueServicePropertiesArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.storage.QueueServicePropertiesArgs.builder
    com.pulumi.azurenative.storage.QueueServiceProperties(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The storage account.
   * 
   * Uses Azure REST API version 2024-01-01. In version 2.x of the Azure Native provider, it used API version 2022-09-01.
   * 
   * Other available API versions: 2022-09-01, 2023-01-01, 2023-04-01, 2023-05-01, 2025-01-01, 2025-06-01, 2025-08-01, 2026-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storage [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def StorageAccount(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.storage.StorageAccountArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.storage.StorageAccountArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.storage.StorageAccount(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Enables the static website feature of a storage account.
   * ## Import
   * 
   * An existing resource can be imported using its type token, name, and identifier, e.g.
   * 
   * ```sh
   * \$ pulumi import azure-native:storage:StorageAccountStaticWebsite myresource1 /subscriptions/{subscriptionId}/resourceGroups/{resourceGroupName}/providers/Microsoft.Storage/storageAccounts/{accountName}/staticWebsite
   * ```
   */
  inline def StorageAccountStaticWebsite(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.storage.StorageAccountStaticWebsiteArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.storage.StorageAccountStaticWebsiteArgs.builder
    com.pulumi.azurenative.storage.StorageAccountStaticWebsite(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object StorageFunctions:
    /**
     * Gets properties of a specified container.
     * 
     * Uses Azure REST API version 2024-01-01.
     * 
     * Other available API versions: 2022-09-01, 2023-01-01, 2023-04-01, 2023-05-01, 2025-01-01, 2025-06-01, 2025-08-01, 2026-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storage [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getBlobContainer(args: Endofunction[com.pulumi.azurenative.storage.inputs.GetBlobContainerArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.storage.outputs.GetBlobContainerResult] =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.GetBlobContainerArgs.builder
      com.pulumi.azurenative.storage.StorageFunctions.getBlobContainer(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets properties of a specified container.
     * 
     * Uses Azure REST API version 2024-01-01.
     * 
     * Other available API versions: 2022-09-01, 2023-01-01, 2023-04-01, 2023-05-01, 2025-01-01, 2025-06-01, 2025-08-01, 2026-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storage [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getBlobContainerPlain(args: Endofunction[com.pulumi.azurenative.storage.inputs.GetBlobContainerPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.storage.outputs.GetBlobContainerResult] =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.GetBlobContainerPlainArgs.builder
      com.pulumi.azurenative.storage.StorageFunctions.getBlobContainerPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the existing immutability policy along with the corresponding ETag in response headers and body.
     * 
     * Uses Azure REST API version 2024-01-01.
     * 
     * Other available API versions: 2022-09-01, 2023-01-01, 2023-04-01, 2023-05-01, 2025-01-01, 2025-06-01, 2025-08-01, 2026-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storage [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getBlobContainerImmutabilityPolicy(args: Endofunction[com.pulumi.azurenative.storage.inputs.GetBlobContainerImmutabilityPolicyArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.storage.outputs.GetBlobContainerImmutabilityPolicyResult] =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.GetBlobContainerImmutabilityPolicyArgs.builder
      com.pulumi.azurenative.storage.StorageFunctions.getBlobContainerImmutabilityPolicy(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the existing immutability policy along with the corresponding ETag in response headers and body.
     * 
     * Uses Azure REST API version 2024-01-01.
     * 
     * Other available API versions: 2022-09-01, 2023-01-01, 2023-04-01, 2023-05-01, 2025-01-01, 2025-06-01, 2025-08-01, 2026-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storage [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getBlobContainerImmutabilityPolicyPlain(args: Endofunction[com.pulumi.azurenative.storage.inputs.GetBlobContainerImmutabilityPolicyPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.storage.outputs.GetBlobContainerImmutabilityPolicyResult] =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.GetBlobContainerImmutabilityPolicyPlainArgs.builder
      com.pulumi.azurenative.storage.StorageFunctions.getBlobContainerImmutabilityPolicyPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the blob inventory policy associated with the specified storage account.
     * 
     * Uses Azure REST API version 2024-01-01.
     * 
     * Other available API versions: 2022-09-01, 2023-01-01, 2023-04-01, 2023-05-01, 2025-01-01, 2025-06-01, 2025-08-01, 2026-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storage [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getBlobInventoryPolicy(args: Endofunction[com.pulumi.azurenative.storage.inputs.GetBlobInventoryPolicyArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.storage.outputs.GetBlobInventoryPolicyResult] =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.GetBlobInventoryPolicyArgs.builder
      com.pulumi.azurenative.storage.StorageFunctions.getBlobInventoryPolicy(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the blob inventory policy associated with the specified storage account.
     * 
     * Uses Azure REST API version 2024-01-01.
     * 
     * Other available API versions: 2022-09-01, 2023-01-01, 2023-04-01, 2023-05-01, 2025-01-01, 2025-06-01, 2025-08-01, 2026-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storage [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getBlobInventoryPolicyPlain(args: Endofunction[com.pulumi.azurenative.storage.inputs.GetBlobInventoryPolicyPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.storage.outputs.GetBlobInventoryPolicyResult] =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.GetBlobInventoryPolicyPlainArgs.builder
      com.pulumi.azurenative.storage.StorageFunctions.getBlobInventoryPolicyPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the properties of a storage account\u2019s Blob service, including properties for Storage Analytics and CORS (Cross-Origin Resource Sharing) rules.
     * 
     * Uses Azure REST API version 2024-01-01.
     * 
     * Other available API versions: 2022-09-01, 2023-01-01, 2023-04-01, 2023-05-01, 2025-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storage [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getBlobServiceProperties(args: Endofunction[com.pulumi.azurenative.storage.inputs.GetBlobServicePropertiesArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.storage.outputs.GetBlobServicePropertiesResult] =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.GetBlobServicePropertiesArgs.builder
      com.pulumi.azurenative.storage.StorageFunctions.getBlobServiceProperties(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the properties of a storage account\u2019s Blob service, including properties for Storage Analytics and CORS (Cross-Origin Resource Sharing) rules.
     * 
     * Uses Azure REST API version 2024-01-01.
     * 
     * Other available API versions: 2022-09-01, 2023-01-01, 2023-04-01, 2023-05-01, 2025-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storage [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getBlobServicePropertiesPlain(args: Endofunction[com.pulumi.azurenative.storage.inputs.GetBlobServicePropertiesPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.storage.outputs.GetBlobServicePropertiesResult] =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.GetBlobServicePropertiesPlainArgs.builder
      com.pulumi.azurenative.storage.StorageFunctions.getBlobServicePropertiesPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the specified Storage Connector.
     * 
     * Uses Azure REST API version 2025-08-01.
     * 
     * Other available API versions: 2026-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storage [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getConnector(args: Endofunction[com.pulumi.azurenative.storage.inputs.GetConnectorArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.storage.outputs.GetConnectorResult] =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.GetConnectorArgs.builder
      com.pulumi.azurenative.storage.StorageFunctions.getConnector(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the specified Storage Connector.
     * 
     * Uses Azure REST API version 2025-08-01.
     * 
     * Other available API versions: 2026-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storage [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getConnectorPlain(args: Endofunction[com.pulumi.azurenative.storage.inputs.GetConnectorPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.storage.outputs.GetConnectorResult] =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.GetConnectorPlainArgs.builder
      com.pulumi.azurenative.storage.StorageFunctions.getConnectorPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the specified Storage DataShare.
     * 
     * Uses Azure REST API version 2025-08-01.
     * 
     * Other available API versions: 2026-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storage [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDataShare(args: Endofunction[com.pulumi.azurenative.storage.inputs.GetDataShareArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.storage.outputs.GetDataShareResult] =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.GetDataShareArgs.builder
      com.pulumi.azurenative.storage.StorageFunctions.getDataShare(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the specified Storage DataShare.
     * 
     * Uses Azure REST API version 2025-08-01.
     * 
     * Other available API versions: 2026-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storage [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getDataSharePlain(args: Endofunction[com.pulumi.azurenative.storage.inputs.GetDataSharePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.storage.outputs.GetDataShareResult] =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.GetDataSharePlainArgs.builder
      com.pulumi.azurenative.storage.StorageFunctions.getDataSharePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Returns the properties for the specified encryption scope.
     * 
     * Uses Azure REST API version 2024-01-01.
     * 
     * Other available API versions: 2022-09-01, 2023-01-01, 2023-04-01, 2023-05-01, 2025-01-01, 2025-06-01, 2025-08-01, 2026-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storage [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getEncryptionScope(args: Endofunction[com.pulumi.azurenative.storage.inputs.GetEncryptionScopeArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.storage.outputs.GetEncryptionScopeResult] =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.GetEncryptionScopeArgs.builder
      com.pulumi.azurenative.storage.StorageFunctions.getEncryptionScope(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns the properties for the specified encryption scope.
     * 
     * Uses Azure REST API version 2024-01-01.
     * 
     * Other available API versions: 2022-09-01, 2023-01-01, 2023-04-01, 2023-05-01, 2025-01-01, 2025-06-01, 2025-08-01, 2026-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storage [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getEncryptionScopePlain(args: Endofunction[com.pulumi.azurenative.storage.inputs.GetEncryptionScopePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.storage.outputs.GetEncryptionScopeResult] =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.GetEncryptionScopePlainArgs.builder
      com.pulumi.azurenative.storage.StorageFunctions.getEncryptionScopePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the properties of file services in storage accounts, including CORS (Cross-Origin Resource Sharing) rules.
     * 
     * Uses Azure REST API version 2024-01-01.
     * 
     * Other available API versions: 2022-09-01, 2023-01-01, 2023-04-01, 2023-05-01, 2025-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storage [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getFileServiceProperties(args: Endofunction[com.pulumi.azurenative.storage.inputs.GetFileServicePropertiesArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.storage.outputs.GetFileServicePropertiesResult] =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.GetFileServicePropertiesArgs.builder
      com.pulumi.azurenative.storage.StorageFunctions.getFileServiceProperties(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the properties of file services in storage accounts, including CORS (Cross-Origin Resource Sharing) rules.
     * 
     * Uses Azure REST API version 2024-01-01.
     * 
     * Other available API versions: 2022-09-01, 2023-01-01, 2023-04-01, 2023-05-01, 2025-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storage [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getFileServicePropertiesPlain(args: Endofunction[com.pulumi.azurenative.storage.inputs.GetFileServicePropertiesPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.storage.outputs.GetFileServicePropertiesResult] =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.GetFileServicePropertiesPlainArgs.builder
      com.pulumi.azurenative.storage.StorageFunctions.getFileServicePropertiesPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets properties of a specified share.
     * 
     * Uses Azure REST API version 2024-01-01.
     * 
     * Other available API versions: 2022-09-01, 2023-01-01, 2023-04-01, 2023-05-01, 2025-01-01, 2025-06-01, 2025-08-01, 2026-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storage [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getFileShare(args: Endofunction[com.pulumi.azurenative.storage.inputs.GetFileShareArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.storage.outputs.GetFileShareResult] =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.GetFileShareArgs.builder
      com.pulumi.azurenative.storage.StorageFunctions.getFileShare(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets properties of a specified share.
     * 
     * Uses Azure REST API version 2024-01-01.
     * 
     * Other available API versions: 2022-09-01, 2023-01-01, 2023-04-01, 2023-05-01, 2025-01-01, 2025-06-01, 2025-08-01, 2026-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storage [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getFileSharePlain(args: Endofunction[com.pulumi.azurenative.storage.inputs.GetFileSharePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.storage.outputs.GetFileShareResult] =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.GetFileSharePlainArgs.builder
      com.pulumi.azurenative.storage.StorageFunctions.getFileSharePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the local user of the storage account by username.
     * 
     * Uses Azure REST API version 2024-01-01.
     * 
     * Other available API versions: 2022-09-01, 2023-01-01, 2023-04-01, 2023-05-01, 2025-01-01, 2025-06-01, 2025-08-01, 2026-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storage [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getLocalUser(args: Endofunction[com.pulumi.azurenative.storage.inputs.GetLocalUserArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.storage.outputs.GetLocalUserResult] =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.GetLocalUserArgs.builder
      com.pulumi.azurenative.storage.StorageFunctions.getLocalUser(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the local user of the storage account by username.
     * 
     * Uses Azure REST API version 2024-01-01.
     * 
     * Other available API versions: 2022-09-01, 2023-01-01, 2023-04-01, 2023-05-01, 2025-01-01, 2025-06-01, 2025-08-01, 2026-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storage [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getLocalUserPlain(args: Endofunction[com.pulumi.azurenative.storage.inputs.GetLocalUserPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.storage.outputs.GetLocalUserResult] =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.GetLocalUserPlainArgs.builder
      com.pulumi.azurenative.storage.StorageFunctions.getLocalUserPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the managementpolicy associated with the specified storage account.
     * 
     * Uses Azure REST API version 2024-01-01.
     * 
     * Other available API versions: 2022-09-01, 2023-01-01, 2023-04-01, 2023-05-01, 2025-01-01, 2025-06-01, 2025-08-01, 2026-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storage [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getManagementPolicy(args: Endofunction[com.pulumi.azurenative.storage.inputs.GetManagementPolicyArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.storage.outputs.GetManagementPolicyResult] =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.GetManagementPolicyArgs.builder
      com.pulumi.azurenative.storage.StorageFunctions.getManagementPolicy(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the managementpolicy associated with the specified storage account.
     * 
     * Uses Azure REST API version 2024-01-01.
     * 
     * Other available API versions: 2022-09-01, 2023-01-01, 2023-04-01, 2023-05-01, 2025-01-01, 2025-06-01, 2025-08-01, 2026-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storage [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getManagementPolicyPlain(args: Endofunction[com.pulumi.azurenative.storage.inputs.GetManagementPolicyPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.storage.outputs.GetManagementPolicyResult] =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.GetManagementPolicyPlainArgs.builder
      com.pulumi.azurenative.storage.StorageFunctions.getManagementPolicyPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the object replication policy of the storage account by policy ID.
     * 
     * Uses Azure REST API version 2024-01-01.
     * 
     * Other available API versions: 2022-09-01, 2023-01-01, 2023-04-01, 2023-05-01, 2025-01-01, 2025-06-01, 2025-08-01, 2026-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storage [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getObjectReplicationPolicy(args: Endofunction[com.pulumi.azurenative.storage.inputs.GetObjectReplicationPolicyArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.storage.outputs.GetObjectReplicationPolicyResult] =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.GetObjectReplicationPolicyArgs.builder
      com.pulumi.azurenative.storage.StorageFunctions.getObjectReplicationPolicy(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the object replication policy of the storage account by policy ID.
     * 
     * Uses Azure REST API version 2024-01-01.
     * 
     * Other available API versions: 2022-09-01, 2023-01-01, 2023-04-01, 2023-05-01, 2025-01-01, 2025-06-01, 2025-08-01, 2026-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storage [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getObjectReplicationPolicyPlain(args: Endofunction[com.pulumi.azurenative.storage.inputs.GetObjectReplicationPolicyPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.storage.outputs.GetObjectReplicationPolicyResult] =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.GetObjectReplicationPolicyPlainArgs.builder
      com.pulumi.azurenative.storage.StorageFunctions.getObjectReplicationPolicyPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the specified private endpoint connection associated with the storage account.
     * 
     * Uses Azure REST API version 2024-01-01.
     * 
     * Other available API versions: 2022-09-01, 2023-01-01, 2023-04-01, 2023-05-01, 2025-01-01, 2025-06-01, 2025-08-01, 2026-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storage [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPrivateEndpointConnection(args: Endofunction[com.pulumi.azurenative.storage.inputs.GetPrivateEndpointConnectionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.storage.outputs.GetPrivateEndpointConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.GetPrivateEndpointConnectionArgs.builder
      com.pulumi.azurenative.storage.StorageFunctions.getPrivateEndpointConnection(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the specified private endpoint connection associated with the storage account.
     * 
     * Uses Azure REST API version 2024-01-01.
     * 
     * Other available API versions: 2022-09-01, 2023-01-01, 2023-04-01, 2023-05-01, 2025-01-01, 2025-06-01, 2025-08-01, 2026-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storage [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getPrivateEndpointConnectionPlain(args: Endofunction[com.pulumi.azurenative.storage.inputs.GetPrivateEndpointConnectionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.storage.outputs.GetPrivateEndpointConnectionResult] =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.GetPrivateEndpointConnectionPlainArgs.builder
      com.pulumi.azurenative.storage.StorageFunctions.getPrivateEndpointConnectionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the queue with the specified queue name, under the specified account if it exists.
     * 
     * Uses Azure REST API version 2024-01-01.
     * 
     * Other available API versions: 2022-09-01, 2023-01-01, 2023-04-01, 2023-05-01, 2025-01-01, 2025-06-01, 2025-08-01, 2026-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storage [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getQueue(args: Endofunction[com.pulumi.azurenative.storage.inputs.GetQueueArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.storage.outputs.GetQueueResult] =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.GetQueueArgs.builder
      com.pulumi.azurenative.storage.StorageFunctions.getQueue(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the queue with the specified queue name, under the specified account if it exists.
     * 
     * Uses Azure REST API version 2024-01-01.
     * 
     * Other available API versions: 2022-09-01, 2023-01-01, 2023-04-01, 2023-05-01, 2025-01-01, 2025-06-01, 2025-08-01, 2026-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storage [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getQueuePlain(args: Endofunction[com.pulumi.azurenative.storage.inputs.GetQueuePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.storage.outputs.GetQueueResult] =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.GetQueuePlainArgs.builder
      com.pulumi.azurenative.storage.StorageFunctions.getQueuePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the properties of a storage account\u2019s Queue service, including properties for Storage Analytics and CORS (Cross-Origin Resource Sharing) rules.
     * 
     * Uses Azure REST API version 2024-01-01.
     * 
     * Other available API versions: 2022-09-01, 2023-01-01, 2023-04-01, 2023-05-01, 2025-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storage [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getQueueServiceProperties(args: Endofunction[com.pulumi.azurenative.storage.inputs.GetQueueServicePropertiesArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.storage.outputs.GetQueueServicePropertiesResult] =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.GetQueueServicePropertiesArgs.builder
      com.pulumi.azurenative.storage.StorageFunctions.getQueueServiceProperties(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the properties of a storage account\u2019s Queue service, including properties for Storage Analytics and CORS (Cross-Origin Resource Sharing) rules.
     * 
     * Uses Azure REST API version 2024-01-01.
     * 
     * Other available API versions: 2022-09-01, 2023-01-01, 2023-04-01, 2023-05-01, 2025-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storage [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getQueueServicePropertiesPlain(args: Endofunction[com.pulumi.azurenative.storage.inputs.GetQueueServicePropertiesPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.storage.outputs.GetQueueServicePropertiesResult] =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.GetQueueServicePropertiesPlainArgs.builder
      com.pulumi.azurenative.storage.StorageFunctions.getQueueServicePropertiesPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Returns the properties for the specified storage account including but not limited to name, SKU name, location, and account status. The ListKeys operation should be used to retrieve storage keys.
     * 
     * Uses Azure REST API version 2024-01-01.
     * 
     * Other available API versions: 2022-09-01, 2023-01-01, 2023-04-01, 2023-05-01, 2025-01-01, 2025-06-01, 2025-08-01, 2026-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storage [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getStorageAccount(args: Endofunction[com.pulumi.azurenative.storage.inputs.GetStorageAccountArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.storage.outputs.GetStorageAccountResult] =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.GetStorageAccountArgs.builder
      com.pulumi.azurenative.storage.StorageFunctions.getStorageAccount(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns the properties for the specified storage account including but not limited to name, SKU name, location, and account status. The ListKeys operation should be used to retrieve storage keys.
     * 
     * Uses Azure REST API version 2024-01-01.
     * 
     * Other available API versions: 2022-09-01, 2023-01-01, 2023-04-01, 2023-05-01, 2025-01-01, 2025-06-01, 2025-08-01, 2026-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storage [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getStorageAccountPlain(args: Endofunction[com.pulumi.azurenative.storage.inputs.GetStorageAccountPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.storage.outputs.GetStorageAccountResult] =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.GetStorageAccountPlainArgs.builder
      com.pulumi.azurenative.storage.StorageFunctions.getStorageAccountPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get the storage task assignment properties
     * 
     * Uses Azure REST API version 2024-01-01.
     * 
     * Other available API versions: 2023-05-01, 2025-01-01, 2025-06-01, 2025-08-01, 2026-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storage [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getStorageTaskAssignment(args: Endofunction[com.pulumi.azurenative.storage.inputs.GetStorageTaskAssignmentArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.storage.outputs.GetStorageTaskAssignmentResult] =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.GetStorageTaskAssignmentArgs.builder
      com.pulumi.azurenative.storage.StorageFunctions.getStorageTaskAssignment(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the storage task assignment properties
     * 
     * Uses Azure REST API version 2024-01-01.
     * 
     * Other available API versions: 2023-05-01, 2025-01-01, 2025-06-01, 2025-08-01, 2026-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storage [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getStorageTaskAssignmentPlain(args: Endofunction[com.pulumi.azurenative.storage.inputs.GetStorageTaskAssignmentPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.storage.outputs.GetStorageTaskAssignmentResult] =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.GetStorageTaskAssignmentPlainArgs.builder
      com.pulumi.azurenative.storage.StorageFunctions.getStorageTaskAssignmentPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the table with the specified table name, under the specified account if it exists.
     * 
     * Uses Azure REST API version 2024-01-01.
     * 
     * Other available API versions: 2022-09-01, 2023-01-01, 2023-04-01, 2023-05-01, 2025-01-01, 2025-06-01, 2025-08-01, 2026-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storage [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getTable(args: Endofunction[com.pulumi.azurenative.storage.inputs.GetTableArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.storage.outputs.GetTableResult] =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.GetTableArgs.builder
      com.pulumi.azurenative.storage.StorageFunctions.getTable(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the table with the specified table name, under the specified account if it exists.
     * 
     * Uses Azure REST API version 2024-01-01.
     * 
     * Other available API versions: 2022-09-01, 2023-01-01, 2023-04-01, 2023-05-01, 2025-01-01, 2025-06-01, 2025-08-01, 2026-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storage [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getTablePlain(args: Endofunction[com.pulumi.azurenative.storage.inputs.GetTablePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.storage.outputs.GetTableResult] =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.GetTablePlainArgs.builder
      com.pulumi.azurenative.storage.StorageFunctions.getTablePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the properties of a storage account\u2019s Table service, including properties for Storage Analytics and CORS (Cross-Origin Resource Sharing) rules.
     * 
     * Uses Azure REST API version 2024-01-01.
     * 
     * Other available API versions: 2022-09-01, 2023-01-01, 2023-04-01, 2023-05-01, 2025-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storage [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getTableServiceProperties(args: Endofunction[com.pulumi.azurenative.storage.inputs.GetTableServicePropertiesArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.storage.outputs.GetTableServicePropertiesResult] =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.GetTableServicePropertiesArgs.builder
      com.pulumi.azurenative.storage.StorageFunctions.getTableServiceProperties(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the properties of a storage account\u2019s Table service, including properties for Storage Analytics and CORS (Cross-Origin Resource Sharing) rules.
     * 
     * Uses Azure REST API version 2024-01-01.
     * 
     * Other available API versions: 2022-09-01, 2023-01-01, 2023-04-01, 2023-05-01, 2025-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storage [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getTableServicePropertiesPlain(args: Endofunction[com.pulumi.azurenative.storage.inputs.GetTableServicePropertiesPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.storage.outputs.GetTableServicePropertiesResult] =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.GetTableServicePropertiesPlainArgs.builder
      com.pulumi.azurenative.storage.StorageFunctions.getTableServicePropertiesPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * List SSH authorized keys and shared key of the local user.
     * 
     * Uses Azure REST API version 2024-01-01.
     * 
     * Other available API versions: 2022-09-01, 2023-01-01, 2023-04-01, 2023-05-01, 2025-01-01, 2025-06-01, 2025-08-01, 2026-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storage [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listLocalUserKeys(args: Endofunction[com.pulumi.azurenative.storage.inputs.ListLocalUserKeysArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.storage.outputs.ListLocalUserKeysResult] =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.ListLocalUserKeysArgs.builder
      com.pulumi.azurenative.storage.StorageFunctions.listLocalUserKeys(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * List SSH authorized keys and shared key of the local user.
     * 
     * Uses Azure REST API version 2024-01-01.
     * 
     * Other available API versions: 2022-09-01, 2023-01-01, 2023-04-01, 2023-05-01, 2025-01-01, 2025-06-01, 2025-08-01, 2026-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storage [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listLocalUserKeysPlain(args: Endofunction[com.pulumi.azurenative.storage.inputs.ListLocalUserKeysPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.storage.outputs.ListLocalUserKeysResult] =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.ListLocalUserKeysPlainArgs.builder
      com.pulumi.azurenative.storage.StorageFunctions.listLocalUserKeysPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Lists the access keys or Kerberos keys (if active directory enabled) for the specified storage account.
     * 
     * Uses Azure REST API version 2024-01-01.
     * 
     * Other available API versions: 2022-09-01, 2023-01-01, 2023-04-01, 2023-05-01, 2025-01-01, 2025-06-01, 2025-08-01, 2026-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storage [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listStorageAccountKeys(args: Endofunction[com.pulumi.azurenative.storage.inputs.ListStorageAccountKeysArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.storage.outputs.ListStorageAccountKeysResult] =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.ListStorageAccountKeysArgs.builder
      com.pulumi.azurenative.storage.StorageFunctions.listStorageAccountKeys(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Lists the access keys or Kerberos keys (if active directory enabled) for the specified storage account.
     * 
     * Uses Azure REST API version 2024-01-01.
     * 
     * Other available API versions: 2022-09-01, 2023-01-01, 2023-04-01, 2023-05-01, 2025-01-01, 2025-06-01, 2025-08-01, 2026-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storage [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listStorageAccountKeysPlain(args: Endofunction[com.pulumi.azurenative.storage.inputs.ListStorageAccountKeysPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.storage.outputs.ListStorageAccountKeysResult] =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.ListStorageAccountKeysPlainArgs.builder
      com.pulumi.azurenative.storage.StorageFunctions.listStorageAccountKeysPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * List SAS credentials of a storage account.
     * 
     * Uses Azure REST API version 2024-01-01.
     * 
     * Other available API versions: 2022-09-01, 2023-01-01, 2023-04-01, 2023-05-01, 2025-01-01, 2025-06-01, 2025-08-01, 2026-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storage [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listStorageAccountSAS(args: Endofunction[com.pulumi.azurenative.storage.inputs.ListStorageAccountSASArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.storage.outputs.ListStorageAccountSASResult] =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.ListStorageAccountSASArgs.builder
      com.pulumi.azurenative.storage.StorageFunctions.listStorageAccountSAS(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * List SAS credentials of a storage account.
     * 
     * Uses Azure REST API version 2024-01-01.
     * 
     * Other available API versions: 2022-09-01, 2023-01-01, 2023-04-01, 2023-05-01, 2025-01-01, 2025-06-01, 2025-08-01, 2026-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storage [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listStorageAccountSASPlain(args: Endofunction[com.pulumi.azurenative.storage.inputs.ListStorageAccountSASPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.storage.outputs.ListStorageAccountSASResult] =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.ListStorageAccountSASPlainArgs.builder
      com.pulumi.azurenative.storage.StorageFunctions.listStorageAccountSASPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * List service SAS credentials of a specific resource.
     * 
     * Uses Azure REST API version 2024-01-01.
     * 
     * Other available API versions: 2022-09-01, 2023-01-01, 2023-04-01, 2023-05-01, 2025-01-01, 2025-06-01, 2025-08-01, 2026-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storage [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listStorageAccountServiceSAS(args: Endofunction[com.pulumi.azurenative.storage.inputs.ListStorageAccountServiceSASArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.storage.outputs.ListStorageAccountServiceSASResult] =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.ListStorageAccountServiceSASArgs.builder
      com.pulumi.azurenative.storage.StorageFunctions.listStorageAccountServiceSAS(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * List service SAS credentials of a specific resource.
     * 
     * Uses Azure REST API version 2024-01-01.
     * 
     * Other available API versions: 2022-09-01, 2023-01-01, 2023-04-01, 2023-05-01, 2025-01-01, 2025-06-01, 2025-08-01, 2026-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storage [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def listStorageAccountServiceSASPlain(args: Endofunction[com.pulumi.azurenative.storage.inputs.ListStorageAccountServiceSASPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.storage.outputs.ListStorageAccountServiceSASResult] =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.ListStorageAccountServiceSASPlainArgs.builder
      com.pulumi.azurenative.storage.StorageFunctions.listStorageAccountServiceSASPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * The storage task assignment.
   * 
   * Uses Azure REST API version 2024-01-01. In version 2.x of the Azure Native provider, it used API version 2023-05-01.
   * 
   * Other available API versions: 2023-05-01, 2025-01-01, 2025-06-01, 2025-08-01, 2026-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storage [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def StorageTaskAssignment(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.storage.StorageTaskAssignmentArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.storage.StorageTaskAssignmentArgs.builder
    com.pulumi.azurenative.storage.StorageTaskAssignment(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Properties of the table, including Id, resource name, resource type.
   * 
   * Uses Azure REST API version 2024-01-01. In version 2.x of the Azure Native provider, it used API version 2022-09-01.
   * 
   * Other available API versions: 2022-09-01, 2023-01-01, 2023-04-01, 2023-05-01, 2025-01-01, 2025-06-01, 2025-08-01, 2026-04-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storage [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Table(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.storage.TableArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.storage.TableArgs.builder
    com.pulumi.azurenative.storage.Table(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The properties of a storage account\u2019s Table service.
   * 
   * Uses Azure REST API version 2024-01-01. In version 2.x of the Azure Native provider, it used API version 2022-09-01.
   * 
   * Other available API versions: 2022-09-01, 2023-01-01, 2023-04-01, 2023-05-01, 2025-01-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native storage [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def TableServiceProperties(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.storage.TableServicePropertiesArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.storage.TableServicePropertiesArgs.builder
    com.pulumi.azurenative.storage.TableServiceProperties(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
