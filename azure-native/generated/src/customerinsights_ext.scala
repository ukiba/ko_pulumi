package org.ukiba.ko_pulumi
package azurenative

object customerinsights_ext:
  extension (builder: com.pulumi.azurenative.customerinsights.ConnectorMappingArgs.Builder)
    /**
     * @param mappingProperties The properties of the mapping.
     * @return builder
     */
    inline def mappingProperties(args: Endofunction[com.pulumi.azurenative.customerinsights.inputs.ConnectorMappingPropertiesArgs.Builder]):
        com.pulumi.azurenative.customerinsights.ConnectorMappingArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.customerinsights.inputs.ConnectorMappingPropertiesArgs.builder
      builder.mappingProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.customerinsights.HubArgs.Builder)
    /**
     * @param hubBillingInfo Billing settings of the hub.
     * @return builder
     */
    inline def hubBillingInfo(args: Endofunction[com.pulumi.azurenative.customerinsights.inputs.HubBillingInfoFormatArgs.Builder]):
        com.pulumi.azurenative.customerinsights.HubArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.customerinsights.inputs.HubBillingInfoFormatArgs.builder
      builder.hubBillingInfo(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.customerinsights.KpiArgs.Builder)
    /**
     * @param aliases The aliases.
     * @return builder
     */
    inline def aliases(args: Endofunction[com.pulumi.azurenative.customerinsights.inputs.KpiAliasArgs.Builder]*):
        com.pulumi.azurenative.customerinsights.KpiArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.customerinsights.inputs.KpiAliasArgs.builder
      builder.aliases(args.map(_(argsBuilder).build)*)

    /**
     * @param extracts The KPI extracts.
     * @return builder
     */
    inline def extracts(args: Endofunction[com.pulumi.azurenative.customerinsights.inputs.KpiExtractArgs.Builder]*):
        com.pulumi.azurenative.customerinsights.KpiArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.customerinsights.inputs.KpiExtractArgs.builder
      builder.extracts(args.map(_(argsBuilder).build)*)

    /**
     * @param thresHolds The KPI thresholds.
     * @return builder
     */
    inline def thresHolds(args: Endofunction[com.pulumi.azurenative.customerinsights.inputs.KpiThresholdsArgs.Builder]):
        com.pulumi.azurenative.customerinsights.KpiArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.customerinsights.inputs.KpiThresholdsArgs.builder
      builder.thresHolds(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.customerinsights.LinkArgs.Builder)
    /**
     * @param mappings The set of properties mappings between the source and target Types.
     * @return builder
     */
    inline def mappings(args: Endofunction[com.pulumi.azurenative.customerinsights.inputs.TypePropertiesMappingArgs.Builder]*):
        com.pulumi.azurenative.customerinsights.LinkArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.customerinsights.inputs.TypePropertiesMappingArgs.builder
      builder.mappings(args.map(_(argsBuilder).build)*)

    /**
     * @param participantPropertyReferences The properties that represent the participating profile.
     * @return builder
     */
    inline def participantPropertyReferences(args: Endofunction[com.pulumi.azurenative.customerinsights.inputs.ParticipantPropertyReferenceArgs.Builder]*):
        com.pulumi.azurenative.customerinsights.LinkArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.customerinsights.inputs.ParticipantPropertyReferenceArgs.builder
      builder.participantPropertyReferences(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.customerinsights.PredictionArgs.Builder)
    /**
     * @param grades The prediction grades.
     * @return builder
     */
    inline def grades(args: Endofunction[com.pulumi.azurenative.customerinsights.inputs.PredictionGradesArgs.Builder]*):
        com.pulumi.azurenative.customerinsights.PredictionArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.customerinsights.inputs.PredictionGradesArgs.builder
      builder.grades(args.map(_(argsBuilder).build)*)

    /**
     * @param mappings Definition of the link mapping of prediction.
     * @return builder
     */
    inline def mappings(args: Endofunction[com.pulumi.azurenative.customerinsights.inputs.PredictionMappingsArgs.Builder]):
        com.pulumi.azurenative.customerinsights.PredictionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.customerinsights.inputs.PredictionMappingsArgs.builder
      builder.mappings(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.customerinsights.ProfileArgs.Builder)
    /**
     * @param fields The properties of the Profile.
     * @return builder
     */
    inline def fields(args: Endofunction[com.pulumi.azurenative.customerinsights.inputs.PropertyDefinitionArgs.Builder]*):
        com.pulumi.azurenative.customerinsights.ProfileArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.customerinsights.inputs.PropertyDefinitionArgs.builder
      builder.fields(args.map(_(argsBuilder).build)*)

    /**
     * @param strongIds The strong IDs.
     * @return builder
     */
    inline def strongIds(args: Endofunction[com.pulumi.azurenative.customerinsights.inputs.StrongIdArgs.Builder]*):
        com.pulumi.azurenative.customerinsights.ProfileArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.customerinsights.inputs.StrongIdArgs.builder
      builder.strongIds(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.customerinsights.RelationshipArgs.Builder)
    /**
     * @param fields The properties of the Relationship.
     * @return builder
     */
    inline def fields(args: Endofunction[com.pulumi.azurenative.customerinsights.inputs.PropertyDefinitionArgs.Builder]*):
        com.pulumi.azurenative.customerinsights.RelationshipArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.customerinsights.inputs.PropertyDefinitionArgs.builder
      builder.fields(args.map(_(argsBuilder).build)*)

    /**
     * @param lookupMappings Optional property to be used to map fields in profile to their strong ids in related profile.
     * @return builder
     */
    inline def lookupMappings(args: Endofunction[com.pulumi.azurenative.customerinsights.inputs.RelationshipTypeMappingArgs.Builder]*):
        com.pulumi.azurenative.customerinsights.RelationshipArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.customerinsights.inputs.RelationshipTypeMappingArgs.builder
      builder.lookupMappings(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.customerinsights.RelationshipLinkArgs.Builder)
    /**
     * @param mappings The mappings between Interaction and Relationship fields.
     * @return builder
     */
    inline def mappings(args: Endofunction[com.pulumi.azurenative.customerinsights.inputs.RelationshipLinkFieldMappingArgs.Builder]*):
        com.pulumi.azurenative.customerinsights.RelationshipLinkArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.customerinsights.inputs.RelationshipLinkFieldMappingArgs.builder
      builder.mappings(args.map(_(argsBuilder).build)*)

    /**
     * @param profilePropertyReferences The property references for the Profile of the Relationship.
     * @return builder
     */
    inline def profilePropertyReferences(args: Endofunction[com.pulumi.azurenative.customerinsights.inputs.ParticipantProfilePropertyReferenceArgs.Builder]*):
        com.pulumi.azurenative.customerinsights.RelationshipLinkArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.customerinsights.inputs.ParticipantProfilePropertyReferenceArgs.builder
      builder.profilePropertyReferences(args.map(_(argsBuilder).build)*)

    /**
     * @param relatedProfilePropertyReferences The property references for the Related Profile of the Relationship.
     * @return builder
     */
    inline def relatedProfilePropertyReferences(args: Endofunction[com.pulumi.azurenative.customerinsights.inputs.ParticipantProfilePropertyReferenceArgs.Builder]*):
        com.pulumi.azurenative.customerinsights.RelationshipLinkArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.customerinsights.inputs.ParticipantProfilePropertyReferenceArgs.builder
      builder.relatedProfilePropertyReferences(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.customerinsights.RoleAssignmentArgs.Builder)
    /**
     * @param conflationPolicies Widget types set for the assignment.
     * @return builder
     */
    inline def conflationPolicies(args: Endofunction[com.pulumi.azurenative.customerinsights.inputs.ResourceSetDescriptionArgs.Builder]):
        com.pulumi.azurenative.customerinsights.RoleAssignmentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.customerinsights.inputs.ResourceSetDescriptionArgs.builder
      builder.conflationPolicies(args(argsBuilder).build)

    /**
     * @param connectors Connectors set for the assignment.
     * @return builder
     */
    inline def connectors(args: Endofunction[com.pulumi.azurenative.customerinsights.inputs.ResourceSetDescriptionArgs.Builder]):
        com.pulumi.azurenative.customerinsights.RoleAssignmentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.customerinsights.inputs.ResourceSetDescriptionArgs.builder
      builder.connectors(args(argsBuilder).build)

    /**
     * @param interactions Interactions set for the assignment.
     * @return builder
     */
    inline def interactions(args: Endofunction[com.pulumi.azurenative.customerinsights.inputs.ResourceSetDescriptionArgs.Builder]):
        com.pulumi.azurenative.customerinsights.RoleAssignmentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.customerinsights.inputs.ResourceSetDescriptionArgs.builder
      builder.interactions(args(argsBuilder).build)

    /**
     * @param kpis Kpis set for the assignment.
     * @return builder
     */
    inline def kpis(args: Endofunction[com.pulumi.azurenative.customerinsights.inputs.ResourceSetDescriptionArgs.Builder]):
        com.pulumi.azurenative.customerinsights.RoleAssignmentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.customerinsights.inputs.ResourceSetDescriptionArgs.builder
      builder.kpis(args(argsBuilder).build)

    /**
     * @param links Links set for the assignment.
     * @return builder
     */
    inline def links(args: Endofunction[com.pulumi.azurenative.customerinsights.inputs.ResourceSetDescriptionArgs.Builder]):
        com.pulumi.azurenative.customerinsights.RoleAssignmentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.customerinsights.inputs.ResourceSetDescriptionArgs.builder
      builder.links(args(argsBuilder).build)

    /**
     * @param principals The principals being assigned to.
     * @return builder
     */
    inline def principals(args: Endofunction[com.pulumi.azurenative.customerinsights.inputs.AssignmentPrincipalArgs.Builder]*):
        com.pulumi.azurenative.customerinsights.RoleAssignmentArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.customerinsights.inputs.AssignmentPrincipalArgs.builder
      builder.principals(args.map(_(argsBuilder).build)*)

    /**
     * @param profiles Profiles set for the assignment.
     * @return builder
     */
    inline def profiles(args: Endofunction[com.pulumi.azurenative.customerinsights.inputs.ResourceSetDescriptionArgs.Builder]):
        com.pulumi.azurenative.customerinsights.RoleAssignmentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.customerinsights.inputs.ResourceSetDescriptionArgs.builder
      builder.profiles(args(argsBuilder).build)

    /**
     * @param relationshipLinks The Role assignments set for the relationship links.
     * @return builder
     */
    inline def relationshipLinks(args: Endofunction[com.pulumi.azurenative.customerinsights.inputs.ResourceSetDescriptionArgs.Builder]):
        com.pulumi.azurenative.customerinsights.RoleAssignmentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.customerinsights.inputs.ResourceSetDescriptionArgs.builder
      builder.relationshipLinks(args(argsBuilder).build)

    /**
     * @param relationships The Role assignments set for the relationships.
     * @return builder
     */
    inline def relationships(args: Endofunction[com.pulumi.azurenative.customerinsights.inputs.ResourceSetDescriptionArgs.Builder]):
        com.pulumi.azurenative.customerinsights.RoleAssignmentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.customerinsights.inputs.ResourceSetDescriptionArgs.builder
      builder.relationships(args(argsBuilder).build)

    /**
     * @param roleAssignments The Role assignments set for the assignment.
     * @return builder
     */
    inline def roleAssignments(args: Endofunction[com.pulumi.azurenative.customerinsights.inputs.ResourceSetDescriptionArgs.Builder]):
        com.pulumi.azurenative.customerinsights.RoleAssignmentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.customerinsights.inputs.ResourceSetDescriptionArgs.builder
      builder.roleAssignments(args(argsBuilder).build)

    /**
     * @param sasPolicies Sas Policies set for the assignment.
     * @return builder
     */
    inline def sasPolicies(args: Endofunction[com.pulumi.azurenative.customerinsights.inputs.ResourceSetDescriptionArgs.Builder]):
        com.pulumi.azurenative.customerinsights.RoleAssignmentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.customerinsights.inputs.ResourceSetDescriptionArgs.builder
      builder.sasPolicies(args(argsBuilder).build)

    /**
     * @param segments The Role assignments set for the assignment.
     * @return builder
     */
    inline def segments(args: Endofunction[com.pulumi.azurenative.customerinsights.inputs.ResourceSetDescriptionArgs.Builder]):
        com.pulumi.azurenative.customerinsights.RoleAssignmentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.customerinsights.inputs.ResourceSetDescriptionArgs.builder
      builder.segments(args(argsBuilder).build)

    /**
     * @param views Views set for the assignment.
     * @return builder
     */
    inline def views(args: Endofunction[com.pulumi.azurenative.customerinsights.inputs.ResourceSetDescriptionArgs.Builder]):
        com.pulumi.azurenative.customerinsights.RoleAssignmentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.customerinsights.inputs.ResourceSetDescriptionArgs.builder
      builder.views(args(argsBuilder).build)

    /**
     * @param widgetTypes Widget types set for the assignment.
     * @return builder
     */
    inline def widgetTypes(args: Endofunction[com.pulumi.azurenative.customerinsights.inputs.ResourceSetDescriptionArgs.Builder]):
        com.pulumi.azurenative.customerinsights.RoleAssignmentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.customerinsights.inputs.ResourceSetDescriptionArgs.builder
      builder.widgetTypes(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.customerinsights.inputs.ConnectorMappingPropertiesArgs.Builder)
    /**
     * @param availability The availability of mapping property.
     * @return builder
     */
    inline def availability(args: Endofunction[com.pulumi.azurenative.customerinsights.inputs.ConnectorMappingAvailabilityArgs.Builder]):
        com.pulumi.azurenative.customerinsights.inputs.ConnectorMappingPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.customerinsights.inputs.ConnectorMappingAvailabilityArgs.builder
      builder.availability(args(argsBuilder).build)

    /**
     * @param completeOperation The operation after import is done.
     * @return builder
     */
    inline def completeOperation(args: Endofunction[com.pulumi.azurenative.customerinsights.inputs.ConnectorMappingCompleteOperationArgs.Builder]):
        com.pulumi.azurenative.customerinsights.inputs.ConnectorMappingPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.customerinsights.inputs.ConnectorMappingCompleteOperationArgs.builder
      builder.completeOperation(args(argsBuilder).build)

    /**
     * @param errorManagement The error management setting for the mapping.
     * @return builder
     */
    inline def errorManagement(args: Endofunction[com.pulumi.azurenative.customerinsights.inputs.ConnectorMappingErrorManagementArgs.Builder]):
        com.pulumi.azurenative.customerinsights.inputs.ConnectorMappingPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.customerinsights.inputs.ConnectorMappingErrorManagementArgs.builder
      builder.errorManagement(args(argsBuilder).build)

    /**
     * @param format The format of mapping property.
     * @return builder
     */
    inline def format(args: Endofunction[com.pulumi.azurenative.customerinsights.inputs.ConnectorMappingFormatArgs.Builder]):
        com.pulumi.azurenative.customerinsights.inputs.ConnectorMappingPropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.customerinsights.inputs.ConnectorMappingFormatArgs.builder
      builder.format(args(argsBuilder).build)

    /**
     * @param structure Ingestion mapping information at property level.
     * @return builder
     */
    inline def structure(args: Endofunction[com.pulumi.azurenative.customerinsights.inputs.ConnectorMappingStructureArgs.Builder]*):
        com.pulumi.azurenative.customerinsights.inputs.ConnectorMappingPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.customerinsights.inputs.ConnectorMappingStructureArgs.builder
      builder.structure(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.customerinsights.inputs.PropertyDefinitionArgs.Builder)
    /**
     * @param enumValidValues Describes valid values for an enum property.
     * @return builder
     */
    inline def enumValidValues(args: Endofunction[com.pulumi.azurenative.customerinsights.inputs.ProfileEnumValidValuesFormatArgs.Builder]*):
        com.pulumi.azurenative.customerinsights.inputs.PropertyDefinitionArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.customerinsights.inputs.ProfileEnumValidValuesFormatArgs.builder
      builder.enumValidValues(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.customerinsights.inputs.RelationshipTypeMappingArgs.Builder)
    /**
     * @param fieldMappings Maps a profile property with the StrongId of related profile. This is an array to support StrongIds that are composite key as well.
     * @return builder
     */
    inline def fieldMappings(args: Endofunction[com.pulumi.azurenative.customerinsights.inputs.RelationshipTypeFieldMappingArgs.Builder]*):
        com.pulumi.azurenative.customerinsights.inputs.RelationshipTypeMappingArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.customerinsights.inputs.RelationshipTypeFieldMappingArgs.builder
      builder.fieldMappings(args.map(_(argsBuilder).build)*)
