package org.ukiba.ko_pulumi
package gcp

object datalineage_ext:
  extension (builder: com.pulumi.gcp.datalineage.ConfigArgs.Builder)
    /**
     * @param ingestion Defines how Lineage should be ingested for this resource.
     * Structure is documented below.
     * @return builder
     */
    inline def ingestion(args: Endofunction[com.pulumi.gcp.datalineage.inputs.ConfigIngestionArgs.Builder]):
        com.pulumi.gcp.datalineage.ConfigArgs.Builder =
      val argsBuilder = com.pulumi.gcp.datalineage.inputs.ConfigIngestionArgs.builder
      builder.ingestion(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.datalineage.OpenLineageJobArgs.Builder)
    /**
     * @param inputs Input datasets consumed by this job.
     * Structure is documented below.
     * @return builder
     */
    inline def inputs(args: Endofunction[com.pulumi.gcp.datalineage.inputs.OpenLineageJobInputArgs.Builder]*):
        com.pulumi.gcp.datalineage.OpenLineageJobArgs.Builder =
      def argsBuilder = com.pulumi.gcp.datalineage.inputs.OpenLineageJobInputArgs.builder
      builder.inputs(args.map(_(argsBuilder).build)*)

    /**
     * @param outputs Output datasets produced by this job.
     * Structure is documented below.
     * @return builder
     */
    inline def outputs(args: Endofunction[com.pulumi.gcp.datalineage.inputs.OpenLineageJobOutputArgs.Builder]*):
        com.pulumi.gcp.datalineage.OpenLineageJobArgs.Builder =
      def argsBuilder = com.pulumi.gcp.datalineage.inputs.OpenLineageJobOutputArgs.builder
      builder.outputs(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.gcp.datalineage.inputs.ConfigIngestionArgs.Builder)
    /**
     * @param rules List of ingestion rules for Data Lineage ingestion.
     * Structure is documented below.
     * @return builder
     */
    inline def rules(args: Endofunction[com.pulumi.gcp.datalineage.inputs.ConfigIngestionRuleArgs.Builder]*):
        com.pulumi.gcp.datalineage.inputs.ConfigIngestionArgs.Builder =
      def argsBuilder = com.pulumi.gcp.datalineage.inputs.ConfigIngestionRuleArgs.builder
      builder.rules(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.gcp.datalineage.inputs.ConfigIngestionRuleArgs.Builder)
    /**
     * @param integrationSelector Selects which integration this rule applies to.
     * Structure is documented below.
     * @return builder
     */
    inline def integrationSelector(args: Endofunction[com.pulumi.gcp.datalineage.inputs.ConfigIngestionRuleIntegrationSelectorArgs.Builder]):
        com.pulumi.gcp.datalineage.inputs.ConfigIngestionRuleArgs.Builder =
      val argsBuilder = com.pulumi.gcp.datalineage.inputs.ConfigIngestionRuleIntegrationSelectorArgs.builder
      builder.integrationSelector(args(argsBuilder).build)

    /**
     * @param lineageEnablement Configures lineage ingestion enablement for this scope.
     * Structure is documented below.
     * @return builder
     */
    inline def lineageEnablement(args: Endofunction[com.pulumi.gcp.datalineage.inputs.ConfigIngestionRuleLineageEnablementArgs.Builder]):
        com.pulumi.gcp.datalineage.inputs.ConfigIngestionRuleArgs.Builder =
      val argsBuilder = com.pulumi.gcp.datalineage.inputs.ConfigIngestionRuleLineageEnablementArgs.builder
      builder.lineageEnablement(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.datalineage.inputs.ConfigState.Builder)
    /**
     * @param ingestion Defines how Lineage should be ingested for this resource.
     * Structure is documented below.
     * @return builder
     */
    inline def ingestion(args: Endofunction[com.pulumi.gcp.datalineage.inputs.ConfigIngestionArgs.Builder]):
        com.pulumi.gcp.datalineage.inputs.ConfigState.Builder =
      val argsBuilder = com.pulumi.gcp.datalineage.inputs.ConfigIngestionArgs.builder
      builder.ingestion(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.datalineage.inputs.OpenLineageJobInputArgs.Builder)
    /**
     * @param catalog Catalog information for the dataset.
     * Structure is documented below.
     * @return builder
     */
    inline def catalog(args: Endofunction[com.pulumi.gcp.datalineage.inputs.OpenLineageJobInputCatalogArgs.Builder]):
        com.pulumi.gcp.datalineage.inputs.OpenLineageJobInputArgs.Builder =
      val argsBuilder = com.pulumi.gcp.datalineage.inputs.OpenLineageJobInputCatalogArgs.builder
      builder.catalog(args(argsBuilder).build)

    /**
     * @param symlinks Symlink targets for the dataset.
     * Structure is documented below.
     * @return builder
     */
    inline def symlinks(args: Endofunction[com.pulumi.gcp.datalineage.inputs.OpenLineageJobInputSymlinkArgs.Builder]*):
        com.pulumi.gcp.datalineage.inputs.OpenLineageJobInputArgs.Builder =
      def argsBuilder = com.pulumi.gcp.datalineage.inputs.OpenLineageJobInputSymlinkArgs.builder
      builder.symlinks(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.gcp.datalineage.inputs.OpenLineageJobOutputArgs.Builder)
    /**
     * @param catalog Catalog information for the dataset.
     * Structure is documented below.
     * @return builder
     */
    inline def catalog(args: Endofunction[com.pulumi.gcp.datalineage.inputs.OpenLineageJobOutputCatalogArgs.Builder]):
        com.pulumi.gcp.datalineage.inputs.OpenLineageJobOutputArgs.Builder =
      val argsBuilder = com.pulumi.gcp.datalineage.inputs.OpenLineageJobOutputCatalogArgs.builder
      builder.catalog(args(argsBuilder).build)

    /**
     * @param columnLineage Column-level lineage information for the output dataset.
     * Structure is documented below.
     * @return builder
     */
    inline def columnLineage(args: Endofunction[com.pulumi.gcp.datalineage.inputs.OpenLineageJobOutputColumnLineageArgs.Builder]):
        com.pulumi.gcp.datalineage.inputs.OpenLineageJobOutputArgs.Builder =
      val argsBuilder = com.pulumi.gcp.datalineage.inputs.OpenLineageJobOutputColumnLineageArgs.builder
      builder.columnLineage(args(argsBuilder).build)

    /**
     * @param symlinks Symlink targets for the dataset.
     * Structure is documented below.
     * @return builder
     */
    inline def symlinks(args: Endofunction[com.pulumi.gcp.datalineage.inputs.OpenLineageJobOutputSymlinkArgs.Builder]*):
        com.pulumi.gcp.datalineage.inputs.OpenLineageJobOutputArgs.Builder =
      def argsBuilder = com.pulumi.gcp.datalineage.inputs.OpenLineageJobOutputSymlinkArgs.builder
      builder.symlinks(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.gcp.datalineage.inputs.OpenLineageJobOutputColumnLineageArgs.Builder)
    /**
     * @param datasetInputs Input fields participating in output dataset lineage.
     * Structure is documented below.
     * @return builder
     */
    inline def datasetInputs(args: Endofunction[com.pulumi.gcp.datalineage.inputs.OpenLineageJobOutputColumnLineageDatasetInputArgs.Builder]*):
        com.pulumi.gcp.datalineage.inputs.OpenLineageJobOutputColumnLineageArgs.Builder =
      def argsBuilder = com.pulumi.gcp.datalineage.inputs.OpenLineageJobOutputColumnLineageDatasetInputArgs.builder
      builder.datasetInputs(args.map(_(argsBuilder).build)*)

    /**
     * @param fields Field-level lineage mappings.
     * Structure is documented below.
     * @return builder
     */
    inline def fields(args: Endofunction[com.pulumi.gcp.datalineage.inputs.OpenLineageJobOutputColumnLineageFieldArgs.Builder]*):
        com.pulumi.gcp.datalineage.inputs.OpenLineageJobOutputColumnLineageArgs.Builder =
      def argsBuilder = com.pulumi.gcp.datalineage.inputs.OpenLineageJobOutputColumnLineageFieldArgs.builder
      builder.fields(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.gcp.datalineage.inputs.OpenLineageJobOutputColumnLineageDatasetInputArgs.Builder)
    /**
     * @param transformations Transformations applied to fields from this input.
     * Structure is documented below.
     * @return builder
     */
    inline def transformations(args: Endofunction[com.pulumi.gcp.datalineage.inputs.OpenLineageJobOutputColumnLineageDatasetInputTransformationArgs.Builder]*):
        com.pulumi.gcp.datalineage.inputs.OpenLineageJobOutputColumnLineageDatasetInputArgs.Builder =
      def argsBuilder = com.pulumi.gcp.datalineage.inputs.OpenLineageJobOutputColumnLineageDatasetInputTransformationArgs.builder
      builder.transformations(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.gcp.datalineage.inputs.OpenLineageJobOutputColumnLineageFieldArgs.Builder)
    /**
     * @param inputs Input fields contributing to this output field.
     * Structure is documented below.
     * @return builder
     */
    inline def inputs(args: Endofunction[com.pulumi.gcp.datalineage.inputs.OpenLineageJobOutputColumnLineageFieldInputArgs.Builder]*):
        com.pulumi.gcp.datalineage.inputs.OpenLineageJobOutputColumnLineageFieldArgs.Builder =
      def argsBuilder = com.pulumi.gcp.datalineage.inputs.OpenLineageJobOutputColumnLineageFieldInputArgs.builder
      builder.inputs(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.gcp.datalineage.inputs.OpenLineageJobOutputColumnLineageFieldInputArgs.Builder)
    /**
     * @param transformations Transformations applied from source to output field.
     * Structure is documented below.
     * @return builder
     */
    inline def transformations(args: Endofunction[com.pulumi.gcp.datalineage.inputs.OpenLineageJobOutputColumnLineageFieldInputTransformationArgs.Builder]*):
        com.pulumi.gcp.datalineage.inputs.OpenLineageJobOutputColumnLineageFieldInputArgs.Builder =
      def argsBuilder = com.pulumi.gcp.datalineage.inputs.OpenLineageJobOutputColumnLineageFieldInputTransformationArgs.builder
      builder.transformations(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.gcp.datalineage.inputs.OpenLineageJobState.Builder)
    /**
     * @param inputs Input datasets consumed by this job.
     * Structure is documented below.
     * @return builder
     */
    inline def inputs(args: Endofunction[com.pulumi.gcp.datalineage.inputs.OpenLineageJobInputArgs.Builder]*):
        com.pulumi.gcp.datalineage.inputs.OpenLineageJobState.Builder =
      def argsBuilder = com.pulumi.gcp.datalineage.inputs.OpenLineageJobInputArgs.builder
      builder.inputs(args.map(_(argsBuilder).build)*)

    /**
     * @param outputs Output datasets produced by this job.
     * Structure is documented below.
     * @return builder
     */
    inline def outputs(args: Endofunction[com.pulumi.gcp.datalineage.inputs.OpenLineageJobOutputArgs.Builder]*):
        com.pulumi.gcp.datalineage.inputs.OpenLineageJobState.Builder =
      def argsBuilder = com.pulumi.gcp.datalineage.inputs.OpenLineageJobOutputArgs.builder
      builder.outputs(args.map(_(argsBuilder).build)*)
