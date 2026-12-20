package org.ukiba.ko_pulumi
package azurenative

object servicenetworking_ext:
  extension (builder: com.pulumi.azurenative.servicenetworking.AssociationsInterfaceArgs.Builder)
    /**
     * @param subnet Association Subnet
     * @return builder
     */
    inline def subnet(args: Endofunction[com.pulumi.azurenative.servicenetworking.inputs.AssociationSubnetArgs.Builder]):
        com.pulumi.azurenative.servicenetworking.AssociationsInterfaceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.servicenetworking.inputs.AssociationSubnetArgs.builder
      builder.subnet(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.servicenetworking.SecurityPoliciesInterfaceArgs.Builder)
    /**
     * @param wafPolicy Web Application Firewall Policy of the Traffic Controller Security Policy. Single Security Policy can have only one policy type set.
     * @return builder
     */
    inline def wafPolicy(args: Endofunction[com.pulumi.azurenative.servicenetworking.inputs.WafPolicyArgs.Builder]):
        com.pulumi.azurenative.servicenetworking.SecurityPoliciesInterfaceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.servicenetworking.inputs.WafPolicyArgs.builder
      builder.wafPolicy(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.servicenetworking.TrafficControllerInterfaceArgs.Builder)
    /**
     * @param securityPolicyConfigurations Security Policy Configuration
     * @return builder
     */
    inline def securityPolicyConfigurations(args: Endofunction[com.pulumi.azurenative.servicenetworking.inputs.SecurityPolicyConfigurationsArgs.Builder]):
        com.pulumi.azurenative.servicenetworking.TrafficControllerInterfaceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.servicenetworking.inputs.SecurityPolicyConfigurationsArgs.builder
      builder.securityPolicyConfigurations(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.servicenetworking.inputs.SecurityPolicyConfigurationsArgs.Builder)
    /**
     * @param wafSecurityPolicy Contains reference to a WAF-type security policy.
     * @return builder
     */
    inline def wafSecurityPolicy(args: Endofunction[com.pulumi.azurenative.servicenetworking.inputs.WafSecurityPolicyArgs.Builder]):
        com.pulumi.azurenative.servicenetworking.inputs.SecurityPolicyConfigurationsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.servicenetworking.inputs.WafSecurityPolicyArgs.builder
      builder.wafSecurityPolicy(args(argsBuilder).build)
