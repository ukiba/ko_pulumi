package org.ukiba.ko_pulumi
package azurenative

object programmableconnectivity_ext:
  extension (builder: com.pulumi.azurenative.programmableconnectivity.OperatorApiConnectionArgs.Builder)
    /**
     * @param configuredApplication Details about the Application that would use the Operator&#39;s Network APIs.
     * @return builder
     */
    inline def configuredApplication(args: Endofunction[com.pulumi.azurenative.programmableconnectivity.inputs.ApplicationPropertiesArgs.Builder]):
        com.pulumi.azurenative.programmableconnectivity.OperatorApiConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.programmableconnectivity.inputs.ApplicationPropertiesArgs.builder
      builder.configuredApplication(args(argsBuilder).build)

    /**
     * @param saasProperties Details about the SaaS offer purchased from the marketplace.
     * @return builder
     */
    inline def saasProperties(args: Endofunction[com.pulumi.azurenative.programmableconnectivity.inputs.SaasPropertiesArgs.Builder]):
        com.pulumi.azurenative.programmableconnectivity.OperatorApiConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.programmableconnectivity.inputs.SaasPropertiesArgs.builder
      builder.saasProperties(args(argsBuilder).build)
