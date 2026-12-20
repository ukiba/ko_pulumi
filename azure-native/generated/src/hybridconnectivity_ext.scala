package org.ukiba.ko_pulumi
package azurenative

object hybridconnectivity_ext:
  extension (builder: com.pulumi.azurenative.hybridconnectivity.PublicCloudConnectorArgs.Builder)
    /**
     * @param awsCloudProfile Cloud profile for AWS.
     * @return builder
     */
    inline def awsCloudProfile(args: Endofunction[com.pulumi.azurenative.hybridconnectivity.inputs.AwsCloudProfileArgs.Builder]):
        com.pulumi.azurenative.hybridconnectivity.PublicCloudConnectorArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hybridconnectivity.inputs.AwsCloudProfileArgs.builder
      builder.awsCloudProfile(args(argsBuilder).build)
