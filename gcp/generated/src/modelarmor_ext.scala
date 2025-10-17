package org.ukiba.ko_pulumi
package gcp

object modelarmor_ext:
  extension (builder: com.pulumi.gcp.modelarmor.FloorsettingArgs.Builder)
    /**
     * @param aiPlatformFloorSetting AI Platform floor setting.
     * Structure is documented below.
     * @return builder
     */
    inline def aiPlatformFloorSetting(args: Endofunction[com.pulumi.gcp.modelarmor.inputs.FloorsettingAiPlatformFloorSettingArgs.Builder]):
        com.pulumi.gcp.modelarmor.FloorsettingArgs.Builder =
      val argsBuilder = com.pulumi.gcp.modelarmor.inputs.FloorsettingAiPlatformFloorSettingArgs.builder
      builder.aiPlatformFloorSetting(args(argsBuilder).build)

    /**
     * @param filterConfig Filters configuration.
     * Structure is documented below.
     * @return builder
     */
    inline def filterConfig(args: Endofunction[com.pulumi.gcp.modelarmor.inputs.FloorsettingFilterConfigArgs.Builder]):
        com.pulumi.gcp.modelarmor.FloorsettingArgs.Builder =
      val argsBuilder = com.pulumi.gcp.modelarmor.inputs.FloorsettingFilterConfigArgs.builder
      builder.filterConfig(args(argsBuilder).build)

    /**
     * @param floorSettingMetadata Metadata to enable multi language detection via floor setting.
     * Structure is documented below.
     * @return builder
     */
    inline def floorSettingMetadata(args: Endofunction[com.pulumi.gcp.modelarmor.inputs.FloorsettingFloorSettingMetadataArgs.Builder]):
        com.pulumi.gcp.modelarmor.FloorsettingArgs.Builder =
      val argsBuilder = com.pulumi.gcp.modelarmor.inputs.FloorsettingFloorSettingMetadataArgs.builder
      builder.floorSettingMetadata(args(argsBuilder).build)

    /**
     * @param googleMcpServerFloorSetting Google MCP Server floor setting.
     * Structure is documented below.
     * @return builder
     */
    inline def googleMcpServerFloorSetting(args: Endofunction[com.pulumi.gcp.modelarmor.inputs.FloorsettingGoogleMcpServerFloorSettingArgs.Builder]):
        com.pulumi.gcp.modelarmor.FloorsettingArgs.Builder =
      val argsBuilder = com.pulumi.gcp.modelarmor.inputs.FloorsettingGoogleMcpServerFloorSettingArgs.builder
      builder.googleMcpServerFloorSetting(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.modelarmor.TemplateArgs.Builder)
    /**
     * @param filterConfig Filters configuration.
     * Structure is documented below.
     * @return builder
     */
    inline def filterConfig(args: Endofunction[com.pulumi.gcp.modelarmor.inputs.TemplateFilterConfigArgs.Builder]):
        com.pulumi.gcp.modelarmor.TemplateArgs.Builder =
      val argsBuilder = com.pulumi.gcp.modelarmor.inputs.TemplateFilterConfigArgs.builder
      builder.filterConfig(args(argsBuilder).build)

    /**
     * @param templateMetadata Message describing TemplateMetadata
     * Structure is documented below.
     * @return builder
     */
    inline def templateMetadata(args: Endofunction[com.pulumi.gcp.modelarmor.inputs.TemplateTemplateMetadataArgs.Builder]):
        com.pulumi.gcp.modelarmor.TemplateArgs.Builder =
      val argsBuilder = com.pulumi.gcp.modelarmor.inputs.TemplateTemplateMetadataArgs.builder
      builder.templateMetadata(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.modelarmor.inputs.FloorsettingFilterConfigArgs.Builder)
    /**
     * @param maliciousUriFilterSettings Malicious URI filter settings.
     * Structure is documented below.
     * @return builder
     */
    inline def maliciousUriFilterSettings(args: Endofunction[com.pulumi.gcp.modelarmor.inputs.FloorsettingFilterConfigMaliciousUriFilterSettingsArgs.Builder]):
        com.pulumi.gcp.modelarmor.inputs.FloorsettingFilterConfigArgs.Builder =
      val argsBuilder = com.pulumi.gcp.modelarmor.inputs.FloorsettingFilterConfigMaliciousUriFilterSettingsArgs.builder
      builder.maliciousUriFilterSettings(args(argsBuilder).build)

    /**
     * @param piAndJailbreakFilterSettings Prompt injection and Jailbreak Filter settings.
     * Structure is documented below.
     * @return builder
     */
    inline def piAndJailbreakFilterSettings(args: Endofunction[com.pulumi.gcp.modelarmor.inputs.FloorsettingFilterConfigPiAndJailbreakFilterSettingsArgs.Builder]):
        com.pulumi.gcp.modelarmor.inputs.FloorsettingFilterConfigArgs.Builder =
      val argsBuilder = com.pulumi.gcp.modelarmor.inputs.FloorsettingFilterConfigPiAndJailbreakFilterSettingsArgs.builder
      builder.piAndJailbreakFilterSettings(args(argsBuilder).build)

    /**
     * @param raiSettings Responsible AI Filter settings.
     * Structure is documented below.
     * @return builder
     */
    inline def raiSettings(args: Endofunction[com.pulumi.gcp.modelarmor.inputs.FloorsettingFilterConfigRaiSettingsArgs.Builder]):
        com.pulumi.gcp.modelarmor.inputs.FloorsettingFilterConfigArgs.Builder =
      val argsBuilder = com.pulumi.gcp.modelarmor.inputs.FloorsettingFilterConfigRaiSettingsArgs.builder
      builder.raiSettings(args(argsBuilder).build)

    /**
     * @param sdpSettings Sensitive Data Protection settings.
     * Structure is documented below.
     * @return builder
     */
    inline def sdpSettings(args: Endofunction[com.pulumi.gcp.modelarmor.inputs.FloorsettingFilterConfigSdpSettingsArgs.Builder]):
        com.pulumi.gcp.modelarmor.inputs.FloorsettingFilterConfigArgs.Builder =
      val argsBuilder = com.pulumi.gcp.modelarmor.inputs.FloorsettingFilterConfigSdpSettingsArgs.builder
      builder.sdpSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.modelarmor.inputs.FloorsettingFilterConfigRaiSettingsArgs.Builder)
    /**
     * @param raiFilters List of Responsible AI filters enabled for template.
     * Structure is documented below.
     * @return builder
     */
    inline def raiFilters(args: Endofunction[com.pulumi.gcp.modelarmor.inputs.FloorsettingFilterConfigRaiSettingsRaiFilterArgs.Builder]*):
        com.pulumi.gcp.modelarmor.inputs.FloorsettingFilterConfigRaiSettingsArgs.Builder =
      def argsBuilder = com.pulumi.gcp.modelarmor.inputs.FloorsettingFilterConfigRaiSettingsRaiFilterArgs.builder
      builder.raiFilters(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.gcp.modelarmor.inputs.FloorsettingFilterConfigSdpSettingsArgs.Builder)
    /**
     * @param advancedConfig Sensitive Data Protection Advanced configuration.
     * Structure is documented below.
     * @return builder
     */
    inline def advancedConfig(args: Endofunction[com.pulumi.gcp.modelarmor.inputs.FloorsettingFilterConfigSdpSettingsAdvancedConfigArgs.Builder]):
        com.pulumi.gcp.modelarmor.inputs.FloorsettingFilterConfigSdpSettingsArgs.Builder =
      val argsBuilder = com.pulumi.gcp.modelarmor.inputs.FloorsettingFilterConfigSdpSettingsAdvancedConfigArgs.builder
      builder.advancedConfig(args(argsBuilder).build)

    /**
     * @param basicConfig Sensitive Data Protection basic configuration.
     * Structure is documented below.
     * @return builder
     */
    inline def basicConfig(args: Endofunction[com.pulumi.gcp.modelarmor.inputs.FloorsettingFilterConfigSdpSettingsBasicConfigArgs.Builder]):
        com.pulumi.gcp.modelarmor.inputs.FloorsettingFilterConfigSdpSettingsArgs.Builder =
      val argsBuilder = com.pulumi.gcp.modelarmor.inputs.FloorsettingFilterConfigSdpSettingsBasicConfigArgs.builder
      builder.basicConfig(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.modelarmor.inputs.FloorsettingFloorSettingMetadataArgs.Builder)
    /**
     * @param multiLanguageDetection Metadata for multi language detection.
     * Structure is documented below.
     * @return builder
     */
    inline def multiLanguageDetection(args: Endofunction[com.pulumi.gcp.modelarmor.inputs.FloorsettingFloorSettingMetadataMultiLanguageDetectionArgs.Builder]):
        com.pulumi.gcp.modelarmor.inputs.FloorsettingFloorSettingMetadataArgs.Builder =
      val argsBuilder = com.pulumi.gcp.modelarmor.inputs.FloorsettingFloorSettingMetadataMultiLanguageDetectionArgs.builder
      builder.multiLanguageDetection(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.modelarmor.inputs.FloorsettingState.Builder)
    /**
     * @param aiPlatformFloorSetting AI Platform floor setting.
     * Structure is documented below.
     * @return builder
     */
    inline def aiPlatformFloorSetting(args: Endofunction[com.pulumi.gcp.modelarmor.inputs.FloorsettingAiPlatformFloorSettingArgs.Builder]):
        com.pulumi.gcp.modelarmor.inputs.FloorsettingState.Builder =
      val argsBuilder = com.pulumi.gcp.modelarmor.inputs.FloorsettingAiPlatformFloorSettingArgs.builder
      builder.aiPlatformFloorSetting(args(argsBuilder).build)

    /**
     * @param filterConfig Filters configuration.
     * Structure is documented below.
     * @return builder
     */
    inline def filterConfig(args: Endofunction[com.pulumi.gcp.modelarmor.inputs.FloorsettingFilterConfigArgs.Builder]):
        com.pulumi.gcp.modelarmor.inputs.FloorsettingState.Builder =
      val argsBuilder = com.pulumi.gcp.modelarmor.inputs.FloorsettingFilterConfigArgs.builder
      builder.filterConfig(args(argsBuilder).build)

    /**
     * @param floorSettingMetadata Metadata to enable multi language detection via floor setting.
     * Structure is documented below.
     * @return builder
     */
    inline def floorSettingMetadata(args: Endofunction[com.pulumi.gcp.modelarmor.inputs.FloorsettingFloorSettingMetadataArgs.Builder]):
        com.pulumi.gcp.modelarmor.inputs.FloorsettingState.Builder =
      val argsBuilder = com.pulumi.gcp.modelarmor.inputs.FloorsettingFloorSettingMetadataArgs.builder
      builder.floorSettingMetadata(args(argsBuilder).build)

    /**
     * @param googleMcpServerFloorSetting Google MCP Server floor setting.
     * Structure is documented below.
     * @return builder
     */
    inline def googleMcpServerFloorSetting(args: Endofunction[com.pulumi.gcp.modelarmor.inputs.FloorsettingGoogleMcpServerFloorSettingArgs.Builder]):
        com.pulumi.gcp.modelarmor.inputs.FloorsettingState.Builder =
      val argsBuilder = com.pulumi.gcp.modelarmor.inputs.FloorsettingGoogleMcpServerFloorSettingArgs.builder
      builder.googleMcpServerFloorSetting(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.modelarmor.inputs.TemplateFilterConfigArgs.Builder)
    /**
     * @param filterRuleSettings Settings for customizing filter rules. Note: This field is not supported in
     * FloorSetting and Streaming Sanitization APIs.
     * Structure is documented below.
     * @return builder
     */
    inline def filterRuleSettings(args: Endofunction[com.pulumi.gcp.modelarmor.inputs.TemplateFilterConfigFilterRuleSettingsArgs.Builder]):
        com.pulumi.gcp.modelarmor.inputs.TemplateFilterConfigArgs.Builder =
      val argsBuilder = com.pulumi.gcp.modelarmor.inputs.TemplateFilterConfigFilterRuleSettingsArgs.builder
      builder.filterRuleSettings(args(argsBuilder).build)

    /**
     * @param maliciousUriFilterSettings Malicious URI filter settings.
     * Structure is documented below.
     * @return builder
     */
    inline def maliciousUriFilterSettings(args: Endofunction[com.pulumi.gcp.modelarmor.inputs.TemplateFilterConfigMaliciousUriFilterSettingsArgs.Builder]):
        com.pulumi.gcp.modelarmor.inputs.TemplateFilterConfigArgs.Builder =
      val argsBuilder = com.pulumi.gcp.modelarmor.inputs.TemplateFilterConfigMaliciousUriFilterSettingsArgs.builder
      builder.maliciousUriFilterSettings(args(argsBuilder).build)

    /**
     * @param piAndJailbreakFilterSettings Prompt injection and Jailbreak Filter settings.
     * Structure is documented below.
     * @return builder
     */
    inline def piAndJailbreakFilterSettings(args: Endofunction[com.pulumi.gcp.modelarmor.inputs.TemplateFilterConfigPiAndJailbreakFilterSettingsArgs.Builder]):
        com.pulumi.gcp.modelarmor.inputs.TemplateFilterConfigArgs.Builder =
      val argsBuilder = com.pulumi.gcp.modelarmor.inputs.TemplateFilterConfigPiAndJailbreakFilterSettingsArgs.builder
      builder.piAndJailbreakFilterSettings(args(argsBuilder).build)

    /**
     * @param raiSettings Responsible AI Filter settings.
     * Structure is documented below.
     * @return builder
     */
    inline def raiSettings(args: Endofunction[com.pulumi.gcp.modelarmor.inputs.TemplateFilterConfigRaiSettingsArgs.Builder]):
        com.pulumi.gcp.modelarmor.inputs.TemplateFilterConfigArgs.Builder =
      val argsBuilder = com.pulumi.gcp.modelarmor.inputs.TemplateFilterConfigRaiSettingsArgs.builder
      builder.raiSettings(args(argsBuilder).build)

    /**
     * @param sdpSettings Sensitive Data Protection settings.
     * Structure is documented below.
     * @return builder
     */
    inline def sdpSettings(args: Endofunction[com.pulumi.gcp.modelarmor.inputs.TemplateFilterConfigSdpSettingsArgs.Builder]):
        com.pulumi.gcp.modelarmor.inputs.TemplateFilterConfigArgs.Builder =
      val argsBuilder = com.pulumi.gcp.modelarmor.inputs.TemplateFilterConfigSdpSettingsArgs.builder
      builder.sdpSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.modelarmor.inputs.TemplateFilterConfigFilterRuleSettingsArgs.Builder)
    /**
     * @param ruleSets List of rule sets to be applied to filters.
     * Structure is documented below.
     * @return builder
     */
    inline def ruleSets(args: Endofunction[com.pulumi.gcp.modelarmor.inputs.TemplateFilterConfigFilterRuleSettingsRuleSetArgs.Builder]*):
        com.pulumi.gcp.modelarmor.inputs.TemplateFilterConfigFilterRuleSettingsArgs.Builder =
      def argsBuilder = com.pulumi.gcp.modelarmor.inputs.TemplateFilterConfigFilterRuleSettingsRuleSetArgs.builder
      builder.ruleSets(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.gcp.modelarmor.inputs.TemplateFilterConfigFilterRuleSettingsRuleSetArgs.Builder)
    /**
     * @param rules Set of rules to be applied to filterTypes.
     * Structure is documented below.
     * @return builder
     */
    inline def rules(args: Endofunction[com.pulumi.gcp.modelarmor.inputs.TemplateFilterConfigFilterRuleSettingsRuleSetRuleArgs.Builder]*):
        com.pulumi.gcp.modelarmor.inputs.TemplateFilterConfigFilterRuleSettingsRuleSetArgs.Builder =
      def argsBuilder = com.pulumi.gcp.modelarmor.inputs.TemplateFilterConfigFilterRuleSettingsRuleSetRuleArgs.builder
      builder.rules(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.gcp.modelarmor.inputs.TemplateFilterConfigFilterRuleSettingsRuleSetRuleArgs.Builder)
    /**
     * @param exclusionRule The rule that specifies conditions when filter detections are excluded from
     * results.
     * Structure is documented below.
     * @return builder
     */
    inline def exclusionRule(args: Endofunction[com.pulumi.gcp.modelarmor.inputs.TemplateFilterConfigFilterRuleSettingsRuleSetRuleExclusionRuleArgs.Builder]):
        com.pulumi.gcp.modelarmor.inputs.TemplateFilterConfigFilterRuleSettingsRuleSetRuleArgs.Builder =
      val argsBuilder = com.pulumi.gcp.modelarmor.inputs.TemplateFilterConfigFilterRuleSettingsRuleSetRuleExclusionRuleArgs.builder
      builder.exclusionRule(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.modelarmor.inputs.TemplateFilterConfigFilterRuleSettingsRuleSetRuleExclusionRuleArgs.Builder)
    /**
     * @param dictionary Dictionary which defines the rule.
     * Structure is documented below.
     * @return builder
     */
    inline def dictionary(args: Endofunction[com.pulumi.gcp.modelarmor.inputs.TemplateFilterConfigFilterRuleSettingsRuleSetRuleExclusionRuleDictionaryArgs.Builder]):
        com.pulumi.gcp.modelarmor.inputs.TemplateFilterConfigFilterRuleSettingsRuleSetRuleExclusionRuleArgs.Builder =
      val argsBuilder = com.pulumi.gcp.modelarmor.inputs.TemplateFilterConfigFilterRuleSettingsRuleSetRuleExclusionRuleDictionaryArgs.builder
      builder.dictionary(args(argsBuilder).build)

    /**
     * @param regex Regular expression which defines the rule.
     * Structure is documented below.
     * @return builder
     */
    inline def regex(args: Endofunction[com.pulumi.gcp.modelarmor.inputs.TemplateFilterConfigFilterRuleSettingsRuleSetRuleExclusionRuleRegexArgs.Builder]):
        com.pulumi.gcp.modelarmor.inputs.TemplateFilterConfigFilterRuleSettingsRuleSetRuleExclusionRuleArgs.Builder =
      val argsBuilder = com.pulumi.gcp.modelarmor.inputs.TemplateFilterConfigFilterRuleSettingsRuleSetRuleExclusionRuleRegexArgs.builder
      builder.regex(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.modelarmor.inputs.TemplateFilterConfigFilterRuleSettingsRuleSetRuleExclusionRuleDictionaryArgs.Builder)
    /**
     * @param wordList Message defining a list of words or phrases.
     * Structure is documented below.
     * @return builder
     */
    inline def wordList(args: Endofunction[com.pulumi.gcp.modelarmor.inputs.TemplateFilterConfigFilterRuleSettingsRuleSetRuleExclusionRuleDictionaryWordListArgs.Builder]):
        com.pulumi.gcp.modelarmor.inputs.TemplateFilterConfigFilterRuleSettingsRuleSetRuleExclusionRuleDictionaryArgs.Builder =
      val argsBuilder = com.pulumi.gcp.modelarmor.inputs.TemplateFilterConfigFilterRuleSettingsRuleSetRuleExclusionRuleDictionaryWordListArgs.builder
      builder.wordList(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.modelarmor.inputs.TemplateFilterConfigRaiSettingsArgs.Builder)
    /**
     * @param raiFilters List of Responsible AI filters enabled for template.
     * Structure is documented below.
     * @return builder
     */
    inline def raiFilters(args: Endofunction[com.pulumi.gcp.modelarmor.inputs.TemplateFilterConfigRaiSettingsRaiFilterArgs.Builder]*):
        com.pulumi.gcp.modelarmor.inputs.TemplateFilterConfigRaiSettingsArgs.Builder =
      def argsBuilder = com.pulumi.gcp.modelarmor.inputs.TemplateFilterConfigRaiSettingsRaiFilterArgs.builder
      builder.raiFilters(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.gcp.modelarmor.inputs.TemplateFilterConfigSdpSettingsArgs.Builder)
    /**
     * @param advancedConfig Sensitive Data Protection Advanced configuration.
     * Structure is documented below.
     * @return builder
     */
    inline def advancedConfig(args: Endofunction[com.pulumi.gcp.modelarmor.inputs.TemplateFilterConfigSdpSettingsAdvancedConfigArgs.Builder]):
        com.pulumi.gcp.modelarmor.inputs.TemplateFilterConfigSdpSettingsArgs.Builder =
      val argsBuilder = com.pulumi.gcp.modelarmor.inputs.TemplateFilterConfigSdpSettingsAdvancedConfigArgs.builder
      builder.advancedConfig(args(argsBuilder).build)

    /**
     * @param basicConfig Sensitive Data Protection basic configuration.
     * Structure is documented below.
     * @return builder
     */
    inline def basicConfig(args: Endofunction[com.pulumi.gcp.modelarmor.inputs.TemplateFilterConfigSdpSettingsBasicConfigArgs.Builder]):
        com.pulumi.gcp.modelarmor.inputs.TemplateFilterConfigSdpSettingsArgs.Builder =
      val argsBuilder = com.pulumi.gcp.modelarmor.inputs.TemplateFilterConfigSdpSettingsBasicConfigArgs.builder
      builder.basicConfig(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.modelarmor.inputs.TemplateState.Builder)
    /**
     * @param filterConfig Filters configuration.
     * Structure is documented below.
     * @return builder
     */
    inline def filterConfig(args: Endofunction[com.pulumi.gcp.modelarmor.inputs.TemplateFilterConfigArgs.Builder]):
        com.pulumi.gcp.modelarmor.inputs.TemplateState.Builder =
      val argsBuilder = com.pulumi.gcp.modelarmor.inputs.TemplateFilterConfigArgs.builder
      builder.filterConfig(args(argsBuilder).build)

    /**
     * @param templateMetadata Message describing TemplateMetadata
     * Structure is documented below.
     * @return builder
     */
    inline def templateMetadata(args: Endofunction[com.pulumi.gcp.modelarmor.inputs.TemplateTemplateMetadataArgs.Builder]):
        com.pulumi.gcp.modelarmor.inputs.TemplateState.Builder =
      val argsBuilder = com.pulumi.gcp.modelarmor.inputs.TemplateTemplateMetadataArgs.builder
      builder.templateMetadata(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.modelarmor.inputs.TemplateTemplateMetadataArgs.Builder)
    /**
     * @param filterVersionSelector Selects the filter version to use for this template. Set exactly one of
     * &#39;alias&#39; or &#39;version&#39;.
     * Structure is documented below.
     * @return builder
     */
    inline def filterVersionSelector(args: Endofunction[com.pulumi.gcp.modelarmor.inputs.TemplateTemplateMetadataFilterVersionSelectorArgs.Builder]):
        com.pulumi.gcp.modelarmor.inputs.TemplateTemplateMetadataArgs.Builder =
      val argsBuilder = com.pulumi.gcp.modelarmor.inputs.TemplateTemplateMetadataFilterVersionSelectorArgs.builder
      builder.filterVersionSelector(args(argsBuilder).build)

    /**
     * @param multiLanguageDetection Metadata to enable multi language detection via template.
     * Structure is documented below.
     * @return builder
     */
    inline def multiLanguageDetection(args: Endofunction[com.pulumi.gcp.modelarmor.inputs.TemplateTemplateMetadataMultiLanguageDetectionArgs.Builder]):
        com.pulumi.gcp.modelarmor.inputs.TemplateTemplateMetadataArgs.Builder =
      val argsBuilder = com.pulumi.gcp.modelarmor.inputs.TemplateTemplateMetadataMultiLanguageDetectionArgs.builder
      builder.multiLanguageDetection(args(argsBuilder).build)
