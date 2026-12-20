package org.ukiba.ko_pulumi
package azurenative

object storage_ext:
  extension (builder: com.pulumi.azurenative.storage.BlobContainerArgs.Builder)
    /**
     * @param immutableStorageWithVersioning The object level immutability property of the container. The property is immutable and can only be set to true at the container creation time. Existing containers must undergo a migration process.
     * @return builder
     */
    inline def immutableStorageWithVersioning(args: Endofunction[com.pulumi.azurenative.storage.inputs.ImmutableStorageWithVersioningArgs.Builder]):
        com.pulumi.azurenative.storage.BlobContainerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.ImmutableStorageWithVersioningArgs.builder
      builder.immutableStorageWithVersioning(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.storage.BlobInventoryPolicyArgs.Builder)
    /**
     * @param policy The storage account blob inventory policy object. It is composed of policy rules.
     * @return builder
     */
    inline def policy(args: Endofunction[com.pulumi.azurenative.storage.inputs.BlobInventoryPolicySchemaArgs.Builder]):
        com.pulumi.azurenative.storage.BlobInventoryPolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.BlobInventoryPolicySchemaArgs.builder
      builder.policy(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.storage.BlobServicePropertiesArgs.Builder)
    /**
     * @param changeFeed The blob service properties for change feed events.
     * @return builder
     */
    inline def changeFeed(args: Endofunction[com.pulumi.azurenative.storage.inputs.ChangeFeedArgs.Builder]):
        com.pulumi.azurenative.storage.BlobServicePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.ChangeFeedArgs.builder
      builder.changeFeed(args(argsBuilder).build)

    /**
     * @param containerDeleteRetentionPolicy The blob service properties for container soft delete.
     * @return builder
     */
    inline def containerDeleteRetentionPolicy(args: Endofunction[com.pulumi.azurenative.storage.inputs.DeleteRetentionPolicyArgs.Builder]):
        com.pulumi.azurenative.storage.BlobServicePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.DeleteRetentionPolicyArgs.builder
      builder.containerDeleteRetentionPolicy(args(argsBuilder).build)

    /**
     * @param cors Specifies CORS rules for the Blob service. You can include up to five CorsRule elements in the request. If no CorsRule elements are included in the request body, all CORS rules will be deleted, and CORS will be disabled for the Blob service.
     * @return builder
     */
    inline def cors(args: Endofunction[com.pulumi.azurenative.storage.inputs.CorsRulesArgs.Builder]):
        com.pulumi.azurenative.storage.BlobServicePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.CorsRulesArgs.builder
      builder.cors(args(argsBuilder).build)

    /**
     * @param deleteRetentionPolicy The blob service properties for blob soft delete.
     * @return builder
     */
    inline def deleteRetentionPolicy(args: Endofunction[com.pulumi.azurenative.storage.inputs.DeleteRetentionPolicyArgs.Builder]):
        com.pulumi.azurenative.storage.BlobServicePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.DeleteRetentionPolicyArgs.builder
      builder.deleteRetentionPolicy(args(argsBuilder).build)

    /**
     * @param lastAccessTimeTrackingPolicy The blob service property to configure last access time based tracking policy.
     * @return builder
     */
    inline def lastAccessTimeTrackingPolicy(args: Endofunction[com.pulumi.azurenative.storage.inputs.LastAccessTimeTrackingPolicyArgs.Builder]):
        com.pulumi.azurenative.storage.BlobServicePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.LastAccessTimeTrackingPolicyArgs.builder
      builder.lastAccessTimeTrackingPolicy(args(argsBuilder).build)

    /**
     * @param restorePolicy The blob service properties for blob restore policy.
     * @return builder
     */
    inline def restorePolicy(args: Endofunction[com.pulumi.azurenative.storage.inputs.RestorePolicyPropertiesArgs.Builder]):
        com.pulumi.azurenative.storage.BlobServicePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.RestorePolicyPropertiesArgs.builder
      builder.restorePolicy(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.storage.ConnectorArgs.Builder)
    /**
     * @param properties The properties of the Storage Connector.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.storage.inputs.StorageConnectorPropertiesArgs.Builder]):
        com.pulumi.azurenative.storage.ConnectorArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.StorageConnectorPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.storage.DataShareArgs.Builder)
    /**
     * @param properties The properties of the Storage DataShare.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.storage.inputs.StorageDataSharePropertiesArgs.Builder]):
        com.pulumi.azurenative.storage.DataShareArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.StorageDataSharePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.storage.EncryptionScopeArgs.Builder)
    /**
     * @param keyVaultProperties The key vault properties for the encryption scope. This is a required field if encryption scope &#39;source&#39; attribute is set to &#39;Microsoft.KeyVault&#39;.
     * @return builder
     */
    inline def keyVaultProperties(args: Endofunction[com.pulumi.azurenative.storage.inputs.EncryptionScopeKeyVaultPropertiesArgs.Builder]):
        com.pulumi.azurenative.storage.EncryptionScopeArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.EncryptionScopeKeyVaultPropertiesArgs.builder
      builder.keyVaultProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.storage.FileServicePropertiesArgs.Builder)
    /**
     * @param cors Specifies CORS rules for the File service. You can include up to five CorsRule elements in the request. If no CorsRule elements are included in the request body, all CORS rules will be deleted, and CORS will be disabled for the File service.
     * @return builder
     */
    inline def cors(args: Endofunction[com.pulumi.azurenative.storage.inputs.CorsRulesArgs.Builder]):
        com.pulumi.azurenative.storage.FileServicePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.CorsRulesArgs.builder
      builder.cors(args(argsBuilder).build)

    /**
     * @param protocolSettings Protocol settings for file service
     * @return builder
     */
    inline def protocolSettings(args: Endofunction[com.pulumi.azurenative.storage.inputs.ProtocolSettingsArgs.Builder]):
        com.pulumi.azurenative.storage.FileServicePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.ProtocolSettingsArgs.builder
      builder.protocolSettings(args(argsBuilder).build)

    /**
     * @param shareDeleteRetentionPolicy The file service properties for share soft delete.
     * @return builder
     */
    inline def shareDeleteRetentionPolicy(args: Endofunction[com.pulumi.azurenative.storage.inputs.DeleteRetentionPolicyArgs.Builder]):
        com.pulumi.azurenative.storage.FileServicePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.DeleteRetentionPolicyArgs.builder
      builder.shareDeleteRetentionPolicy(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.storage.FileShareArgs.Builder)
    /**
     * @param fileSharePaidBursting File Share Paid Bursting properties.
     * @return builder
     */
    inline def fileSharePaidBursting(args: Endofunction[com.pulumi.azurenative.storage.inputs.FileSharePropertiesFileSharePaidBurstingArgs.Builder]):
        com.pulumi.azurenative.storage.FileShareArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.FileSharePropertiesFileSharePaidBurstingArgs.builder
      builder.fileSharePaidBursting(args(argsBuilder).build)

    /**
     * @param signedIdentifiers List of stored access policies specified on the share.
     * @return builder
     */
    inline def signedIdentifiers(args: Endofunction[com.pulumi.azurenative.storage.inputs.SignedIdentifierArgs.Builder]*):
        com.pulumi.azurenative.storage.FileShareArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.storage.inputs.SignedIdentifierArgs.builder
      builder.signedIdentifiers(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.storage.LocalUserArgs.Builder)
    /**
     * @param permissionScopes The permission scopes of the local user.
     * @return builder
     */
    inline def permissionScopes(args: Endofunction[com.pulumi.azurenative.storage.inputs.PermissionScopeArgs.Builder]*):
        com.pulumi.azurenative.storage.LocalUserArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.storage.inputs.PermissionScopeArgs.builder
      builder.permissionScopes(args.map(_(argsBuilder).build)*)

    /**
     * @param sshAuthorizedKeys Optional, local user ssh authorized keys for SFTP.
     * @return builder
     */
    inline def sshAuthorizedKeys(args: Endofunction[com.pulumi.azurenative.storage.inputs.SshPublicKeyArgs.Builder]*):
        com.pulumi.azurenative.storage.LocalUserArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.storage.inputs.SshPublicKeyArgs.builder
      builder.sshAuthorizedKeys(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.storage.ManagementPolicyArgs.Builder)
    /**
     * @param policy The Storage Account ManagementPolicy, in JSON format. See more details in: https://learn.microsoft.com/azure/storage/blobs/lifecycle-management-overview.
     * @return builder
     */
    inline def policy(args: Endofunction[com.pulumi.azurenative.storage.inputs.ManagementPolicySchemaArgs.Builder]):
        com.pulumi.azurenative.storage.ManagementPolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.ManagementPolicySchemaArgs.builder
      builder.policy(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.storage.ObjectReplicationPolicyArgs.Builder)
    /**
     * @param metrics Optional. The object replication policy metrics feature options.
     * @return builder
     */
    inline def metrics(args: Endofunction[com.pulumi.azurenative.storage.inputs.ObjectReplicationPolicyPropertiesMetricsArgs.Builder]):
        com.pulumi.azurenative.storage.ObjectReplicationPolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.ObjectReplicationPolicyPropertiesMetricsArgs.builder
      builder.metrics(args(argsBuilder).build)

    /**
     * @param rules The storage account object replication rules.
     * @return builder
     */
    inline def rules(args: Endofunction[com.pulumi.azurenative.storage.inputs.ObjectReplicationPolicyRuleArgs.Builder]*):
        com.pulumi.azurenative.storage.ObjectReplicationPolicyArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.storage.inputs.ObjectReplicationPolicyRuleArgs.builder
      builder.rules(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.storage.PrivateEndpointConnectionArgs.Builder)
    /**
     * @param privateLinkServiceConnectionState A collection of information about the state of the connection between service consumer and provider.
     * @return builder
     */
    inline def privateLinkServiceConnectionState(args: Endofunction[com.pulumi.azurenative.storage.inputs.PrivateLinkServiceConnectionStateArgs.Builder]):
        com.pulumi.azurenative.storage.PrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.PrivateLinkServiceConnectionStateArgs.builder
      builder.privateLinkServiceConnectionState(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.storage.QueueServicePropertiesArgs.Builder)
    /**
     * @param cors Specifies CORS rules for the Queue service. You can include up to five CorsRule elements in the request. If no CorsRule elements are included in the request body, all CORS rules will be deleted, and CORS will be disabled for the Queue service.
     * @return builder
     */
    inline def cors(args: Endofunction[com.pulumi.azurenative.storage.inputs.CorsRulesArgs.Builder]):
        com.pulumi.azurenative.storage.QueueServicePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.CorsRulesArgs.builder
      builder.cors(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.storage.StorageAccountArgs.Builder)
    /**
     * @param azureFilesIdentityBasedAuthentication Provides the identity based authentication settings for Azure Files.
     * @return builder
     */
    inline def azureFilesIdentityBasedAuthentication(args: Endofunction[com.pulumi.azurenative.storage.inputs.AzureFilesIdentityBasedAuthenticationArgs.Builder]):
        com.pulumi.azurenative.storage.StorageAccountArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.AzureFilesIdentityBasedAuthenticationArgs.builder
      builder.azureFilesIdentityBasedAuthentication(args(argsBuilder).build)

    /**
     * @param customDomain User domain assigned to the storage account. Name is the CNAME source. Only one custom domain is supported per storage account at this time. To clear the existing custom domain, use an empty string for the custom domain name property.
     * @return builder
     */
    inline def customDomain(args: Endofunction[com.pulumi.azurenative.storage.inputs.CustomDomainArgs.Builder]):
        com.pulumi.azurenative.storage.StorageAccountArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.CustomDomainArgs.builder
      builder.customDomain(args(argsBuilder).build)

    /**
     * @param encryption Encryption settings to be used for server-side encryption for the storage account.
     * @return builder
     */
    inline def encryption(args: Endofunction[com.pulumi.azurenative.storage.inputs.EncryptionArgs.Builder]):
        com.pulumi.azurenative.storage.StorageAccountArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.EncryptionArgs.builder
      builder.encryption(args(argsBuilder).build)

    /**
     * @param extendedLocation Optional. Set the extended location of the resource. If not set, the storage account will be created in Azure main region. Otherwise it will be created in the specified extended location
     * @return builder
     */
    inline def extendedLocation(args: Endofunction[com.pulumi.azurenative.storage.inputs.ExtendedLocationArgs.Builder]):
        com.pulumi.azurenative.storage.StorageAccountArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.ExtendedLocationArgs.builder
      builder.extendedLocation(args(argsBuilder).build)

    /**
     * @param identity The identity of the resource.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.storage.inputs.IdentityArgs.Builder]):
        com.pulumi.azurenative.storage.StorageAccountArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.IdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param immutableStorageWithVersioning The property is immutable and can only be set to true at the account creation time. When set to true, it enables object level immutability for all the new containers in the account by default.
     * @return builder
     */
    inline def immutableStorageWithVersioning(args: Endofunction[com.pulumi.azurenative.storage.inputs.ImmutableStorageAccountArgs.Builder]):
        com.pulumi.azurenative.storage.StorageAccountArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.ImmutableStorageAccountArgs.builder
      builder.immutableStorageWithVersioning(args(argsBuilder).build)

    /**
     * @param keyPolicy KeyPolicy assigned to the storage account.
     * @return builder
     */
    inline def keyPolicy(args: Endofunction[com.pulumi.azurenative.storage.inputs.KeyPolicyArgs.Builder]):
        com.pulumi.azurenative.storage.StorageAccountArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.KeyPolicyArgs.builder
      builder.keyPolicy(args(argsBuilder).build)

    /**
     * @param networkRuleSet Network rule set
     * @return builder
     */
    inline def networkRuleSet(args: Endofunction[com.pulumi.azurenative.storage.inputs.NetworkRuleSetArgs.Builder]):
        com.pulumi.azurenative.storage.StorageAccountArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.NetworkRuleSetArgs.builder
      builder.networkRuleSet(args(argsBuilder).build)

    /**
     * @param routingPreference Maintains information about the network routing choice opted by the user for data transfer
     * @return builder
     */
    inline def routingPreference(args: Endofunction[com.pulumi.azurenative.storage.inputs.RoutingPreferenceArgs.Builder]):
        com.pulumi.azurenative.storage.StorageAccountArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.RoutingPreferenceArgs.builder
      builder.routingPreference(args(argsBuilder).build)

    /**
     * @param sasPolicy SasPolicy assigned to the storage account.
     * @return builder
     */
    inline def sasPolicy(args: Endofunction[com.pulumi.azurenative.storage.inputs.SasPolicyArgs.Builder]):
        com.pulumi.azurenative.storage.StorageAccountArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.SasPolicyArgs.builder
      builder.sasPolicy(args(argsBuilder).build)

    /**
     * @param sku Required. Gets or sets the SKU name.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.storage.inputs.SkuArgs.Builder]):
        com.pulumi.azurenative.storage.StorageAccountArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.SkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.storage.StorageTaskAssignmentArgs.Builder)
    /**
     * @param properties Properties of the storage task assignment.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.storage.inputs.StorageTaskAssignmentPropertiesArgs.Builder]):
        com.pulumi.azurenative.storage.StorageTaskAssignmentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.StorageTaskAssignmentPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.storage.TableArgs.Builder)
    /**
     * @param signedIdentifiers List of stored access policies specified on the table.
     * @return builder
     */
    inline def signedIdentifiers(args: Endofunction[com.pulumi.azurenative.storage.inputs.TableSignedIdentifierArgs.Builder]*):
        com.pulumi.azurenative.storage.TableArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.storage.inputs.TableSignedIdentifierArgs.builder
      builder.signedIdentifiers(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.storage.TableServicePropertiesArgs.Builder)
    /**
     * @param cors Specifies CORS rules for the Table service. You can include up to five CorsRule elements in the request. If no CorsRule elements are included in the request body, all CORS rules will be deleted, and CORS will be disabled for the Table service.
     * @return builder
     */
    inline def cors(args: Endofunction[com.pulumi.azurenative.storage.inputs.CorsRulesArgs.Builder]):
        com.pulumi.azurenative.storage.TableServicePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.CorsRulesArgs.builder
      builder.cors(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.storage.inputs.AzureFilesIdentityBasedAuthenticationArgs.Builder)
    /**
     * @param activeDirectoryProperties Required if directoryServiceOptions are AD, optional if they are AADKERB.
     * @return builder
     */
    inline def activeDirectoryProperties(args: Endofunction[com.pulumi.azurenative.storage.inputs.ActiveDirectoryPropertiesArgs.Builder]):
        com.pulumi.azurenative.storage.inputs.AzureFilesIdentityBasedAuthenticationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.ActiveDirectoryPropertiesArgs.builder
      builder.activeDirectoryProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.storage.inputs.BlobInventoryPolicyDefinitionArgs.Builder)
    /**
     * @param filters An object that defines the filter set.
     * @return builder
     */
    inline def filters(args: Endofunction[com.pulumi.azurenative.storage.inputs.BlobInventoryPolicyFilterArgs.Builder]):
        com.pulumi.azurenative.storage.inputs.BlobInventoryPolicyDefinitionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.BlobInventoryPolicyFilterArgs.builder
      builder.filters(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.storage.inputs.BlobInventoryPolicyFilterArgs.Builder)
    /**
     * @param creationTime This property is used to filter objects based on the object creation time
     * @return builder
     */
    inline def creationTime(args: Endofunction[com.pulumi.azurenative.storage.inputs.BlobInventoryCreationTimeArgs.Builder]):
        com.pulumi.azurenative.storage.inputs.BlobInventoryPolicyFilterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.BlobInventoryCreationTimeArgs.builder
      builder.creationTime(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.storage.inputs.BlobInventoryPolicyRuleArgs.Builder)
    /**
     * @param definition An object that defines the blob inventory policy rule.
     * @return builder
     */
    inline def definition(args: Endofunction[com.pulumi.azurenative.storage.inputs.BlobInventoryPolicyDefinitionArgs.Builder]):
        com.pulumi.azurenative.storage.inputs.BlobInventoryPolicyRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.BlobInventoryPolicyDefinitionArgs.builder
      builder.definition(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.storage.inputs.BlobInventoryPolicySchemaArgs.Builder)
    /**
     * @param rules The storage account blob inventory policy rules. The rule is applied when it is enabled.
     * @return builder
     */
    inline def rules(args: Endofunction[com.pulumi.azurenative.storage.inputs.BlobInventoryPolicyRuleArgs.Builder]*):
        com.pulumi.azurenative.storage.inputs.BlobInventoryPolicySchemaArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.storage.inputs.BlobInventoryPolicyRuleArgs.builder
      builder.rules(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.storage.inputs.CorsRulesArgs.Builder)
    /**
     * @param corsRules The List of CORS rules. You can include up to five CorsRule elements in the request.
     * @return builder
     */
    inline def corsRules(args: Endofunction[com.pulumi.azurenative.storage.inputs.CorsRuleArgs.Builder]*):
        com.pulumi.azurenative.storage.inputs.CorsRulesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.storage.inputs.CorsRuleArgs.builder
      builder.corsRules(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.storage.inputs.DataShareSourceArgs.Builder)
    /**
     * @param authProperties Details for how to authenticate to the backing data store.
     * @return builder
     */
    inline def authProperties(args: Endofunction[com.pulumi.azurenative.storage.inputs.ManagedIdentityAuthPropertiesArgs.Builder]):
        com.pulumi.azurenative.storage.inputs.DataShareSourceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.ManagedIdentityAuthPropertiesArgs.builder
      builder.authProperties(args(argsBuilder).build)

    /**
     * @param connection Details for how to connect to the backing data store.
     * @return builder
     */
    inline def connection(args: Endofunction[com.pulumi.azurenative.storage.inputs.DataShareConnectionArgs.Builder]):
        com.pulumi.azurenative.storage.inputs.DataShareSourceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.DataShareConnectionArgs.builder
      builder.connection(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.storage.inputs.EncryptionArgs.Builder)
    /**
     * @param encryptionIdentity The identity to be used with service-side encryption at rest.
     * @return builder
     */
    inline def encryptionIdentity(args: Endofunction[com.pulumi.azurenative.storage.inputs.EncryptionIdentityArgs.Builder]):
        com.pulumi.azurenative.storage.inputs.EncryptionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.EncryptionIdentityArgs.builder
      builder.encryptionIdentity(args(argsBuilder).build)

    /**
     * @param keyVaultProperties Properties provided by key vault.
     * @return builder
     */
    inline def keyVaultProperties(args: Endofunction[com.pulumi.azurenative.storage.inputs.KeyVaultPropertiesArgs.Builder]):
        com.pulumi.azurenative.storage.inputs.EncryptionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.KeyVaultPropertiesArgs.builder
      builder.keyVaultProperties(args(argsBuilder).build)

    /**
     * @param services List of services which support encryption.
     * @return builder
     */
    inline def services(args: Endofunction[com.pulumi.azurenative.storage.inputs.EncryptionServicesArgs.Builder]):
        com.pulumi.azurenative.storage.inputs.EncryptionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.EncryptionServicesArgs.builder
      builder.services(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.storage.inputs.EncryptionServicesArgs.Builder)
    /**
     * @param blob The encryption function of the blob storage service.
     * @return builder
     */
    inline def blob(args: Endofunction[com.pulumi.azurenative.storage.inputs.EncryptionServiceArgs.Builder]):
        com.pulumi.azurenative.storage.inputs.EncryptionServicesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.EncryptionServiceArgs.builder
      builder.blob(args(argsBuilder).build)

    /**
     * @param file The encryption function of the file storage service.
     * @return builder
     */
    inline def file(args: Endofunction[com.pulumi.azurenative.storage.inputs.EncryptionServiceArgs.Builder]):
        com.pulumi.azurenative.storage.inputs.EncryptionServicesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.EncryptionServiceArgs.builder
      builder.file(args(argsBuilder).build)

    /**
     * @param queue The encryption function of the queue storage service.
     * @return builder
     */
    inline def queue(args: Endofunction[com.pulumi.azurenative.storage.inputs.EncryptionServiceArgs.Builder]):
        com.pulumi.azurenative.storage.inputs.EncryptionServicesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.EncryptionServiceArgs.builder
      builder.queue(args(argsBuilder).build)

    /**
     * @param table The encryption function of the table storage service.
     * @return builder
     */
    inline def table(args: Endofunction[com.pulumi.azurenative.storage.inputs.EncryptionServiceArgs.Builder]):
        com.pulumi.azurenative.storage.inputs.EncryptionServicesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.EncryptionServiceArgs.builder
      builder.table(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.storage.inputs.ExecutionTriggerArgs.Builder)
    /**
     * @param parameters The trigger parameters of the storage task assignment execution
     * @return builder
     */
    inline def parameters(args: Endofunction[com.pulumi.azurenative.storage.inputs.TriggerParametersArgs.Builder]):
        com.pulumi.azurenative.storage.inputs.ExecutionTriggerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.TriggerParametersArgs.builder
      builder.parameters(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.storage.inputs.ImmutableStorageAccountArgs.Builder)
    /**
     * @param immutabilityPolicy Specifies the default account-level immutability policy which is inherited and applied to objects that do not possess an explicit immutability policy at the object level. The object-level immutability policy has higher precedence than the container-level immutability policy, which has a higher precedence than the account-level immutability policy.
     * @return builder
     */
    inline def immutabilityPolicy(args: Endofunction[com.pulumi.azurenative.storage.inputs.AccountImmutabilityPolicyPropertiesArgs.Builder]):
        com.pulumi.azurenative.storage.inputs.ImmutableStorageAccountArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.AccountImmutabilityPolicyPropertiesArgs.builder
      builder.immutabilityPolicy(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.storage.inputs.ManagementPolicyActionArgs.Builder)
    /**
     * @param baseBlob The management policy action for base blob
     * @return builder
     */
    inline def baseBlob(args: Endofunction[com.pulumi.azurenative.storage.inputs.ManagementPolicyBaseBlobArgs.Builder]):
        com.pulumi.azurenative.storage.inputs.ManagementPolicyActionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.ManagementPolicyBaseBlobArgs.builder
      builder.baseBlob(args(argsBuilder).build)

    /**
     * @param snapshot The management policy action for snapshot
     * @return builder
     */
    inline def snapshot(args: Endofunction[com.pulumi.azurenative.storage.inputs.ManagementPolicySnapShotArgs.Builder]):
        com.pulumi.azurenative.storage.inputs.ManagementPolicyActionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.ManagementPolicySnapShotArgs.builder
      builder.snapshot(args(argsBuilder).build)

    /**
     * @param version The management policy action for version
     * @return builder
     */
    inline def version(args: Endofunction[com.pulumi.azurenative.storage.inputs.ManagementPolicyVersionArgs.Builder]):
        com.pulumi.azurenative.storage.inputs.ManagementPolicyActionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.ManagementPolicyVersionArgs.builder
      builder.version(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.storage.inputs.ManagementPolicyBaseBlobArgs.Builder)
    /**
     * @param delete The function to delete the blob
     * @return builder
     */
    inline def delete(args: Endofunction[com.pulumi.azurenative.storage.inputs.DateAfterModificationArgs.Builder]):
        com.pulumi.azurenative.storage.inputs.ManagementPolicyBaseBlobArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.DateAfterModificationArgs.builder
      builder.delete(args(argsBuilder).build)

    /**
     * @param tierToArchive The function to tier blobs to archive storage.
     * @return builder
     */
    inline def tierToArchive(args: Endofunction[com.pulumi.azurenative.storage.inputs.DateAfterModificationArgs.Builder]):
        com.pulumi.azurenative.storage.inputs.ManagementPolicyBaseBlobArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.DateAfterModificationArgs.builder
      builder.tierToArchive(args(argsBuilder).build)

    /**
     * @param tierToCold The function to tier blobs to cold storage.
     * @return builder
     */
    inline def tierToCold(args: Endofunction[com.pulumi.azurenative.storage.inputs.DateAfterModificationArgs.Builder]):
        com.pulumi.azurenative.storage.inputs.ManagementPolicyBaseBlobArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.DateAfterModificationArgs.builder
      builder.tierToCold(args(argsBuilder).build)

    /**
     * @param tierToCool The function to tier blobs to cool storage.
     * @return builder
     */
    inline def tierToCool(args: Endofunction[com.pulumi.azurenative.storage.inputs.DateAfterModificationArgs.Builder]):
        com.pulumi.azurenative.storage.inputs.ManagementPolicyBaseBlobArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.DateAfterModificationArgs.builder
      builder.tierToCool(args(argsBuilder).build)

    /**
     * @param tierToHot The function to tier blobs to hot storage. This action can only be used with Premium Block Blob Storage Accounts
     * @return builder
     */
    inline def tierToHot(args: Endofunction[com.pulumi.azurenative.storage.inputs.DateAfterModificationArgs.Builder]):
        com.pulumi.azurenative.storage.inputs.ManagementPolicyBaseBlobArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.DateAfterModificationArgs.builder
      builder.tierToHot(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.storage.inputs.ManagementPolicyDefinitionArgs.Builder)
    /**
     * @param actions An object that defines the action set.
     * @return builder
     */
    inline def actions(args: Endofunction[com.pulumi.azurenative.storage.inputs.ManagementPolicyActionArgs.Builder]):
        com.pulumi.azurenative.storage.inputs.ManagementPolicyDefinitionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.ManagementPolicyActionArgs.builder
      builder.actions(args(argsBuilder).build)

    /**
     * @param filters An object that defines the filter set.
     * @return builder
     */
    inline def filters(args: Endofunction[com.pulumi.azurenative.storage.inputs.ManagementPolicyFilterArgs.Builder]):
        com.pulumi.azurenative.storage.inputs.ManagementPolicyDefinitionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.ManagementPolicyFilterArgs.builder
      builder.filters(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.storage.inputs.ManagementPolicyFilterArgs.Builder)
    /**
     * @param blobIndexMatch An array of blob index tag based filters, there can be at most 10 tag filters
     * @return builder
     */
    inline def blobIndexMatch(args: Endofunction[com.pulumi.azurenative.storage.inputs.TagFilterArgs.Builder]*):
        com.pulumi.azurenative.storage.inputs.ManagementPolicyFilterArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.storage.inputs.TagFilterArgs.builder
      builder.blobIndexMatch(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.storage.inputs.ManagementPolicyRuleArgs.Builder)
    /**
     * @param definition An object that defines the Lifecycle rule.
     * @return builder
     */
    inline def definition(args: Endofunction[com.pulumi.azurenative.storage.inputs.ManagementPolicyDefinitionArgs.Builder]):
        com.pulumi.azurenative.storage.inputs.ManagementPolicyRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.ManagementPolicyDefinitionArgs.builder
      builder.definition(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.storage.inputs.ManagementPolicySchemaArgs.Builder)
    /**
     * @param rules The Storage Account ManagementPolicies Rules. See more details in: https://learn.microsoft.com/azure/storage/blobs/lifecycle-management-overview.
     * @return builder
     */
    inline def rules(args: Endofunction[com.pulumi.azurenative.storage.inputs.ManagementPolicyRuleArgs.Builder]*):
        com.pulumi.azurenative.storage.inputs.ManagementPolicySchemaArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.storage.inputs.ManagementPolicyRuleArgs.builder
      builder.rules(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.storage.inputs.ManagementPolicySnapShotArgs.Builder)
    /**
     * @param delete The function to delete the blob snapshot
     * @return builder
     */
    inline def delete(args: Endofunction[com.pulumi.azurenative.storage.inputs.DateAfterCreationArgs.Builder]):
        com.pulumi.azurenative.storage.inputs.ManagementPolicySnapShotArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.DateAfterCreationArgs.builder
      builder.delete(args(argsBuilder).build)

    /**
     * @param tierToArchive The function to tier blob snapshot to archive storage.
     * @return builder
     */
    inline def tierToArchive(args: Endofunction[com.pulumi.azurenative.storage.inputs.DateAfterCreationArgs.Builder]):
        com.pulumi.azurenative.storage.inputs.ManagementPolicySnapShotArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.DateAfterCreationArgs.builder
      builder.tierToArchive(args(argsBuilder).build)

    /**
     * @param tierToCold The function to tier blobs to cold storage.
     * @return builder
     */
    inline def tierToCold(args: Endofunction[com.pulumi.azurenative.storage.inputs.DateAfterCreationArgs.Builder]):
        com.pulumi.azurenative.storage.inputs.ManagementPolicySnapShotArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.DateAfterCreationArgs.builder
      builder.tierToCold(args(argsBuilder).build)

    /**
     * @param tierToCool The function to tier blob snapshot to cool storage.
     * @return builder
     */
    inline def tierToCool(args: Endofunction[com.pulumi.azurenative.storage.inputs.DateAfterCreationArgs.Builder]):
        com.pulumi.azurenative.storage.inputs.ManagementPolicySnapShotArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.DateAfterCreationArgs.builder
      builder.tierToCool(args(argsBuilder).build)

    /**
     * @param tierToHot The function to tier blobs to hot storage. This action can only be used with Premium Block Blob Storage Accounts
     * @return builder
     */
    inline def tierToHot(args: Endofunction[com.pulumi.azurenative.storage.inputs.DateAfterCreationArgs.Builder]):
        com.pulumi.azurenative.storage.inputs.ManagementPolicySnapShotArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.DateAfterCreationArgs.builder
      builder.tierToHot(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.storage.inputs.ManagementPolicyVersionArgs.Builder)
    /**
     * @param delete The function to delete the blob version
     * @return builder
     */
    inline def delete(args: Endofunction[com.pulumi.azurenative.storage.inputs.DateAfterCreationArgs.Builder]):
        com.pulumi.azurenative.storage.inputs.ManagementPolicyVersionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.DateAfterCreationArgs.builder
      builder.delete(args(argsBuilder).build)

    /**
     * @param tierToArchive The function to tier blob version to archive storage.
     * @return builder
     */
    inline def tierToArchive(args: Endofunction[com.pulumi.azurenative.storage.inputs.DateAfterCreationArgs.Builder]):
        com.pulumi.azurenative.storage.inputs.ManagementPolicyVersionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.DateAfterCreationArgs.builder
      builder.tierToArchive(args(argsBuilder).build)

    /**
     * @param tierToCold The function to tier blobs to cold storage.
     * @return builder
     */
    inline def tierToCold(args: Endofunction[com.pulumi.azurenative.storage.inputs.DateAfterCreationArgs.Builder]):
        com.pulumi.azurenative.storage.inputs.ManagementPolicyVersionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.DateAfterCreationArgs.builder
      builder.tierToCold(args(argsBuilder).build)

    /**
     * @param tierToCool The function to tier blob version to cool storage.
     * @return builder
     */
    inline def tierToCool(args: Endofunction[com.pulumi.azurenative.storage.inputs.DateAfterCreationArgs.Builder]):
        com.pulumi.azurenative.storage.inputs.ManagementPolicyVersionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.DateAfterCreationArgs.builder
      builder.tierToCool(args(argsBuilder).build)

    /**
     * @param tierToHot The function to tier blobs to hot storage. This action can only be used with Premium Block Blob Storage Accounts
     * @return builder
     */
    inline def tierToHot(args: Endofunction[com.pulumi.azurenative.storage.inputs.DateAfterCreationArgs.Builder]):
        com.pulumi.azurenative.storage.inputs.ManagementPolicyVersionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.DateAfterCreationArgs.builder
      builder.tierToHot(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.storage.inputs.NetworkRuleSetArgs.Builder)
    /**
     * @param ipRules Sets the IP ACL rules
     * @return builder
     */
    inline def ipRules(args: Endofunction[com.pulumi.azurenative.storage.inputs.IPRuleArgs.Builder]*):
        com.pulumi.azurenative.storage.inputs.NetworkRuleSetArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.storage.inputs.IPRuleArgs.builder
      builder.ipRules(args.map(_(argsBuilder).build)*)

    /**
     * @param resourceAccessRules Sets the resource access rules
     * @return builder
     */
    inline def resourceAccessRules(args: Endofunction[com.pulumi.azurenative.storage.inputs.ResourceAccessRuleArgs.Builder]*):
        com.pulumi.azurenative.storage.inputs.NetworkRuleSetArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.storage.inputs.ResourceAccessRuleArgs.builder
      builder.resourceAccessRules(args.map(_(argsBuilder).build)*)

    /**
     * @param virtualNetworkRules Sets the virtual network rules
     * @return builder
     */
    inline def virtualNetworkRules(args: Endofunction[com.pulumi.azurenative.storage.inputs.VirtualNetworkRuleArgs.Builder]*):
        com.pulumi.azurenative.storage.inputs.NetworkRuleSetArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.storage.inputs.VirtualNetworkRuleArgs.builder
      builder.virtualNetworkRules(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.storage.inputs.ObjectReplicationPolicyRuleArgs.Builder)
    /**
     * @param filters Optional. An object that defines the filter set.
     * @return builder
     */
    inline def filters(args: Endofunction[com.pulumi.azurenative.storage.inputs.ObjectReplicationPolicyFilterArgs.Builder]):
        com.pulumi.azurenative.storage.inputs.ObjectReplicationPolicyRuleArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.ObjectReplicationPolicyFilterArgs.builder
      builder.filters(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.storage.inputs.ProtocolSettingsArgs.Builder)
    /**
     * @param smb Setting for SMB protocol
     * @return builder
     */
    inline def smb(args: Endofunction[com.pulumi.azurenative.storage.inputs.SmbSettingArgs.Builder]):
        com.pulumi.azurenative.storage.inputs.ProtocolSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.SmbSettingArgs.builder
      builder.smb(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.storage.inputs.SignedIdentifierArgs.Builder)
    /**
     * @param accessPolicy Access policy
     * @return builder
     */
    inline def accessPolicy(args: Endofunction[com.pulumi.azurenative.storage.inputs.AccessPolicyArgs.Builder]):
        com.pulumi.azurenative.storage.inputs.SignedIdentifierArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.AccessPolicyArgs.builder
      builder.accessPolicy(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.storage.inputs.SmbSettingArgs.Builder)
    /**
     * @param multichannel Multichannel setting. Applies to Premium FileStorage only.
     * @return builder
     */
    inline def multichannel(args: Endofunction[com.pulumi.azurenative.storage.inputs.MultichannelArgs.Builder]):
        com.pulumi.azurenative.storage.inputs.SmbSettingArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.MultichannelArgs.builder
      builder.multichannel(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.storage.inputs.StorageConnectorPropertiesArgs.Builder)
    /**
     * @param source Information about how to communicate with and authenticate to the backing data store.
     * @return builder
     */
    inline def source(args: Endofunction[com.pulumi.azurenative.storage.inputs.DataShareSourceArgs.Builder]):
        com.pulumi.azurenative.storage.inputs.StorageConnectorPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.DataShareSourceArgs.builder
      builder.source(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.storage.inputs.StorageDataSharePropertiesArgs.Builder)
    /**
     * @param accessPolicies List of access policies that specify the permission allowed to a managed identity.
     * For Create - This property is required and cannot be null. If no access policies are provided at creation time, specify an empty array.
     * For Update - This property is optional. If set to null or not passed, the existing access policies are left unchanged.
     * If provided with a non-null value, the existing access policies are replaced with the specified list.
     * @return builder
     */
    inline def accessPolicies(args: Endofunction[com.pulumi.azurenative.storage.inputs.StorageDataShareAccessPolicyArgs.Builder]*):
        com.pulumi.azurenative.storage.inputs.StorageDataSharePropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.storage.inputs.StorageDataShareAccessPolicyArgs.builder
      builder.accessPolicies(args.map(_(argsBuilder).build)*)

    /**
     * @param assets List of assets that specify the properties of the shared resources.
     * For Create - This property is required and cannot be null. If no assets are provided at creation time, specify an empty array.
     * For Update - This property is optional. If set to null or not passed, the existing assets are left unchanged.
     * If provided with a non-null value, the existing assets are replaced with the specified list.
     * @return builder
     */
    inline def assets(args: Endofunction[com.pulumi.azurenative.storage.inputs.StorageDataShareAssetArgs.Builder]*):
        com.pulumi.azurenative.storage.inputs.StorageDataSharePropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.storage.inputs.StorageDataShareAssetArgs.builder
      builder.assets(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.storage.inputs.StorageTaskAssignmentExecutionContextArgs.Builder)
    /**
     * @param target Execution target of the storage task assignment
     * @return builder
     */
    inline def target(args: Endofunction[com.pulumi.azurenative.storage.inputs.ExecutionTargetArgs.Builder]):
        com.pulumi.azurenative.storage.inputs.StorageTaskAssignmentExecutionContextArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.ExecutionTargetArgs.builder
      builder.target(args(argsBuilder).build)

    /**
     * @param trigger Execution trigger of the storage task assignment
     * @return builder
     */
    inline def trigger(args: Endofunction[com.pulumi.azurenative.storage.inputs.ExecutionTriggerArgs.Builder]):
        com.pulumi.azurenative.storage.inputs.StorageTaskAssignmentExecutionContextArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.ExecutionTriggerArgs.builder
      builder.trigger(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.storage.inputs.StorageTaskAssignmentPropertiesArgs.Builder)
    /**
     * @param executionContext The storage task assignment execution context
     * @return builder
     */
    inline def executionContext(args: Endofunction[com.pulumi.azurenative.storage.inputs.StorageTaskAssignmentExecutionContextArgs.Builder]):
        com.pulumi.azurenative.storage.inputs.StorageTaskAssignmentPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.StorageTaskAssignmentExecutionContextArgs.builder
      builder.executionContext(args(argsBuilder).build)

    /**
     * @param report The storage task assignment report
     * @return builder
     */
    inline def report(args: Endofunction[com.pulumi.azurenative.storage.inputs.StorageTaskAssignmentReportArgs.Builder]):
        com.pulumi.azurenative.storage.inputs.StorageTaskAssignmentPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.StorageTaskAssignmentReportArgs.builder
      builder.report(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.storage.inputs.TableSignedIdentifierArgs.Builder)
    /**
     * @param accessPolicy Access policy
     * @return builder
     */
    inline def accessPolicy(args: Endofunction[com.pulumi.azurenative.storage.inputs.TableAccessPolicyArgs.Builder]):
        com.pulumi.azurenative.storage.inputs.TableSignedIdentifierArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.storage.inputs.TableAccessPolicyArgs.builder
      builder.accessPolicy(args(argsBuilder).build)
