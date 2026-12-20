package org.ukiba.ko_pulumi
package azurenative

object networkfunction_ext:
  extension (builder: com.pulumi.azurenative.networkfunction.CollectorPolicyArgs.Builder)
    /**
     * @param emissionPolicies Emission policies.
     * @return builder
     */
    inline def emissionPolicies(args: Endofunction[com.pulumi.azurenative.networkfunction.inputs.EmissionPoliciesPropertiesFormatArgs.Builder]*):
        com.pulumi.azurenative.networkfunction.CollectorPolicyArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.networkfunction.inputs.EmissionPoliciesPropertiesFormatArgs.builder
      builder.emissionPolicies(args.map(_(argsBuilder).build)*)

    /**
     * @param ingestionPolicy Ingestion policies.
     * @return builder
     */
    inline def ingestionPolicy(args: Endofunction[com.pulumi.azurenative.networkfunction.inputs.IngestionPolicyPropertiesFormatArgs.Builder]):
        com.pulumi.azurenative.networkfunction.CollectorPolicyArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.networkfunction.inputs.IngestionPolicyPropertiesFormatArgs.builder
      builder.ingestionPolicy(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.networkfunction.inputs.EmissionPoliciesPropertiesFormatArgs.Builder)
    /**
     * @param emissionDestinations Emission policy destinations.
     * @return builder
     */
    inline def emissionDestinations(args: Endofunction[com.pulumi.azurenative.networkfunction.inputs.EmissionPolicyDestinationArgs.Builder]*):
        com.pulumi.azurenative.networkfunction.inputs.EmissionPoliciesPropertiesFormatArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.networkfunction.inputs.EmissionPolicyDestinationArgs.builder
      builder.emissionDestinations(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.networkfunction.inputs.IngestionPolicyPropertiesFormatArgs.Builder)
    /**
     * @param ingestionSources Ingestion Sources.
     * @return builder
     */
    inline def ingestionSources(args: Endofunction[com.pulumi.azurenative.networkfunction.inputs.IngestionSourcesPropertiesFormatArgs.Builder]*):
        com.pulumi.azurenative.networkfunction.inputs.IngestionPolicyPropertiesFormatArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.networkfunction.inputs.IngestionSourcesPropertiesFormatArgs.builder
      builder.ingestionSources(args.map(_(argsBuilder).build)*)
