package org.ukiba.ko_pulumi
package azurenative

object marketplace_ext:
  extension (builder: com.pulumi.azurenative.marketplace.PrivateStoreCollectionOfferArgs.Builder)
    /**
     * @param plans Offer plans
     * @return builder
     */
    inline def plans(args: Endofunction[com.pulumi.azurenative.marketplace.inputs.PlanArgs.Builder]*):
        com.pulumi.azurenative.marketplace.PrivateStoreCollectionOfferArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.marketplace.inputs.PlanArgs.builder
      builder.plans(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.marketplace.UserSolutionArgs.Builder)
    inline def products(args: Endofunction[com.pulumi.azurenative.marketplace.inputs.ProductArgs.Builder]*):
        com.pulumi.azurenative.marketplace.UserSolutionArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.marketplace.inputs.ProductArgs.builder
      builder.products(args.map(_(argsBuilder).build)*)
