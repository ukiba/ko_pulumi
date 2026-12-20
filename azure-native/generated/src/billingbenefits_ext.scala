package org.ukiba.ko_pulumi
package azurenative

object billingbenefits_ext:
  extension (builder: com.pulumi.azurenative.billingbenefits.ConditionalCreditArgs.Builder)
    /**
     * @param identity Managed service identity (system assigned and/or user assigned identities)
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.billingbenefits.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.billingbenefits.ConditionalCreditArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.billingbenefits.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param plan Plan for the resource.
     * @return builder
     */
    inline def plan(args: Endofunction[com.pulumi.azurenative.billingbenefits.inputs.PlanArgs.Builder]):
        com.pulumi.azurenative.billingbenefits.ConditionalCreditArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.billingbenefits.inputs.PlanArgs.builder
      builder.plan(args(argsBuilder).build)

    /**
     * @param sku The resource model definition representing SKU
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.billingbenefits.inputs.SkuArgs.Builder]):
        com.pulumi.azurenative.billingbenefits.ConditionalCreditArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.billingbenefits.inputs.SkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.billingbenefits.CreditArgs.Builder)
    /**
     * @param breakdown Credit line-items/milestones/no-charge services breakdown
     * @return builder
     */
    inline def breakdown(args: Endofunction[com.pulumi.azurenative.billingbenefits.inputs.CreditBreakdownItemArgs.Builder]*):
        com.pulumi.azurenative.billingbenefits.CreditArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.billingbenefits.inputs.CreditBreakdownItemArgs.builder
      builder.breakdown(args.map(_(argsBuilder).build)*)

    /**
     * @param credit The entire investment amount for the credit contract, including currency and amount
     * @return builder
     */
    inline def credit(args: Endofunction[com.pulumi.azurenative.billingbenefits.inputs.CommitmentArgs.Builder]):
        com.pulumi.azurenative.billingbenefits.CreditArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.billingbenefits.inputs.CommitmentArgs.builder
      builder.credit(args(argsBuilder).build)

    /**
     * @param identity Managed service identity (system assigned and/or user assigned identities)
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.billingbenefits.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.billingbenefits.CreditArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.billingbenefits.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param plan Plan for the resource.
     * @return builder
     */
    inline def plan(args: Endofunction[com.pulumi.azurenative.billingbenefits.inputs.PlanArgs.Builder]):
        com.pulumi.azurenative.billingbenefits.CreditArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.billingbenefits.inputs.PlanArgs.builder
      builder.plan(args(argsBuilder).build)

    /**
     * @param policies Credit breakdown item representing a milestone, line-item, or no-charge service
     * @return builder
     */
    inline def policies(args: Endofunction[com.pulumi.azurenative.billingbenefits.inputs.CreditPoliciesArgs.Builder]):
        com.pulumi.azurenative.billingbenefits.CreditArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.billingbenefits.inputs.CreditPoliciesArgs.builder
      builder.policies(args(argsBuilder).build)

    /**
     * @param reason The reason for the credit. Not required if not applicable.
     * @return builder
     */
    inline def reason(args: Endofunction[com.pulumi.azurenative.billingbenefits.inputs.CreditReasonArgs.Builder]):
        com.pulumi.azurenative.billingbenefits.CreditArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.billingbenefits.inputs.CreditReasonArgs.builder
      builder.reason(args(argsBuilder).build)

    /**
     * @param sku The resource model definition representing SKU
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.billingbenefits.inputs.SkuArgs.Builder]):
        com.pulumi.azurenative.billingbenefits.CreditArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.billingbenefits.inputs.SkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.billingbenefits.DiscountArgs.Builder)
    /**
     * @param identity Managed service identity (system assigned and/or user assigned identities)
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.billingbenefits.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.billingbenefits.DiscountArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.billingbenefits.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param plan Plan for the resource.
     * @return builder
     */
    inline def plan(args: Endofunction[com.pulumi.azurenative.billingbenefits.inputs.PlanArgs.Builder]):
        com.pulumi.azurenative.billingbenefits.DiscountArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.billingbenefits.inputs.PlanArgs.builder
      builder.plan(args(argsBuilder).build)

    /**
     * @param sku The resource model definition representing SKU
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.billingbenefits.inputs.SkuArgs.Builder]):
        com.pulumi.azurenative.billingbenefits.DiscountArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.billingbenefits.inputs.SkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.billingbenefits.FreeServiceArgs.Builder)
    /**
     * @param identity Managed service identity (system assigned and/or user assigned identities)
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.billingbenefits.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.billingbenefits.FreeServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.billingbenefits.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param plan Plan for the resource.
     * @return builder
     */
    inline def plan(args: Endofunction[com.pulumi.azurenative.billingbenefits.inputs.PlanArgs.Builder]):
        com.pulumi.azurenative.billingbenefits.FreeServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.billingbenefits.inputs.PlanArgs.builder
      builder.plan(args(argsBuilder).build)

    /**
     * @param sku The resource model definition representing SKU
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.billingbenefits.inputs.SkuArgs.Builder]):
        com.pulumi.azurenative.billingbenefits.FreeServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.billingbenefits.inputs.SkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.billingbenefits.MaccArgs.Builder)
    /**
     * @param automaticShortfallSuppressReason Optional field to record suppression reason for automatic shortfall.
     * @return builder
     */
    inline def automaticShortfallSuppressReason(args: Endofunction[com.pulumi.azurenative.billingbenefits.inputs.AutomaticShortfallSuppressReasonArgs.Builder]):
        com.pulumi.azurenative.billingbenefits.MaccArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.billingbenefits.inputs.AutomaticShortfallSuppressReasonArgs.builder
      builder.automaticShortfallSuppressReason(args(argsBuilder).build)

    /**
     * @param commitment Commitment towards the benefit.
     * @return builder
     */
    inline def commitment(args: Endofunction[com.pulumi.azurenative.billingbenefits.inputs.CommitmentArgs.Builder]):
        com.pulumi.azurenative.billingbenefits.MaccArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.billingbenefits.inputs.CommitmentArgs.builder
      builder.commitment(args(argsBuilder).build)

    /**
     * @param identity Managed service identity (system assigned and/or user assigned identities)
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.billingbenefits.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.billingbenefits.MaccArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.billingbenefits.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param milestones List of milestones associated with this MACC.
     * @return builder
     */
    inline def milestones(args: Endofunction[com.pulumi.azurenative.billingbenefits.inputs.MaccMilestoneArgs.Builder]*):
        com.pulumi.azurenative.billingbenefits.MaccArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.billingbenefits.inputs.MaccMilestoneArgs.builder
      builder.milestones(args.map(_(argsBuilder).build)*)

    /**
     * @param plan Plan for the resource.
     * @return builder
     */
    inline def plan(args: Endofunction[com.pulumi.azurenative.billingbenefits.inputs.PlanArgs.Builder]):
        com.pulumi.azurenative.billingbenefits.MaccArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.billingbenefits.inputs.PlanArgs.builder
      builder.plan(args(argsBuilder).build)

    /**
     * @param shortfall MACC shortfall
     * @return builder
     */
    inline def shortfall(args: Endofunction[com.pulumi.azurenative.billingbenefits.inputs.ShortfallArgs.Builder]):
        com.pulumi.azurenative.billingbenefits.MaccArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.billingbenefits.inputs.ShortfallArgs.builder
      builder.shortfall(args(argsBuilder).build)

    /**
     * @param sku The resource model definition representing SKU
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.billingbenefits.inputs.SkuArgs.Builder]):
        com.pulumi.azurenative.billingbenefits.MaccArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.billingbenefits.inputs.SkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.billingbenefits.SourceArgs.Builder)
    /**
     * @param credit Commitment towards the benefit.
     * @return builder
     */
    inline def credit(args: Endofunction[com.pulumi.azurenative.billingbenefits.inputs.CommitmentArgs.Builder]):
        com.pulumi.azurenative.billingbenefits.SourceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.billingbenefits.inputs.CommitmentArgs.builder
      builder.credit(args(argsBuilder).build)

    /**
     * @param identity Managed service identity (system assigned and/or user assigned identities)
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.billingbenefits.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.billingbenefits.SourceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.billingbenefits.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param plan Plan for the resource.
     * @return builder
     */
    inline def plan(args: Endofunction[com.pulumi.azurenative.billingbenefits.inputs.PlanArgs.Builder]):
        com.pulumi.azurenative.billingbenefits.SourceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.billingbenefits.inputs.PlanArgs.builder
      builder.plan(args(argsBuilder).build)

    /**
     * @param sku The resource model definition representing SKU
     * @return builder
     */
    inline def sku(args: Endofunction[com.pulumi.azurenative.billingbenefits.inputs.SkuArgs.Builder]):
        com.pulumi.azurenative.billingbenefits.SourceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.billingbenefits.inputs.SkuArgs.builder
      builder.sku(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.billingbenefits.inputs.AwardArgs.Builder)
    /**
     * @param credit Credit amount to be awarded
     * @return builder
     */
    inline def credit(args: Endofunction[com.pulumi.azurenative.billingbenefits.inputs.CommitmentArgs.Builder]):
        com.pulumi.azurenative.billingbenefits.inputs.AwardArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.billingbenefits.inputs.CommitmentArgs.builder
      builder.credit(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.billingbenefits.inputs.ConditionalCreditMilestoneArgs.Builder)
    /**
     * @param award Award details for this milestone (only present for primary conditional credits)
     * @return builder
     */
    inline def award(args: Endofunction[com.pulumi.azurenative.billingbenefits.inputs.AwardArgs.Builder]):
        com.pulumi.azurenative.billingbenefits.inputs.ConditionalCreditMilestoneArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.billingbenefits.inputs.AwardArgs.builder
      builder.award(args(argsBuilder).build)

    /**
     * @param spendTarget Spend target for this milestone
     * @return builder
     */
    inline def spendTarget(args: Endofunction[com.pulumi.azurenative.billingbenefits.inputs.PriceArgs.Builder]):
        com.pulumi.azurenative.billingbenefits.inputs.ConditionalCreditMilestoneArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.billingbenefits.inputs.PriceArgs.builder
      builder.spendTarget(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.billingbenefits.inputs.CreditBreakdownItemArgs.Builder)
    /**
     * @param allocation Allocation details including currency and amount for this breakdown item
     * @return builder
     */
    inline def allocation(args: Endofunction[com.pulumi.azurenative.billingbenefits.inputs.CommitmentArgs.Builder]):
        com.pulumi.azurenative.billingbenefits.inputs.CreditBreakdownItemArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.billingbenefits.inputs.CommitmentArgs.builder
      builder.allocation(args(argsBuilder).build)

    /**
     * @param dimensions Key-value pairs for additional parameters and metadata
     * @return builder
     */
    inline def dimensions(args: Endofunction[com.pulumi.azurenative.billingbenefits.inputs.CreditDimensionArgs.Builder]*):
        com.pulumi.azurenative.billingbenefits.inputs.CreditBreakdownItemArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.billingbenefits.inputs.CreditDimensionArgs.builder
      builder.dimensions(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.billingbenefits.inputs.CustomPricePropertiesArgs.Builder)
    /**
     * @param catalogClaims The set of BigCat claims. Validation: Required. Must contain AgreementType, NationalCloud, and PricingAudience claims. Additionally requires AccessPass claim when creating custom price with action == consume on the pricing instructions.
     * @return builder
     */
    inline def catalogClaims(args: Endofunction[com.pulumi.azurenative.billingbenefits.inputs.CatalogClaimsItemArgs.Builder]*):
        com.pulumi.azurenative.billingbenefits.inputs.CustomPricePropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.billingbenefits.inputs.CatalogClaimsItemArgs.builder
      builder.catalogClaims(args.map(_(argsBuilder).build)*)

    /**
     * @param marketSetPrices The set of market set prices of the priceable node. Validation: Required. Must contain at least one element.
     * @return builder
     */
    inline def marketSetPrices(args: Endofunction[com.pulumi.azurenative.billingbenefits.inputs.MarketSetPricesItemsArgs.Builder]*):
        com.pulumi.azurenative.billingbenefits.inputs.CustomPricePropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.billingbenefits.inputs.MarketSetPricesItemsArgs.builder
      builder.marketSetPrices(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.billingbenefits.inputs.DiscountCustomPriceArgs.Builder)
    /**
     * @param conditions Array of conditions for the discount. Validation: Optional. Maximum length is 1000.
     * @return builder
     */
    inline def conditions(args: Endofunction[com.pulumi.azurenative.billingbenefits.inputs.ConditionsItemArgs.Builder]*):
        com.pulumi.azurenative.billingbenefits.inputs.DiscountCustomPriceArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.billingbenefits.inputs.ConditionsItemArgs.builder
      builder.conditions(args.map(_(argsBuilder).build)*)

    /**
     * @param customPriceProperties Custom price properties for a given discount.
     * @return builder
     */
    inline def customPriceProperties(args: Endofunction[com.pulumi.azurenative.billingbenefits.inputs.CustomPricePropertiesArgs.Builder]):
        com.pulumi.azurenative.billingbenefits.inputs.DiscountCustomPriceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.billingbenefits.inputs.CustomPricePropertiesArgs.builder
      builder.customPriceProperties(args(argsBuilder).build)

    /**
     * @param priceGuaranteeProperties Set only in price guarantee scenario.
     * @return builder
     */
    inline def priceGuaranteeProperties(args: Endofunction[com.pulumi.azurenative.billingbenefits.inputs.PriceGuaranteePropertiesArgs.Builder]):
        com.pulumi.azurenative.billingbenefits.inputs.DiscountCustomPriceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.billingbenefits.inputs.PriceGuaranteePropertiesArgs.builder
      builder.priceGuaranteeProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.billingbenefits.inputs.DiscountCustomPriceMultiCurrencyArgs.Builder)
    /**
     * @param conditions Array of conditions for the discount. Validation: Optional. Maximum length is 1000.
     * @return builder
     */
    inline def conditions(args: Endofunction[com.pulumi.azurenative.billingbenefits.inputs.ConditionsItemArgs.Builder]*):
        com.pulumi.azurenative.billingbenefits.inputs.DiscountCustomPriceMultiCurrencyArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.billingbenefits.inputs.ConditionsItemArgs.builder
      builder.conditions(args.map(_(argsBuilder).build)*)

    /**
     * @param customPriceProperties Custom price properties for a given discount.
     * @return builder
     */
    inline def customPriceProperties(args: Endofunction[com.pulumi.azurenative.billingbenefits.inputs.CustomPricePropertiesArgs.Builder]):
        com.pulumi.azurenative.billingbenefits.inputs.DiscountCustomPriceMultiCurrencyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.billingbenefits.inputs.CustomPricePropertiesArgs.builder
      builder.customPriceProperties(args(argsBuilder).build)

    /**
     * @param priceGuaranteeProperties Set only in price guarantee scenario.
     * @return builder
     */
    inline def priceGuaranteeProperties(args: Endofunction[com.pulumi.azurenative.billingbenefits.inputs.PriceGuaranteePropertiesArgs.Builder]):
        com.pulumi.azurenative.billingbenefits.inputs.DiscountCustomPriceMultiCurrencyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.billingbenefits.inputs.PriceGuaranteePropertiesArgs.builder
      builder.priceGuaranteeProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.billingbenefits.inputs.DiscountProductArgs.Builder)
    /**
     * @param conditions Array of conditions for the discount. Validation: Optional. Maximum length is 1000.
     * @return builder
     */
    inline def conditions(args: Endofunction[com.pulumi.azurenative.billingbenefits.inputs.ConditionsItemArgs.Builder]*):
        com.pulumi.azurenative.billingbenefits.inputs.DiscountProductArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.billingbenefits.inputs.ConditionsItemArgs.builder
      builder.conditions(args.map(_(argsBuilder).build)*)

    /**
     * @param priceGuaranteeProperties Set only in price guarantee scenario.
     * @return builder
     */
    inline def priceGuaranteeProperties(args: Endofunction[com.pulumi.azurenative.billingbenefits.inputs.PriceGuaranteePropertiesArgs.Builder]):
        com.pulumi.azurenative.billingbenefits.inputs.DiscountProductArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.billingbenefits.inputs.PriceGuaranteePropertiesArgs.builder
      builder.priceGuaranteeProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.billingbenefits.inputs.DiscountProductFamilyArgs.Builder)
    /**
     * @param conditions Array of conditions for the discount. Validation: Optional. Maximum length is 1000.
     * @return builder
     */
    inline def conditions(args: Endofunction[com.pulumi.azurenative.billingbenefits.inputs.ConditionsItemArgs.Builder]*):
        com.pulumi.azurenative.billingbenefits.inputs.DiscountProductFamilyArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.billingbenefits.inputs.ConditionsItemArgs.builder
      builder.conditions(args.map(_(argsBuilder).build)*)

    /**
     * @param priceGuaranteeProperties Set only in price guarantee scenario.
     * @return builder
     */
    inline def priceGuaranteeProperties(args: Endofunction[com.pulumi.azurenative.billingbenefits.inputs.PriceGuaranteePropertiesArgs.Builder]):
        com.pulumi.azurenative.billingbenefits.inputs.DiscountProductFamilyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.billingbenefits.inputs.PriceGuaranteePropertiesArgs.builder
      builder.priceGuaranteeProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.billingbenefits.inputs.DiscountTypeProductSkuArgs.Builder)
    /**
     * @param conditions Array of conditions for the discount. Validation: Optional. Maximum length is 1000.
     * @return builder
     */
    inline def conditions(args: Endofunction[com.pulumi.azurenative.billingbenefits.inputs.ConditionsItemArgs.Builder]*):
        com.pulumi.azurenative.billingbenefits.inputs.DiscountTypeProductSkuArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.billingbenefits.inputs.ConditionsItemArgs.builder
      builder.conditions(args.map(_(argsBuilder).build)*)

    /**
     * @param priceGuaranteeProperties Set only in price guarantee scenario.
     * @return builder
     */
    inline def priceGuaranteeProperties(args: Endofunction[com.pulumi.azurenative.billingbenefits.inputs.PriceGuaranteePropertiesArgs.Builder]):
        com.pulumi.azurenative.billingbenefits.inputs.DiscountTypeProductSkuArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.billingbenefits.inputs.PriceGuaranteePropertiesArgs.builder
      builder.priceGuaranteeProperties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.billingbenefits.inputs.MaccMilestoneArgs.Builder)
    /**
     * @param automaticShortfallSuppressReason Optional field to record suppression reason for automatic shortfall.
     * @return builder
     */
    inline def automaticShortfallSuppressReason(args: Endofunction[com.pulumi.azurenative.billingbenefits.inputs.AutomaticShortfallSuppressReasonArgs.Builder]):
        com.pulumi.azurenative.billingbenefits.inputs.MaccMilestoneArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.billingbenefits.inputs.AutomaticShortfallSuppressReasonArgs.builder
      builder.automaticShortfallSuppressReason(args(argsBuilder).build)

    /**
     * @param commitment Commitment associated with this milestone.
     * @return builder
     */
    inline def commitment(args: Endofunction[com.pulumi.azurenative.billingbenefits.inputs.PriceArgs.Builder]):
        com.pulumi.azurenative.billingbenefits.inputs.MaccMilestoneArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.billingbenefits.inputs.PriceArgs.builder
      builder.commitment(args(argsBuilder).build)

    /**
     * @param shortfall Details of the shortfall associated with this milestone.
     * @return builder
     */
    inline def shortfall(args: Endofunction[com.pulumi.azurenative.billingbenefits.inputs.ShortfallArgs.Builder]):
        com.pulumi.azurenative.billingbenefits.inputs.MaccMilestoneArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.billingbenefits.inputs.ShortfallArgs.builder
      builder.shortfall(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.billingbenefits.inputs.PrimaryConditionalCreditPropertiesArgs.Builder)
    /**
     * @param milestones List of milestones for this conditional credit (must include awards)
     * @return builder
     */
    inline def milestones(args: Endofunction[com.pulumi.azurenative.billingbenefits.inputs.ConditionalCreditMilestoneArgs.Builder]*):
        com.pulumi.azurenative.billingbenefits.inputs.PrimaryConditionalCreditPropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.billingbenefits.inputs.ConditionalCreditMilestoneArgs.builder
      builder.milestones(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.billingbenefits.inputs.ShortfallArgs.Builder)
    /**
     * @param charge Shortfall amount with grain.
     * @return builder
     */
    inline def charge(args: Endofunction[com.pulumi.azurenative.billingbenefits.inputs.CommitmentArgs.Builder]):
        com.pulumi.azurenative.billingbenefits.inputs.ShortfallArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.billingbenefits.inputs.CommitmentArgs.builder
      builder.charge(args(argsBuilder).build)
