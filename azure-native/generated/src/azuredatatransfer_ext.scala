package org.ukiba.ko_pulumi
package azurenative

object azuredatatransfer_ext:
  extension (builder: com.pulumi.azurenative.azuredatatransfer.ConnectionArgs.Builder)
    /**
     * @param properties Properties of connection
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.azuredatatransfer.inputs.ConnectionPropertiesArgs.Builder]):
        com.pulumi.azurenative.azuredatatransfer.ConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azuredatatransfer.inputs.ConnectionPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azuredatatransfer.FlowArgs.Builder)
    /**
     * @param identity The managed identity of the flow resource, if configured.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.azuredatatransfer.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.azuredatatransfer.FlowArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azuredatatransfer.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param plan Plan for the resource.
     * @return builder
     */
    inline def plan(args: Endofunction[com.pulumi.azurenative.azuredatatransfer.inputs.PlanArgs.Builder]):
        com.pulumi.azurenative.azuredatatransfer.FlowArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azuredatatransfer.inputs.PlanArgs.builder
      builder.plan(args(argsBuilder).build)

    /**
     * @param properties Properties of flow
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.azuredatatransfer.inputs.FlowPropertiesArgs.Builder]):
        com.pulumi.azurenative.azuredatatransfer.FlowArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azuredatatransfer.inputs.FlowPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azuredatatransfer.FlowProfileArgs.Builder)
    /**
     * @param identity The managed service identities assigned to this resource.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.azuredatatransfer.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.azuredatatransfer.FlowProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azuredatatransfer.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param properties The set of configuration properties that define the behavior and rules of the FlowProfile.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.azuredatatransfer.inputs.FlowProfilePropertiesArgs.Builder]):
        com.pulumi.azurenative.azuredatatransfer.FlowProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azuredatatransfer.inputs.FlowProfilePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azuredatatransfer.PipelineArgs.Builder)
    /**
     * @param properties Properties of pipeline
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.azuredatatransfer.inputs.PipelinePropertiesArgs.Builder]):
        com.pulumi.azurenative.azuredatatransfer.PipelineArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azuredatatransfer.inputs.PipelinePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azuredatatransfer.inputs.ConnectionPropertiesArgs.Builder)
    /**
     * @param schemas The schemas for this connection
     * @return builder
     */
    inline def schemas(args: Endofunction[com.pulumi.azurenative.azuredatatransfer.inputs.SchemaArgs.Builder]*):
        com.pulumi.azurenative.azuredatatransfer.inputs.ConnectionPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.azuredatatransfer.inputs.SchemaArgs.builder
      builder.schemas(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.azuredatatransfer.inputs.FlowProfilePropertiesArgs.Builder)
    /**
     * @param rulesets A set of configurable rulesets applied to this FlowProfile.
     * @return builder
     */
    inline def rulesets(args: Endofunction[com.pulumi.azurenative.azuredatatransfer.inputs.FlowProfileRulesetsArgs.Builder]):
        com.pulumi.azurenative.azuredatatransfer.inputs.FlowProfilePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azuredatatransfer.inputs.FlowProfileRulesetsArgs.builder
      builder.rulesets(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azuredatatransfer.inputs.FlowProfileRulesetsArgs.Builder)
    /**
     * @param antivirus Antivirus scanning rules for replicated data.
     * @return builder
     */
    inline def antivirus(args: Endofunction[com.pulumi.azurenative.azuredatatransfer.inputs.AntivirusRulesetArgs.Builder]):
        com.pulumi.azurenative.azuredatatransfer.inputs.FlowProfileRulesetsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azuredatatransfer.inputs.AntivirusRulesetArgs.builder
      builder.antivirus(args(argsBuilder).build)

    /**
     * @param archives Rules for handling archive files during replication.
     * @return builder
     */
    inline def archives(args: Endofunction[com.pulumi.azurenative.azuredatatransfer.inputs.ArchiveRulesetArgs.Builder]):
        com.pulumi.azurenative.azuredatatransfer.inputs.FlowProfileRulesetsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azuredatatransfer.inputs.ArchiveRulesetArgs.builder
      builder.archives(args(argsBuilder).build)

    /**
     * @param dataSize Rules that enforce minimum and maximum data size limits.
     * @return builder
     */
    inline def dataSize(args: Endofunction[com.pulumi.azurenative.azuredatatransfer.inputs.DataSizeRulesetArgs.Builder]):
        com.pulumi.azurenative.azuredatatransfer.inputs.FlowProfileRulesetsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azuredatatransfer.inputs.DataSizeRulesetArgs.builder
      builder.dataSize(args(argsBuilder).build)

    /**
     * @param mimeFilters Rules for filtering files based on MIME types.
     * @return builder
     */
    inline def mimeFilters(args: Endofunction[com.pulumi.azurenative.azuredatatransfer.inputs.MimeFilterRulesetArgs.Builder]):
        com.pulumi.azurenative.azuredatatransfer.inputs.FlowProfileRulesetsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azuredatatransfer.inputs.MimeFilterRulesetArgs.builder
      builder.mimeFilters(args(argsBuilder).build)

    /**
     * @param textMatching Rules for detecting and blocking specific text patterns.
     * @return builder
     */
    inline def textMatching(args: Endofunction[com.pulumi.azurenative.azuredatatransfer.inputs.TextMatchingRulesetArgs.Builder]):
        com.pulumi.azurenative.azuredatatransfer.inputs.FlowProfileRulesetsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azuredatatransfer.inputs.TextMatchingRulesetArgs.builder
      builder.textMatching(args(argsBuilder).build)

    /**
     * @param xmlFilters Rules for filtering XML content using XSD schemas.
     * @return builder
     */
    inline def xmlFilters(args: Endofunction[com.pulumi.azurenative.azuredatatransfer.inputs.XmlFilterRulesetArgs.Builder]):
        com.pulumi.azurenative.azuredatatransfer.inputs.FlowProfileRulesetsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azuredatatransfer.inputs.XmlFilterRulesetArgs.builder
      builder.xmlFilters(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azuredatatransfer.inputs.FlowPropertiesArgs.Builder)
    /**
     * @param connection The connection associated with this flow
     * @return builder
     */
    inline def connection(args: Endofunction[com.pulumi.azurenative.azuredatatransfer.inputs.SelectedResourceArgs.Builder]):
        com.pulumi.azurenative.azuredatatransfer.inputs.FlowPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azuredatatransfer.inputs.SelectedResourceArgs.builder
      builder.connection(args(argsBuilder).build)

    /**
     * @param messagingOptions The messaging options for this flow
     * @return builder
     */
    inline def messagingOptions(args: Endofunction[com.pulumi.azurenative.azuredatatransfer.inputs.MessagingOptionsArgs.Builder]):
        com.pulumi.azurenative.azuredatatransfer.inputs.FlowPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azuredatatransfer.inputs.MessagingOptionsArgs.builder
      builder.messagingOptions(args(argsBuilder).build)

    /**
     * @param schema The selected schema for this flow
     * @return builder
     */
    inline def schema(args: Endofunction[com.pulumi.azurenative.azuredatatransfer.inputs.SchemaArgs.Builder]):
        com.pulumi.azurenative.azuredatatransfer.inputs.FlowPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azuredatatransfer.inputs.SchemaArgs.builder
      builder.schema(args(argsBuilder).build)

    /**
     * @param sourceAddresses The source IP address and CIDR ranges of the stream
     * @return builder
     */
    inline def sourceAddresses(args: Endofunction[com.pulumi.azurenative.azuredatatransfer.inputs.StreamSourceAddressesArgs.Builder]):
        com.pulumi.azurenative.azuredatatransfer.inputs.FlowPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.azuredatatransfer.inputs.StreamSourceAddressesArgs.builder
      builder.sourceAddresses(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.azuredatatransfer.inputs.MimeFilterRulesetArgs.Builder)
    /**
     * @param filters Defines the Media types (f.k.a MIME types) and associated file extensions to be filtered. For more detail, please refer to the MimeTypeFiler model.
     * @return builder
     */
    inline def filters(args: Endofunction[com.pulumi.azurenative.azuredatatransfer.inputs.MimeTypeFilterArgs.Builder]*):
        com.pulumi.azurenative.azuredatatransfer.inputs.MimeFilterRulesetArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.azuredatatransfer.inputs.MimeTypeFilterArgs.builder
      builder.filters(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.azuredatatransfer.inputs.PipelinePropertiesArgs.Builder)
    /**
     * @param subscribers Subscribers of this resource
     * @return builder
     */
    inline def subscribers(args: Endofunction[com.pulumi.azurenative.azuredatatransfer.inputs.SubscriberArgs.Builder]*):
        com.pulumi.azurenative.azuredatatransfer.inputs.PipelinePropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.azuredatatransfer.inputs.SubscriberArgs.builder
      builder.subscribers(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.azuredatatransfer.inputs.TextMatchingRulesetArgs.Builder)
    /**
     * @param deny A list of text patterns to block, each with matching rules and case sensitivity options.
     * @return builder
     */
    inline def deny(args: Endofunction[com.pulumi.azurenative.azuredatatransfer.inputs.TextMatchArgs.Builder]*):
        com.pulumi.azurenative.azuredatatransfer.inputs.TextMatchingRulesetArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.azuredatatransfer.inputs.TextMatchArgs.builder
      builder.deny(args.map(_(argsBuilder).build)*)
