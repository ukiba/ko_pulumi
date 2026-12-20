package org.ukiba.ko_pulumi
package azurenative

object recommendationsservice_ext:
  extension (builder: com.pulumi.azurenative.recommendationsservice.AccountArgs.Builder)
    /**
     * @param identity The identity used for the resource.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.recommendationsservice.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.recommendationsservice.AccountArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recommendationsservice.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)

    /**
     * @param properties Account resource properties.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.recommendationsservice.inputs.AccountResourcePropertiesArgs.Builder]):
        com.pulumi.azurenative.recommendationsservice.AccountArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recommendationsservice.inputs.AccountResourcePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.recommendationsservice.ModelingArgs.Builder)
    /**
     * @param properties Modeling resource properties.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.recommendationsservice.inputs.ModelingResourcePropertiesArgs.Builder]):
        com.pulumi.azurenative.recommendationsservice.ModelingArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recommendationsservice.inputs.ModelingResourcePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.recommendationsservice.ServiceEndpointArgs.Builder)
    /**
     * @param properties ServiceEndpoint resource properties.
     * @return builder
     */
    inline def properties(args: Endofunction[com.pulumi.azurenative.recommendationsservice.inputs.ServiceEndpointResourcePropertiesArgs.Builder]):
        com.pulumi.azurenative.recommendationsservice.ServiceEndpointArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recommendationsservice.inputs.ServiceEndpointResourcePropertiesArgs.builder
      builder.properties(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.recommendationsservice.inputs.AccountResourcePropertiesArgs.Builder)
    /**
     * @param cors The list of CORS details.
     * @return builder
     */
    inline def cors(args: Endofunction[com.pulumi.azurenative.recommendationsservice.inputs.CorsRuleArgs.Builder]*):
        com.pulumi.azurenative.recommendationsservice.inputs.AccountResourcePropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.recommendationsservice.inputs.CorsRuleArgs.builder
      builder.cors(args.map(_(argsBuilder).build)*)

    /**
     * @param endpointAuthentications The list of service endpoints authentication details.
     * @return builder
     */
    inline def endpointAuthentications(args: Endofunction[com.pulumi.azurenative.recommendationsservice.inputs.EndpointAuthenticationArgs.Builder]*):
        com.pulumi.azurenative.recommendationsservice.inputs.AccountResourcePropertiesArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.recommendationsservice.inputs.EndpointAuthenticationArgs.builder
      builder.endpointAuthentications(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.recommendationsservice.inputs.ModelingResourcePropertiesArgs.Builder)
    /**
     * @param inputData The configuration to raw CDM data to be used as Modeling resource input.
     * @return builder
     */
    inline def inputData(args: Endofunction[com.pulumi.azurenative.recommendationsservice.inputs.ModelingInputDataArgs.Builder]):
        com.pulumi.azurenative.recommendationsservice.inputs.ModelingResourcePropertiesArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.recommendationsservice.inputs.ModelingInputDataArgs.builder
      builder.inputData(args(argsBuilder).build)
