package org.ukiba.ko_pulumi
package azurenative

object billing_ext:
  extension (builder: com.pulumi.azurenative.billing.AssociatedTenantArgs.Builder)
    /**
     * @param properties An associated tenant.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.billing.inputs.AssociatedTenantPropertiesArgs.Builder]):
        com.pulumi.azurenative.billing.AssociatedTenantArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.billing.inputs.AssociatedTenantPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.billing.BillingProfileArgs.Builder)
    /**
     * @param properties A billing profile.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.billing.inputs.BillingProfilePropertiesArgs.Builder]):
        com.pulumi.azurenative.billing.BillingProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.billing.inputs.BillingProfilePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.billing.BillingRoleAssignmentByBillingAccountArgs.Builder)
    /**
     * @param properties The properties of the billing role assignment.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.billing.inputs.BillingRoleAssignmentPropertiesArgs.Builder]):
        com.pulumi.azurenative.billing.BillingRoleAssignmentByBillingAccountArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.billing.inputs.BillingRoleAssignmentPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.billing.BillingRoleAssignmentByDepartmentArgs.Builder)
    /**
     * @param properties The properties of the billing role assignment.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.billing.inputs.BillingRoleAssignmentPropertiesArgs.Builder]):
        com.pulumi.azurenative.billing.BillingRoleAssignmentByDepartmentArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.billing.inputs.BillingRoleAssignmentPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.billing.BillingRoleAssignmentByEnrollmentAccountArgs.Builder)
    /**
     * @param properties The properties of the billing role assignment.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.billing.inputs.BillingRoleAssignmentPropertiesArgs.Builder]):
        com.pulumi.azurenative.billing.BillingRoleAssignmentByEnrollmentAccountArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.billing.inputs.BillingRoleAssignmentPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.billing.InvoiceSectionArgs.Builder)
    /**
     * @param properties An invoice section.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.billing.inputs.InvoiceSectionPropertiesArgs.Builder]):
        com.pulumi.azurenative.billing.InvoiceSectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.billing.inputs.InvoiceSectionPropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.billing.inputs.BillingProfilePropertiesArgs.Builder)
    /**
     * @param billTo Billing address.
     * @return builder
     */
    inline def billTo(args: Endofunction[com.pulumi.azurenative.billing.inputs.BillingProfilePropertiesBillToArgs.Builder]):
        com.pulumi.azurenative.billing.inputs.BillingProfilePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.billing.inputs.BillingProfilePropertiesBillToArgs.builder
      builder.billTo(args(argsBuilder).build)

    /**
     * @param currentPaymentTerm The current payment term of the billing profile.
     * @return builder
     */
    inline def currentPaymentTerm(args: Endofunction[com.pulumi.azurenative.billing.inputs.BillingProfilePropertiesCurrentPaymentTermArgs.Builder]):
        com.pulumi.azurenative.billing.inputs.BillingProfilePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.billing.inputs.BillingProfilePropertiesCurrentPaymentTermArgs.builder
      builder.currentPaymentTerm(args(argsBuilder).build)

    /**
     * @param enabledAzurePlans Information about the enabled azure plans.
     * @return builder
     */
    inline def enabledAzurePlans(args: Endofunction[com.pulumi.azurenative.billing.inputs.AzurePlanArgs.Builder]*):
        com.pulumi.azurenative.billing.inputs.BillingProfilePropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.billing.inputs.AzurePlanArgs.builder
      builder.enabledAzurePlans(args.map(_(argsBuilder).build)*)

    /**
     * @param indirectRelationshipInfo Identifies the billing profile that is linked to another billing profile in indirect purchase motion.
     * @return builder
     */
    inline def indirectRelationshipInfo(args: Endofunction[com.pulumi.azurenative.billing.inputs.BillingProfilePropertiesIndirectRelationshipInfoArgs.Builder]):
        com.pulumi.azurenative.billing.inputs.BillingProfilePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.billing.inputs.BillingProfilePropertiesIndirectRelationshipInfoArgs.builder
      builder.indirectRelationshipInfo(args(argsBuilder).build)

    /**
     * @param shipTo The default address where the products are shipped, or the services are being used. If a ship to is not specified for a product or a subscription, then this address will be used.
     * @return builder
     */
    inline def shipTo(args: Endofunction[com.pulumi.azurenative.billing.inputs.BillingProfilePropertiesShipToArgs.Builder]):
        com.pulumi.azurenative.billing.inputs.BillingProfilePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.billing.inputs.BillingProfilePropertiesShipToArgs.builder
      builder.shipTo(args(argsBuilder).build)

    /**
     * @param soldTo The address of the individual or organization that is responsible for the billing account.
     * @return builder
     */
    inline def soldTo(args: Endofunction[com.pulumi.azurenative.billing.inputs.BillingProfilePropertiesSoldToArgs.Builder]):
        com.pulumi.azurenative.billing.inputs.BillingProfilePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.billing.inputs.BillingProfilePropertiesSoldToArgs.builder
      builder.soldTo(args(argsBuilder).build)
