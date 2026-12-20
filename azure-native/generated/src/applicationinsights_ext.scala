package org.ukiba.ko_pulumi
package azurenative

object applicationinsights_ext:
  extension (builder: com.pulumi.azurenative.applicationinsights.AnalyticsItemArgs.Builder)
    /**
     * @param properties A set of properties that can be defined in the context of a specific item type. Each type may have its own properties.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.applicationinsights.inputs.ApplicationInsightsComponentAnalyticsItemPropertiesArgs.Builder]):
        com.pulumi.azurenative.applicationinsights.AnalyticsItemArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.applicationinsights.inputs.ApplicationInsightsComponentAnalyticsItemPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.applicationinsights.ComponentCurrentBillingFeatureArgs.Builder)
    /**
     * @param dataVolumeCap An Application Insights component daily data volume cap
     * @return builder
     */
    inline def dataVolumeCap(args: Endofunction[com.pulumi.azurenative.applicationinsights.inputs.ApplicationInsightsComponentDataVolumeCapArgs.Builder]):
        com.pulumi.azurenative.applicationinsights.ComponentCurrentBillingFeatureArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.applicationinsights.inputs.ApplicationInsightsComponentDataVolumeCapArgs.builder
      builder.dataVolumeCap(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.applicationinsights.MyWorkbookArgs.Builder)
    /**
     * @param identity Identity used for BYOS
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.applicationinsights.inputs.MyWorkbookManagedIdentityArgs.Builder]):
        com.pulumi.azurenative.applicationinsights.MyWorkbookArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.applicationinsights.inputs.MyWorkbookManagedIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.applicationinsights.ProactiveDetectionConfigurationArgs.Builder)
    /**
     * @param ruleDefinitions Static definitions of the ProactiveDetection configuration rule (same values for all components).
     * @return builder
     */
    inline def ruleDefinitions(args: Endofunction[com.pulumi.azurenative.applicationinsights.inputs.ApplicationInsightsComponentProactiveDetectionConfigurationPropertiesRuleDefinitionsArgs.Builder]):
        com.pulumi.azurenative.applicationinsights.ProactiveDetectionConfigurationArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.applicationinsights.inputs.ApplicationInsightsComponentProactiveDetectionConfigurationPropertiesRuleDefinitionsArgs.builder
      builder.ruleDefinitions(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.applicationinsights.WebTestArgs.Builder)
    /**
     * @param configuration An XML configuration specification for a WebTest.
     * @return builder
     */
    inline def configuration(args: Endofunction[com.pulumi.azurenative.applicationinsights.inputs.WebTestPropertiesConfigurationArgs.Builder]):
        com.pulumi.azurenative.applicationinsights.WebTestArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.applicationinsights.inputs.WebTestPropertiesConfigurationArgs.builder
      builder.configuration(args(argsBuilder).build)

    /**
     * @param locations A list of where to physically run the tests from to give global coverage for accessibility of your application.
     * @return builder
     */
    inline def locations(args: Endofunction[com.pulumi.azurenative.applicationinsights.inputs.WebTestGeolocationArgs.Builder]*):
        com.pulumi.azurenative.applicationinsights.WebTestArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.applicationinsights.inputs.WebTestGeolocationArgs.builder
      builder.locations(args.map(_(argsBuilder).build)*)

    /**
     * @param request The collection of request properties
     * @return builder
     */
    inline def request(args: Endofunction[com.pulumi.azurenative.applicationinsights.inputs.WebTestPropertiesRequestArgs.Builder]):
        com.pulumi.azurenative.applicationinsights.WebTestArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.applicationinsights.inputs.WebTestPropertiesRequestArgs.builder
      builder.request(args(argsBuilder).build)

    /**
     * @param validationRules The collection of validation rule properties
     * @return builder
     */
    inline def validationRules(args: Endofunction[com.pulumi.azurenative.applicationinsights.inputs.WebTestPropertiesValidationRulesArgs.Builder]):
        com.pulumi.azurenative.applicationinsights.WebTestArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.applicationinsights.inputs.WebTestPropertiesValidationRulesArgs.builder
      builder.validationRules(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.applicationinsights.WorkbookArgs.Builder)
    /**
     * @param identity Identity used for BYOS
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.applicationinsights.inputs.WorkbookResourceIdentityArgs.Builder]):
        com.pulumi.azurenative.applicationinsights.WorkbookArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.applicationinsights.inputs.WorkbookResourceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.applicationinsights.WorkbookTemplateArgs.Builder)
    /**
     * @param galleries Workbook galleries supported by the template.
     * @return builder
     */
    inline def galleries(args: Endofunction[com.pulumi.azurenative.applicationinsights.inputs.WorkbookTemplateGalleryArgs.Builder]*):
        com.pulumi.azurenative.applicationinsights.WorkbookTemplateArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.applicationinsights.inputs.WorkbookTemplateGalleryArgs.builder
      builder.galleries(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.applicationinsights.inputs.WebTestPropertiesRequestArgs.Builder)
    /**
     * @param headers List of headers and their values to add to the WebTest call.
     * @return builder
     */
    inline def headers(args: Endofunction[com.pulumi.azurenative.applicationinsights.inputs.HeaderFieldArgs.Builder]*):
        com.pulumi.azurenative.applicationinsights.inputs.WebTestPropertiesRequestArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.applicationinsights.inputs.HeaderFieldArgs.builder
      builder.headers(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.applicationinsights.inputs.WebTestPropertiesValidationRulesArgs.Builder)
    /**
     * @param contentValidation The collection of content validation properties
     * @return builder
     */
    inline def contentValidation(args: Endofunction[com.pulumi.azurenative.applicationinsights.inputs.WebTestPropertiesValidationRulesContentValidationArgs.Builder]):
        com.pulumi.azurenative.applicationinsights.inputs.WebTestPropertiesValidationRulesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.applicationinsights.inputs.WebTestPropertiesValidationRulesContentValidationArgs.builder
      builder.contentValidation(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.applicationinsights.inputs.WorkbookTemplateLocalizedGalleryArgs.Builder)
    /**
     * @param galleries Workbook galleries supported by the template.
     * @return builder
     */
    inline def galleries(args: Endofunction[com.pulumi.azurenative.applicationinsights.inputs.WorkbookTemplateGalleryArgs.Builder]*):
        com.pulumi.azurenative.applicationinsights.inputs.WorkbookTemplateLocalizedGalleryArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.applicationinsights.inputs.WorkbookTemplateGalleryArgs.builder
      builder.galleries(args.map(_(argsBuilder).build)*)
