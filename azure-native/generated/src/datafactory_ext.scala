package org.ukiba.ko_pulumi
package azurenative

object datafactory_ext:
  extension (builder: com.pulumi.azurenative.datafactory.ChangeDataCaptureArgs.Builder)
    /**
     * @param folder The folder that this CDC is in. If not specified, CDC will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.ChangeDataCaptureFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.ChangeDataCaptureArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.ChangeDataCaptureFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param policy CDC policy
     * @return builder
     */
    inline def policy(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.MapperPolicyArgs.Builder]):
        com.pulumi.azurenative.datafactory.ChangeDataCaptureArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.MapperPolicyArgs.builder
      builder.policy(args(argsBuilder).build)

    /**
     * @param sourceConnectionsInfo List of sources connections that can be used as sources in the CDC.
     * @return builder
     */
    inline def sourceConnectionsInfo(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.MapperSourceConnectionsInfoArgs.Builder]*):
        com.pulumi.azurenative.datafactory.ChangeDataCaptureArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.MapperSourceConnectionsInfoArgs.builder
      builder.sourceConnectionsInfo(args.map(_(argsBuilder).build)*)

    /**
     * @param targetConnectionsInfo List of target connections that can be used as sources in the CDC.
     * @return builder
     */
    inline def targetConnectionsInfo(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.MapperTargetConnectionsInfoArgs.Builder]*):
        com.pulumi.azurenative.datafactory.ChangeDataCaptureArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.MapperTargetConnectionsInfoArgs.builder
      builder.targetConnectionsInfo(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.datafactory.FactoryArgs.Builder)
    /**
     * @param encryption Properties to enable Customer Managed Key for the factory.
     * @return builder
     */
    inline def encryption(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.EncryptionConfigurationArgs.Builder]):
        com.pulumi.azurenative.datafactory.FactoryArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.EncryptionConfigurationArgs.builder
      builder.encryption(args(argsBuilder).build)

    /**
     * @param globalParameters List of parameters for factory.
     * @return builder
     */
    inline def globalParameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.GlobalParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.GlobalParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.FactoryArgs.Builder =
      builder.globalParameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.GlobalParameterSpecificationArgs.builder).build)).asJava)

    /**
     * @param identity Managed service identity of the factory.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.FactoryIdentityArgs.Builder]):
        com.pulumi.azurenative.datafactory.FactoryArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.FactoryIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param purviewConfiguration Purview information of the factory.
     * @return builder
     */
    inline def purviewConfiguration(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.PurviewConfigurationArgs.Builder]):
        com.pulumi.azurenative.datafactory.FactoryArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.PurviewConfigurationArgs.builder
      builder.purviewConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.GlobalParameterArgs.Builder)
    /**
     * @param properties Properties of the global parameter.
     * @return builder
     */
    inline def properties(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.GlobalParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.GlobalParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.GlobalParameterArgs.Builder =
      builder.properties(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.GlobalParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.ManagedPrivateEndpointArgs.Builder)
    /**
     * @param properties Managed private endpoint properties.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.ManagedPrivateEndpointArgs.Builder]):
        com.pulumi.azurenative.datafactory.ManagedPrivateEndpointArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.ManagedPrivateEndpointArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.PipelineArgs.Builder)
    /**
     * @param folder The folder that this Pipeline is in. If not specified, Pipeline will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.PipelineFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.PipelineArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.PipelineFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param parameters List of parameters for pipeline.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.PipelineArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

    /**
     * @param policy Pipeline Policy.
     * @return builder
     */
    inline def policy(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.PipelinePolicyArgs.Builder]):
        com.pulumi.azurenative.datafactory.PipelineArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.PipelinePolicyArgs.builder
      builder.policy(args(argsBuilder).build)

    /**
     * @param variables List of variables for pipeline.
     * @return builder
     */
    inline def variables(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.VariableSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.VariableSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.PipelineArgs.Builder =
      builder.variables(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.VariableSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.PrivateEndpointConnectionArgs.Builder)
    /**
     * @param properties Core resource properties
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.PrivateLinkConnectionApprovalRequestArgs.Builder]):
        com.pulumi.azurenative.datafactory.PrivateEndpointConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.PrivateLinkConnectionApprovalRequestArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.AmazonMWSLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AmazonMWSLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.AmazonMWSLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.AmazonMWSObjectDatasetArgs.Builder)
    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AmazonMWSObjectDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AmazonMWSObjectDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.AmazonMWSObjectDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.AmazonRdsForOracleLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AmazonRdsForOracleLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.AmazonRdsForOracleLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.AmazonRdsForOracleSourceArgs.Builder)
    /**
     * @param partitionSettings The settings that will be leveraged for AmazonRdsForOracle source partitioning.
     * @return builder
     */
    inline def partitionSettings(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.AmazonRdsForOraclePartitionSettingsArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AmazonRdsForOracleSourceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.AmazonRdsForOraclePartitionSettingsArgs.builder
      builder.partitionSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.AmazonRdsForOracleTableDatasetArgs.Builder)
    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AmazonRdsForOracleTableDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AmazonRdsForOracleTableDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.AmazonRdsForOracleTableDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.AmazonRdsForSqlServerLinkedServiceArgs.Builder)
    /**
     * @param alwaysEncryptedSettings Sql always encrypted properties.
     * @return builder
     */
    inline def alwaysEncryptedSettings(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.SqlAlwaysEncryptedPropertiesArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AmazonRdsForSqlServerLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.SqlAlwaysEncryptedPropertiesArgs.builder
      builder.alwaysEncryptedSettings(args(argsBuilder).build)

    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AmazonRdsForSqlServerLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.AmazonRdsForSqlServerLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.AmazonRdsForSqlServerSourceArgs.Builder)
    /**
     * @param partitionSettings The settings that will be leveraged for Sql source partitioning.
     * @return builder
     */
    inline def partitionSettings(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.SqlPartitionSettingsArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AmazonRdsForSqlServerSourceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.SqlPartitionSettingsArgs.builder
      builder.partitionSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.AmazonRdsForSqlServerTableDatasetArgs.Builder)
    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AmazonRdsForSqlServerTableDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AmazonRdsForSqlServerTableDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.AmazonRdsForSqlServerTableDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.AmazonRedshiftLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AmazonRedshiftLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.AmazonRedshiftLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.AmazonRedshiftSourceArgs.Builder)
    /**
     * @param redshiftUnloadSettings The Amazon S3 settings needed for the interim Amazon S3 when copying from Amazon Redshift with unload. With this, data from Amazon Redshift source will be unloaded into S3 first and then copied into the targeted sink from the interim S3.
     * @return builder
     */
    inline def redshiftUnloadSettings(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.RedshiftUnloadSettingsArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AmazonRedshiftSourceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.RedshiftUnloadSettingsArgs.builder
      builder.redshiftUnloadSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.AmazonRedshiftTableDatasetArgs.Builder)
    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AmazonRedshiftTableDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AmazonRedshiftTableDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.AmazonRedshiftTableDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.AmazonS3CompatibleLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AmazonS3CompatibleLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.AmazonS3CompatibleLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.AmazonS3DatasetArgs.Builder)
    /**
     * @param compression The data compression method used for the Amazon S3 object.
     * @return builder
     */
    inline def compression(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetCompressionArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AmazonS3DatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetCompressionArgs.builder
      builder.compression(args(argsBuilder).build)

    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AmazonS3DatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AmazonS3DatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.AmazonS3DatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.AmazonS3LinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AmazonS3LinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.AmazonS3LinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.AppFiguresLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AppFiguresLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.AppFiguresLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.AppendVariableActivityArgs.Builder)
    /**
     * @param dependsOn Activity depends on condition.
     * @return builder
     */
    inline def dependsOn(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.ActivityDependencyArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.AppendVariableActivityArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.ActivityDependencyArgs.builder
      builder.dependsOn(args.map(_(argsBuilder).build)*)

    /**
     * @param userProperties Activity user properties.
     * @return builder
     */
    inline def userProperties(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.UserPropertyArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.AppendVariableActivityArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.UserPropertyArgs.builder
      builder.userProperties(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.AsanaLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AsanaLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.AsanaLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.AvroDatasetArgs.Builder)
    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AvroDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AvroDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.AvroDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.AvroSinkArgs.Builder)
    /**
     * @param formatSettings Avro format settings.
     * @return builder
     */
    inline def formatSettings(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.AvroWriteSettingsArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AvroSinkArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.AvroWriteSettingsArgs.builder
      builder.formatSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.AzureBatchLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzureBatchLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param credential The credential reference containing authentication information.
     * @return builder
     */
    inline def credential(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.CredentialReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzureBatchLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.CredentialReferenceArgs.builder
      builder.credential(args(argsBuilder).build)

    /**
     * @param linkedServiceName The Azure Storage linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzureBatchLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.AzureBatchLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.AzureBlobDatasetArgs.Builder)
    /**
     * @param compression The data compression method used for the blob storage.
     * @return builder
     */
    inline def compression(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetCompressionArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzureBlobDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetCompressionArgs.builder
      builder.compression(args(argsBuilder).build)

    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzureBlobDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzureBlobDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.AzureBlobDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.AzureBlobFSDatasetArgs.Builder)
    /**
     * @param compression The data compression method used for the blob storage.
     * @return builder
     */
    inline def compression(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetCompressionArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzureBlobFSDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetCompressionArgs.builder
      builder.compression(args(argsBuilder).build)

    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzureBlobFSDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzureBlobFSDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.AzureBlobFSDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.AzureBlobFSLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzureBlobFSLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param credential The credential reference containing authentication information.
     * @return builder
     */
    inline def credential(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.CredentialReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzureBlobFSLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.CredentialReferenceArgs.builder
      builder.credential(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.AzureBlobFSLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.AzureBlobFSSinkArgs.Builder)
    /**
     * @param metadata Specify the custom metadata to be added to sink data. Type: array of objects (or Expression with resultType array of objects).
     * @return builder
     */
    inline def metadata(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.MetadataItemArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.AzureBlobFSSinkArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.MetadataItemArgs.builder
      builder.metadata(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.AzureBlobFSWriteSettingsArgs.Builder)
    /**
     * @param metadata Specify the custom metadata to be added to sink data. Type: array of objects (or Expression with resultType array of objects).
     * @return builder
     */
    inline def metadata(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.MetadataItemArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.AzureBlobFSWriteSettingsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.MetadataItemArgs.builder
      builder.metadata(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.AzureBlobStorageLinkedServiceArgs.Builder)
    /**
     * @param accountKey The Azure key vault secret reference of accountKey in connection string.
     * @return builder
     */
    inline def accountKey(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.AzureKeyVaultSecretReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzureBlobStorageLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.AzureKeyVaultSecretReferenceArgs.builder
      builder.accountKey(args(argsBuilder).build)

    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzureBlobStorageLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param credential The credential reference containing authentication information.
     * @return builder
     */
    inline def credential(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.CredentialReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzureBlobStorageLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.CredentialReferenceArgs.builder
      builder.credential(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.AzureBlobStorageLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

    /**
     * @param sasToken The Azure key vault secret reference of sasToken in sas uri.
     * @return builder
     */
    inline def sasToken(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.AzureKeyVaultSecretReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzureBlobStorageLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.AzureKeyVaultSecretReferenceArgs.builder
      builder.sasToken(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.AzureBlobStorageWriteSettingsArgs.Builder)
    /**
     * @param metadata Specify the custom metadata to be added to sink data. Type: array of objects (or Expression with resultType array of objects).
     * @return builder
     */
    inline def metadata(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.MetadataItemArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.AzureBlobStorageWriteSettingsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.MetadataItemArgs.builder
      builder.metadata(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.AzureDataExplorerCommandActivityArgs.Builder)
    /**
     * @param dependsOn Activity depends on condition.
     * @return builder
     */
    inline def dependsOn(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.ActivityDependencyArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.AzureDataExplorerCommandActivityArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.ActivityDependencyArgs.builder
      builder.dependsOn(args.map(_(argsBuilder).build)*)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzureDataExplorerCommandActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param policy Activity policy.
     * @return builder
     */
    inline def policy(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.ActivityPolicyArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzureDataExplorerCommandActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.ActivityPolicyArgs.builder
      builder.policy(args(argsBuilder).build)

    /**
     * @param userProperties Activity user properties.
     * @return builder
     */
    inline def userProperties(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.UserPropertyArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.AzureDataExplorerCommandActivityArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.UserPropertyArgs.builder
      builder.userProperties(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.AzureDataExplorerLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzureDataExplorerLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param credential The credential reference containing authentication information.
     * @return builder
     */
    inline def credential(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.CredentialReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzureDataExplorerLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.CredentialReferenceArgs.builder
      builder.credential(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.AzureDataExplorerLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.AzureDataExplorerTableDatasetArgs.Builder)
    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzureDataExplorerTableDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzureDataExplorerTableDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.AzureDataExplorerTableDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.AzureDataLakeAnalyticsLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzureDataLakeAnalyticsLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.AzureDataLakeAnalyticsLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.AzureDataLakeStoreDatasetArgs.Builder)
    /**
     * @param compression The data compression method used for the item(s) in the Azure Data Lake Store.
     * @return builder
     */
    inline def compression(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetCompressionArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzureDataLakeStoreDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetCompressionArgs.builder
      builder.compression(args(argsBuilder).build)

    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzureDataLakeStoreDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzureDataLakeStoreDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.AzureDataLakeStoreDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.AzureDataLakeStoreLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzureDataLakeStoreLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param credential The credential reference containing authentication information.
     * @return builder
     */
    inline def credential(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.CredentialReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzureDataLakeStoreLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.CredentialReferenceArgs.builder
      builder.credential(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.AzureDataLakeStoreLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.AzureDataLakeStoreWriteSettingsArgs.Builder)
    /**
     * @param metadata Specify the custom metadata to be added to sink data. Type: array of objects (or Expression with resultType array of objects).
     * @return builder
     */
    inline def metadata(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.MetadataItemArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.AzureDataLakeStoreWriteSettingsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.MetadataItemArgs.builder
      builder.metadata(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.AzureDatabricksDeltaLakeDatasetArgs.Builder)
    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzureDatabricksDeltaLakeDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzureDatabricksDeltaLakeDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.AzureDatabricksDeltaLakeDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.AzureDatabricksDeltaLakeLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzureDatabricksDeltaLakeLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param credential The credential reference containing authentication information.
     * @return builder
     */
    inline def credential(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.CredentialReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzureDatabricksDeltaLakeLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.CredentialReferenceArgs.builder
      builder.credential(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.AzureDatabricksDeltaLakeLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.AzureDatabricksDeltaLakeSinkArgs.Builder)
    /**
     * @param importSettings Azure Databricks Delta Lake import settings.
     * @return builder
     */
    inline def importSettings(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.AzureDatabricksDeltaLakeImportCommandArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzureDatabricksDeltaLakeSinkArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.AzureDatabricksDeltaLakeImportCommandArgs.builder
      builder.importSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.AzureDatabricksDeltaLakeSourceArgs.Builder)
    /**
     * @param exportSettings Azure Databricks Delta Lake export settings.
     * @return builder
     */
    inline def exportSettings(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.AzureDatabricksDeltaLakeExportCommandArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzureDatabricksDeltaLakeSourceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.AzureDatabricksDeltaLakeExportCommandArgs.builder
      builder.exportSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.AzureDatabricksLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzureDatabricksLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param credential The credential reference containing authentication information.
     * @return builder
     */
    inline def credential(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.CredentialReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzureDatabricksLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.CredentialReferenceArgs.builder
      builder.credential(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.AzureDatabricksLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.AzureFileStorageLinkedServiceArgs.Builder)
    /**
     * @param accountKey The Azure key vault secret reference of accountKey in connection string.
     * @return builder
     */
    inline def accountKey(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.AzureKeyVaultSecretReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzureFileStorageLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.AzureKeyVaultSecretReferenceArgs.builder
      builder.accountKey(args(argsBuilder).build)

    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzureFileStorageLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param credential The credential reference containing authentication information.
     * @return builder
     */
    inline def credential(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.CredentialReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzureFileStorageLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.CredentialReferenceArgs.builder
      builder.credential(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.AzureFileStorageLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

    /**
     * @param sasToken The Azure key vault secret reference of sasToken in sas uri.
     * @return builder
     */
    inline def sasToken(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.AzureKeyVaultSecretReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzureFileStorageLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.AzureKeyVaultSecretReferenceArgs.builder
      builder.sasToken(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.AzureFileStorageWriteSettingsArgs.Builder)
    /**
     * @param metadata Specify the custom metadata to be added to sink data. Type: array of objects (or Expression with resultType array of objects).
     * @return builder
     */
    inline def metadata(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.MetadataItemArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.AzureFileStorageWriteSettingsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.MetadataItemArgs.builder
      builder.metadata(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.AzureFunctionActivityArgs.Builder)
    /**
     * @param dependsOn Activity depends on condition.
     * @return builder
     */
    inline def dependsOn(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.ActivityDependencyArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.AzureFunctionActivityArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.ActivityDependencyArgs.builder
      builder.dependsOn(args.map(_(argsBuilder).build)*)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzureFunctionActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param policy Activity policy.
     * @return builder
     */
    inline def policy(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.ActivityPolicyArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzureFunctionActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.ActivityPolicyArgs.builder
      builder.policy(args(argsBuilder).build)

    /**
     * @param userProperties Activity user properties.
     * @return builder
     */
    inline def userProperties(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.UserPropertyArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.AzureFunctionActivityArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.UserPropertyArgs.builder
      builder.userProperties(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.AzureFunctionLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzureFunctionLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param credential The credential reference containing authentication information.
     * @return builder
     */
    inline def credential(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.CredentialReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzureFunctionLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.CredentialReferenceArgs.builder
      builder.credential(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.AzureFunctionLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.AzureKeyVaultLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzureKeyVaultLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param credential The credential reference containing authentication information.
     * @return builder
     */
    inline def credential(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.CredentialReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzureKeyVaultLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.CredentialReferenceArgs.builder
      builder.credential(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.AzureKeyVaultLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.AzureKeyVaultSecretReferenceArgs.Builder)
    /**
     * @param store The Azure Key Vault linked service reference.
     * @return builder
     */
    inline def store(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzureKeyVaultSecretReferenceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.store(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.AzureMLBatchExecutionActivityArgs.Builder)
    /**
     * @param dependsOn Activity depends on condition.
     * @return builder
     */
    inline def dependsOn(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.ActivityDependencyArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.AzureMLBatchExecutionActivityArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.ActivityDependencyArgs.builder
      builder.dependsOn(args.map(_(argsBuilder).build)*)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzureMLBatchExecutionActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param policy Activity policy.
     * @return builder
     */
    inline def policy(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.ActivityPolicyArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzureMLBatchExecutionActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.ActivityPolicyArgs.builder
      builder.policy(args(argsBuilder).build)

    /**
     * @param userProperties Activity user properties.
     * @return builder
     */
    inline def userProperties(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.UserPropertyArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.AzureMLBatchExecutionActivityArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.UserPropertyArgs.builder
      builder.userProperties(args.map(_(argsBuilder).build)*)

    /**
     * @param webServiceInputs Key,Value pairs, mapping the names of Azure ML endpoint&#39;s Web Service Inputs to AzureMLWebServiceFile objects specifying the input Blob locations.. This information will be passed in the WebServiceInputs property of the Azure ML batch execution request.
     * @return builder
     */
    inline def webServiceInputs(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.AzureMLWebServiceFileArgs.Builder, com.pulumi.azurenative.datafactory.inputs.AzureMLWebServiceFileArgs]]):
        com.pulumi.azurenative.datafactory.inputs.AzureMLBatchExecutionActivityArgs.Builder =
      builder.webServiceInputs(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.AzureMLWebServiceFileArgs.builder).build)).asJava)

    /**
     * @param webServiceOutputs Key,Value pairs, mapping the names of Azure ML endpoint&#39;s Web Service Outputs to AzureMLWebServiceFile objects specifying the output Blob locations. This information will be passed in the WebServiceOutputs property of the Azure ML batch execution request.
     * @return builder
     */
    inline def webServiceOutputs(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.AzureMLWebServiceFileArgs.Builder, com.pulumi.azurenative.datafactory.inputs.AzureMLWebServiceFileArgs]]):
        com.pulumi.azurenative.datafactory.inputs.AzureMLBatchExecutionActivityArgs.Builder =
      builder.webServiceOutputs(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.AzureMLWebServiceFileArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.AzureMLExecutePipelineActivityArgs.Builder)
    /**
     * @param dependsOn Activity depends on condition.
     * @return builder
     */
    inline def dependsOn(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.ActivityDependencyArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.AzureMLExecutePipelineActivityArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.ActivityDependencyArgs.builder
      builder.dependsOn(args.map(_(argsBuilder).build)*)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzureMLExecutePipelineActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param policy Activity policy.
     * @return builder
     */
    inline def policy(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.ActivityPolicyArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzureMLExecutePipelineActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.ActivityPolicyArgs.builder
      builder.policy(args(argsBuilder).build)

    /**
     * @param userProperties Activity user properties.
     * @return builder
     */
    inline def userProperties(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.UserPropertyArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.AzureMLExecutePipelineActivityArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.UserPropertyArgs.builder
      builder.userProperties(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.AzureMLLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzureMLLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.AzureMLLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.AzureMLServiceLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzureMLServiceLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.AzureMLServiceLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.AzureMLUpdateResourceActivityArgs.Builder)
    /**
     * @param dependsOn Activity depends on condition.
     * @return builder
     */
    inline def dependsOn(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.ActivityDependencyArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.AzureMLUpdateResourceActivityArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.ActivityDependencyArgs.builder
      builder.dependsOn(args.map(_(argsBuilder).build)*)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzureMLUpdateResourceActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param policy Activity policy.
     * @return builder
     */
    inline def policy(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.ActivityPolicyArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzureMLUpdateResourceActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.ActivityPolicyArgs.builder
      builder.policy(args(argsBuilder).build)

    /**
     * @param trainedModelLinkedServiceName Name of Azure Storage linked service holding the .ilearner file that will be uploaded by the update operation.
     * @return builder
     */
    inline def trainedModelLinkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzureMLUpdateResourceActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.trainedModelLinkedServiceName(args(argsBuilder).build)

    /**
     * @param userProperties Activity user properties.
     * @return builder
     */
    inline def userProperties(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.UserPropertyArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.AzureMLUpdateResourceActivityArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.UserPropertyArgs.builder
      builder.userProperties(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.AzureMLWebServiceFileArgs.Builder)
    /**
     * @param linkedServiceName Reference to an Azure Storage LinkedService, where Azure ML WebService Input/Output file located.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzureMLWebServiceFileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.AzureMariaDBLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzureMariaDBLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.AzureMariaDBLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

    /**
     * @param pwd The Azure key vault secret reference of password in connection string.
     * @return builder
     */
    inline def pwd(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.AzureKeyVaultSecretReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzureMariaDBLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.AzureKeyVaultSecretReferenceArgs.builder
      builder.pwd(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.AzureMariaDBTableDatasetArgs.Builder)
    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzureMariaDBTableDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzureMariaDBTableDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.AzureMariaDBTableDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.AzureMySqlLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzureMySqlLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.AzureMySqlLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

    /**
     * @param password The Azure key vault secret reference of password in connection string.
     * @return builder
     */
    inline def password(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.AzureKeyVaultSecretReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzureMySqlLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.AzureKeyVaultSecretReferenceArgs.builder
      builder.password(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.AzureMySqlTableDatasetArgs.Builder)
    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzureMySqlTableDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzureMySqlTableDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.AzureMySqlTableDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.AzurePostgreSqlLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzurePostgreSqlLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param credential The credential reference containing authentication information.
     * @return builder
     */
    inline def credential(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.CredentialReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzurePostgreSqlLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.CredentialReferenceArgs.builder
      builder.credential(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.AzurePostgreSqlLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

    /**
     * @param password The Azure key vault secret reference of password in connection string.
     * @return builder
     */
    inline def password(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.AzureKeyVaultSecretReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzurePostgreSqlLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.AzureKeyVaultSecretReferenceArgs.builder
      builder.password(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.AzurePostgreSqlSinkArgs.Builder)
    /**
     * @param upsertSettings Azure Database for PostgreSQL upsert option settings
     * @return builder
     */
    inline def upsertSettings(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.AzurePostgreSqlSinkUpsertSettingsArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzurePostgreSqlSinkArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.AzurePostgreSqlSinkUpsertSettingsArgs.builder
      builder.upsertSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.AzurePostgreSqlTableDatasetArgs.Builder)
    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzurePostgreSqlTableDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzurePostgreSqlTableDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.AzurePostgreSqlTableDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.AzureSearchIndexDatasetArgs.Builder)
    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzureSearchIndexDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzureSearchIndexDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.AzureSearchIndexDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.AzureSearchLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzureSearchLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.AzureSearchLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.AzureSqlDWLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzureSqlDWLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param credential The credential reference containing authentication information.
     * @return builder
     */
    inline def credential(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.CredentialReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzureSqlDWLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.CredentialReferenceArgs.builder
      builder.credential(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.AzureSqlDWLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

    /**
     * @param password The Azure key vault secret reference of password in connection string.
     * @return builder
     */
    inline def password(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.AzureKeyVaultSecretReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzureSqlDWLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.AzureKeyVaultSecretReferenceArgs.builder
      builder.password(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.AzureSqlDWTableDatasetArgs.Builder)
    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzureSqlDWTableDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzureSqlDWTableDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.AzureSqlDWTableDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.AzureSqlDatabaseLinkedServiceArgs.Builder)
    /**
     * @param alwaysEncryptedSettings Sql always encrypted properties.
     * @return builder
     */
    inline def alwaysEncryptedSettings(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.SqlAlwaysEncryptedPropertiesArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzureSqlDatabaseLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.SqlAlwaysEncryptedPropertiesArgs.builder
      builder.alwaysEncryptedSettings(args(argsBuilder).build)

    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzureSqlDatabaseLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param credential The credential reference containing authentication information.
     * @return builder
     */
    inline def credential(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.CredentialReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzureSqlDatabaseLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.CredentialReferenceArgs.builder
      builder.credential(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.AzureSqlDatabaseLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

    /**
     * @param password The Azure key vault secret reference of password in connection string.
     * @return builder
     */
    inline def password(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.AzureKeyVaultSecretReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzureSqlDatabaseLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.AzureKeyVaultSecretReferenceArgs.builder
      builder.password(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.AzureSqlMILinkedServiceArgs.Builder)
    /**
     * @param alwaysEncryptedSettings Sql always encrypted properties.
     * @return builder
     */
    inline def alwaysEncryptedSettings(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.SqlAlwaysEncryptedPropertiesArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzureSqlMILinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.SqlAlwaysEncryptedPropertiesArgs.builder
      builder.alwaysEncryptedSettings(args(argsBuilder).build)

    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzureSqlMILinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param credential The credential reference containing authentication information.
     * @return builder
     */
    inline def credential(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.CredentialReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzureSqlMILinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.CredentialReferenceArgs.builder
      builder.credential(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.AzureSqlMILinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

    /**
     * @param password The Azure key vault secret reference of password in connection string.
     * @return builder
     */
    inline def password(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.AzureKeyVaultSecretReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzureSqlMILinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.AzureKeyVaultSecretReferenceArgs.builder
      builder.password(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.AzureSqlMITableDatasetArgs.Builder)
    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzureSqlMITableDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzureSqlMITableDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.AzureSqlMITableDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.AzureSqlSinkArgs.Builder)
    /**
     * @param upsertSettings SQL upsert settings.
     * @return builder
     */
    inline def upsertSettings(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.SqlUpsertSettingsArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzureSqlSinkArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.SqlUpsertSettingsArgs.builder
      builder.upsertSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.AzureSqlSourceArgs.Builder)
    /**
     * @param partitionSettings The settings that will be leveraged for Sql source partitioning.
     * @return builder
     */
    inline def partitionSettings(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.SqlPartitionSettingsArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzureSqlSourceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.SqlPartitionSettingsArgs.builder
      builder.partitionSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.AzureSqlTableDatasetArgs.Builder)
    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzureSqlTableDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzureSqlTableDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.AzureSqlTableDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.AzureStorageLinkedServiceArgs.Builder)
    /**
     * @param accountKey The Azure key vault secret reference of accountKey in connection string.
     * @return builder
     */
    inline def accountKey(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.AzureKeyVaultSecretReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzureStorageLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.AzureKeyVaultSecretReferenceArgs.builder
      builder.accountKey(args(argsBuilder).build)

    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzureStorageLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.AzureStorageLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

    /**
     * @param sasToken The Azure key vault secret reference of sasToken in sas uri.
     * @return builder
     */
    inline def sasToken(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.AzureKeyVaultSecretReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzureStorageLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.AzureKeyVaultSecretReferenceArgs.builder
      builder.sasToken(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.AzureSynapseArtifactsLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzureSynapseArtifactsLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.AzureSynapseArtifactsLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.AzureTableDatasetArgs.Builder)
    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzureTableDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzureTableDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.AzureTableDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.AzureTableStorageLinkedServiceArgs.Builder)
    /**
     * @param accountKey The Azure key vault secret reference of accountKey in connection string.
     * @return builder
     */
    inline def accountKey(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.AzureKeyVaultSecretReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzureTableStorageLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.AzureKeyVaultSecretReferenceArgs.builder
      builder.accountKey(args(argsBuilder).build)

    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzureTableStorageLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param credential The credential reference containing authentication information.
     * @return builder
     */
    inline def credential(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.CredentialReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzureTableStorageLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.CredentialReferenceArgs.builder
      builder.credential(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.AzureTableStorageLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

    /**
     * @param sasToken The Azure key vault secret reference of sasToken in sas uri.
     * @return builder
     */
    inline def sasToken(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.AzureKeyVaultSecretReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.AzureTableStorageLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.AzureKeyVaultSecretReferenceArgs.builder
      builder.sasToken(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.BinaryDatasetArgs.Builder)
    /**
     * @param compression The data compression method used for the binary dataset.
     * @return builder
     */
    inline def compression(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetCompressionArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.BinaryDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetCompressionArgs.builder
      builder.compression(args(argsBuilder).build)

    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.BinaryDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.BinaryDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.BinaryDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.BinarySourceArgs.Builder)
    /**
     * @param formatSettings Binary format settings.
     * @return builder
     */
    inline def formatSettings(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.BinaryReadSettingsArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.BinarySourceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.BinaryReadSettingsArgs.builder
      builder.formatSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.BlobEventsTriggerArgs.Builder)
    /**
     * @param pipelines Pipelines that need to be started.
     * @return builder
     */
    inline def pipelines(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.TriggerPipelineReferenceArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.BlobEventsTriggerArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.TriggerPipelineReferenceArgs.builder
      builder.pipelines(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.BlobSinkArgs.Builder)
    /**
     * @param metadata Specify the custom metadata to be added to sink data. Type: array of objects (or Expression with resultType array of objects).
     * @return builder
     */
    inline def metadata(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.MetadataItemArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.BlobSinkArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.MetadataItemArgs.builder
      builder.metadata(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.BlobTriggerArgs.Builder)
    /**
     * @param linkedService The Azure Storage linked service reference.
     * @return builder
     */
    inline def linkedService(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.BlobTriggerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedService(args(argsBuilder).build)

    /**
     * @param pipelines Pipelines that need to be started.
     * @return builder
     */
    inline def pipelines(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.TriggerPipelineReferenceArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.BlobTriggerArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.TriggerPipelineReferenceArgs.builder
      builder.pipelines(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.CassandraLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.CassandraLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.CassandraLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.CassandraTableDatasetArgs.Builder)
    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.CassandraTableDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.CassandraTableDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.CassandraTableDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.ChainingTriggerArgs.Builder)
    /**
     * @param dependsOn Upstream Pipelines.
     * @return builder
     */
    inline def dependsOn(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.PipelineReferenceArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.ChainingTriggerArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.PipelineReferenceArgs.builder
      builder.dependsOn(args.map(_(argsBuilder).build)*)

    /**
     * @param pipeline Pipeline for which runs are created when all upstream pipelines complete successfully.
     * @return builder
     */
    inline def pipeline(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.TriggerPipelineReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.ChainingTriggerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.TriggerPipelineReferenceArgs.builder
      builder.pipeline(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.CommonDataServiceForAppsEntityDatasetArgs.Builder)
    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.CommonDataServiceForAppsEntityDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.CommonDataServiceForAppsEntityDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.CommonDataServiceForAppsEntityDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.CommonDataServiceForAppsLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.CommonDataServiceForAppsLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.CommonDataServiceForAppsLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.ConcurLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.ConcurLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.ConcurLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.ConcurObjectDatasetArgs.Builder)
    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.ConcurObjectDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.ConcurObjectDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.ConcurObjectDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.ControlActivityArgs.Builder)
    /**
     * @param dependsOn Activity depends on condition.
     * @return builder
     */
    inline def dependsOn(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.ActivityDependencyArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.ControlActivityArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.ActivityDependencyArgs.builder
      builder.dependsOn(args.map(_(argsBuilder).build)*)

    /**
     * @param userProperties Activity user properties.
     * @return builder
     */
    inline def userProperties(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.UserPropertyArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.ControlActivityArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.UserPropertyArgs.builder
      builder.userProperties(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.CopyActivityArgs.Builder)
    /**
     * @param dependsOn Activity depends on condition.
     * @return builder
     */
    inline def dependsOn(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.ActivityDependencyArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.CopyActivityArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.ActivityDependencyArgs.builder
      builder.dependsOn(args.map(_(argsBuilder).build)*)

    /**
     * @param inputs List of inputs for the activity.
     * @return builder
     */
    inline def inputs(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetReferenceArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.CopyActivityArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetReferenceArgs.builder
      builder.inputs(args.map(_(argsBuilder).build)*)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.CopyActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param logSettings Log settings customer needs provide when enabling log.
     * @return builder
     */
    inline def logSettings(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LogSettingsArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.CopyActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LogSettingsArgs.builder
      builder.logSettings(args(argsBuilder).build)

    /**
     * @param logStorageSettings (Deprecated. Please use LogSettings) Log storage settings customer need to provide when enabling session log.
     * @return builder
     */
    inline def logStorageSettings(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LogStorageSettingsArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.CopyActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LogStorageSettingsArgs.builder
      builder.logStorageSettings(args(argsBuilder).build)

    /**
     * @param outputs List of outputs for the activity.
     * @return builder
     */
    inline def outputs(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetReferenceArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.CopyActivityArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetReferenceArgs.builder
      builder.outputs(args.map(_(argsBuilder).build)*)

    /**
     * @param policy Activity policy.
     * @return builder
     */
    inline def policy(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.ActivityPolicyArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.CopyActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.ActivityPolicyArgs.builder
      builder.policy(args(argsBuilder).build)

    /**
     * @param redirectIncompatibleRowSettings Redirect incompatible row settings when EnableSkipIncompatibleRow is true.
     * @return builder
     */
    inline def redirectIncompatibleRowSettings(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.RedirectIncompatibleRowSettingsArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.CopyActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.RedirectIncompatibleRowSettingsArgs.builder
      builder.redirectIncompatibleRowSettings(args(argsBuilder).build)

    /**
     * @param skipErrorFile Specify the fault tolerance for data consistency.
     * @return builder
     */
    inline def skipErrorFile(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.SkipErrorFileArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.CopyActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.SkipErrorFileArgs.builder
      builder.skipErrorFile(args(argsBuilder).build)

    /**
     * @param stagingSettings Specifies interim staging settings when EnableStaging is true.
     * @return builder
     */
    inline def stagingSettings(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.StagingSettingsArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.CopyActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.StagingSettingsArgs.builder
      builder.stagingSettings(args(argsBuilder).build)

    /**
     * @param userProperties Activity user properties.
     * @return builder
     */
    inline def userProperties(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.UserPropertyArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.CopyActivityArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.UserPropertyArgs.builder
      builder.userProperties(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.CosmosDbLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.CosmosDbLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param credential The credential reference containing authentication information.
     * @return builder
     */
    inline def credential(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.CredentialReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.CosmosDbLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.CredentialReferenceArgs.builder
      builder.credential(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.CosmosDbLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.CosmosDbMongoDbApiCollectionDatasetArgs.Builder)
    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.CosmosDbMongoDbApiCollectionDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.CosmosDbMongoDbApiCollectionDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.CosmosDbMongoDbApiCollectionDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.CosmosDbMongoDbApiLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.CosmosDbMongoDbApiLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.CosmosDbMongoDbApiLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.CosmosDbMongoDbApiSourceArgs.Builder)
    /**
     * @param cursorMethods Cursor methods for Mongodb query.
     * @return builder
     */
    inline def cursorMethods(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.MongoDbCursorMethodsPropertiesArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.CosmosDbMongoDbApiSourceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.MongoDbCursorMethodsPropertiesArgs.builder
      builder.cursorMethods(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.CosmosDbSqlApiCollectionDatasetArgs.Builder)
    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.CosmosDbSqlApiCollectionDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.CosmosDbSqlApiCollectionDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.CosmosDbSqlApiCollectionDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.CouchbaseLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.CouchbaseLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param credString The Azure key vault secret reference of credString in connection string.
     * @return builder
     */
    inline def credString(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.AzureKeyVaultSecretReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.CouchbaseLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.AzureKeyVaultSecretReferenceArgs.builder
      builder.credString(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.CouchbaseLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.CouchbaseTableDatasetArgs.Builder)
    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.CouchbaseTableDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.CouchbaseTableDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.CouchbaseTableDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.CustomActivityArgs.Builder)
    /**
     * @param dependsOn Activity depends on condition.
     * @return builder
     */
    inline def dependsOn(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.ActivityDependencyArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.CustomActivityArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.ActivityDependencyArgs.builder
      builder.dependsOn(args.map(_(argsBuilder).build)*)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.CustomActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param policy Activity policy.
     * @return builder
     */
    inline def policy(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.ActivityPolicyArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.CustomActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.ActivityPolicyArgs.builder
      builder.policy(args(argsBuilder).build)

    /**
     * @param referenceObjects Reference objects
     * @return builder
     */
    inline def referenceObjects(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.CustomActivityReferenceObjectArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.CustomActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.CustomActivityReferenceObjectArgs.builder
      builder.referenceObjects(args(argsBuilder).build)

    /**
     * @param resourceLinkedService Resource linked service reference.
     * @return builder
     */
    inline def resourceLinkedService(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.CustomActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.resourceLinkedService(args(argsBuilder).build)

    /**
     * @param userProperties Activity user properties.
     * @return builder
     */
    inline def userProperties(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.UserPropertyArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.CustomActivityArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.UserPropertyArgs.builder
      builder.userProperties(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.CustomActivityReferenceObjectArgs.Builder)
    /**
     * @param datasets Dataset references.
     * @return builder
     */
    inline def datasets(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetReferenceArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.CustomActivityReferenceObjectArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetReferenceArgs.builder
      builder.datasets(args.map(_(argsBuilder).build)*)

    /**
     * @param linkedServices Linked service references.
     * @return builder
     */
    inline def linkedServices(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.CustomActivityReferenceObjectArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServices(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.CustomDataSourceLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.CustomDataSourceLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.CustomDataSourceLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.CustomDatasetArgs.Builder)
    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.CustomDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.CustomDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.CustomDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.CustomEventsTriggerArgs.Builder)
    /**
     * @param pipelines Pipelines that need to be started.
     * @return builder
     */
    inline def pipelines(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.TriggerPipelineReferenceArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.CustomEventsTriggerArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.TriggerPipelineReferenceArgs.builder
      builder.pipelines(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.DWCopyCommandSettingsArgs.Builder)
    /**
     * @param defaultValues Specifies the default values for each target column in SQL DW. The default values in the property overwrite the DEFAULT constraint set in the DB, and identity column cannot have a default value. Type: array of objects (or Expression with resultType array of objects).
     * @return builder
     */
    inline def defaultValues(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DWCopyCommandDefaultValueArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.DWCopyCommandSettingsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.DWCopyCommandDefaultValueArgs.builder
      builder.defaultValues(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.DataFlowSinkArgs.Builder)
    /**
     * @param dataset Dataset reference.
     * @return builder
     */
    inline def dataset(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.DataFlowSinkArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetReferenceArgs.builder
      builder.dataset(args(argsBuilder).build)

    /**
     * @param flowlet Flowlet Reference
     * @return builder
     */
    inline def flowlet(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DataFlowReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.DataFlowSinkArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DataFlowReferenceArgs.builder
      builder.flowlet(args(argsBuilder).build)

    /**
     * @param linkedService Linked service reference.
     * @return builder
     */
    inline def linkedService(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.DataFlowSinkArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedService(args(argsBuilder).build)

    /**
     * @param rejectedDataLinkedService Rejected data linked service reference.
     * @return builder
     */
    inline def rejectedDataLinkedService(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.DataFlowSinkArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.rejectedDataLinkedService(args(argsBuilder).build)

    /**
     * @param schemaLinkedService Schema linked service reference.
     * @return builder
     */
    inline def schemaLinkedService(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.DataFlowSinkArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.schemaLinkedService(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.DataFlowSourceArgs.Builder)
    /**
     * @param dataset Dataset reference.
     * @return builder
     */
    inline def dataset(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.DataFlowSourceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetReferenceArgs.builder
      builder.dataset(args(argsBuilder).build)

    /**
     * @param flowlet Flowlet Reference
     * @return builder
     */
    inline def flowlet(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DataFlowReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.DataFlowSourceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DataFlowReferenceArgs.builder
      builder.flowlet(args(argsBuilder).build)

    /**
     * @param linkedService Linked service reference.
     * @return builder
     */
    inline def linkedService(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.DataFlowSourceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedService(args(argsBuilder).build)

    /**
     * @param schemaLinkedService Schema linked service reference.
     * @return builder
     */
    inline def schemaLinkedService(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.DataFlowSourceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.schemaLinkedService(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.DataFlowStagingInfoArgs.Builder)
    /**
     * @param linkedService Staging linked service reference.
     * @return builder
     */
    inline def linkedService(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.DataFlowStagingInfoArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedService(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.DataLakeAnalyticsUSQLActivityArgs.Builder)
    /**
     * @param dependsOn Activity depends on condition.
     * @return builder
     */
    inline def dependsOn(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.ActivityDependencyArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.DataLakeAnalyticsUSQLActivityArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.ActivityDependencyArgs.builder
      builder.dependsOn(args.map(_(argsBuilder).build)*)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.DataLakeAnalyticsUSQLActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param policy Activity policy.
     * @return builder
     */
    inline def policy(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.ActivityPolicyArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.DataLakeAnalyticsUSQLActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.ActivityPolicyArgs.builder
      builder.policy(args(argsBuilder).build)

    /**
     * @param scriptLinkedService Script linked service reference.
     * @return builder
     */
    inline def scriptLinkedService(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.DataLakeAnalyticsUSQLActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.scriptLinkedService(args(argsBuilder).build)

    /**
     * @param userProperties Activity user properties.
     * @return builder
     */
    inline def userProperties(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.UserPropertyArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.DataLakeAnalyticsUSQLActivityArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.UserPropertyArgs.builder
      builder.userProperties(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.DataMapperMappingArgs.Builder)
    /**
     * @param attributeMappingInfo This holds the user provided attribute mapping information.
     * @return builder
     */
    inline def attributeMappingInfo(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.MapperAttributeMappingsArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.DataMapperMappingArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.MapperAttributeMappingsArgs.builder
      builder.attributeMappingInfo(args(argsBuilder).build)

    /**
     * @param sourceConnectionReference The connection reference for the source connection.
     * @return builder
     */
    inline def sourceConnectionReference(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.MapperConnectionReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.DataMapperMappingArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.MapperConnectionReferenceArgs.builder
      builder.sourceConnectionReference(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.DatabricksJobActivityArgs.Builder)
    /**
     * @param dependsOn Activity depends on condition.
     * @return builder
     */
    inline def dependsOn(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.ActivityDependencyArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.DatabricksJobActivityArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.ActivityDependencyArgs.builder
      builder.dependsOn(args.map(_(argsBuilder).build)*)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.DatabricksJobActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param policy Activity policy.
     * @return builder
     */
    inline def policy(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.ActivityPolicyArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.DatabricksJobActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.ActivityPolicyArgs.builder
      builder.policy(args(argsBuilder).build)

    /**
     * @param userProperties Activity user properties.
     * @return builder
     */
    inline def userProperties(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.UserPropertyArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.DatabricksJobActivityArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.UserPropertyArgs.builder
      builder.userProperties(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.DatabricksNotebookActivityArgs.Builder)
    /**
     * @param dependsOn Activity depends on condition.
     * @return builder
     */
    inline def dependsOn(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.ActivityDependencyArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.DatabricksNotebookActivityArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.ActivityDependencyArgs.builder
      builder.dependsOn(args.map(_(argsBuilder).build)*)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.DatabricksNotebookActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param policy Activity policy.
     * @return builder
     */
    inline def policy(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.ActivityPolicyArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.DatabricksNotebookActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.ActivityPolicyArgs.builder
      builder.policy(args(argsBuilder).build)

    /**
     * @param userProperties Activity user properties.
     * @return builder
     */
    inline def userProperties(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.UserPropertyArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.DatabricksNotebookActivityArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.UserPropertyArgs.builder
      builder.userProperties(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.DatabricksSparkJarActivityArgs.Builder)
    /**
     * @param dependsOn Activity depends on condition.
     * @return builder
     */
    inline def dependsOn(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.ActivityDependencyArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.DatabricksSparkJarActivityArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.ActivityDependencyArgs.builder
      builder.dependsOn(args.map(_(argsBuilder).build)*)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.DatabricksSparkJarActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param policy Activity policy.
     * @return builder
     */
    inline def policy(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.ActivityPolicyArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.DatabricksSparkJarActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.ActivityPolicyArgs.builder
      builder.policy(args(argsBuilder).build)

    /**
     * @param userProperties Activity user properties.
     * @return builder
     */
    inline def userProperties(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.UserPropertyArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.DatabricksSparkJarActivityArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.UserPropertyArgs.builder
      builder.userProperties(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.DatabricksSparkPythonActivityArgs.Builder)
    /**
     * @param dependsOn Activity depends on condition.
     * @return builder
     */
    inline def dependsOn(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.ActivityDependencyArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.DatabricksSparkPythonActivityArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.ActivityDependencyArgs.builder
      builder.dependsOn(args.map(_(argsBuilder).build)*)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.DatabricksSparkPythonActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param policy Activity policy.
     * @return builder
     */
    inline def policy(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.ActivityPolicyArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.DatabricksSparkPythonActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.ActivityPolicyArgs.builder
      builder.policy(args(argsBuilder).build)

    /**
     * @param userProperties Activity user properties.
     * @return builder
     */
    inline def userProperties(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.UserPropertyArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.DatabricksSparkPythonActivityArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.UserPropertyArgs.builder
      builder.userProperties(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.DataworldLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.DataworldLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.DataworldLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.Db2LinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.Db2LinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.Db2LinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.Db2TableDatasetArgs.Builder)
    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.Db2TableDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.Db2TableDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.Db2TableDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.DeleteActivityArgs.Builder)
    /**
     * @param dataset Delete activity dataset reference.
     * @return builder
     */
    inline def dataset(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.DeleteActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetReferenceArgs.builder
      builder.dataset(args(argsBuilder).build)

    /**
     * @param dependsOn Activity depends on condition.
     * @return builder
     */
    inline def dependsOn(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.ActivityDependencyArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.DeleteActivityArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.ActivityDependencyArgs.builder
      builder.dependsOn(args.map(_(argsBuilder).build)*)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.DeleteActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param logStorageSettings Log storage settings customer need to provide when enableLogging is true.
     * @return builder
     */
    inline def logStorageSettings(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LogStorageSettingsArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.DeleteActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LogStorageSettingsArgs.builder
      builder.logStorageSettings(args(argsBuilder).build)

    /**
     * @param policy Activity policy.
     * @return builder
     */
    inline def policy(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.ActivityPolicyArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.DeleteActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.ActivityPolicyArgs.builder
      builder.policy(args(argsBuilder).build)

    /**
     * @param userProperties Activity user properties.
     * @return builder
     */
    inline def userProperties(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.UserPropertyArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.DeleteActivityArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.UserPropertyArgs.builder
      builder.userProperties(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.DelimitedTextDatasetArgs.Builder)
    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.DelimitedTextDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.DelimitedTextDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.DelimitedTextDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.DelimitedTextSinkArgs.Builder)
    /**
     * @param formatSettings DelimitedText format settings.
     * @return builder
     */
    inline def formatSettings(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DelimitedTextWriteSettingsArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.DelimitedTextSinkArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DelimitedTextWriteSettingsArgs.builder
      builder.formatSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.DelimitedTextSourceArgs.Builder)
    /**
     * @param formatSettings DelimitedText format settings.
     * @return builder
     */
    inline def formatSettings(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DelimitedTextReadSettingsArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.DelimitedTextSourceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DelimitedTextReadSettingsArgs.builder
      builder.formatSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.DocumentDbCollectionDatasetArgs.Builder)
    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.DocumentDbCollectionDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.DocumentDbCollectionDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.DocumentDbCollectionDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.DrillLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.DrillLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.DrillLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

    /**
     * @param pwd The Azure key vault secret reference of password in connection string.
     * @return builder
     */
    inline def pwd(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.AzureKeyVaultSecretReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.DrillLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.AzureKeyVaultSecretReferenceArgs.builder
      builder.pwd(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.DrillTableDatasetArgs.Builder)
    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.DrillTableDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.DrillTableDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.DrillTableDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.DynamicsAXLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.DynamicsAXLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.DynamicsAXLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.DynamicsAXResourceDatasetArgs.Builder)
    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.DynamicsAXResourceDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.DynamicsAXResourceDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.DynamicsAXResourceDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.DynamicsCrmEntityDatasetArgs.Builder)
    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.DynamicsCrmEntityDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.DynamicsCrmEntityDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.DynamicsCrmEntityDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.DynamicsCrmLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.DynamicsCrmLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param credential The credential reference containing authentication information.
     * @return builder
     */
    inline def credential(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.CredentialReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.DynamicsCrmLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.CredentialReferenceArgs.builder
      builder.credential(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.DynamicsCrmLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.DynamicsEntityDatasetArgs.Builder)
    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.DynamicsEntityDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.DynamicsEntityDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.DynamicsEntityDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.DynamicsLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.DynamicsLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param credential The credential reference containing authentication information.
     * @return builder
     */
    inline def credential(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.CredentialReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.DynamicsLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.CredentialReferenceArgs.builder
      builder.credential(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.DynamicsLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.EloquaLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.EloquaLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.EloquaLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.EloquaObjectDatasetArgs.Builder)
    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.EloquaObjectDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.EloquaObjectDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.EloquaObjectDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.EncryptionConfigurationArgs.Builder)
    /**
     * @param identity User assigned identity to use to authenticate to customer&#39;s key vault. If not provided Managed Service Identity will be used.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.CMKIdentityDefinitionArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.EncryptionConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.CMKIdentityDefinitionArgs.builder
      builder.identity(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.ExcelDatasetArgs.Builder)
    /**
     * @param compression The data compression method used for the json dataset.
     * @return builder
     */
    inline def compression(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetCompressionArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.ExcelDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetCompressionArgs.builder
      builder.compression(args(argsBuilder).build)

    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.ExcelDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.ExcelDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.ExcelDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.ExecuteDataFlowActivityArgs.Builder)
    /**
     * @param compute Compute properties for data flow activity.
     * @return builder
     */
    inline def compute(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.ExecuteDataFlowActivityTypePropertiesComputeArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.ExecuteDataFlowActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.ExecuteDataFlowActivityTypePropertiesComputeArgs.builder
      builder.compute(args(argsBuilder).build)

    /**
     * @param continuationSettings Continuation settings for execute data flow activity.
     * @return builder
     */
    inline def continuationSettings(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.ContinuationSettingsReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.ExecuteDataFlowActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.ContinuationSettingsReferenceArgs.builder
      builder.continuationSettings(args(argsBuilder).build)

    /**
     * @param dataFlow Data flow reference.
     * @return builder
     */
    inline def dataFlow(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DataFlowReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.ExecuteDataFlowActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DataFlowReferenceArgs.builder
      builder.dataFlow(args(argsBuilder).build)

    /**
     * @param dependsOn Activity depends on condition.
     * @return builder
     */
    inline def dependsOn(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.ActivityDependencyArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.ExecuteDataFlowActivityArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.ActivityDependencyArgs.builder
      builder.dependsOn(args.map(_(argsBuilder).build)*)

    /**
     * @param integrationRuntime The integration runtime reference.
     * @return builder
     */
    inline def integrationRuntime(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.ExecuteDataFlowActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.integrationRuntime(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.ExecuteDataFlowActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param policy Activity policy.
     * @return builder
     */
    inline def policy(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.ActivityPolicyArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.ExecuteDataFlowActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.ActivityPolicyArgs.builder
      builder.policy(args(argsBuilder).build)

    /**
     * @param staging Staging info for execute data flow activity.
     * @return builder
     */
    inline def staging(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DataFlowStagingInfoArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.ExecuteDataFlowActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DataFlowStagingInfoArgs.builder
      builder.staging(args(argsBuilder).build)

    /**
     * @param userProperties Activity user properties.
     * @return builder
     */
    inline def userProperties(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.UserPropertyArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.ExecuteDataFlowActivityArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.UserPropertyArgs.builder
      builder.userProperties(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.ExecutePipelineActivityArgs.Builder)
    /**
     * @param dependsOn Activity depends on condition.
     * @return builder
     */
    inline def dependsOn(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.ActivityDependencyArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.ExecutePipelineActivityArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.ActivityDependencyArgs.builder
      builder.dependsOn(args.map(_(argsBuilder).build)*)

    /**
     * @param pipeline Pipeline reference.
     * @return builder
     */
    inline def pipeline(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.PipelineReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.ExecutePipelineActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.PipelineReferenceArgs.builder
      builder.pipeline(args(argsBuilder).build)

    /**
     * @param policy Execute pipeline activity policy.
     * @return builder
     */
    inline def policy(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.ExecutePipelineActivityPolicyArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.ExecutePipelineActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.ExecutePipelineActivityPolicyArgs.builder
      builder.policy(args(argsBuilder).build)

    /**
     * @param userProperties Activity user properties.
     * @return builder
     */
    inline def userProperties(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.UserPropertyArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.ExecutePipelineActivityArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.UserPropertyArgs.builder
      builder.userProperties(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.ExecuteSSISPackageActivityArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.ExecuteSSISPackageActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param dependsOn Activity depends on condition.
     * @return builder
     */
    inline def dependsOn(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.ActivityDependencyArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.ExecuteSSISPackageActivityArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.ActivityDependencyArgs.builder
      builder.dependsOn(args.map(_(argsBuilder).build)*)

    /**
     * @param executionCredential The package execution credential.
     * @return builder
     */
    inline def executionCredential(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.SSISExecutionCredentialArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.ExecuteSSISPackageActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.SSISExecutionCredentialArgs.builder
      builder.executionCredential(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.ExecuteSSISPackageActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param logLocation SSIS package execution log location.
     * @return builder
     */
    inline def logLocation(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.SSISLogLocationArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.ExecuteSSISPackageActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.SSISLogLocationArgs.builder
      builder.logLocation(args(argsBuilder).build)

    /**
     * @param packageLocation SSIS package location.
     * @return builder
     */
    inline def packageLocation(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.SSISPackageLocationArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.ExecuteSSISPackageActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.SSISPackageLocationArgs.builder
      builder.packageLocation(args(argsBuilder).build)

    /**
     * @param packageParameters The package level parameters to execute the SSIS package.
     * @return builder
     */
    inline def packageParameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.SSISExecutionParameterArgs.Builder, com.pulumi.azurenative.datafactory.inputs.SSISExecutionParameterArgs]]):
        com.pulumi.azurenative.datafactory.inputs.ExecuteSSISPackageActivityArgs.Builder =
      builder.packageParameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.SSISExecutionParameterArgs.builder).build)).asJava)

    /**
     * @param policy Activity policy.
     * @return builder
     */
    inline def policy(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.ActivityPolicyArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.ExecuteSSISPackageActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.ActivityPolicyArgs.builder
      builder.policy(args(argsBuilder).build)

    /**
     * @param projectParameters The project level parameters to execute the SSIS package.
     * @return builder
     */
    inline def projectParameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.SSISExecutionParameterArgs.Builder, com.pulumi.azurenative.datafactory.inputs.SSISExecutionParameterArgs]]):
        com.pulumi.azurenative.datafactory.inputs.ExecuteSSISPackageActivityArgs.Builder =
      builder.projectParameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.SSISExecutionParameterArgs.builder).build)).asJava)

    /**
     * @param propertyOverrides The property overrides to execute the SSIS package.
     * @return builder
     */
    inline def propertyOverrides(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.SSISPropertyOverrideArgs.Builder, com.pulumi.azurenative.datafactory.inputs.SSISPropertyOverrideArgs]]):
        com.pulumi.azurenative.datafactory.inputs.ExecuteSSISPackageActivityArgs.Builder =
      builder.propertyOverrides(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.SSISPropertyOverrideArgs.builder).build)).asJava)

    /**
     * @param userProperties Activity user properties.
     * @return builder
     */
    inline def userProperties(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.UserPropertyArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.ExecuteSSISPackageActivityArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.UserPropertyArgs.builder
      builder.userProperties(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.ExecuteWranglingDataflowActivityArgs.Builder)
    /**
     * @param compute Compute properties for data flow activity.
     * @return builder
     */
    inline def compute(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.ExecuteDataFlowActivityTypePropertiesComputeArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.ExecuteWranglingDataflowActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.ExecuteDataFlowActivityTypePropertiesComputeArgs.builder
      builder.compute(args(argsBuilder).build)

    /**
     * @param continuationSettings Continuation settings for execute data flow activity.
     * @return builder
     */
    inline def continuationSettings(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.ContinuationSettingsReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.ExecuteWranglingDataflowActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.ContinuationSettingsReferenceArgs.builder
      builder.continuationSettings(args(argsBuilder).build)

    /**
     * @param dataFlow Data flow reference.
     * @return builder
     */
    inline def dataFlow(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DataFlowReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.ExecuteWranglingDataflowActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DataFlowReferenceArgs.builder
      builder.dataFlow(args(argsBuilder).build)

    /**
     * @param dependsOn Activity depends on condition.
     * @return builder
     */
    inline def dependsOn(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.ActivityDependencyArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.ExecuteWranglingDataflowActivityArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.ActivityDependencyArgs.builder
      builder.dependsOn(args.map(_(argsBuilder).build)*)

    /**
     * @param integrationRuntime The integration runtime reference.
     * @return builder
     */
    inline def integrationRuntime(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.ExecuteWranglingDataflowActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.integrationRuntime(args(argsBuilder).build)

    /**
     * @param policy Activity policy.
     * @return builder
     */
    inline def policy(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.ActivityPolicyArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.ExecuteWranglingDataflowActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.ActivityPolicyArgs.builder
      builder.policy(args(argsBuilder).build)

    /**
     * @param queries List of mapping for Power Query mashup query to sink dataset(s).
     * @return builder
     */
    inline def queries(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.PowerQuerySinkMappingArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.ExecuteWranglingDataflowActivityArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.PowerQuerySinkMappingArgs.builder
      builder.queries(args.map(_(argsBuilder).build)*)

    /**
     * @param sinks (Deprecated. Please use Queries). List of Power Query activity sinks mapped to a queryName.
     * @return builder
     */
    inline def sinks(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.PowerQuerySinkArgs.Builder, com.pulumi.azurenative.datafactory.inputs.PowerQuerySinkArgs]]):
        com.pulumi.azurenative.datafactory.inputs.ExecuteWranglingDataflowActivityArgs.Builder =
      builder.sinks(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.PowerQuerySinkArgs.builder).build)).asJava)

    /**
     * @param staging Staging info for execute data flow activity.
     * @return builder
     */
    inline def staging(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DataFlowStagingInfoArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.ExecuteWranglingDataflowActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DataFlowStagingInfoArgs.builder
      builder.staging(args(argsBuilder).build)

    /**
     * @param userProperties Activity user properties.
     * @return builder
     */
    inline def userProperties(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.UserPropertyArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.ExecuteWranglingDataflowActivityArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.UserPropertyArgs.builder
      builder.userProperties(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.ExecutionActivityArgs.Builder)
    /**
     * @param dependsOn Activity depends on condition.
     * @return builder
     */
    inline def dependsOn(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.ActivityDependencyArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.ExecutionActivityArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.ActivityDependencyArgs.builder
      builder.dependsOn(args.map(_(argsBuilder).build)*)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.ExecutionActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param policy Activity policy.
     * @return builder
     */
    inline def policy(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.ActivityPolicyArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.ExecutionActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.ActivityPolicyArgs.builder
      builder.policy(args(argsBuilder).build)

    /**
     * @param userProperties Activity user properties.
     * @return builder
     */
    inline def userProperties(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.UserPropertyArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.ExecutionActivityArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.UserPropertyArgs.builder
      builder.userProperties(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.ExpressionV2Args.Builder)
    /**
     * @param operands List of nested expressions.
     * @return builder
     */
    inline def operands(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.ExpressionV2Args.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.ExpressionV2Args.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.ExpressionV2Args.builder
      builder.operands(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.FactoryGitHubConfigurationArgs.Builder)
    /**
     * @param clientSecret GitHub bring your own app client secret information.
     * @return builder
     */
    inline def clientSecret(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.GitHubClientSecretArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.FactoryGitHubConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.GitHubClientSecretArgs.builder
      builder.clientSecret(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.FailActivityArgs.Builder)
    /**
     * @param dependsOn Activity depends on condition.
     * @return builder
     */
    inline def dependsOn(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.ActivityDependencyArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.FailActivityArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.ActivityDependencyArgs.builder
      builder.dependsOn(args.map(_(argsBuilder).build)*)

    /**
     * @param userProperties Activity user properties.
     * @return builder
     */
    inline def userProperties(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.UserPropertyArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.FailActivityArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.UserPropertyArgs.builder
      builder.userProperties(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.FileServerLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.FileServerLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.FileServerLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.FileServerWriteSettingsArgs.Builder)
    /**
     * @param metadata Specify the custom metadata to be added to sink data. Type: array of objects (or Expression with resultType array of objects).
     * @return builder
     */
    inline def metadata(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.MetadataItemArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.FileServerWriteSettingsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.MetadataItemArgs.builder
      builder.metadata(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.FileShareDatasetArgs.Builder)
    /**
     * @param compression The data compression method used for the file system.
     * @return builder
     */
    inline def compression(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetCompressionArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.FileShareDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetCompressionArgs.builder
      builder.compression(args(argsBuilder).build)

    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.FileShareDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.FileShareDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.FileShareDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.FilterActivityArgs.Builder)
    /**
     * @param condition Condition to be used for filtering the input.
     * @return builder
     */
    inline def condition(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.ExpressionArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.FilterActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.ExpressionArgs.builder
      builder.condition(args(argsBuilder).build)

    /**
     * @param dependsOn Activity depends on condition.
     * @return builder
     */
    inline def dependsOn(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.ActivityDependencyArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.FilterActivityArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.ActivityDependencyArgs.builder
      builder.dependsOn(args.map(_(argsBuilder).build)*)

    /**
     * @param items Input array on which filter should be applied.
     * @return builder
     */
    inline def items(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.ExpressionArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.FilterActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.ExpressionArgs.builder
      builder.items(args(argsBuilder).build)

    /**
     * @param userProperties Activity user properties.
     * @return builder
     */
    inline def userProperties(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.UserPropertyArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.FilterActivityArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.UserPropertyArgs.builder
      builder.userProperties(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.FlowletArgs.Builder)
    /**
     * @param folder The folder that this data flow is in. If not specified, Data flow will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DataFlowFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.FlowletArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DataFlowFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param sinks List of sinks in Flowlet.
     * @return builder
     */
    inline def sinks(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DataFlowSinkArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.FlowletArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.DataFlowSinkArgs.builder
      builder.sinks(args.map(_(argsBuilder).build)*)

    /**
     * @param sources List of sources in Flowlet.
     * @return builder
     */
    inline def sources(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DataFlowSourceArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.FlowletArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.DataFlowSourceArgs.builder
      builder.sources(args.map(_(argsBuilder).build)*)

    /**
     * @param transformations List of transformations in Flowlet.
     * @return builder
     */
    inline def transformations(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.TransformationArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.FlowletArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.TransformationArgs.builder
      builder.transformations(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.ForEachActivityArgs.Builder)
    /**
     * @param dependsOn Activity depends on condition.
     * @return builder
     */
    inline def dependsOn(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.ActivityDependencyArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.ForEachActivityArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.ActivityDependencyArgs.builder
      builder.dependsOn(args.map(_(argsBuilder).build)*)

    /**
     * @param items Collection to iterate.
     * @return builder
     */
    inline def items(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.ExpressionArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.ForEachActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.ExpressionArgs.builder
      builder.items(args(argsBuilder).build)

    /**
     * @param userProperties Activity user properties.
     * @return builder
     */
    inline def userProperties(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.UserPropertyArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.ForEachActivityArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.UserPropertyArgs.builder
      builder.userProperties(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.FtpServerLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.FtpServerLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.FtpServerLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.GetFactoryGitHubAccessTokenArgs.Builder)
    /**
     * @param gitHubClientSecret GitHub bring your own app client secret information.
     * @return builder
     */
    inline def gitHubClientSecret(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.GitHubClientSecretArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.GetFactoryGitHubAccessTokenArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.GitHubClientSecretArgs.builder
      builder.gitHubClientSecret(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.GetFactoryGitHubAccessTokenPlainArgs.Builder)
    /**
     * @param gitHubClientSecret GitHub bring your own app client secret information.
     * @return builder
     */
    inline def gitHubClientSecret(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.GitHubClientSecret.Builder]):
        com.pulumi.azurenative.datafactory.inputs.GetFactoryGitHubAccessTokenPlainArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.GitHubClientSecret.builder
      builder.gitHubClientSecret(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.GetMetadataActivityArgs.Builder)
    /**
     * @param dataset GetMetadata activity dataset reference.
     * @return builder
     */
    inline def dataset(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.GetMetadataActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetReferenceArgs.builder
      builder.dataset(args(argsBuilder).build)

    /**
     * @param dependsOn Activity depends on condition.
     * @return builder
     */
    inline def dependsOn(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.ActivityDependencyArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.GetMetadataActivityArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.ActivityDependencyArgs.builder
      builder.dependsOn(args.map(_(argsBuilder).build)*)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.GetMetadataActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param policy Activity policy.
     * @return builder
     */
    inline def policy(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.ActivityPolicyArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.GetMetadataActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.ActivityPolicyArgs.builder
      builder.policy(args(argsBuilder).build)

    /**
     * @param userProperties Activity user properties.
     * @return builder
     */
    inline def userProperties(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.UserPropertyArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.GetMetadataActivityArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.UserPropertyArgs.builder
      builder.userProperties(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.GoogleAdWordsLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.GoogleAdWordsLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.GoogleAdWordsLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.GoogleAdWordsObjectDatasetArgs.Builder)
    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.GoogleAdWordsObjectDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.GoogleAdWordsObjectDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.GoogleAdWordsObjectDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.GoogleBigQueryLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.GoogleBigQueryLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.GoogleBigQueryLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.GoogleBigQueryObjectDatasetArgs.Builder)
    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.GoogleBigQueryObjectDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.GoogleBigQueryObjectDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.GoogleBigQueryObjectDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.GoogleBigQueryV2LinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.GoogleBigQueryV2LinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.GoogleBigQueryV2LinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.GoogleBigQueryV2ObjectDatasetArgs.Builder)
    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.GoogleBigQueryV2ObjectDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.GoogleBigQueryV2ObjectDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.GoogleBigQueryV2ObjectDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.GoogleCloudStorageLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.GoogleCloudStorageLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.GoogleCloudStorageLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.GoogleSheetsLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.GoogleSheetsLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.GoogleSheetsLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.GreenplumLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.GreenplumLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.GreenplumLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

    /**
     * @param pwd The Azure key vault secret reference of password in connection string.
     * @return builder
     */
    inline def pwd(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.AzureKeyVaultSecretReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.GreenplumLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.AzureKeyVaultSecretReferenceArgs.builder
      builder.pwd(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.GreenplumTableDatasetArgs.Builder)
    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.GreenplumTableDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.GreenplumTableDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.GreenplumTableDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.HBaseLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.HBaseLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.HBaseLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.HBaseObjectDatasetArgs.Builder)
    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.HBaseObjectDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.HBaseObjectDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.HBaseObjectDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.HDInsightHiveActivityArgs.Builder)
    /**
     * @param dependsOn Activity depends on condition.
     * @return builder
     */
    inline def dependsOn(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.ActivityDependencyArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.HDInsightHiveActivityArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.ActivityDependencyArgs.builder
      builder.dependsOn(args.map(_(argsBuilder).build)*)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.HDInsightHiveActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param policy Activity policy.
     * @return builder
     */
    inline def policy(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.ActivityPolicyArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.HDInsightHiveActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.ActivityPolicyArgs.builder
      builder.policy(args(argsBuilder).build)

    /**
     * @param scriptLinkedService Script linked service reference.
     * @return builder
     */
    inline def scriptLinkedService(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.HDInsightHiveActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.scriptLinkedService(args(argsBuilder).build)

    /**
     * @param storageLinkedServices Storage linked service references.
     * @return builder
     */
    inline def storageLinkedServices(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.HDInsightHiveActivityArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.storageLinkedServices(args.map(_(argsBuilder).build)*)

    /**
     * @param userProperties Activity user properties.
     * @return builder
     */
    inline def userProperties(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.UserPropertyArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.HDInsightHiveActivityArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.UserPropertyArgs.builder
      builder.userProperties(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.HDInsightLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.HDInsightLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param credential The credential reference containing MI authentication information for the HDInsight cluster.
     * @return builder
     */
    inline def credential(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.CredentialReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.HDInsightLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.CredentialReferenceArgs.builder
      builder.credential(args(argsBuilder).build)

    /**
     * @param hcatalogLinkedServiceName A reference to the Azure SQL linked service that points to the HCatalog database.
     * @return builder
     */
    inline def hcatalogLinkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.HDInsightLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.hcatalogLinkedServiceName(args(argsBuilder).build)

    /**
     * @param linkedServiceName The Azure Storage linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.HDInsightLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.HDInsightLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.HDInsightMapReduceActivityArgs.Builder)
    /**
     * @param dependsOn Activity depends on condition.
     * @return builder
     */
    inline def dependsOn(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.ActivityDependencyArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.HDInsightMapReduceActivityArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.ActivityDependencyArgs.builder
      builder.dependsOn(args.map(_(argsBuilder).build)*)

    /**
     * @param jarLinkedService Jar linked service reference.
     * @return builder
     */
    inline def jarLinkedService(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.HDInsightMapReduceActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.jarLinkedService(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.HDInsightMapReduceActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param policy Activity policy.
     * @return builder
     */
    inline def policy(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.ActivityPolicyArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.HDInsightMapReduceActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.ActivityPolicyArgs.builder
      builder.policy(args(argsBuilder).build)

    /**
     * @param storageLinkedServices Storage linked service references.
     * @return builder
     */
    inline def storageLinkedServices(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.HDInsightMapReduceActivityArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.storageLinkedServices(args.map(_(argsBuilder).build)*)

    /**
     * @param userProperties Activity user properties.
     * @return builder
     */
    inline def userProperties(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.UserPropertyArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.HDInsightMapReduceActivityArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.UserPropertyArgs.builder
      builder.userProperties(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.HDInsightOnDemandLinkedServiceArgs.Builder)
    /**
     * @param additionalLinkedServiceNames Specifies additional storage accounts for the HDInsight linked service so that the Data Factory service can register them on your behalf.
     * @return builder
     */
    inline def additionalLinkedServiceNames(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.HDInsightOnDemandLinkedServiceArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.additionalLinkedServiceNames(args.map(_(argsBuilder).build)*)

    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.HDInsightOnDemandLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param credential The credential reference containing authentication information.
     * @return builder
     */
    inline def credential(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.CredentialReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.HDInsightOnDemandLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.CredentialReferenceArgs.builder
      builder.credential(args(argsBuilder).build)

    /**
     * @param hcatalogLinkedServiceName The name of Azure SQL linked service that point to the HCatalog database. The on-demand HDInsight cluster is created by using the Azure SQL database as the metastore.
     * @return builder
     */
    inline def hcatalogLinkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.HDInsightOnDemandLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.hcatalogLinkedServiceName(args(argsBuilder).build)

    /**
     * @param linkedServiceName Azure Storage linked service to be used by the on-demand cluster for storing and processing data.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.HDInsightOnDemandLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.HDInsightOnDemandLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

    /**
     * @param scriptActions Custom script actions to run on HDI ondemand cluster once it&#39;s up. Please refer to https://docs.microsoft.com/en-us/azure/hdinsight/hdinsight-hadoop-customize-cluster-linux?toc=%2Fen-us%2Fazure%2Fhdinsight%2Fr-server%2FTOC.json&amp;bc=%2Fen-us%2Fazure%2Fbread%2Ftoc.json#understanding-script-actions.
     * @return builder
     */
    inline def scriptActions(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.ScriptActionArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.HDInsightOnDemandLinkedServiceArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.ScriptActionArgs.builder
      builder.scriptActions(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.HDInsightPigActivityArgs.Builder)
    /**
     * @param dependsOn Activity depends on condition.
     * @return builder
     */
    inline def dependsOn(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.ActivityDependencyArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.HDInsightPigActivityArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.ActivityDependencyArgs.builder
      builder.dependsOn(args.map(_(argsBuilder).build)*)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.HDInsightPigActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param policy Activity policy.
     * @return builder
     */
    inline def policy(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.ActivityPolicyArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.HDInsightPigActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.ActivityPolicyArgs.builder
      builder.policy(args(argsBuilder).build)

    /**
     * @param scriptLinkedService Script linked service reference.
     * @return builder
     */
    inline def scriptLinkedService(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.HDInsightPigActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.scriptLinkedService(args(argsBuilder).build)

    /**
     * @param storageLinkedServices Storage linked service references.
     * @return builder
     */
    inline def storageLinkedServices(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.HDInsightPigActivityArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.storageLinkedServices(args.map(_(argsBuilder).build)*)

    /**
     * @param userProperties Activity user properties.
     * @return builder
     */
    inline def userProperties(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.UserPropertyArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.HDInsightPigActivityArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.UserPropertyArgs.builder
      builder.userProperties(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.HDInsightSparkActivityArgs.Builder)
    /**
     * @param dependsOn Activity depends on condition.
     * @return builder
     */
    inline def dependsOn(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.ActivityDependencyArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.HDInsightSparkActivityArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.ActivityDependencyArgs.builder
      builder.dependsOn(args.map(_(argsBuilder).build)*)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.HDInsightSparkActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param policy Activity policy.
     * @return builder
     */
    inline def policy(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.ActivityPolicyArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.HDInsightSparkActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.ActivityPolicyArgs.builder
      builder.policy(args(argsBuilder).build)

    /**
     * @param sparkJobLinkedService The storage linked service for uploading the entry file and dependencies, and for receiving logs.
     * @return builder
     */
    inline def sparkJobLinkedService(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.HDInsightSparkActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.sparkJobLinkedService(args(argsBuilder).build)

    /**
     * @param userProperties Activity user properties.
     * @return builder
     */
    inline def userProperties(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.UserPropertyArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.HDInsightSparkActivityArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.UserPropertyArgs.builder
      builder.userProperties(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.HDInsightStreamingActivityArgs.Builder)
    /**
     * @param dependsOn Activity depends on condition.
     * @return builder
     */
    inline def dependsOn(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.ActivityDependencyArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.HDInsightStreamingActivityArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.ActivityDependencyArgs.builder
      builder.dependsOn(args.map(_(argsBuilder).build)*)

    /**
     * @param fileLinkedService Linked service reference where the files are located.
     * @return builder
     */
    inline def fileLinkedService(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.HDInsightStreamingActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.fileLinkedService(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.HDInsightStreamingActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param policy Activity policy.
     * @return builder
     */
    inline def policy(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.ActivityPolicyArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.HDInsightStreamingActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.ActivityPolicyArgs.builder
      builder.policy(args(argsBuilder).build)

    /**
     * @param storageLinkedServices Storage linked service references.
     * @return builder
     */
    inline def storageLinkedServices(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.HDInsightStreamingActivityArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.storageLinkedServices(args.map(_(argsBuilder).build)*)

    /**
     * @param userProperties Activity user properties.
     * @return builder
     */
    inline def userProperties(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.UserPropertyArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.HDInsightStreamingActivityArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.UserPropertyArgs.builder
      builder.userProperties(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.HdfsLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.HdfsLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.HdfsLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.HdfsReadSettingsArgs.Builder)
    /**
     * @param distcpSettings Specifies Distcp-related settings.
     * @return builder
     */
    inline def distcpSettings(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DistcpSettingsArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.HdfsReadSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DistcpSettingsArgs.builder
      builder.distcpSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.HdfsSourceArgs.Builder)
    /**
     * @param distcpSettings Specifies Distcp-related settings.
     * @return builder
     */
    inline def distcpSettings(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DistcpSettingsArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.HdfsSourceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DistcpSettingsArgs.builder
      builder.distcpSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.HiveLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.HiveLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.HiveLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.HiveObjectDatasetArgs.Builder)
    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.HiveObjectDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.HiveObjectDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.HiveObjectDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.HttpDatasetArgs.Builder)
    /**
     * @param compression The data compression method used on files.
     * @return builder
     */
    inline def compression(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetCompressionArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.HttpDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetCompressionArgs.builder
      builder.compression(args(argsBuilder).build)

    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.HttpDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.HttpDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.HttpDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.HttpLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.HttpLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.HttpLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.HubspotLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.HubspotLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.HubspotLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.HubspotObjectDatasetArgs.Builder)
    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.HubspotObjectDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.HubspotObjectDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.HubspotObjectDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.IcebergDatasetArgs.Builder)
    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.IcebergDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.IcebergDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.IcebergDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.IcebergSinkArgs.Builder)
    /**
     * @param formatSettings Iceberg format settings.
     * @return builder
     */
    inline def formatSettings(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IcebergWriteSettingsArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.IcebergSinkArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IcebergWriteSettingsArgs.builder
      builder.formatSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.IfConditionActivityArgs.Builder)
    /**
     * @param dependsOn Activity depends on condition.
     * @return builder
     */
    inline def dependsOn(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.ActivityDependencyArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.IfConditionActivityArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.ActivityDependencyArgs.builder
      builder.dependsOn(args.map(_(argsBuilder).build)*)

    /**
     * @param expression An expression that would evaluate to Boolean. This is used to determine the block of activities (ifTrueActivities or ifFalseActivities) that will be executed.
     * @return builder
     */
    inline def expression(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.ExpressionArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.IfConditionActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.ExpressionArgs.builder
      builder.expression(args(argsBuilder).build)

    /**
     * @param userProperties Activity user properties.
     * @return builder
     */
    inline def userProperties(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.UserPropertyArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.IfConditionActivityArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.UserPropertyArgs.builder
      builder.userProperties(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.ImpalaLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.ImpalaLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.ImpalaLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.ImpalaObjectDatasetArgs.Builder)
    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.ImpalaObjectDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.ImpalaObjectDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.ImpalaObjectDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.InformixLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.InformixLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.InformixLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.InformixTableDatasetArgs.Builder)
    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.InformixTableDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.InformixTableDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.InformixTableDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeComputePropertiesArgs.Builder)
    /**
     * @param copyComputeScaleProperties CopyComputeScale properties for managed integration runtime.
     * @return builder
     */
    inline def copyComputeScaleProperties(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.CopyComputeScalePropertiesArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeComputePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.CopyComputeScalePropertiesArgs.builder
      builder.copyComputeScaleProperties(args(argsBuilder).build)

    /**
     * @param dataFlowProperties Data flow properties for managed integration runtime.
     * @return builder
     */
    inline def dataFlowProperties(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeDataFlowPropertiesArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeComputePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeDataFlowPropertiesArgs.builder
      builder.dataFlowProperties(args(argsBuilder).build)

    /**
     * @param pipelineExternalComputeScaleProperties PipelineExternalComputeScale properties for managed integration runtime.
     * @return builder
     */
    inline def pipelineExternalComputeScaleProperties(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.PipelineExternalComputeScalePropertiesArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeComputePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.PipelineExternalComputeScalePropertiesArgs.builder
      builder.pipelineExternalComputeScaleProperties(args(argsBuilder).build)

    /**
     * @param vNetProperties VNet properties for managed integration runtime.
     * @return builder
     */
    inline def vNetProperties(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeVNetPropertiesArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeComputePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeVNetPropertiesArgs.builder
      builder.vNetProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeCustomSetupScriptPropertiesArgs.Builder)
    /**
     * @param sasToken The SAS token of the Azure blob container.
     * @return builder
     */
    inline def sasToken(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.SecureStringArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeCustomSetupScriptPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.SecureStringArgs.builder
      builder.sasToken(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeDataFlowPropertiesArgs.Builder)
    /**
     * @param customProperties Custom properties are used to tune the data flow runtime performance.
     * @return builder
     */
    inline def customProperties(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeDataFlowPropertiesCustomPropertiesItemArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeDataFlowPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeDataFlowPropertiesCustomPropertiesItemArgs.builder
      builder.customProperties(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeDataProxyPropertiesArgs.Builder)
    /**
     * @param connectVia The self-hosted integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.EntityReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeDataProxyPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.EntityReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param stagingLinkedService The staging linked service reference.
     * @return builder
     */
    inline def stagingLinkedService(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.EntityReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeDataProxyPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.EntityReferenceArgs.builder
      builder.stagingLinkedService(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeSsisCatalogInfoArgs.Builder)
    /**
     * @param catalogAdminPassword The password of the administrator user account of the catalog database.
     * @return builder
     */
    inline def catalogAdminPassword(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.SecureStringArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeSsisCatalogInfoArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.SecureStringArgs.builder
      builder.catalogAdminPassword(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeSsisPropertiesArgs.Builder)
    /**
     * @param catalogInfo Catalog information for managed dedicated integration runtime.
     * @return builder
     */
    inline def catalogInfo(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeSsisCatalogInfoArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeSsisPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeSsisCatalogInfoArgs.builder
      builder.catalogInfo(args(argsBuilder).build)

    /**
     * @param credential The credential reference containing authentication information.
     * @return builder
     */
    inline def credential(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.CredentialReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeSsisPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.CredentialReferenceArgs.builder
      builder.credential(args(argsBuilder).build)

    /**
     * @param customSetupScriptProperties Custom setup script properties for a managed dedicated integration runtime.
     * @return builder
     */
    inline def customSetupScriptProperties(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeCustomSetupScriptPropertiesArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeSsisPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeCustomSetupScriptPropertiesArgs.builder
      builder.customSetupScriptProperties(args(argsBuilder).build)

    /**
     * @param dataProxyProperties Data proxy properties for a managed dedicated integration runtime.
     * @return builder
     */
    inline def dataProxyProperties(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeDataProxyPropertiesArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeSsisPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeDataProxyPropertiesArgs.builder
      builder.dataProxyProperties(args(argsBuilder).build)

    /**
     * @param packageStores Package stores for the SSIS Integration Runtime.
     * @return builder
     */
    inline def packageStores(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.PackageStoreArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeSsisPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.PackageStoreArgs.builder
      builder.packageStores(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.JiraLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.JiraLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.JiraLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.JiraObjectDatasetArgs.Builder)
    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.JiraObjectDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.JiraObjectDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.JiraObjectDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.JsonDatasetArgs.Builder)
    /**
     * @param compression The data compression method used for the json dataset.
     * @return builder
     */
    inline def compression(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetCompressionArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.JsonDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetCompressionArgs.builder
      builder.compression(args(argsBuilder).build)

    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.JsonDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.JsonDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.JsonDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.JsonSinkArgs.Builder)
    /**
     * @param formatSettings Json format settings.
     * @return builder
     */
    inline def formatSettings(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.JsonWriteSettingsArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.JsonSinkArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.JsonWriteSettingsArgs.builder
      builder.formatSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.JsonSourceArgs.Builder)
    /**
     * @param formatSettings Json format settings.
     * @return builder
     */
    inline def formatSettings(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.JsonReadSettingsArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.JsonSourceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.JsonReadSettingsArgs.builder
      builder.formatSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.LakeHouseLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.LakeHouseLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param credential The credential reference containing authentication information.
     * @return builder
     */
    inline def credential(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.CredentialReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.LakeHouseLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.CredentialReferenceArgs.builder
      builder.credential(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.LakeHouseLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.LakeHouseTableDatasetArgs.Builder)
    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.LakeHouseTableDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.LakeHouseTableDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.LakeHouseTableDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.LakeHouseWriteSettingsArgs.Builder)
    /**
     * @param metadata Specify the custom metadata to be added to sink data. Type: array of objects (or Expression with resultType array of objects).
     * @return builder
     */
    inline def metadata(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.MetadataItemArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.LakeHouseWriteSettingsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.MetadataItemArgs.builder
      builder.metadata(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.LinkedIntegrationRuntimeKeyAuthorizationArgs.Builder)
    /**
     * @param key The key used for authorization.
     * @return builder
     */
    inline def key(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.SecureStringArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.LinkedIntegrationRuntimeKeyAuthorizationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.SecureStringArgs.builder
      builder.key(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.LinkedIntegrationRuntimeRbacAuthorizationArgs.Builder)
    /**
     * @param credential The credential reference containing authentication information.
     * @return builder
     */
    inline def credential(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.CredentialReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.LinkedIntegrationRuntimeRbacAuthorizationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.CredentialReferenceArgs.builder
      builder.credential(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.LogLocationSettingsArgs.Builder)
    /**
     * @param linkedServiceName Log storage linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.LogLocationSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.LogSettingsArgs.Builder)
    /**
     * @param copyActivityLogSettings Specifies settings for copy activity log.
     * @return builder
     */
    inline def copyActivityLogSettings(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.CopyActivityLogSettingsArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.LogSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.CopyActivityLogSettingsArgs.builder
      builder.copyActivityLogSettings(args(argsBuilder).build)

    /**
     * @param logLocationSettings Log location settings customer needs to provide when enabling log.
     * @return builder
     */
    inline def logLocationSettings(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LogLocationSettingsArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.LogSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LogLocationSettingsArgs.builder
      builder.logLocationSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.LogStorageSettingsArgs.Builder)
    /**
     * @param linkedServiceName Log storage linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.LogStorageSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.LookupActivityArgs.Builder)
    /**
     * @param dataset Lookup activity dataset reference.
     * @return builder
     */
    inline def dataset(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.LookupActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetReferenceArgs.builder
      builder.dataset(args(argsBuilder).build)

    /**
     * @param dependsOn Activity depends on condition.
     * @return builder
     */
    inline def dependsOn(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.ActivityDependencyArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.LookupActivityArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.ActivityDependencyArgs.builder
      builder.dependsOn(args.map(_(argsBuilder).build)*)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.LookupActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param policy Activity policy.
     * @return builder
     */
    inline def policy(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.ActivityPolicyArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.LookupActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.ActivityPolicyArgs.builder
      builder.policy(args(argsBuilder).build)

    /**
     * @param userProperties Activity user properties.
     * @return builder
     */
    inline def userProperties(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.UserPropertyArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.LookupActivityArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.UserPropertyArgs.builder
      builder.userProperties(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.MagentoLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.MagentoLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.MagentoLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.MagentoObjectDatasetArgs.Builder)
    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.MagentoObjectDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.MagentoObjectDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.MagentoObjectDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.ManagedIntegrationRuntimeArgs.Builder)
    /**
     * @param computeProperties The compute resource for managed integration runtime.
     * @return builder
     */
    inline def computeProperties(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeComputePropertiesArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.ManagedIntegrationRuntimeArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeComputePropertiesArgs.builder
      builder.computeProperties(args(argsBuilder).build)

    /**
     * @param customerVirtualNetwork The name of virtual network to which Azure-SSIS integration runtime will join
     * @return builder
     */
    inline def customerVirtualNetwork(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeCustomerVirtualNetworkArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.ManagedIntegrationRuntimeArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeCustomerVirtualNetworkArgs.builder
      builder.customerVirtualNetwork(args(argsBuilder).build)

    /**
     * @param managedVirtualNetwork Managed Virtual Network reference.
     * @return builder
     */
    inline def managedVirtualNetwork(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.ManagedVirtualNetworkReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.ManagedIntegrationRuntimeArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.ManagedVirtualNetworkReferenceArgs.builder
      builder.managedVirtualNetwork(args(argsBuilder).build)

    /**
     * @param ssisProperties SSIS properties for managed integration runtime.
     * @return builder
     */
    inline def ssisProperties(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeSsisPropertiesArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.ManagedIntegrationRuntimeArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeSsisPropertiesArgs.builder
      builder.ssisProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.MapperAttributeMappingArgs.Builder)
    /**
     * @param attributeReference Reference of the source column used in the mapping. It is used for &#39;Direct&#39; mapping type only.
     * @return builder
     */
    inline def attributeReference(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.MapperAttributeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.MapperAttributeMappingArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.MapperAttributeReferenceArgs.builder
      builder.attributeReference(args(argsBuilder).build)

    /**
     * @param attributeReferences List of references for source columns. It is used for &#39;Derived&#39; and &#39;Aggregate&#39; type mappings only.
     * @return builder
     */
    inline def attributeReferences(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.MapperAttributeReferenceArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.MapperAttributeMappingArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.MapperAttributeReferenceArgs.builder
      builder.attributeReferences(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.MapperAttributeMappingsArgs.Builder)
    /**
     * @param attributeMappings List of attribute mappings.
     * @return builder
     */
    inline def attributeMappings(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.MapperAttributeMappingArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.MapperAttributeMappingsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.MapperAttributeMappingArgs.builder
      builder.attributeMappings(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.MapperAttributeReferenceArgs.Builder)
    /**
     * @param entityConnectionReference The connection reference for the connection.
     * @return builder
     */
    inline def entityConnectionReference(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.MapperConnectionReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.MapperAttributeReferenceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.MapperConnectionReferenceArgs.builder
      builder.entityConnectionReference(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.MapperConnectionArgs.Builder)
    /**
     * @param commonDslConnectorProperties List of name/value pairs for connection properties.
     * @return builder
     */
    inline def commonDslConnectorProperties(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.MapperDslConnectorPropertiesArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.MapperConnectionArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.MapperDslConnectorPropertiesArgs.builder
      builder.commonDslConnectorProperties(args.map(_(argsBuilder).build)*)

    /**
     * @param linkedService Linked service reference.
     * @return builder
     */
    inline def linkedService(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.MapperConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedService(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.MapperPolicyArgs.Builder)
    /**
     * @param recurrence Defines the frequency and interval for running the CDC for batch mode.
     * @return builder
     */
    inline def recurrence(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.MapperPolicyRecurrenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.MapperPolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.MapperPolicyRecurrenceArgs.builder
      builder.recurrence(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.MapperSourceConnectionsInfoArgs.Builder)
    /**
     * @param connection Source connection details.
     * @return builder
     */
    inline def connection(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.MapperConnectionArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.MapperSourceConnectionsInfoArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.MapperConnectionArgs.builder
      builder.connection(args(argsBuilder).build)

    /**
     * @param sourceEntities List of source tables for a source connection.
     * @return builder
     */
    inline def sourceEntities(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.MapperTableArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.MapperSourceConnectionsInfoArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.MapperTableArgs.builder
      builder.sourceEntities(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.MapperTableArgs.Builder)
    /**
     * @param dslConnectorProperties List of name/value pairs for connection properties.
     * @return builder
     */
    inline def dslConnectorProperties(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.MapperDslConnectorPropertiesArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.MapperTableArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.MapperDslConnectorPropertiesArgs.builder
      builder.dslConnectorProperties(args.map(_(argsBuilder).build)*)

    /**
     * @param schema List of columns for the source table.
     * @return builder
     */
    inline def schema(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.MapperTableSchemaArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.MapperTableArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.MapperTableSchemaArgs.builder
      builder.schema(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.MapperTargetConnectionsInfoArgs.Builder)
    /**
     * @param connection Source connection details.
     * @return builder
     */
    inline def connection(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.MapperConnectionArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.MapperTargetConnectionsInfoArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.MapperConnectionArgs.builder
      builder.connection(args(argsBuilder).build)

    /**
     * @param dataMapperMappings List of table mappings.
     * @return builder
     */
    inline def dataMapperMappings(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DataMapperMappingArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.MapperTargetConnectionsInfoArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.DataMapperMappingArgs.builder
      builder.dataMapperMappings(args.map(_(argsBuilder).build)*)

    /**
     * @param targetEntities List of source tables for a target connection.
     * @return builder
     */
    inline def targetEntities(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.MapperTableArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.MapperTargetConnectionsInfoArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.MapperTableArgs.builder
      builder.targetEntities(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.MappingDataFlowArgs.Builder)
    /**
     * @param folder The folder that this data flow is in. If not specified, Data flow will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DataFlowFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.MappingDataFlowArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DataFlowFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param sinks List of sinks in data flow.
     * @return builder
     */
    inline def sinks(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DataFlowSinkArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.MappingDataFlowArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.DataFlowSinkArgs.builder
      builder.sinks(args.map(_(argsBuilder).build)*)

    /**
     * @param sources List of sources in data flow.
     * @return builder
     */
    inline def sources(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DataFlowSourceArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.MappingDataFlowArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.DataFlowSourceArgs.builder
      builder.sources(args.map(_(argsBuilder).build)*)

    /**
     * @param transformations List of transformations in data flow.
     * @return builder
     */
    inline def transformations(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.TransformationArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.MappingDataFlowArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.TransformationArgs.builder
      builder.transformations(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.MariaDBLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.MariaDBLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.MariaDBLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

    /**
     * @param password The Azure key vault secret reference of password in connection string.
     * @return builder
     */
    inline def password(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.AzureKeyVaultSecretReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.MariaDBLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.AzureKeyVaultSecretReferenceArgs.builder
      builder.password(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.MariaDBTableDatasetArgs.Builder)
    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.MariaDBTableDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.MariaDBTableDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.MariaDBTableDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.MarketoLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.MarketoLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.MarketoLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.MarketoObjectDatasetArgs.Builder)
    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.MarketoObjectDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.MarketoObjectDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.MarketoObjectDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.MicrosoftAccessLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.MicrosoftAccessLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.MicrosoftAccessLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.MicrosoftAccessTableDatasetArgs.Builder)
    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.MicrosoftAccessTableDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.MicrosoftAccessTableDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.MicrosoftAccessTableDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.MongoDbAtlasCollectionDatasetArgs.Builder)
    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.MongoDbAtlasCollectionDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.MongoDbAtlasCollectionDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.MongoDbAtlasCollectionDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.MongoDbAtlasLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.MongoDbAtlasLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.MongoDbAtlasLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.MongoDbAtlasSourceArgs.Builder)
    /**
     * @param cursorMethods Cursor methods for Mongodb query
     * @return builder
     */
    inline def cursorMethods(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.MongoDbCursorMethodsPropertiesArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.MongoDbAtlasSourceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.MongoDbCursorMethodsPropertiesArgs.builder
      builder.cursorMethods(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.MongoDbCollectionDatasetArgs.Builder)
    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.MongoDbCollectionDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.MongoDbCollectionDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.MongoDbCollectionDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.MongoDbLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.MongoDbLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.MongoDbLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.MongoDbV2CollectionDatasetArgs.Builder)
    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.MongoDbV2CollectionDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.MongoDbV2CollectionDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.MongoDbV2CollectionDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.MongoDbV2LinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.MongoDbV2LinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.MongoDbV2LinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.MongoDbV2SourceArgs.Builder)
    /**
     * @param cursorMethods Cursor methods for Mongodb query
     * @return builder
     */
    inline def cursorMethods(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.MongoDbCursorMethodsPropertiesArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.MongoDbV2SourceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.MongoDbCursorMethodsPropertiesArgs.builder
      builder.cursorMethods(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.MultiplePipelineTriggerArgs.Builder)
    /**
     * @param pipelines Pipelines that need to be started.
     * @return builder
     */
    inline def pipelines(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.TriggerPipelineReferenceArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.MultiplePipelineTriggerArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.TriggerPipelineReferenceArgs.builder
      builder.pipelines(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.MySqlLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.MySqlLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.MySqlLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

    /**
     * @param password The Azure key vault secret reference of password in connection string.
     * @return builder
     */
    inline def password(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.AzureKeyVaultSecretReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.MySqlLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.AzureKeyVaultSecretReferenceArgs.builder
      builder.password(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.MySqlTableDatasetArgs.Builder)
    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.MySqlTableDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.MySqlTableDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.MySqlTableDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.NetezzaLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.NetezzaLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.NetezzaLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

    /**
     * @param pwd The Azure key vault secret reference of password in connection string.
     * @return builder
     */
    inline def pwd(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.AzureKeyVaultSecretReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.NetezzaLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.AzureKeyVaultSecretReferenceArgs.builder
      builder.pwd(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.NetezzaSourceArgs.Builder)
    /**
     * @param partitionSettings The settings that will be leveraged for Netezza source partitioning.
     * @return builder
     */
    inline def partitionSettings(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.NetezzaPartitionSettingsArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.NetezzaSourceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.NetezzaPartitionSettingsArgs.builder
      builder.partitionSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.NetezzaTableDatasetArgs.Builder)
    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.NetezzaTableDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.NetezzaTableDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.NetezzaTableDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.ODataLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.ODataLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.ODataLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.ODataResourceDatasetArgs.Builder)
    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.ODataResourceDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.ODataResourceDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.ODataResourceDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.OdbcLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.OdbcLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.OdbcLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.OdbcTableDatasetArgs.Builder)
    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.OdbcTableDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.OdbcTableDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.OdbcTableDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.Office365DatasetArgs.Builder)
    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.Office365DatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.Office365DatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.Office365DatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.Office365LinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.Office365LinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.Office365LinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.OracleCloudStorageLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.OracleCloudStorageLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.OracleCloudStorageLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.OracleLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.OracleLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.OracleLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

    /**
     * @param password The Azure key vault secret reference of password in connection string.
     * @return builder
     */
    inline def password(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.AzureKeyVaultSecretReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.OracleLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.AzureKeyVaultSecretReferenceArgs.builder
      builder.password(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.OracleServiceCloudLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.OracleServiceCloudLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.OracleServiceCloudLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.OracleServiceCloudObjectDatasetArgs.Builder)
    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.OracleServiceCloudObjectDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.OracleServiceCloudObjectDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.OracleServiceCloudObjectDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.OracleSourceArgs.Builder)
    /**
     * @param partitionSettings The settings that will be leveraged for Oracle source partitioning.
     * @return builder
     */
    inline def partitionSettings(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.OraclePartitionSettingsArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.OracleSourceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.OraclePartitionSettingsArgs.builder
      builder.partitionSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.OracleTableDatasetArgs.Builder)
    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.OracleTableDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.OracleTableDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.OracleTableDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.OrcDatasetArgs.Builder)
    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.OrcDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.OrcDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.OrcDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.OrcSinkArgs.Builder)
    /**
     * @param formatSettings ORC format settings.
     * @return builder
     */
    inline def formatSettings(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.OrcWriteSettingsArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.OrcSinkArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.OrcWriteSettingsArgs.builder
      builder.formatSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.PackageStoreArgs.Builder)
    /**
     * @param packageStoreLinkedService The package store linked service reference.
     * @return builder
     */
    inline def packageStoreLinkedService(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.EntityReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.PackageStoreArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.EntityReferenceArgs.builder
      builder.packageStoreLinkedService(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.ParquetDatasetArgs.Builder)
    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.ParquetDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.ParquetDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.ParquetDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.ParquetSinkArgs.Builder)
    /**
     * @param formatSettings Parquet format settings.
     * @return builder
     */
    inline def formatSettings(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.ParquetWriteSettingsArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.ParquetSinkArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.ParquetWriteSettingsArgs.builder
      builder.formatSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.ParquetSourceArgs.Builder)
    /**
     * @param formatSettings Parquet format settings.
     * @return builder
     */
    inline def formatSettings(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.ParquetReadSettingsArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.ParquetSourceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.ParquetReadSettingsArgs.builder
      builder.formatSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.PaypalLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.PaypalLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.PaypalLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.PaypalObjectDatasetArgs.Builder)
    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.PaypalObjectDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.PaypalObjectDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.PaypalObjectDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.PhoenixLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.PhoenixLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.PhoenixLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.PhoenixObjectDatasetArgs.Builder)
    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.PhoenixObjectDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.PhoenixObjectDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.PhoenixObjectDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.PipelinePolicyArgs.Builder)
    /**
     * @param elapsedTimeMetric Pipeline ElapsedTime Metric Policy.
     * @return builder
     */
    inline def elapsedTimeMetric(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.PipelineElapsedTimeMetricPolicyArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.PipelinePolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.PipelineElapsedTimeMetricPolicyArgs.builder
      builder.elapsedTimeMetric(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.PostgreSqlLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.PostgreSqlLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.PostgreSqlLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

    /**
     * @param password The Azure key vault secret reference of password in connection string.
     * @return builder
     */
    inline def password(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.AzureKeyVaultSecretReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.PostgreSqlLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.AzureKeyVaultSecretReferenceArgs.builder
      builder.password(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.PostgreSqlTableDatasetArgs.Builder)
    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.PostgreSqlTableDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.PostgreSqlTableDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.PostgreSqlTableDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.PostgreSqlV2LinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.PostgreSqlV2LinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.PostgreSqlV2LinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

    /**
     * @param password The Azure key vault secret reference of password in connection string. Type: string.
     * @return builder
     */
    inline def password(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.AzureKeyVaultSecretReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.PostgreSqlV2LinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.AzureKeyVaultSecretReferenceArgs.builder
      builder.password(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.PostgreSqlV2TableDatasetArgs.Builder)
    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.PostgreSqlV2TableDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.PostgreSqlV2TableDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.PostgreSqlV2TableDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.PowerQuerySinkArgs.Builder)
    /**
     * @param dataset Dataset reference.
     * @return builder
     */
    inline def dataset(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.PowerQuerySinkArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetReferenceArgs.builder
      builder.dataset(args(argsBuilder).build)

    /**
     * @param flowlet Flowlet Reference
     * @return builder
     */
    inline def flowlet(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DataFlowReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.PowerQuerySinkArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DataFlowReferenceArgs.builder
      builder.flowlet(args(argsBuilder).build)

    /**
     * @param linkedService Linked service reference.
     * @return builder
     */
    inline def linkedService(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.PowerQuerySinkArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedService(args(argsBuilder).build)

    /**
     * @param rejectedDataLinkedService Rejected data linked service reference.
     * @return builder
     */
    inline def rejectedDataLinkedService(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.PowerQuerySinkArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.rejectedDataLinkedService(args(argsBuilder).build)

    /**
     * @param schemaLinkedService Schema linked service reference.
     * @return builder
     */
    inline def schemaLinkedService(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.PowerQuerySinkArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.schemaLinkedService(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.PowerQuerySinkMappingArgs.Builder)
    /**
     * @param dataflowSinks List of sinks mapped to Power Query mashup query.
     * @return builder
     */
    inline def dataflowSinks(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.PowerQuerySinkArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.PowerQuerySinkMappingArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.PowerQuerySinkArgs.builder
      builder.dataflowSinks(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.PowerQuerySourceArgs.Builder)
    /**
     * @param dataset Dataset reference.
     * @return builder
     */
    inline def dataset(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.PowerQuerySourceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetReferenceArgs.builder
      builder.dataset(args(argsBuilder).build)

    /**
     * @param flowlet Flowlet Reference
     * @return builder
     */
    inline def flowlet(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DataFlowReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.PowerQuerySourceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DataFlowReferenceArgs.builder
      builder.flowlet(args(argsBuilder).build)

    /**
     * @param linkedService Linked service reference.
     * @return builder
     */
    inline def linkedService(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.PowerQuerySourceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedService(args(argsBuilder).build)

    /**
     * @param schemaLinkedService Schema linked service reference.
     * @return builder
     */
    inline def schemaLinkedService(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.PowerQuerySourceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.schemaLinkedService(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.PrestoLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.PrestoLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.PrestoLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.PrestoObjectDatasetArgs.Builder)
    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.PrestoObjectDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.PrestoObjectDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.PrestoObjectDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.PrivateLinkConnectionApprovalRequestArgs.Builder)
    /**
     * @param privateEndpoint The resource of private endpoint.
     * @return builder
     */
    inline def privateEndpoint(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.PrivateEndpointArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.PrivateLinkConnectionApprovalRequestArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.PrivateEndpointArgs.builder
      builder.privateEndpoint(args(argsBuilder).build)

    /**
     * @param privateLinkServiceConnectionState The state of a private link connection
     * @return builder
     */
    inline def privateLinkServiceConnectionState(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.PrivateLinkConnectionStateArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.PrivateLinkConnectionApprovalRequestArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.PrivateLinkConnectionStateArgs.builder
      builder.privateLinkServiceConnectionState(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.QuickBooksLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.QuickBooksLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.QuickBooksLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.QuickBooksObjectDatasetArgs.Builder)
    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.QuickBooksObjectDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.QuickBooksObjectDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.QuickBooksObjectDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.QuickbaseLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.QuickbaseLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.QuickbaseLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.RecurrenceScheduleArgs.Builder)
    /**
     * @param monthlyOccurrences The monthly occurrences.
     * @return builder
     */
    inline def monthlyOccurrences(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.RecurrenceScheduleOccurrenceArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.RecurrenceScheduleArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.RecurrenceScheduleOccurrenceArgs.builder
      builder.monthlyOccurrences(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.RedshiftUnloadSettingsArgs.Builder)
    /**
     * @param s3LinkedServiceName The name of the Amazon S3 linked service which will be used for the unload operation when copying from the Amazon Redshift source.
     * @return builder
     */
    inline def s3LinkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.RedshiftUnloadSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.s3LinkedServiceName(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.RelationalTableDatasetArgs.Builder)
    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.RelationalTableDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.RelationalTableDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.RelationalTableDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.ResponsysLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.ResponsysLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.ResponsysLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.ResponsysObjectDatasetArgs.Builder)
    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.ResponsysObjectDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.ResponsysObjectDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.ResponsysObjectDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.RestResourceDatasetArgs.Builder)
    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.RestResourceDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.RestResourceDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.RestResourceDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.RestServiceLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.RestServiceLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param credential The credential reference containing authentication information.
     * @return builder
     */
    inline def credential(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.CredentialReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.RestServiceLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.CredentialReferenceArgs.builder
      builder.credential(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.RestServiceLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.SSISExecutionCredentialArgs.Builder)
    /**
     * @param password Password for windows authentication.
     * @return builder
     */
    inline def password(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.SecureStringArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.SSISExecutionCredentialArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.SecureStringArgs.builder
      builder.password(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.SSISLogLocationArgs.Builder)
    /**
     * @param accessCredential The package execution log access credential.
     * @return builder
     */
    inline def accessCredential(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.SSISAccessCredentialArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.SSISLogLocationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.SSISAccessCredentialArgs.builder
      builder.accessCredential(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.SSISPackageLocationArgs.Builder)
    /**
     * @param accessCredential The package access credential.
     * @return builder
     */
    inline def accessCredential(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.SSISAccessCredentialArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.SSISPackageLocationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.SSISAccessCredentialArgs.builder
      builder.accessCredential(args(argsBuilder).build)

    /**
     * @param childPackages The embedded child package list.
     * @return builder
     */
    inline def childPackages(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.SSISChildPackageArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.SSISPackageLocationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.SSISChildPackageArgs.builder
      builder.childPackages(args.map(_(argsBuilder).build)*)

    /**
     * @param configurationAccessCredential The configuration file access credential.
     * @return builder
     */
    inline def configurationAccessCredential(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.SSISAccessCredentialArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.SSISPackageLocationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.SSISAccessCredentialArgs.builder
      builder.configurationAccessCredential(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.SalesforceLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.SalesforceLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.SalesforceLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.SalesforceMarketingCloudLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.SalesforceMarketingCloudLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.SalesforceMarketingCloudLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.SalesforceMarketingCloudObjectDatasetArgs.Builder)
    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.SalesforceMarketingCloudObjectDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.SalesforceMarketingCloudObjectDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.SalesforceMarketingCloudObjectDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.SalesforceObjectDatasetArgs.Builder)
    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.SalesforceObjectDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.SalesforceObjectDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.SalesforceObjectDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.SalesforceServiceCloudLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.SalesforceServiceCloudLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.SalesforceServiceCloudLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.SalesforceServiceCloudObjectDatasetArgs.Builder)
    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.SalesforceServiceCloudObjectDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.SalesforceServiceCloudObjectDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.SalesforceServiceCloudObjectDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.SalesforceServiceCloudV2LinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.SalesforceServiceCloudV2LinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.SalesforceServiceCloudV2LinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.SalesforceServiceCloudV2ObjectDatasetArgs.Builder)
    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.SalesforceServiceCloudV2ObjectDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.SalesforceServiceCloudV2ObjectDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.SalesforceServiceCloudV2ObjectDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.SalesforceV2LinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.SalesforceV2LinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.SalesforceV2LinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.SalesforceV2ObjectDatasetArgs.Builder)
    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.SalesforceV2ObjectDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.SalesforceV2ObjectDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.SalesforceV2ObjectDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.SapBWLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.SapBWLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.SapBWLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.SapBwCubeDatasetArgs.Builder)
    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.SapBwCubeDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.SapBwCubeDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.SapBwCubeDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.SapCloudForCustomerLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.SapCloudForCustomerLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.SapCloudForCustomerLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.SapCloudForCustomerResourceDatasetArgs.Builder)
    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.SapCloudForCustomerResourceDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.SapCloudForCustomerResourceDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.SapCloudForCustomerResourceDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.SapEccLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.SapEccLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.SapEccLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.SapEccResourceDatasetArgs.Builder)
    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.SapEccResourceDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.SapEccResourceDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.SapEccResourceDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.SapHanaLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.SapHanaLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.SapHanaLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.SapHanaSourceArgs.Builder)
    /**
     * @param partitionSettings The settings that will be leveraged for SAP HANA source partitioning.
     * @return builder
     */
    inline def partitionSettings(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.SapHanaPartitionSettingsArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.SapHanaSourceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.SapHanaPartitionSettingsArgs.builder
      builder.partitionSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.SapHanaTableDatasetArgs.Builder)
    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.SapHanaTableDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.SapHanaTableDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.SapHanaTableDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.SapOdpLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.SapOdpLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.SapOdpLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.SapOdpResourceDatasetArgs.Builder)
    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.SapOdpResourceDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.SapOdpResourceDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.SapOdpResourceDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.SapOpenHubLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.SapOpenHubLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.SapOpenHubLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.SapOpenHubTableDatasetArgs.Builder)
    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.SapOpenHubTableDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.SapOpenHubTableDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.SapOpenHubTableDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.SapTableLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.SapTableLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.SapTableLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.SapTableResourceDatasetArgs.Builder)
    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.SapTableResourceDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.SapTableResourceDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.SapTableResourceDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.SapTableSourceArgs.Builder)
    /**
     * @param partitionSettings The settings that will be leveraged for SAP table source partitioning.
     * @return builder
     */
    inline def partitionSettings(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.SapTablePartitionSettingsArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.SapTableSourceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.SapTablePartitionSettingsArgs.builder
      builder.partitionSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.ScheduleTriggerArgs.Builder)
    /**
     * @param pipelines Pipelines that need to be started.
     * @return builder
     */
    inline def pipelines(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.TriggerPipelineReferenceArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.ScheduleTriggerArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.TriggerPipelineReferenceArgs.builder
      builder.pipelines(args.map(_(argsBuilder).build)*)

    /**
     * @param recurrence Recurrence schedule configuration.
     * @return builder
     */
    inline def recurrence(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.ScheduleTriggerRecurrenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.ScheduleTriggerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.ScheduleTriggerRecurrenceArgs.builder
      builder.recurrence(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.ScheduleTriggerRecurrenceArgs.Builder)
    /**
     * @param schedule The recurrence schedule.
     * @return builder
     */
    inline def schedule(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.RecurrenceScheduleArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.ScheduleTriggerRecurrenceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.RecurrenceScheduleArgs.builder
      builder.schedule(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.ScriptActivityArgs.Builder)
    /**
     * @param dependsOn Activity depends on condition.
     * @return builder
     */
    inline def dependsOn(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.ActivityDependencyArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.ScriptActivityArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.ActivityDependencyArgs.builder
      builder.dependsOn(args.map(_(argsBuilder).build)*)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.ScriptActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param logSettings Log settings of script activity.
     * @return builder
     */
    inline def logSettings(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.ScriptActivityTypePropertiesLogSettingsArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.ScriptActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.ScriptActivityTypePropertiesLogSettingsArgs.builder
      builder.logSettings(args(argsBuilder).build)

    /**
     * @param policy Activity policy.
     * @return builder
     */
    inline def policy(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.ActivityPolicyArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.ScriptActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.ActivityPolicyArgs.builder
      builder.policy(args(argsBuilder).build)

    /**
     * @param scripts Array of script blocks. Type: array.
     * @return builder
     */
    inline def scripts(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.ScriptActivityScriptBlockArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.ScriptActivityArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.ScriptActivityScriptBlockArgs.builder
      builder.scripts(args.map(_(argsBuilder).build)*)

    /**
     * @param userProperties Activity user properties.
     * @return builder
     */
    inline def userProperties(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.UserPropertyArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.ScriptActivityArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.UserPropertyArgs.builder
      builder.userProperties(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.ScriptActivityScriptBlockArgs.Builder)
    /**
     * @param parameters Array of script parameters. Type: array.
     * @return builder
     */
    inline def parameters(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.ScriptActivityParameterArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.ScriptActivityScriptBlockArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.ScriptActivityParameterArgs.builder
      builder.parameters(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.ScriptActivityTypePropertiesLogSettingsArgs.Builder)
    /**
     * @param logLocationSettings Log location settings customer needs to provide when enabling log.
     * @return builder
     */
    inline def logLocationSettings(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LogLocationSettingsArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.ScriptActivityTypePropertiesLogSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LogLocationSettingsArgs.builder
      builder.logLocationSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.ServiceNowLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.ServiceNowLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.ServiceNowLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.ServiceNowObjectDatasetArgs.Builder)
    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.ServiceNowObjectDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.ServiceNowObjectDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.ServiceNowObjectDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.ServiceNowV2LinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.ServiceNowV2LinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.ServiceNowV2LinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.ServiceNowV2ObjectDatasetArgs.Builder)
    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.ServiceNowV2ObjectDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.ServiceNowV2ObjectDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.ServiceNowV2ObjectDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.ServiceNowV2SourceArgs.Builder)
    /**
     * @param expression Expression to filter data from source.
     * @return builder
     */
    inline def expression(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.ExpressionV2Args.Builder]):
        com.pulumi.azurenative.datafactory.inputs.ServiceNowV2SourceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.ExpressionV2Args.builder
      builder.expression(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.ServicePrincipalCredentialArgs.Builder)
    /**
     * @param servicePrincipalKey The key of the service principal used to authenticate.
     * @return builder
     */
    inline def servicePrincipalKey(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.AzureKeyVaultSecretReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.ServicePrincipalCredentialArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.AzureKeyVaultSecretReferenceArgs.builder
      builder.servicePrincipalKey(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.SetVariableActivityArgs.Builder)
    /**
     * @param dependsOn Activity depends on condition.
     * @return builder
     */
    inline def dependsOn(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.ActivityDependencyArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.SetVariableActivityArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.ActivityDependencyArgs.builder
      builder.dependsOn(args.map(_(argsBuilder).build)*)

    /**
     * @param policy Activity policy.
     * @return builder
     */
    inline def policy(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.SecureInputOutputPolicyArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.SetVariableActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.SecureInputOutputPolicyArgs.builder
      builder.policy(args(argsBuilder).build)

    /**
     * @param userProperties Activity user properties.
     * @return builder
     */
    inline def userProperties(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.UserPropertyArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.SetVariableActivityArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.UserPropertyArgs.builder
      builder.userProperties(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.SftpServerLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.SftpServerLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.SftpServerLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.SftpWriteSettingsArgs.Builder)
    /**
     * @param metadata Specify the custom metadata to be added to sink data. Type: array of objects (or Expression with resultType array of objects).
     * @return builder
     */
    inline def metadata(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.MetadataItemArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.SftpWriteSettingsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.MetadataItemArgs.builder
      builder.metadata(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.SharePointOnlineListLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.SharePointOnlineListLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.SharePointOnlineListLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.SharePointOnlineListResourceDatasetArgs.Builder)
    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.SharePointOnlineListResourceDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.SharePointOnlineListResourceDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.SharePointOnlineListResourceDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.ShopifyLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.ShopifyLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.ShopifyLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.ShopifyObjectDatasetArgs.Builder)
    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.ShopifyObjectDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.ShopifyObjectDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.ShopifyObjectDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.SmartsheetLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.SmartsheetLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.SmartsheetLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.SnowflakeDatasetArgs.Builder)
    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.SnowflakeDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.SnowflakeDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.SnowflakeDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.SnowflakeLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.SnowflakeLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.SnowflakeLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

    /**
     * @param password The Azure key vault secret reference of password in connection string.
     * @return builder
     */
    inline def password(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.AzureKeyVaultSecretReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.SnowflakeLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.AzureKeyVaultSecretReferenceArgs.builder
      builder.password(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.SnowflakeSinkArgs.Builder)
    /**
     * @param importSettings Snowflake import settings.
     * @return builder
     */
    inline def importSettings(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.SnowflakeImportCopyCommandArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.SnowflakeSinkArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.SnowflakeImportCopyCommandArgs.builder
      builder.importSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.SnowflakeSourceArgs.Builder)
    /**
     * @param exportSettings Snowflake export settings.
     * @return builder
     */
    inline def exportSettings(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.SnowflakeExportCopyCommandArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.SnowflakeSourceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.SnowflakeExportCopyCommandArgs.builder
      builder.exportSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.SnowflakeV2DatasetArgs.Builder)
    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.SnowflakeV2DatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.SnowflakeV2DatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.SnowflakeV2DatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.SnowflakeV2LinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.SnowflakeV2LinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.SnowflakeV2LinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.SnowflakeV2SinkArgs.Builder)
    /**
     * @param importSettings Snowflake import settings.
     * @return builder
     */
    inline def importSettings(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.SnowflakeImportCopyCommandArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.SnowflakeV2SinkArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.SnowflakeImportCopyCommandArgs.builder
      builder.importSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.SnowflakeV2SourceArgs.Builder)
    /**
     * @param exportSettings Snowflake export settings.
     * @return builder
     */
    inline def exportSettings(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.SnowflakeExportCopyCommandArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.SnowflakeV2SourceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.SnowflakeExportCopyCommandArgs.builder
      builder.exportSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.SparkLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.SparkLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.SparkLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.SparkObjectDatasetArgs.Builder)
    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.SparkObjectDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.SparkObjectDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.SparkObjectDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.SqlAlwaysEncryptedPropertiesArgs.Builder)
    /**
     * @param credential The credential reference containing authentication information.
     * @return builder
     */
    inline def credential(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.CredentialReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.SqlAlwaysEncryptedPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.CredentialReferenceArgs.builder
      builder.credential(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.SqlDWSinkArgs.Builder)
    /**
     * @param copyCommandSettings Specifies Copy Command related settings when allowCopyCommand is true.
     * @return builder
     */
    inline def copyCommandSettings(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DWCopyCommandSettingsArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.SqlDWSinkArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DWCopyCommandSettingsArgs.builder
      builder.copyCommandSettings(args(argsBuilder).build)

    /**
     * @param polyBaseSettings Specifies PolyBase-related settings when allowPolyBase is true.
     * @return builder
     */
    inline def polyBaseSettings(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.PolybaseSettingsArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.SqlDWSinkArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.PolybaseSettingsArgs.builder
      builder.polyBaseSettings(args(argsBuilder).build)

    /**
     * @param upsertSettings SQL DW upsert settings.
     * @return builder
     */
    inline def upsertSettings(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.SqlDWUpsertSettingsArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.SqlDWSinkArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.SqlDWUpsertSettingsArgs.builder
      builder.upsertSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.SqlDWSourceArgs.Builder)
    /**
     * @param partitionSettings The settings that will be leveraged for Sql source partitioning.
     * @return builder
     */
    inline def partitionSettings(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.SqlPartitionSettingsArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.SqlDWSourceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.SqlPartitionSettingsArgs.builder
      builder.partitionSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.SqlMISinkArgs.Builder)
    /**
     * @param upsertSettings SQL upsert settings.
     * @return builder
     */
    inline def upsertSettings(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.SqlUpsertSettingsArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.SqlMISinkArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.SqlUpsertSettingsArgs.builder
      builder.upsertSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.SqlMISourceArgs.Builder)
    /**
     * @param partitionSettings The settings that will be leveraged for Sql source partitioning.
     * @return builder
     */
    inline def partitionSettings(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.SqlPartitionSettingsArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.SqlMISourceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.SqlPartitionSettingsArgs.builder
      builder.partitionSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.SqlServerLinkedServiceArgs.Builder)
    /**
     * @param alwaysEncryptedSettings Sql always encrypted properties.
     * @return builder
     */
    inline def alwaysEncryptedSettings(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.SqlAlwaysEncryptedPropertiesArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.SqlServerLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.SqlAlwaysEncryptedPropertiesArgs.builder
      builder.alwaysEncryptedSettings(args(argsBuilder).build)

    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.SqlServerLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param credential The credential reference containing authentication information.
     * @return builder
     */
    inline def credential(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.CredentialReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.SqlServerLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.CredentialReferenceArgs.builder
      builder.credential(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.SqlServerLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.SqlServerSinkArgs.Builder)
    /**
     * @param upsertSettings SQL upsert settings.
     * @return builder
     */
    inline def upsertSettings(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.SqlUpsertSettingsArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.SqlServerSinkArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.SqlUpsertSettingsArgs.builder
      builder.upsertSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.SqlServerSourceArgs.Builder)
    /**
     * @param partitionSettings The settings that will be leveraged for Sql source partitioning.
     * @return builder
     */
    inline def partitionSettings(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.SqlPartitionSettingsArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.SqlServerSourceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.SqlPartitionSettingsArgs.builder
      builder.partitionSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.SqlServerStoredProcedureActivityArgs.Builder)
    /**
     * @param dependsOn Activity depends on condition.
     * @return builder
     */
    inline def dependsOn(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.ActivityDependencyArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.SqlServerStoredProcedureActivityArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.ActivityDependencyArgs.builder
      builder.dependsOn(args.map(_(argsBuilder).build)*)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.SqlServerStoredProcedureActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param policy Activity policy.
     * @return builder
     */
    inline def policy(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.ActivityPolicyArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.SqlServerStoredProcedureActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.ActivityPolicyArgs.builder
      builder.policy(args(argsBuilder).build)

    /**
     * @param userProperties Activity user properties.
     * @return builder
     */
    inline def userProperties(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.UserPropertyArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.SqlServerStoredProcedureActivityArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.UserPropertyArgs.builder
      builder.userProperties(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.SqlServerTableDatasetArgs.Builder)
    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.SqlServerTableDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.SqlServerTableDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.SqlServerTableDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.SqlSinkArgs.Builder)
    /**
     * @param upsertSettings SQL upsert settings.
     * @return builder
     */
    inline def upsertSettings(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.SqlUpsertSettingsArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.SqlSinkArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.SqlUpsertSettingsArgs.builder
      builder.upsertSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.SqlSourceArgs.Builder)
    /**
     * @param partitionSettings The settings that will be leveraged for Sql source partitioning.
     * @return builder
     */
    inline def partitionSettings(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.SqlPartitionSettingsArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.SqlSourceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.SqlPartitionSettingsArgs.builder
      builder.partitionSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.SquareLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.SquareLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.SquareLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.SquareObjectDatasetArgs.Builder)
    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.SquareObjectDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.SquareObjectDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.SquareObjectDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.StagingSettingsArgs.Builder)
    /**
     * @param linkedServiceName Staging linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.StagingSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.SwitchActivityArgs.Builder)
    /**
     * @param cases List of cases that correspond to expected values of the &#39;on&#39; property. This is an optional property and if not provided, the activity will execute activities provided in defaultActivities.
     * @return builder
     */
    inline def cases(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.SwitchCaseArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.SwitchActivityArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.SwitchCaseArgs.builder
      builder.cases(args.map(_(argsBuilder).build)*)

    /**
     * @param dependsOn Activity depends on condition.
     * @return builder
     */
    inline def dependsOn(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.ActivityDependencyArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.SwitchActivityArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.ActivityDependencyArgs.builder
      builder.dependsOn(args.map(_(argsBuilder).build)*)

    /**
     * @param on An expression that would evaluate to a string or integer. This is used to determine the block of activities in cases that will be executed.
     * @return builder
     */
    inline def on(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.ExpressionArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.SwitchActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.ExpressionArgs.builder
      builder.on(args(argsBuilder).build)

    /**
     * @param userProperties Activity user properties.
     * @return builder
     */
    inline def userProperties(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.UserPropertyArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.SwitchActivityArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.UserPropertyArgs.builder
      builder.userProperties(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.SybaseLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.SybaseLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.SybaseLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.SybaseTableDatasetArgs.Builder)
    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.SybaseTableDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.SybaseTableDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.SybaseTableDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.SynapseNotebookActivityArgs.Builder)
    /**
     * @param dependsOn Activity depends on condition.
     * @return builder
     */
    inline def dependsOn(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.ActivityDependencyArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.SynapseNotebookActivityArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.ActivityDependencyArgs.builder
      builder.dependsOn(args.map(_(argsBuilder).build)*)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.SynapseNotebookActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param notebook Synapse notebook reference.
     * @return builder
     */
    inline def notebook(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.SynapseNotebookReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.SynapseNotebookActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.SynapseNotebookReferenceArgs.builder
      builder.notebook(args(argsBuilder).build)

    /**
     * @param parameters Notebook parameters.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.NotebookParameterArgs.Builder, com.pulumi.azurenative.datafactory.inputs.NotebookParameterArgs]]):
        com.pulumi.azurenative.datafactory.inputs.SynapseNotebookActivityArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.NotebookParameterArgs.builder).build)).asJava)

    /**
     * @param policy Activity policy.
     * @return builder
     */
    inline def policy(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.ActivityPolicyArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.SynapseNotebookActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.ActivityPolicyArgs.builder
      builder.policy(args(argsBuilder).build)

    /**
     * @param sparkPool The name of the big data pool which will be used to execute the notebook.
     * @return builder
     */
    inline def sparkPool(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.BigDataPoolParametrizationReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.SynapseNotebookActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.BigDataPoolParametrizationReferenceArgs.builder
      builder.sparkPool(args(argsBuilder).build)

    /**
     * @param targetSparkConfiguration The spark configuration of the spark job.
     * @return builder
     */
    inline def targetSparkConfiguration(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.SparkConfigurationParametrizationReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.SynapseNotebookActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.SparkConfigurationParametrizationReferenceArgs.builder
      builder.targetSparkConfiguration(args(argsBuilder).build)

    /**
     * @param userProperties Activity user properties.
     * @return builder
     */
    inline def userProperties(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.UserPropertyArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.SynapseNotebookActivityArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.UserPropertyArgs.builder
      builder.userProperties(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.SynapseSparkJobDefinitionActivityArgs.Builder)
    /**
     * @param dependsOn Activity depends on condition.
     * @return builder
     */
    inline def dependsOn(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.ActivityDependencyArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.SynapseSparkJobDefinitionActivityArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.ActivityDependencyArgs.builder
      builder.dependsOn(args.map(_(argsBuilder).build)*)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.SynapseSparkJobDefinitionActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param policy Activity policy.
     * @return builder
     */
    inline def policy(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.ActivityPolicyArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.SynapseSparkJobDefinitionActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.ActivityPolicyArgs.builder
      builder.policy(args(argsBuilder).build)

    /**
     * @param sparkJob Synapse spark job reference.
     * @return builder
     */
    inline def sparkJob(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.SynapseSparkJobReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.SynapseSparkJobDefinitionActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.SynapseSparkJobReferenceArgs.builder
      builder.sparkJob(args(argsBuilder).build)

    /**
     * @param targetBigDataPool The name of the big data pool which will be used to execute the spark batch job, which will override the &#39;targetBigDataPool&#39; of the spark job definition you provide.
     * @return builder
     */
    inline def targetBigDataPool(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.BigDataPoolParametrizationReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.SynapseSparkJobDefinitionActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.BigDataPoolParametrizationReferenceArgs.builder
      builder.targetBigDataPool(args(argsBuilder).build)

    /**
     * @param targetSparkConfiguration The spark configuration of the spark job.
     * @return builder
     */
    inline def targetSparkConfiguration(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.SparkConfigurationParametrizationReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.SynapseSparkJobDefinitionActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.SparkConfigurationParametrizationReferenceArgs.builder
      builder.targetSparkConfiguration(args(argsBuilder).build)

    /**
     * @param userProperties Activity user properties.
     * @return builder
     */
    inline def userProperties(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.UserPropertyArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.SynapseSparkJobDefinitionActivityArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.UserPropertyArgs.builder
      builder.userProperties(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.TeamDeskLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.TeamDeskLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.TeamDeskLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.TeradataLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.TeradataLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.TeradataLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.TeradataSinkArgs.Builder)
    /**
     * @param importSettings Teradata import settings.
     * @return builder
     */
    inline def importSettings(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.TeradataImportCommandArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.TeradataSinkArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.TeradataImportCommandArgs.builder
      builder.importSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.TeradataSourceArgs.Builder)
    /**
     * @param partitionSettings The settings that will be leveraged for teradata source partitioning.
     * @return builder
     */
    inline def partitionSettings(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.TeradataPartitionSettingsArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.TeradataSourceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.TeradataPartitionSettingsArgs.builder
      builder.partitionSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.TeradataTableDatasetArgs.Builder)
    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.TeradataTableDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.TeradataTableDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.TeradataTableDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.TransformationArgs.Builder)
    /**
     * @param dataset Dataset reference.
     * @return builder
     */
    inline def dataset(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.TransformationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetReferenceArgs.builder
      builder.dataset(args(argsBuilder).build)

    /**
     * @param flowlet Flowlet Reference
     * @return builder
     */
    inline def flowlet(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DataFlowReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.TransformationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DataFlowReferenceArgs.builder
      builder.flowlet(args(argsBuilder).build)

    /**
     * @param linkedService Linked service reference.
     * @return builder
     */
    inline def linkedService(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.TransformationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedService(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.TriggerDependencyReferenceArgs.Builder)
    /**
     * @param referenceTrigger Referenced trigger.
     * @return builder
     */
    inline def referenceTrigger(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.TriggerReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.TriggerDependencyReferenceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.TriggerReferenceArgs.builder
      builder.referenceTrigger(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.TriggerPipelineReferenceArgs.Builder)
    /**
     * @param pipelineReference Pipeline reference.
     * @return builder
     */
    inline def pipelineReference(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.PipelineReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.TriggerPipelineReferenceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.PipelineReferenceArgs.builder
      builder.pipelineReference(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.TumblingWindowTriggerArgs.Builder)
    /**
     * @param pipeline Pipeline for which runs are created when an event is fired for trigger window that is ready.
     * @return builder
     */
    inline def pipeline(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.TriggerPipelineReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.TumblingWindowTriggerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.TriggerPipelineReferenceArgs.builder
      builder.pipeline(args(argsBuilder).build)

    /**
     * @param retryPolicy Retry policy that will be applied for failed pipeline runs.
     * @return builder
     */
    inline def retryPolicy(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.RetryPolicyArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.TumblingWindowTriggerArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.RetryPolicyArgs.builder
      builder.retryPolicy(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.TumblingWindowTriggerDependencyReferenceArgs.Builder)
    /**
     * @param referenceTrigger Referenced trigger.
     * @return builder
     */
    inline def referenceTrigger(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.TriggerReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.TumblingWindowTriggerDependencyReferenceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.TriggerReferenceArgs.builder
      builder.referenceTrigger(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.TwilioLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.TwilioLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.TwilioLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.UntilActivityArgs.Builder)
    /**
     * @param dependsOn Activity depends on condition.
     * @return builder
     */
    inline def dependsOn(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.ActivityDependencyArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.UntilActivityArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.ActivityDependencyArgs.builder
      builder.dependsOn(args.map(_(argsBuilder).build)*)

    /**
     * @param expression An expression that would evaluate to Boolean. The loop will continue until this expression evaluates to true
     * @return builder
     */
    inline def expression(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.ExpressionArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.UntilActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.ExpressionArgs.builder
      builder.expression(args(argsBuilder).build)

    /**
     * @param userProperties Activity user properties.
     * @return builder
     */
    inline def userProperties(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.UserPropertyArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.UntilActivityArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.UserPropertyArgs.builder
      builder.userProperties(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.ValidationActivityArgs.Builder)
    /**
     * @param dataset Validation activity dataset reference.
     * @return builder
     */
    inline def dataset(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.ValidationActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetReferenceArgs.builder
      builder.dataset(args(argsBuilder).build)

    /**
     * @param dependsOn Activity depends on condition.
     * @return builder
     */
    inline def dependsOn(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.ActivityDependencyArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.ValidationActivityArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.ActivityDependencyArgs.builder
      builder.dependsOn(args.map(_(argsBuilder).build)*)

    /**
     * @param userProperties Activity user properties.
     * @return builder
     */
    inline def userProperties(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.UserPropertyArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.ValidationActivityArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.UserPropertyArgs.builder
      builder.userProperties(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.VerticaLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.VerticaLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.VerticaLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

    /**
     * @param pwd The Azure key vault secret reference of password in connection string.
     * @return builder
     */
    inline def pwd(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.AzureKeyVaultSecretReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.VerticaLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.AzureKeyVaultSecretReferenceArgs.builder
      builder.pwd(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.VerticaTableDatasetArgs.Builder)
    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.VerticaTableDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.VerticaTableDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.VerticaTableDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.WaitActivityArgs.Builder)
    /**
     * @param dependsOn Activity depends on condition.
     * @return builder
     */
    inline def dependsOn(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.ActivityDependencyArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.WaitActivityArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.ActivityDependencyArgs.builder
      builder.dependsOn(args.map(_(argsBuilder).build)*)

    /**
     * @param userProperties Activity user properties.
     * @return builder
     */
    inline def userProperties(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.UserPropertyArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.WaitActivityArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.UserPropertyArgs.builder
      builder.userProperties(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.WarehouseLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.WarehouseLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param credential The credential reference containing authentication information.
     * @return builder
     */
    inline def credential(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.CredentialReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.WarehouseLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.CredentialReferenceArgs.builder
      builder.credential(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.WarehouseLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.WarehouseSinkArgs.Builder)
    /**
     * @param copyCommandSettings Specifies Copy Command related settings when allowCopyCommand is true.
     * @return builder
     */
    inline def copyCommandSettings(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DWCopyCommandSettingsArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.WarehouseSinkArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DWCopyCommandSettingsArgs.builder
      builder.copyCommandSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.WarehouseSourceArgs.Builder)
    /**
     * @param partitionSettings The settings that will be leveraged for Sql source partitioning.
     * @return builder
     */
    inline def partitionSettings(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.SqlPartitionSettingsArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.WarehouseSourceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.SqlPartitionSettingsArgs.builder
      builder.partitionSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.WarehouseTableDatasetArgs.Builder)
    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.WarehouseTableDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.WarehouseTableDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.WarehouseTableDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.WebActivityArgs.Builder)
    /**
     * @param authentication Authentication method used for calling the endpoint.
     * @return builder
     */
    inline def authentication(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.WebActivityAuthenticationArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.WebActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.WebActivityAuthenticationArgs.builder
      builder.authentication(args(argsBuilder).build)

    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.WebActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param datasets List of datasets passed to web endpoint.
     * @return builder
     */
    inline def datasets(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetReferenceArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.WebActivityArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetReferenceArgs.builder
      builder.datasets(args.map(_(argsBuilder).build)*)

    /**
     * @param dependsOn Activity depends on condition.
     * @return builder
     */
    inline def dependsOn(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.ActivityDependencyArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.WebActivityArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.ActivityDependencyArgs.builder
      builder.dependsOn(args.map(_(argsBuilder).build)*)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.WebActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param linkedServices List of linked services passed to web endpoint.
     * @return builder
     */
    inline def linkedServices(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.WebActivityArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServices(args.map(_(argsBuilder).build)*)

    /**
     * @param policy Activity policy.
     * @return builder
     */
    inline def policy(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.ActivityPolicyArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.WebActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.ActivityPolicyArgs.builder
      builder.policy(args(argsBuilder).build)

    /**
     * @param userProperties Activity user properties.
     * @return builder
     */
    inline def userProperties(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.UserPropertyArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.WebActivityArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.UserPropertyArgs.builder
      builder.userProperties(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.WebActivityAuthenticationArgs.Builder)
    /**
     * @param credential The credential reference containing authentication information.
     * @return builder
     */
    inline def credential(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.CredentialReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.WebActivityAuthenticationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.CredentialReferenceArgs.builder
      builder.credential(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.WebHookActivityArgs.Builder)
    /**
     * @param authentication Authentication method used for calling the endpoint.
     * @return builder
     */
    inline def authentication(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.WebActivityAuthenticationArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.WebHookActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.WebActivityAuthenticationArgs.builder
      builder.authentication(args(argsBuilder).build)

    /**
     * @param dependsOn Activity depends on condition.
     * @return builder
     */
    inline def dependsOn(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.ActivityDependencyArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.WebHookActivityArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.ActivityDependencyArgs.builder
      builder.dependsOn(args.map(_(argsBuilder).build)*)

    /**
     * @param policy Activity policy.
     * @return builder
     */
    inline def policy(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.SecureInputOutputPolicyArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.WebHookActivityArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.SecureInputOutputPolicyArgs.builder
      builder.policy(args(argsBuilder).build)

    /**
     * @param userProperties Activity user properties.
     * @return builder
     */
    inline def userProperties(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.UserPropertyArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.WebHookActivityArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.UserPropertyArgs.builder
      builder.userProperties(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.WebLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.WebLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.WebLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.WebTableDatasetArgs.Builder)
    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.WebTableDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.WebTableDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.WebTableDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.WranglingDataFlowArgs.Builder)
    /**
     * @param folder The folder that this data flow is in. If not specified, Data flow will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DataFlowFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.WranglingDataFlowArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DataFlowFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param sources List of sources in Power Query.
     * @return builder
     */
    inline def sources(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.PowerQuerySourceArgs.Builder]*):
        com.pulumi.azurenative.datafactory.inputs.WranglingDataFlowArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.datafactory.inputs.PowerQuerySourceArgs.builder
      builder.sources(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.XeroLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.XeroLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.XeroLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.XeroObjectDatasetArgs.Builder)
    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.XeroObjectDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.XeroObjectDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.XeroObjectDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.XmlDatasetArgs.Builder)
    /**
     * @param compression The data compression method used for the json dataset.
     * @return builder
     */
    inline def compression(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetCompressionArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.XmlDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetCompressionArgs.builder
      builder.compression(args(argsBuilder).build)

    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.XmlDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.XmlDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.XmlDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.XmlSourceArgs.Builder)
    /**
     * @param formatSettings Xml format settings.
     * @return builder
     */
    inline def formatSettings(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.XmlReadSettingsArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.XmlSourceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.XmlReadSettingsArgs.builder
      builder.formatSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.ZendeskLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.ZendeskLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.ZendeskLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.ZohoLinkedServiceArgs.Builder)
    /**
     * @param connectVia The integration runtime reference.
     * @return builder
     */
    inline def connectVia(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.ZohoLinkedServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.IntegrationRuntimeReferenceArgs.builder
      builder.connectVia(args(argsBuilder).build)

    /**
     * @param parameters Parameters for linked service.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.ZohoLinkedServiceArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)

  extension (builder: com.pulumi.azurenative.datafactory.inputs.ZohoObjectDatasetArgs.Builder)
    /**
     * @param folder The folder that this Dataset is in. If not specified, Dataset will appear at the root level.
     * @return builder
     */
    inline def folder(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.ZohoObjectDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.DatasetFolderArgs.builder
      builder.folder(args(argsBuilder).build)

    /**
     * @param linkedServiceName Linked service reference.
     * @return builder
     */
    inline def linkedServiceName(args: Endofunction[com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.Builder]):
        com.pulumi.azurenative.datafactory.inputs.ZohoObjectDatasetArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.datafactory.inputs.LinkedServiceReferenceArgs.builder
      builder.linkedServiceName(args(argsBuilder).build)

    /**
     * @param parameters Parameters for dataset.
     * @return builder
     */
    inline def parameters(
        entries: Endofunction[MapEntries[com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.Builder, com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs]]):
        com.pulumi.azurenative.datafactory.inputs.ZohoObjectDatasetArgs.Builder =
      builder.parameters(entries(MapEntries.empty(args => args(com.pulumi.azurenative.datafactory.inputs.ParameterSpecificationArgs.builder).build)).asJava)
