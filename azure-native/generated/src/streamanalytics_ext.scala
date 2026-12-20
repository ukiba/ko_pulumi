package org.ukiba.ko_pulumi
package azurenative

object streamanalytics_ext:
  extension (builder: com.pulumi.azurenative.streamanalytics.ClusterArgs.Builder)
    /**
     * @param sku The SKU of the cluster. This determines the size/capacity of the cluster. Required on PUT (CreateOrUpdate) requests.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.streamanalytics.inputs.ClusterSkuArgs.Builder]):
        com.pulumi.azurenative.streamanalytics.ClusterArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.streamanalytics.inputs.ClusterSkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.streamanalytics.PrivateEndpointArgs.Builder)
    /**
     * @param manualPrivateLinkServiceConnections A list of connections to the remote resource. Immutable after it is set.
     * @return builder
     */
    inline def manualPrivateLinkServiceConnections(args: Endofunction[com.pulumi.azurenative.streamanalytics.inputs.PrivateLinkServiceConnectionArgs.Builder]*):
        com.pulumi.azurenative.streamanalytics.PrivateEndpointArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.streamanalytics.inputs.PrivateLinkServiceConnectionArgs.builder
      builder.manualPrivateLinkServiceConnections(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.streamanalytics.StreamingJobArgs.Builder)
    /**
     * @param cluster The cluster which streaming jobs will run on.
     * @return builder
     */
    inline def cluster(args: Endofunction[com.pulumi.azurenative.streamanalytics.inputs.ClusterInfoArgs.Builder]):
        com.pulumi.azurenative.streamanalytics.StreamingJobArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.streamanalytics.inputs.ClusterInfoArgs.builder
      builder.cluster(args(argsBuilder).build)

    /**
     * @param functions A list of one or more functions for the streaming job. The name property for each function is required when specifying this property in a PUT request. This property cannot be modify via a PATCH operation. You must use the PATCH API available for the individual transformation.
     * @return builder
     */
    inline def functions(args: Endofunction[com.pulumi.azurenative.streamanalytics.inputs.FunctionArgs.Builder]*):
        com.pulumi.azurenative.streamanalytics.StreamingJobArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.streamanalytics.inputs.FunctionArgs.builder
      builder.functions(args.map(_(argsBuilder).build)*)

    /**
     * @param identity Describes the system-assigned managed identity assigned to this job that can be used to authenticate with inputs and outputs.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.streamanalytics.inputs.IdentityArgs.Builder]):
        com.pulumi.azurenative.streamanalytics.StreamingJobArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.streamanalytics.inputs.IdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param inputs A list of one or more inputs to the streaming job. The name property for each input is required when specifying this property in a PUT request. This property cannot be modify via a PATCH operation. You must use the PATCH API available for the individual input.
     * @return builder
     */
    inline def inputs(args: Endofunction[com.pulumi.azurenative.streamanalytics.inputs.InputArgs.Builder]*):
        com.pulumi.azurenative.streamanalytics.StreamingJobArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.streamanalytics.inputs.InputArgs.builder
      builder.inputs(args.map(_(argsBuilder).build)*)

    /**
     * @param jobStorageAccount The properties that are associated with an Azure Storage account with MSI
     * @return builder
     */
    inline def jobStorageAccount(args: Endofunction[com.pulumi.azurenative.streamanalytics.inputs.JobStorageAccountArgs.Builder]):
        com.pulumi.azurenative.streamanalytics.StreamingJobArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.streamanalytics.inputs.JobStorageAccountArgs.builder
      builder.jobStorageAccount(args(argsBuilder).build)

    /**
     * @param outputs A list of one or more outputs for the streaming job. The name property for each output is required when specifying this property in a PUT request. This property cannot be modify via a PATCH operation. You must use the PATCH API available for the individual output.
     * @return builder
     */
    inline def outputs(args: Endofunction[com.pulumi.azurenative.streamanalytics.inputs.OutputArgs.Builder]*):
        com.pulumi.azurenative.streamanalytics.StreamingJobArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.streamanalytics.inputs.OutputArgs.builder
      builder.outputs(args.map(_(argsBuilder).build)*)

    /**
     * @param sku Describes the SKU of the streaming job. Required on PUT (CreateOrReplace) requests.
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.streamanalytics.inputs.SkuArgs.Builder]):
        com.pulumi.azurenative.streamanalytics.StreamingJobArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.streamanalytics.inputs.SkuArgs.builder
      builder.sku(args(argsBuilder).build)

    /**
     * @param transformation Indicates the query and the number of streaming units to use for the streaming job. The name property of the transformation is required when specifying this property in a PUT request. This property cannot be modify via a PATCH operation. You must use the PATCH API available for the individual transformation.
     * @return builder
     */
    inline def transformation(args: Endofunction[com.pulumi.azurenative.streamanalytics.inputs.TransformationArgs.Builder]):
        com.pulumi.azurenative.streamanalytics.StreamingJobArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.streamanalytics.inputs.TransformationArgs.builder
      builder.transformation(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.streamanalytics.inputs.AggregateFunctionPropertiesArgs.Builder)
    inline def inputs(args: Endofunction[com.pulumi.azurenative.streamanalytics.inputs.FunctionInputArgs.Builder]*):
        com.pulumi.azurenative.streamanalytics.inputs.AggregateFunctionPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.streamanalytics.inputs.FunctionInputArgs.builder
      builder.inputs(args.map(_(argsBuilder).build)*)

    /**
     * @param output Describes the output of a function.
     * @return builder
     */
    inline def output(args: Endofunction[com.pulumi.azurenative.streamanalytics.inputs.FunctionOutputArgs.Builder]):
        com.pulumi.azurenative.streamanalytics.inputs.AggregateFunctionPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.streamanalytics.inputs.FunctionOutputArgs.builder
      builder.output(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.streamanalytics.inputs.AzureMachineLearningWebServiceFunctionBindingArgs.Builder)
    /**
     * @param inputs The inputs for the Azure Machine Learning web service endpoint.
     * @return builder
     */
    inline def inputs(args: Endofunction[com.pulumi.azurenative.streamanalytics.inputs.AzureMachineLearningWebServiceInputsArgs.Builder]):
        com.pulumi.azurenative.streamanalytics.inputs.AzureMachineLearningWebServiceFunctionBindingArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.streamanalytics.inputs.AzureMachineLearningWebServiceInputsArgs.builder
      builder.inputs(args(argsBuilder).build)

    /**
     * @param outputs A list of outputs from the Azure Machine Learning web service endpoint execution.
     * @return builder
     */
    inline def outputs(args: Endofunction[com.pulumi.azurenative.streamanalytics.inputs.AzureMachineLearningWebServiceOutputColumnArgs.Builder]*):
        com.pulumi.azurenative.streamanalytics.inputs.AzureMachineLearningWebServiceFunctionBindingArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.streamanalytics.inputs.AzureMachineLearningWebServiceOutputColumnArgs.builder
      builder.outputs(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.streamanalytics.inputs.AzureMachineLearningWebServiceInputsArgs.Builder)
    /**
     * @param columnNames A list of input columns for the Azure Machine Learning web service endpoint.
     * @return builder
     */
    inline def columnNames(args: Endofunction[com.pulumi.azurenative.streamanalytics.inputs.AzureMachineLearningWebServiceInputColumnArgs.Builder]*):
        com.pulumi.azurenative.streamanalytics.inputs.AzureMachineLearningWebServiceInputsArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.streamanalytics.inputs.AzureMachineLearningWebServiceInputColumnArgs.builder
      builder.columnNames(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.streamanalytics.inputs.BlobOutputDataSourceArgs.Builder)
    /**
     * @param storageAccounts A list of one or more Azure Storage accounts. Required on PUT (CreateOrReplace) requests.
     * @return builder
     */
    inline def storageAccounts(args: Endofunction[com.pulumi.azurenative.streamanalytics.inputs.StorageAccountArgs.Builder]*):
        com.pulumi.azurenative.streamanalytics.inputs.BlobOutputDataSourceArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.streamanalytics.inputs.StorageAccountArgs.builder
      builder.storageAccounts(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.streamanalytics.inputs.BlobReferenceInputDataSourceArgs.Builder)
    /**
     * @param storageAccounts A list of one or more Azure Storage accounts. Required on PUT (CreateOrReplace) requests.
     * @return builder
     */
    inline def storageAccounts(args: Endofunction[com.pulumi.azurenative.streamanalytics.inputs.StorageAccountArgs.Builder]*):
        com.pulumi.azurenative.streamanalytics.inputs.BlobReferenceInputDataSourceArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.streamanalytics.inputs.StorageAccountArgs.builder
      builder.storageAccounts(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.streamanalytics.inputs.BlobStreamInputDataSourceArgs.Builder)
    /**
     * @param storageAccounts A list of one or more Azure Storage accounts. Required on PUT (CreateOrReplace) requests.
     * @return builder
     */
    inline def storageAccounts(args: Endofunction[com.pulumi.azurenative.streamanalytics.inputs.StorageAccountArgs.Builder]*):
        com.pulumi.azurenative.streamanalytics.inputs.BlobStreamInputDataSourceArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.streamanalytics.inputs.StorageAccountArgs.builder
      builder.storageAccounts(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.streamanalytics.inputs.ReferenceInputPropertiesArgs.Builder)
    /**
     * @param compression Describes how input data is compressed
     * @return builder
     */
    inline def compression(args: Endofunction[com.pulumi.azurenative.streamanalytics.inputs.CompressionArgs.Builder]):
        com.pulumi.azurenative.streamanalytics.inputs.ReferenceInputPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.streamanalytics.inputs.CompressionArgs.builder
      builder.compression(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.streamanalytics.inputs.ScalarFunctionPropertiesArgs.Builder)
    inline def inputs(args: Endofunction[com.pulumi.azurenative.streamanalytics.inputs.FunctionInputArgs.Builder]*):
        com.pulumi.azurenative.streamanalytics.inputs.ScalarFunctionPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.streamanalytics.inputs.FunctionInputArgs.builder
      builder.inputs(args.map(_(argsBuilder).build)*)

    /**
     * @param output Describes the output of a function.
     * @return builder
     */
    inline def output(args: Endofunction[com.pulumi.azurenative.streamanalytics.inputs.FunctionOutputArgs.Builder]):
        com.pulumi.azurenative.streamanalytics.inputs.ScalarFunctionPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.streamanalytics.inputs.FunctionOutputArgs.builder
      builder.output(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.streamanalytics.inputs.StreamInputPropertiesArgs.Builder)
    /**
     * @param compression Describes how input data is compressed
     * @return builder
     */
    inline def compression(args: Endofunction[com.pulumi.azurenative.streamanalytics.inputs.CompressionArgs.Builder]):
        com.pulumi.azurenative.streamanalytics.inputs.StreamInputPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.streamanalytics.inputs.CompressionArgs.builder
      builder.compression(args(argsBuilder).build)
