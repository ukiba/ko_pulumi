package org.ukiba.ko_pulumi
package azurenative

object trafficmanager_ext:
  extension (builder: com.pulumi.azurenative.trafficmanager.EndpointArgs.Builder)
    /**
     * @param customHeaders List of custom headers.
     * @return builder
     */
    inline def customHeaders(args: Endofunction[com.pulumi.azurenative.trafficmanager.inputs.EndpointPropertiesCustomHeadersItemArgs.Builder]*):
        com.pulumi.azurenative.trafficmanager.EndpointArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.trafficmanager.inputs.EndpointPropertiesCustomHeadersItemArgs.builder
      builder.customHeaders(args.map(_(argsBuilder).build)*)

    /**
     * @param subnets The list of subnets, IP addresses, and/or address ranges mapped to this endpoint when using the &#39;Subnet&#39; traffic routing method. An empty list will match all ranges not covered by other endpoints.
     * @return builder
     */
    inline def subnets(args: Endofunction[com.pulumi.azurenative.trafficmanager.inputs.EndpointPropertiesSubnetsItemArgs.Builder]*):
        com.pulumi.azurenative.trafficmanager.EndpointArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.trafficmanager.inputs.EndpointPropertiesSubnetsItemArgs.builder
      builder.subnets(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.trafficmanager.ProfileArgs.Builder)
    /**
     * @param dnsConfig The DNS settings of the Traffic Manager profile.
     * @return builder
     */
    inline def dnsConfig(args: Endofunction[com.pulumi.azurenative.trafficmanager.inputs.DnsConfigArgs.Builder]):
        com.pulumi.azurenative.trafficmanager.ProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.trafficmanager.inputs.DnsConfigArgs.builder
      builder.dnsConfig(args(argsBuilder).build)

    /**
     * @param endpoints The list of endpoints in the Traffic Manager profile.
     * These are also available as standalone resources. Do not mix inline and standalone resource as they will conflict with each other, leading to resources deletion.
     * @return builder
     */
    inline def endpoints(args: Endofunction[com.pulumi.azurenative.trafficmanager.inputs.EndpointArgs.Builder]*):
        com.pulumi.azurenative.trafficmanager.ProfileArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.trafficmanager.inputs.EndpointArgs.builder
      builder.endpoints(args.map(_(argsBuilder).build)*)

    /**
     * @param monitorConfig The endpoint monitoring settings of the Traffic Manager profile.
     * @return builder
     */
    inline def monitorConfig(args: Endofunction[com.pulumi.azurenative.trafficmanager.inputs.MonitorConfigArgs.Builder]):
        com.pulumi.azurenative.trafficmanager.ProfileArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.trafficmanager.inputs.MonitorConfigArgs.builder
      builder.monitorConfig(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.trafficmanager.inputs.EndpointArgs.Builder)
    /**
     * @param customHeaders List of custom headers.
     * @return builder
     */
    inline def customHeaders(args: Endofunction[com.pulumi.azurenative.trafficmanager.inputs.EndpointPropertiesCustomHeadersItemArgs.Builder]*):
        com.pulumi.azurenative.trafficmanager.inputs.EndpointArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.trafficmanager.inputs.EndpointPropertiesCustomHeadersItemArgs.builder
      builder.customHeaders(args.map(_(argsBuilder).build)*)

    /**
     * @param subnets The list of subnets, IP addresses, and/or address ranges mapped to this endpoint when using the &#39;Subnet&#39; traffic routing method. An empty list will match all ranges not covered by other endpoints.
     * @return builder
     */
    inline def subnets(args: Endofunction[com.pulumi.azurenative.trafficmanager.inputs.EndpointPropertiesSubnetsItemArgs.Builder]*):
        com.pulumi.azurenative.trafficmanager.inputs.EndpointArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.trafficmanager.inputs.EndpointPropertiesSubnetsItemArgs.builder
      builder.subnets(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.trafficmanager.inputs.MonitorConfigArgs.Builder)
    /**
     * @param customHeaders List of custom headers.
     * @return builder
     */
    inline def customHeaders(args: Endofunction[com.pulumi.azurenative.trafficmanager.inputs.MonitorConfigCustomHeadersItemArgs.Builder]*):
        com.pulumi.azurenative.trafficmanager.inputs.MonitorConfigArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.trafficmanager.inputs.MonitorConfigCustomHeadersItemArgs.builder
      builder.customHeaders(args.map(_(argsBuilder).build)*)

    /**
     * @param expectedStatusCodeRanges List of expected status code ranges.
     * @return builder
     */
    inline def expectedStatusCodeRanges(args: Endofunction[com.pulumi.azurenative.trafficmanager.inputs.MonitorConfigExpectedStatusCodeRangesItemArgs.Builder]*):
        com.pulumi.azurenative.trafficmanager.inputs.MonitorConfigArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.trafficmanager.inputs.MonitorConfigExpectedStatusCodeRangesItemArgs.builder
      builder.expectedStatusCodeRanges(args.map(_(argsBuilder).build)*)
