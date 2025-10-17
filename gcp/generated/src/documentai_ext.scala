package org.ukiba.ko_pulumi
package gcp

object documentai_ext:
  extension (builder: com.pulumi.gcp.documentai.SchemaVersionArgs.Builder)
    /**
     * @param schema The schema of the SchemaVersion.
     * Structure is documented below.
     * @return builder
     */
    inline def schema(args: Endofunction[com.pulumi.gcp.documentai.inputs.SchemaVersionSchemaArgs.Builder]):
        com.pulumi.gcp.documentai.SchemaVersionArgs.Builder =
      val argsBuilder = com.pulumi.gcp.documentai.inputs.SchemaVersionSchemaArgs.builder
      builder.schema(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.documentai.inputs.SchemaVersionSchemaArgs.Builder)
    /**
     * @param entityTypes Entity types of the schema.
     * Structure is documented below.
     * @return builder
     */
    inline def entityTypes(args: Endofunction[com.pulumi.gcp.documentai.inputs.SchemaVersionSchemaEntityTypeArgs.Builder]*):
        com.pulumi.gcp.documentai.inputs.SchemaVersionSchemaArgs.Builder =
      def argsBuilder = com.pulumi.gcp.documentai.inputs.SchemaVersionSchemaEntityTypeArgs.builder
      builder.entityTypes(args.map(_(argsBuilder).build)*)

    /**
     * @param metadata Metadata of the schema.
     * Structure is documented below.
     * @return builder
     */
    inline def metadata(args: Endofunction[com.pulumi.gcp.documentai.inputs.SchemaVersionSchemaMetadataArgs.Builder]):
        com.pulumi.gcp.documentai.inputs.SchemaVersionSchemaArgs.Builder =
      val argsBuilder = com.pulumi.gcp.documentai.inputs.SchemaVersionSchemaMetadataArgs.builder
      builder.metadata(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.documentai.inputs.SchemaVersionSchemaEntityTypeArgs.Builder)
    /**
     * @param enumValues Defines a list of enum values.
     * Structure is documented below.
     * @return builder
     */
    inline def enumValues(args: Endofunction[com.pulumi.gcp.documentai.inputs.SchemaVersionSchemaEntityTypeEnumValuesArgs.Builder]):
        com.pulumi.gcp.documentai.inputs.SchemaVersionSchemaEntityTypeArgs.Builder =
      val argsBuilder = com.pulumi.gcp.documentai.inputs.SchemaVersionSchemaEntityTypeEnumValuesArgs.builder
      builder.enumValues(args(argsBuilder).build)

    /**
     * @param properties Defines properties that can be part of the entity type.
     * Structure is documented below.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.gcp.documentai.inputs.SchemaVersionSchemaEntityTypePropertyArgs.Builder]*):
        com.pulumi.gcp.documentai.inputs.SchemaVersionSchemaEntityTypeArgs.Builder =
      def argsBuilder = com.pulumi.gcp.documentai.inputs.SchemaVersionSchemaEntityTypePropertyArgs.builder
      builder.properties(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.gcp.documentai.inputs.SchemaVersionState.Builder)
    /**
     * @param schema The schema of the SchemaVersion.
     * Structure is documented below.
     * @return builder
     */
    inline def schema(args: Endofunction[com.pulumi.gcp.documentai.inputs.SchemaVersionSchemaArgs.Builder]):
        com.pulumi.gcp.documentai.inputs.SchemaVersionState.Builder =
      val argsBuilder = com.pulumi.gcp.documentai.inputs.SchemaVersionSchemaArgs.builder
      builder.schema(args(argsBuilder).build)
