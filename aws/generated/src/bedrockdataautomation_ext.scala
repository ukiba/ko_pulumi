package org.ukiba.ko_pulumi
package aws

object bedrockdataautomation_ext:
  extension (builder: com.pulumi.aws.bedrockdataautomation.BlueprintArgs.Builder)
    /**
     * @param encryptionConfiguration Encryption settings for the blueprint. See `encryptionConfiguration` below.
     * @return builder
     */
    inline def encryptionConfiguration(args: Endofunction[com.pulumi.aws.bedrockdataautomation.inputs.BlueprintEncryptionConfigurationArgs.Builder]):
        com.pulumi.aws.bedrockdataautomation.BlueprintArgs.Builder =
      val argsBuilder = com.pulumi.aws.bedrockdataautomation.inputs.BlueprintEncryptionConfigurationArgs.builder
      builder.encryptionConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.bedrockdataautomation.LibraryArgs.Builder)
    /**
     * @param encryptionConfiguration Encryption settings for the library. Changing this block forces a new resource. See `encryptionConfiguration` Block below.
     * @return builder
     */
    inline def encryptionConfiguration(args: Endofunction[com.pulumi.aws.bedrockdataautomation.inputs.LibraryEncryptionConfigurationArgs.Builder]):
        com.pulumi.aws.bedrockdataautomation.LibraryArgs.Builder =
      val argsBuilder = com.pulumi.aws.bedrockdataautomation.inputs.LibraryEncryptionConfigurationArgs.builder
      builder.encryptionConfiguration(args(argsBuilder).build)

    inline def timeouts(args: Endofunction[com.pulumi.aws.bedrockdataautomation.inputs.LibraryTimeoutsArgs.Builder]):
        com.pulumi.aws.bedrockdataautomation.LibraryArgs.Builder =
      val argsBuilder = com.pulumi.aws.bedrockdataautomation.inputs.LibraryTimeoutsArgs.builder
      builder.timeouts(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.bedrockdataautomation.ProjectArgs.Builder)
    /**
     * @param customOutputConfiguration Blueprints used for custom output. See `customOutputConfiguration` Block below.
     * @return builder
     */
    inline def customOutputConfiguration(args: Endofunction[com.pulumi.aws.bedrockdataautomation.inputs.ProjectCustomOutputConfigurationArgs.Builder]):
        com.pulumi.aws.bedrockdataautomation.ProjectArgs.Builder =
      val argsBuilder = com.pulumi.aws.bedrockdataautomation.inputs.ProjectCustomOutputConfigurationArgs.builder
      builder.customOutputConfiguration(args(argsBuilder).build)

    /**
     * @param dataAutomationLibraryConfiguration Data automation libraries used by the project. See `dataAutomationLibraryConfiguration` Block below.
     * @return builder
     */
    inline def dataAutomationLibraryConfiguration(args: Endofunction[com.pulumi.aws.bedrockdataautomation.inputs.ProjectDataAutomationLibraryConfigurationArgs.Builder]):
        com.pulumi.aws.bedrockdataautomation.ProjectArgs.Builder =
      val argsBuilder = com.pulumi.aws.bedrockdataautomation.inputs.ProjectDataAutomationLibraryConfigurationArgs.builder
      builder.dataAutomationLibraryConfiguration(args(argsBuilder).build)

    /**
     * @param encryptionConfiguration Encryption settings for the project. See `encryptionConfiguration` Block below.
     * @return builder
     */
    inline def encryptionConfiguration(args: Endofunction[com.pulumi.aws.bedrockdataautomation.inputs.ProjectEncryptionConfigurationArgs.Builder]):
        com.pulumi.aws.bedrockdataautomation.ProjectArgs.Builder =
      val argsBuilder = com.pulumi.aws.bedrockdataautomation.inputs.ProjectEncryptionConfigurationArgs.builder
      builder.encryptionConfiguration(args(argsBuilder).build)

    /**
     * @param overrideConfiguration Processing overrides for each modality. See `overrideConfiguration` Block below.
     * @return builder
     */
    inline def overrideConfiguration(args: Endofunction[com.pulumi.aws.bedrockdataautomation.inputs.ProjectOverrideConfigurationArgs.Builder]):
        com.pulumi.aws.bedrockdataautomation.ProjectArgs.Builder =
      val argsBuilder = com.pulumi.aws.bedrockdataautomation.inputs.ProjectOverrideConfigurationArgs.builder
      builder.overrideConfiguration(args(argsBuilder).build)

    /**
     * @param standardOutputConfiguration Standard output to extract for each modality. See `standardOutputConfiguration` Block below.
     * @return builder
     */
    inline def standardOutputConfiguration(args: Endofunction[com.pulumi.aws.bedrockdataautomation.inputs.ProjectStandardOutputConfigurationArgs.Builder]):
        com.pulumi.aws.bedrockdataautomation.ProjectArgs.Builder =
      val argsBuilder = com.pulumi.aws.bedrockdataautomation.inputs.ProjectStandardOutputConfigurationArgs.builder
      builder.standardOutputConfiguration(args(argsBuilder).build)

    inline def timeouts(args: Endofunction[com.pulumi.aws.bedrockdataautomation.inputs.ProjectTimeoutsArgs.Builder]):
        com.pulumi.aws.bedrockdataautomation.ProjectArgs.Builder =
      val argsBuilder = com.pulumi.aws.bedrockdataautomation.inputs.ProjectTimeoutsArgs.builder
      builder.timeouts(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.bedrockdataautomation.inputs.BlueprintState.Builder)
    /**
     * @param encryptionConfiguration Encryption settings for the blueprint. See `encryptionConfiguration` below.
     * @return builder
     */
    inline def encryptionConfiguration(args: Endofunction[com.pulumi.aws.bedrockdataautomation.inputs.BlueprintEncryptionConfigurationArgs.Builder]):
        com.pulumi.aws.bedrockdataautomation.inputs.BlueprintState.Builder =
      val argsBuilder = com.pulumi.aws.bedrockdataautomation.inputs.BlueprintEncryptionConfigurationArgs.builder
      builder.encryptionConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.bedrockdataautomation.inputs.LibraryState.Builder)
    /**
     * @param encryptionConfiguration Encryption settings for the library. Changing this block forces a new resource. See `encryptionConfiguration` Block below.
     * @return builder
     */
    inline def encryptionConfiguration(args: Endofunction[com.pulumi.aws.bedrockdataautomation.inputs.LibraryEncryptionConfigurationArgs.Builder]):
        com.pulumi.aws.bedrockdataautomation.inputs.LibraryState.Builder =
      val argsBuilder = com.pulumi.aws.bedrockdataautomation.inputs.LibraryEncryptionConfigurationArgs.builder
      builder.encryptionConfiguration(args(argsBuilder).build)

    /**
     * @param entityTypes Entity types in the library. See `entityTypes` Block below.
     * @return builder
     */
    inline def entityTypes(args: Endofunction[com.pulumi.aws.bedrockdataautomation.inputs.LibraryEntityTypeArgs.Builder]*):
        com.pulumi.aws.bedrockdataautomation.inputs.LibraryState.Builder =
      def argsBuilder = com.pulumi.aws.bedrockdataautomation.inputs.LibraryEntityTypeArgs.builder
      builder.entityTypes(args.map(_(argsBuilder).build)*)

    inline def timeouts(args: Endofunction[com.pulumi.aws.bedrockdataautomation.inputs.LibraryTimeoutsArgs.Builder]):
        com.pulumi.aws.bedrockdataautomation.inputs.LibraryState.Builder =
      val argsBuilder = com.pulumi.aws.bedrockdataautomation.inputs.LibraryTimeoutsArgs.builder
      builder.timeouts(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.bedrockdataautomation.inputs.ProjectCustomOutputConfigurationArgs.Builder)
    /**
     * @param blueprints Blueprint to use for custom output. Can be specified multiple times. See `blueprint` and `fallbackBlueprint` Block below.
     * @return builder
     */
    inline def blueprints(args: Endofunction[com.pulumi.aws.bedrockdataautomation.inputs.ProjectCustomOutputConfigurationBlueprintArgs.Builder]*):
        com.pulumi.aws.bedrockdataautomation.inputs.ProjectCustomOutputConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.aws.bedrockdataautomation.inputs.ProjectCustomOutputConfigurationBlueprintArgs.builder
      builder.blueprints(args.map(_(argsBuilder).build)*)

    /**
     * @param document Custom output settings for documents. See `custom_output_configuration.document` Block below.
     * @return builder
     */
    inline def document(args: Endofunction[com.pulumi.aws.bedrockdataautomation.inputs.ProjectCustomOutputConfigurationDocumentArgs.Builder]):
        com.pulumi.aws.bedrockdataautomation.inputs.ProjectCustomOutputConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.aws.bedrockdataautomation.inputs.ProjectCustomOutputConfigurationDocumentArgs.builder
      builder.document(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.bedrockdataautomation.inputs.ProjectCustomOutputConfigurationDocumentArgs.Builder)
    /**
     * @param fallbackBlueprints Blueprint to use when no other blueprint matches a document. Can be specified multiple times. See `blueprint` and `fallbackBlueprint` Block below.
     * @return builder
     */
    inline def fallbackBlueprints(args: Endofunction[com.pulumi.aws.bedrockdataautomation.inputs.ProjectCustomOutputConfigurationDocumentFallbackBlueprintArgs.Builder]*):
        com.pulumi.aws.bedrockdataautomation.inputs.ProjectCustomOutputConfigurationDocumentArgs.Builder =
      def argsBuilder = com.pulumi.aws.bedrockdataautomation.inputs.ProjectCustomOutputConfigurationDocumentFallbackBlueprintArgs.builder
      builder.fallbackBlueprints(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.aws.bedrockdataautomation.inputs.ProjectDataAutomationLibraryConfigurationArgs.Builder)
    /**
     * @param library Library to use. Only one library is supported. See `library` Block below.
     * @return builder
     */
    inline def library(args: Endofunction[com.pulumi.aws.bedrockdataautomation.inputs.ProjectDataAutomationLibraryConfigurationLibraryArgs.Builder]):
        com.pulumi.aws.bedrockdataautomation.inputs.ProjectDataAutomationLibraryConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.aws.bedrockdataautomation.inputs.ProjectDataAutomationLibraryConfigurationLibraryArgs.builder
      builder.library(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.bedrockdataautomation.inputs.ProjectOverrideConfigurationArgs.Builder)
    /**
     * @param audio Overrides for audio files. See `override_configuration.audio` Block below.
     * @return builder
     */
    inline def audio(args: Endofunction[com.pulumi.aws.bedrockdataautomation.inputs.ProjectOverrideConfigurationAudioArgs.Builder]):
        com.pulumi.aws.bedrockdataautomation.inputs.ProjectOverrideConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.aws.bedrockdataautomation.inputs.ProjectOverrideConfigurationAudioArgs.builder
      builder.audio(args(argsBuilder).build)

    /**
     * @param document Overrides for documents. See `override_configuration.document` Block below.
     * @return builder
     */
    inline def document(args: Endofunction[com.pulumi.aws.bedrockdataautomation.inputs.ProjectOverrideConfigurationDocumentArgs.Builder]):
        com.pulumi.aws.bedrockdataautomation.inputs.ProjectOverrideConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.aws.bedrockdataautomation.inputs.ProjectOverrideConfigurationDocumentArgs.builder
      builder.document(args(argsBuilder).build)

    /**
     * @param image Overrides for images. See `override_configuration.image` Block below.
     * @return builder
     */
    inline def image(args: Endofunction[com.pulumi.aws.bedrockdataautomation.inputs.ProjectOverrideConfigurationImageArgs.Builder]):
        com.pulumi.aws.bedrockdataautomation.inputs.ProjectOverrideConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.aws.bedrockdataautomation.inputs.ProjectOverrideConfigurationImageArgs.builder
      builder.image(args(argsBuilder).build)

    /**
     * @param modalityRouting Modality to process each file type as. See `modalityRouting` Block below.
     * @return builder
     */
    inline def modalityRouting(args: Endofunction[com.pulumi.aws.bedrockdataautomation.inputs.ProjectOverrideConfigurationModalityRoutingArgs.Builder]):
        com.pulumi.aws.bedrockdataautomation.inputs.ProjectOverrideConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.aws.bedrockdataautomation.inputs.ProjectOverrideConfigurationModalityRoutingArgs.builder
      builder.modalityRouting(args(argsBuilder).build)

    /**
     * @param video Overrides for videos. See `override_configuration.video` Block below.
     * @return builder
     */
    inline def video(args: Endofunction[com.pulumi.aws.bedrockdataautomation.inputs.ProjectOverrideConfigurationVideoArgs.Builder]):
        com.pulumi.aws.bedrockdataautomation.inputs.ProjectOverrideConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.aws.bedrockdataautomation.inputs.ProjectOverrideConfigurationVideoArgs.builder
      builder.video(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.bedrockdataautomation.inputs.ProjectOverrideConfigurationAudioArgs.Builder)
    /**
     * @param languageConfiguration Language settings. See `languageConfiguration` Block below.
     * @return builder
     */
    inline def languageConfiguration(args: Endofunction[com.pulumi.aws.bedrockdataautomation.inputs.ProjectOverrideConfigurationAudioLanguageConfigurationArgs.Builder]):
        com.pulumi.aws.bedrockdataautomation.inputs.ProjectOverrideConfigurationAudioArgs.Builder =
      val argsBuilder = com.pulumi.aws.bedrockdataautomation.inputs.ProjectOverrideConfigurationAudioLanguageConfigurationArgs.builder
      builder.languageConfiguration(args(argsBuilder).build)

    /**
     * @param modalityProcessing Whether to process video files. See `modalityProcessing` Block below.
     * @return builder
     */
    inline def modalityProcessing(args: Endofunction[com.pulumi.aws.bedrockdataautomation.inputs.ProjectOverrideConfigurationAudioModalityProcessingArgs.Builder]):
        com.pulumi.aws.bedrockdataautomation.inputs.ProjectOverrideConfigurationAudioArgs.Builder =
      val argsBuilder = com.pulumi.aws.bedrockdataautomation.inputs.ProjectOverrideConfigurationAudioModalityProcessingArgs.builder
      builder.modalityProcessing(args(argsBuilder).build)

    /**
     * @param sensitiveDataConfiguration Sensitive data detection settings. See `sensitiveDataConfiguration` Block below.
     * @return builder
     */
    inline def sensitiveDataConfiguration(args: Endofunction[com.pulumi.aws.bedrockdataautomation.inputs.ProjectOverrideConfigurationAudioSensitiveDataConfigurationArgs.Builder]):
        com.pulumi.aws.bedrockdataautomation.inputs.ProjectOverrideConfigurationAudioArgs.Builder =
      val argsBuilder = com.pulumi.aws.bedrockdataautomation.inputs.ProjectOverrideConfigurationAudioSensitiveDataConfigurationArgs.builder
      builder.sensitiveDataConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.bedrockdataautomation.inputs.ProjectOverrideConfigurationAudioSensitiveDataConfigurationArgs.Builder)
    /**
     * @param piiEntitiesConfiguration PII entity settings. See `piiEntitiesConfiguration` Block below.
     * @return builder
     */
    inline def piiEntitiesConfiguration(args: Endofunction[com.pulumi.aws.bedrockdataautomation.inputs.ProjectOverrideConfigurationAudioSensitiveDataConfigurationPiiEntitiesConfigurationArgs.Builder]):
        com.pulumi.aws.bedrockdataautomation.inputs.ProjectOverrideConfigurationAudioSensitiveDataConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.aws.bedrockdataautomation.inputs.ProjectOverrideConfigurationAudioSensitiveDataConfigurationPiiEntitiesConfigurationArgs.builder
      builder.piiEntitiesConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.bedrockdataautomation.inputs.ProjectOverrideConfigurationDocumentArgs.Builder)
    /**
     * @param modalityProcessing Whether to process video files. See `modalityProcessing` Block below.
     * @return builder
     */
    inline def modalityProcessing(args: Endofunction[com.pulumi.aws.bedrockdataautomation.inputs.ProjectOverrideConfigurationDocumentModalityProcessingArgs.Builder]):
        com.pulumi.aws.bedrockdataautomation.inputs.ProjectOverrideConfigurationDocumentArgs.Builder =
      val argsBuilder = com.pulumi.aws.bedrockdataautomation.inputs.ProjectOverrideConfigurationDocumentModalityProcessingArgs.builder
      builder.modalityProcessing(args(argsBuilder).build)

    /**
     * @param sensitiveDataConfiguration Sensitive data detection settings. See `sensitiveDataConfiguration` Block below.
     * @return builder
     */
    inline def sensitiveDataConfiguration(args: Endofunction[com.pulumi.aws.bedrockdataautomation.inputs.ProjectOverrideConfigurationDocumentSensitiveDataConfigurationArgs.Builder]):
        com.pulumi.aws.bedrockdataautomation.inputs.ProjectOverrideConfigurationDocumentArgs.Builder =
      val argsBuilder = com.pulumi.aws.bedrockdataautomation.inputs.ProjectOverrideConfigurationDocumentSensitiveDataConfigurationArgs.builder
      builder.sensitiveDataConfiguration(args(argsBuilder).build)

    /**
     * @param splitter Whether to split documents that contain multiple logical documents. See `splitter` Block below.
     * @return builder
     */
    inline def splitter(args: Endofunction[com.pulumi.aws.bedrockdataautomation.inputs.ProjectOverrideConfigurationDocumentSplitterArgs.Builder]):
        com.pulumi.aws.bedrockdataautomation.inputs.ProjectOverrideConfigurationDocumentArgs.Builder =
      val argsBuilder = com.pulumi.aws.bedrockdataautomation.inputs.ProjectOverrideConfigurationDocumentSplitterArgs.builder
      builder.splitter(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.bedrockdataautomation.inputs.ProjectOverrideConfigurationDocumentSensitiveDataConfigurationArgs.Builder)
    /**
     * @param piiEntitiesConfiguration PII entity settings. See `piiEntitiesConfiguration` Block below.
     * @return builder
     */
    inline def piiEntitiesConfiguration(args: Endofunction[com.pulumi.aws.bedrockdataautomation.inputs.ProjectOverrideConfigurationDocumentSensitiveDataConfigurationPiiEntitiesConfigurationArgs.Builder]):
        com.pulumi.aws.bedrockdataautomation.inputs.ProjectOverrideConfigurationDocumentSensitiveDataConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.aws.bedrockdataautomation.inputs.ProjectOverrideConfigurationDocumentSensitiveDataConfigurationPiiEntitiesConfigurationArgs.builder
      builder.piiEntitiesConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.bedrockdataautomation.inputs.ProjectOverrideConfigurationImageArgs.Builder)
    /**
     * @param modalityProcessing Whether to process video files. See `modalityProcessing` Block below.
     * @return builder
     */
    inline def modalityProcessing(args: Endofunction[com.pulumi.aws.bedrockdataautomation.inputs.ProjectOverrideConfigurationImageModalityProcessingArgs.Builder]):
        com.pulumi.aws.bedrockdataautomation.inputs.ProjectOverrideConfigurationImageArgs.Builder =
      val argsBuilder = com.pulumi.aws.bedrockdataautomation.inputs.ProjectOverrideConfigurationImageModalityProcessingArgs.builder
      builder.modalityProcessing(args(argsBuilder).build)

    /**
     * @param sensitiveDataConfiguration Sensitive data detection settings. See `sensitiveDataConfiguration` Block below.
     * @return builder
     */
    inline def sensitiveDataConfiguration(args: Endofunction[com.pulumi.aws.bedrockdataautomation.inputs.ProjectOverrideConfigurationImageSensitiveDataConfigurationArgs.Builder]):
        com.pulumi.aws.bedrockdataautomation.inputs.ProjectOverrideConfigurationImageArgs.Builder =
      val argsBuilder = com.pulumi.aws.bedrockdataautomation.inputs.ProjectOverrideConfigurationImageSensitiveDataConfigurationArgs.builder
      builder.sensitiveDataConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.bedrockdataautomation.inputs.ProjectOverrideConfigurationImageSensitiveDataConfigurationArgs.Builder)
    /**
     * @param piiEntitiesConfiguration PII entity settings. See `piiEntitiesConfiguration` Block below.
     * @return builder
     */
    inline def piiEntitiesConfiguration(args: Endofunction[com.pulumi.aws.bedrockdataautomation.inputs.ProjectOverrideConfigurationImageSensitiveDataConfigurationPiiEntitiesConfigurationArgs.Builder]):
        com.pulumi.aws.bedrockdataautomation.inputs.ProjectOverrideConfigurationImageSensitiveDataConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.aws.bedrockdataautomation.inputs.ProjectOverrideConfigurationImageSensitiveDataConfigurationPiiEntitiesConfigurationArgs.builder
      builder.piiEntitiesConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.bedrockdataautomation.inputs.ProjectOverrideConfigurationVideoArgs.Builder)
    /**
     * @param modalityProcessing Whether to process video files. See `modalityProcessing` Block below.
     * @return builder
     */
    inline def modalityProcessing(args: Endofunction[com.pulumi.aws.bedrockdataautomation.inputs.ProjectOverrideConfigurationVideoModalityProcessingArgs.Builder]):
        com.pulumi.aws.bedrockdataautomation.inputs.ProjectOverrideConfigurationVideoArgs.Builder =
      val argsBuilder = com.pulumi.aws.bedrockdataautomation.inputs.ProjectOverrideConfigurationVideoModalityProcessingArgs.builder
      builder.modalityProcessing(args(argsBuilder).build)

    /**
     * @param sensitiveDataConfiguration Sensitive data detection settings. See `sensitiveDataConfiguration` Block below.
     * @return builder
     */
    inline def sensitiveDataConfiguration(args: Endofunction[com.pulumi.aws.bedrockdataautomation.inputs.ProjectOverrideConfigurationVideoSensitiveDataConfigurationArgs.Builder]):
        com.pulumi.aws.bedrockdataautomation.inputs.ProjectOverrideConfigurationVideoArgs.Builder =
      val argsBuilder = com.pulumi.aws.bedrockdataautomation.inputs.ProjectOverrideConfigurationVideoSensitiveDataConfigurationArgs.builder
      builder.sensitiveDataConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.bedrockdataautomation.inputs.ProjectOverrideConfigurationVideoSensitiveDataConfigurationArgs.Builder)
    /**
     * @param piiEntitiesConfiguration PII entity settings. See `piiEntitiesConfiguration` Block below.
     * @return builder
     */
    inline def piiEntitiesConfiguration(args: Endofunction[com.pulumi.aws.bedrockdataautomation.inputs.ProjectOverrideConfigurationVideoSensitiveDataConfigurationPiiEntitiesConfigurationArgs.Builder]):
        com.pulumi.aws.bedrockdataautomation.inputs.ProjectOverrideConfigurationVideoSensitiveDataConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.aws.bedrockdataautomation.inputs.ProjectOverrideConfigurationVideoSensitiveDataConfigurationPiiEntitiesConfigurationArgs.builder
      builder.piiEntitiesConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.bedrockdataautomation.inputs.ProjectStandardOutputConfigurationArgs.Builder)
    /**
     * @param audio Standard output for audio files. See `standard_output_configuration.audio` Block below.
     * @return builder
     */
    inline def audio(args: Endofunction[com.pulumi.aws.bedrockdataautomation.inputs.ProjectStandardOutputConfigurationAudioArgs.Builder]):
        com.pulumi.aws.bedrockdataautomation.inputs.ProjectStandardOutputConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.aws.bedrockdataautomation.inputs.ProjectStandardOutputConfigurationAudioArgs.builder
      builder.audio(args(argsBuilder).build)

    /**
     * @param document Standard output for documents. See `standard_output_configuration.document` Block below.
     * @return builder
     */
    inline def document(args: Endofunction[com.pulumi.aws.bedrockdataautomation.inputs.ProjectStandardOutputConfigurationDocumentArgs.Builder]):
        com.pulumi.aws.bedrockdataautomation.inputs.ProjectStandardOutputConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.aws.bedrockdataautomation.inputs.ProjectStandardOutputConfigurationDocumentArgs.builder
      builder.document(args(argsBuilder).build)

    /**
     * @param image Standard output for images. See `standard_output_configuration.image` Block below.
     * @return builder
     */
    inline def image(args: Endofunction[com.pulumi.aws.bedrockdataautomation.inputs.ProjectStandardOutputConfigurationImageArgs.Builder]):
        com.pulumi.aws.bedrockdataautomation.inputs.ProjectStandardOutputConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.aws.bedrockdataautomation.inputs.ProjectStandardOutputConfigurationImageArgs.builder
      builder.image(args(argsBuilder).build)

    /**
     * @param video Standard output for videos. See `standard_output_configuration.video` Block below.
     * @return builder
     */
    inline def video(args: Endofunction[com.pulumi.aws.bedrockdataautomation.inputs.ProjectStandardOutputConfigurationVideoArgs.Builder]):
        com.pulumi.aws.bedrockdataautomation.inputs.ProjectStandardOutputConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.aws.bedrockdataautomation.inputs.ProjectStandardOutputConfigurationVideoArgs.builder
      builder.video(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.bedrockdataautomation.inputs.ProjectStandardOutputConfigurationAudioArgs.Builder)
    /**
     * @param extraction Extraction settings. See `standard_output_configuration.video.extraction` Block below.
     * @return builder
     */
    inline def extraction(args: Endofunction[com.pulumi.aws.bedrockdataautomation.inputs.ProjectStandardOutputConfigurationAudioExtractionArgs.Builder]):
        com.pulumi.aws.bedrockdataautomation.inputs.ProjectStandardOutputConfigurationAudioArgs.Builder =
      val argsBuilder = com.pulumi.aws.bedrockdataautomation.inputs.ProjectStandardOutputConfigurationAudioExtractionArgs.builder
      builder.extraction(args(argsBuilder).build)

    /**
     * @param generativeField Generative output settings. See `video.generative_field` Block below.
     * @return builder
     */
    inline def generativeField(args: Endofunction[com.pulumi.aws.bedrockdataautomation.inputs.ProjectStandardOutputConfigurationAudioGenerativeFieldArgs.Builder]):
        com.pulumi.aws.bedrockdataautomation.inputs.ProjectStandardOutputConfigurationAudioArgs.Builder =
      val argsBuilder = com.pulumi.aws.bedrockdataautomation.inputs.ProjectStandardOutputConfigurationAudioGenerativeFieldArgs.builder
      builder.generativeField(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.bedrockdataautomation.inputs.ProjectStandardOutputConfigurationAudioExtractionArgs.Builder)
    /**
     * @param category Categories to extract. See `video.category` Block below.
     * @return builder
     */
    inline def category(args: Endofunction[com.pulumi.aws.bedrockdataautomation.inputs.ProjectStandardOutputConfigurationAudioExtractionCategoryArgs.Builder]):
        com.pulumi.aws.bedrockdataautomation.inputs.ProjectStandardOutputConfigurationAudioExtractionArgs.Builder =
      val argsBuilder = com.pulumi.aws.bedrockdataautomation.inputs.ProjectStandardOutputConfigurationAudioExtractionCategoryArgs.builder
      builder.category(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.bedrockdataautomation.inputs.ProjectStandardOutputConfigurationAudioExtractionCategoryArgs.Builder)
    /**
     * @param typeConfiguration Per-category type settings. See `typeConfiguration` Block below.
     * @return builder
     */
    inline def typeConfiguration(args: Endofunction[com.pulumi.aws.bedrockdataautomation.inputs.ProjectStandardOutputConfigurationAudioExtractionCategoryTypeConfigurationArgs.Builder]):
        com.pulumi.aws.bedrockdataautomation.inputs.ProjectStandardOutputConfigurationAudioExtractionCategoryArgs.Builder =
      val argsBuilder = com.pulumi.aws.bedrockdataautomation.inputs.ProjectStandardOutputConfigurationAudioExtractionCategoryTypeConfigurationArgs.builder
      builder.typeConfiguration(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.bedrockdataautomation.inputs.ProjectStandardOutputConfigurationAudioExtractionCategoryTypeConfigurationArgs.Builder)
    /**
     * @param transcript Transcript settings. See `transcript` Block below.
     * @return builder
     */
    inline def transcript(args: Endofunction[com.pulumi.aws.bedrockdataautomation.inputs.ProjectStandardOutputConfigurationAudioExtractionCategoryTypeConfigurationTranscriptArgs.Builder]):
        com.pulumi.aws.bedrockdataautomation.inputs.ProjectStandardOutputConfigurationAudioExtractionCategoryTypeConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.aws.bedrockdataautomation.inputs.ProjectStandardOutputConfigurationAudioExtractionCategoryTypeConfigurationTranscriptArgs.builder
      builder.transcript(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.bedrockdataautomation.inputs.ProjectStandardOutputConfigurationAudioExtractionCategoryTypeConfigurationTranscriptArgs.Builder)
    /**
     * @param channelLabeling Whether to label audio channels. See `channelLabeling` Block below.
     * @return builder
     */
    inline def channelLabeling(args: Endofunction[com.pulumi.aws.bedrockdataautomation.inputs.ProjectStandardOutputConfigurationAudioExtractionCategoryTypeConfigurationTranscriptChannelLabelingArgs.Builder]):
        com.pulumi.aws.bedrockdataautomation.inputs.ProjectStandardOutputConfigurationAudioExtractionCategoryTypeConfigurationTranscriptArgs.Builder =
      val argsBuilder = com.pulumi.aws.bedrockdataautomation.inputs.ProjectStandardOutputConfigurationAudioExtractionCategoryTypeConfigurationTranscriptChannelLabelingArgs.builder
      builder.channelLabeling(args(argsBuilder).build)

    /**
     * @param speakerLabeling Whether to label speakers. See `speakerLabeling` Block below.
     * @return builder
     */
    inline def speakerLabeling(args: Endofunction[com.pulumi.aws.bedrockdataautomation.inputs.ProjectStandardOutputConfigurationAudioExtractionCategoryTypeConfigurationTranscriptSpeakerLabelingArgs.Builder]):
        com.pulumi.aws.bedrockdataautomation.inputs.ProjectStandardOutputConfigurationAudioExtractionCategoryTypeConfigurationTranscriptArgs.Builder =
      val argsBuilder = com.pulumi.aws.bedrockdataautomation.inputs.ProjectStandardOutputConfigurationAudioExtractionCategoryTypeConfigurationTranscriptSpeakerLabelingArgs.builder
      builder.speakerLabeling(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.bedrockdataautomation.inputs.ProjectStandardOutputConfigurationDocumentArgs.Builder)
    /**
     * @param extraction Extraction settings. See `standard_output_configuration.video.extraction` Block below.
     * @return builder
     */
    inline def extraction(args: Endofunction[com.pulumi.aws.bedrockdataautomation.inputs.ProjectStandardOutputConfigurationDocumentExtractionArgs.Builder]):
        com.pulumi.aws.bedrockdataautomation.inputs.ProjectStandardOutputConfigurationDocumentArgs.Builder =
      val argsBuilder = com.pulumi.aws.bedrockdataautomation.inputs.ProjectStandardOutputConfigurationDocumentExtractionArgs.builder
      builder.extraction(args(argsBuilder).build)

    /**
     * @param generativeField Generative output settings. See `video.generative_field` Block below.
     * @return builder
     */
    inline def generativeField(args: Endofunction[com.pulumi.aws.bedrockdataautomation.inputs.ProjectStandardOutputConfigurationDocumentGenerativeFieldArgs.Builder]):
        com.pulumi.aws.bedrockdataautomation.inputs.ProjectStandardOutputConfigurationDocumentArgs.Builder =
      val argsBuilder = com.pulumi.aws.bedrockdataautomation.inputs.ProjectStandardOutputConfigurationDocumentGenerativeFieldArgs.builder
      builder.generativeField(args(argsBuilder).build)

    /**
     * @param outputFormat Output format settings. See `outputFormat` Block below.
     * @return builder
     */
    inline def outputFormat(args: Endofunction[com.pulumi.aws.bedrockdataautomation.inputs.ProjectStandardOutputConfigurationDocumentOutputFormatArgs.Builder]):
        com.pulumi.aws.bedrockdataautomation.inputs.ProjectStandardOutputConfigurationDocumentArgs.Builder =
      val argsBuilder = com.pulumi.aws.bedrockdataautomation.inputs.ProjectStandardOutputConfigurationDocumentOutputFormatArgs.builder
      builder.outputFormat(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.bedrockdataautomation.inputs.ProjectStandardOutputConfigurationDocumentExtractionArgs.Builder)
    /**
     * @param boundingBox Whether to include bounding boxes. See `boundingBox` Block below.
     * @return builder
     */
    inline def boundingBox(args: Endofunction[com.pulumi.aws.bedrockdataautomation.inputs.ProjectStandardOutputConfigurationDocumentExtractionBoundingBoxArgs.Builder]):
        com.pulumi.aws.bedrockdataautomation.inputs.ProjectStandardOutputConfigurationDocumentExtractionArgs.Builder =
      val argsBuilder = com.pulumi.aws.bedrockdataautomation.inputs.ProjectStandardOutputConfigurationDocumentExtractionBoundingBoxArgs.builder
      builder.boundingBox(args(argsBuilder).build)

    /**
     * @param granularity Extraction granularity. See `granularity` Block below.
     * @return builder
     */
    inline def granularity(args: Endofunction[com.pulumi.aws.bedrockdataautomation.inputs.ProjectStandardOutputConfigurationDocumentExtractionGranularityArgs.Builder]):
        com.pulumi.aws.bedrockdataautomation.inputs.ProjectStandardOutputConfigurationDocumentExtractionArgs.Builder =
      val argsBuilder = com.pulumi.aws.bedrockdataautomation.inputs.ProjectStandardOutputConfigurationDocumentExtractionGranularityArgs.builder
      builder.granularity(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.bedrockdataautomation.inputs.ProjectStandardOutputConfigurationDocumentOutputFormatArgs.Builder)
    /**
     * @param additionalFileFormat Whether to produce additional output files. See `additionalFileFormat` Block below.
     * @return builder
     */
    inline def additionalFileFormat(args: Endofunction[com.pulumi.aws.bedrockdataautomation.inputs.ProjectStandardOutputConfigurationDocumentOutputFormatAdditionalFileFormatArgs.Builder]):
        com.pulumi.aws.bedrockdataautomation.inputs.ProjectStandardOutputConfigurationDocumentOutputFormatArgs.Builder =
      val argsBuilder = com.pulumi.aws.bedrockdataautomation.inputs.ProjectStandardOutputConfigurationDocumentOutputFormatAdditionalFileFormatArgs.builder
      builder.additionalFileFormat(args(argsBuilder).build)

    /**
     * @param textFormat Text output formats. See `textFormat` Block below.
     * @return builder
     */
    inline def textFormat(args: Endofunction[com.pulumi.aws.bedrockdataautomation.inputs.ProjectStandardOutputConfigurationDocumentOutputFormatTextFormatArgs.Builder]):
        com.pulumi.aws.bedrockdataautomation.inputs.ProjectStandardOutputConfigurationDocumentOutputFormatArgs.Builder =
      val argsBuilder = com.pulumi.aws.bedrockdataautomation.inputs.ProjectStandardOutputConfigurationDocumentOutputFormatTextFormatArgs.builder
      builder.textFormat(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.bedrockdataautomation.inputs.ProjectStandardOutputConfigurationImageArgs.Builder)
    /**
     * @param extraction Extraction settings. See `standard_output_configuration.video.extraction` Block below.
     * @return builder
     */
    inline def extraction(args: Endofunction[com.pulumi.aws.bedrockdataautomation.inputs.ProjectStandardOutputConfigurationImageExtractionArgs.Builder]):
        com.pulumi.aws.bedrockdataautomation.inputs.ProjectStandardOutputConfigurationImageArgs.Builder =
      val argsBuilder = com.pulumi.aws.bedrockdataautomation.inputs.ProjectStandardOutputConfigurationImageExtractionArgs.builder
      builder.extraction(args(argsBuilder).build)

    /**
     * @param generativeField Generative output settings. See `video.generative_field` Block below.
     * @return builder
     */
    inline def generativeField(args: Endofunction[com.pulumi.aws.bedrockdataautomation.inputs.ProjectStandardOutputConfigurationImageGenerativeFieldArgs.Builder]):
        com.pulumi.aws.bedrockdataautomation.inputs.ProjectStandardOutputConfigurationImageArgs.Builder =
      val argsBuilder = com.pulumi.aws.bedrockdataautomation.inputs.ProjectStandardOutputConfigurationImageGenerativeFieldArgs.builder
      builder.generativeField(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.bedrockdataautomation.inputs.ProjectStandardOutputConfigurationImageExtractionArgs.Builder)
    /**
     * @param boundingBox Whether to include bounding boxes. See `boundingBox` Block below.
     * @return builder
     */
    inline def boundingBox(args: Endofunction[com.pulumi.aws.bedrockdataautomation.inputs.ProjectStandardOutputConfigurationImageExtractionBoundingBoxArgs.Builder]):
        com.pulumi.aws.bedrockdataautomation.inputs.ProjectStandardOutputConfigurationImageExtractionArgs.Builder =
      val argsBuilder = com.pulumi.aws.bedrockdataautomation.inputs.ProjectStandardOutputConfigurationImageExtractionBoundingBoxArgs.builder
      builder.boundingBox(args(argsBuilder).build)

    /**
     * @param category Categories to extract. See `video.category` Block below.
     * @return builder
     */
    inline def category(args: Endofunction[com.pulumi.aws.bedrockdataautomation.inputs.ProjectStandardOutputConfigurationImageExtractionCategoryArgs.Builder]):
        com.pulumi.aws.bedrockdataautomation.inputs.ProjectStandardOutputConfigurationImageExtractionArgs.Builder =
      val argsBuilder = com.pulumi.aws.bedrockdataautomation.inputs.ProjectStandardOutputConfigurationImageExtractionCategoryArgs.builder
      builder.category(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.bedrockdataautomation.inputs.ProjectStandardOutputConfigurationVideoArgs.Builder)
    /**
     * @param extraction Extraction settings. See `standard_output_configuration.video.extraction` Block below.
     * @return builder
     */
    inline def extraction(args: Endofunction[com.pulumi.aws.bedrockdataautomation.inputs.ProjectStandardOutputConfigurationVideoExtractionArgs.Builder]):
        com.pulumi.aws.bedrockdataautomation.inputs.ProjectStandardOutputConfigurationVideoArgs.Builder =
      val argsBuilder = com.pulumi.aws.bedrockdataautomation.inputs.ProjectStandardOutputConfigurationVideoExtractionArgs.builder
      builder.extraction(args(argsBuilder).build)

    /**
     * @param generativeField Generative output settings. See `video.generative_field` Block below.
     * @return builder
     */
    inline def generativeField(args: Endofunction[com.pulumi.aws.bedrockdataautomation.inputs.ProjectStandardOutputConfigurationVideoGenerativeFieldArgs.Builder]):
        com.pulumi.aws.bedrockdataautomation.inputs.ProjectStandardOutputConfigurationVideoArgs.Builder =
      val argsBuilder = com.pulumi.aws.bedrockdataautomation.inputs.ProjectStandardOutputConfigurationVideoGenerativeFieldArgs.builder
      builder.generativeField(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.bedrockdataautomation.inputs.ProjectStandardOutputConfigurationVideoExtractionArgs.Builder)
    /**
     * @param boundingBox Whether to include bounding boxes. See `boundingBox` Block below.
     * @return builder
     */
    inline def boundingBox(args: Endofunction[com.pulumi.aws.bedrockdataautomation.inputs.ProjectStandardOutputConfigurationVideoExtractionBoundingBoxArgs.Builder]):
        com.pulumi.aws.bedrockdataautomation.inputs.ProjectStandardOutputConfigurationVideoExtractionArgs.Builder =
      val argsBuilder = com.pulumi.aws.bedrockdataautomation.inputs.ProjectStandardOutputConfigurationVideoExtractionBoundingBoxArgs.builder
      builder.boundingBox(args(argsBuilder).build)

    /**
     * @param category Categories to extract. See `video.category` Block below.
     * @return builder
     */
    inline def category(args: Endofunction[com.pulumi.aws.bedrockdataautomation.inputs.ProjectStandardOutputConfigurationVideoExtractionCategoryArgs.Builder]):
        com.pulumi.aws.bedrockdataautomation.inputs.ProjectStandardOutputConfigurationVideoExtractionArgs.Builder =
      val argsBuilder = com.pulumi.aws.bedrockdataautomation.inputs.ProjectStandardOutputConfigurationVideoExtractionCategoryArgs.builder
      builder.category(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.bedrockdataautomation.inputs.ProjectState.Builder)
    /**
     * @param customOutputConfiguration Blueprints used for custom output. See `customOutputConfiguration` Block below.
     * @return builder
     */
    inline def customOutputConfiguration(args: Endofunction[com.pulumi.aws.bedrockdataautomation.inputs.ProjectCustomOutputConfigurationArgs.Builder]):
        com.pulumi.aws.bedrockdataautomation.inputs.ProjectState.Builder =
      val argsBuilder = com.pulumi.aws.bedrockdataautomation.inputs.ProjectCustomOutputConfigurationArgs.builder
      builder.customOutputConfiguration(args(argsBuilder).build)

    /**
     * @param dataAutomationLibraryConfiguration Data automation libraries used by the project. See `dataAutomationLibraryConfiguration` Block below.
     * @return builder
     */
    inline def dataAutomationLibraryConfiguration(args: Endofunction[com.pulumi.aws.bedrockdataautomation.inputs.ProjectDataAutomationLibraryConfigurationArgs.Builder]):
        com.pulumi.aws.bedrockdataautomation.inputs.ProjectState.Builder =
      val argsBuilder = com.pulumi.aws.bedrockdataautomation.inputs.ProjectDataAutomationLibraryConfigurationArgs.builder
      builder.dataAutomationLibraryConfiguration(args(argsBuilder).build)

    /**
     * @param encryptionConfiguration Encryption settings for the project. See `encryptionConfiguration` Block below.
     * @return builder
     */
    inline def encryptionConfiguration(args: Endofunction[com.pulumi.aws.bedrockdataautomation.inputs.ProjectEncryptionConfigurationArgs.Builder]):
        com.pulumi.aws.bedrockdataautomation.inputs.ProjectState.Builder =
      val argsBuilder = com.pulumi.aws.bedrockdataautomation.inputs.ProjectEncryptionConfigurationArgs.builder
      builder.encryptionConfiguration(args(argsBuilder).build)

    /**
     * @param overrideConfiguration Processing overrides for each modality. See `overrideConfiguration` Block below.
     * @return builder
     */
    inline def overrideConfiguration(args: Endofunction[com.pulumi.aws.bedrockdataautomation.inputs.ProjectOverrideConfigurationArgs.Builder]):
        com.pulumi.aws.bedrockdataautomation.inputs.ProjectState.Builder =
      val argsBuilder = com.pulumi.aws.bedrockdataautomation.inputs.ProjectOverrideConfigurationArgs.builder
      builder.overrideConfiguration(args(argsBuilder).build)

    /**
     * @param standardOutputConfiguration Standard output to extract for each modality. See `standardOutputConfiguration` Block below.
     * @return builder
     */
    inline def standardOutputConfiguration(args: Endofunction[com.pulumi.aws.bedrockdataautomation.inputs.ProjectStandardOutputConfigurationArgs.Builder]):
        com.pulumi.aws.bedrockdataautomation.inputs.ProjectState.Builder =
      val argsBuilder = com.pulumi.aws.bedrockdataautomation.inputs.ProjectStandardOutputConfigurationArgs.builder
      builder.standardOutputConfiguration(args(argsBuilder).build)

    inline def timeouts(args: Endofunction[com.pulumi.aws.bedrockdataautomation.inputs.ProjectTimeoutsArgs.Builder]):
        com.pulumi.aws.bedrockdataautomation.inputs.ProjectState.Builder =
      val argsBuilder = com.pulumi.aws.bedrockdataautomation.inputs.ProjectTimeoutsArgs.builder
      builder.timeouts(args(argsBuilder).build)
