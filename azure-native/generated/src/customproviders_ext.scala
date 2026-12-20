package org.ukiba.ko_pulumi
package azurenative

object customproviders_ext:
  extension (builder: com.pulumi.azurenative.customproviders.CustomResourceProviderArgs.Builder)
    /**
     * @param actions A list of actions that the custom resource provider implements.
     * @return builder
     */
    inline def actions(args: Endofunction[com.pulumi.azurenative.customproviders.inputs.CustomRPActionRouteDefinitionArgs.Builder]*):
        com.pulumi.azurenative.customproviders.CustomResourceProviderArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.customproviders.inputs.CustomRPActionRouteDefinitionArgs.builder
      builder.actions(args.map(_(argsBuilder).build)*)

    /**
     * @param resourceTypes A list of resource types that the custom resource provider implements.
     * @return builder
     */
    inline def resourceTypes(args: Endofunction[com.pulumi.azurenative.customproviders.inputs.CustomRPResourceTypeRouteDefinitionArgs.Builder]*):
        com.pulumi.azurenative.customproviders.CustomResourceProviderArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.customproviders.inputs.CustomRPResourceTypeRouteDefinitionArgs.builder
      builder.resourceTypes(args.map(_(argsBuilder).build)*)

    /**
     * @param validations A list of validations to run on the custom resource provider&#39;s requests.
     * @return builder
     */
    inline def validations(args: Endofunction[com.pulumi.azurenative.customproviders.inputs.CustomRPValidationsArgs.Builder]*):
        com.pulumi.azurenative.customproviders.CustomResourceProviderArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.customproviders.inputs.CustomRPValidationsArgs.builder
      builder.validations(args.map(_(argsBuilder).build)*)
