package org.ukiba.ko_pulumi
package azurenative

object hybridcloud_ext:
  extension (builder: com.pulumi.azurenative.hybridcloud.CloudConnectionArgs.Builder)
    /**
     * @param cloudConnector The cloud connector which discovered the remote resource.
     * @return builder
     */
    inline def cloudConnector(args: Endofunction[com.pulumi.azurenative.hybridcloud.inputs.ResourceReferenceArgs.Builder]):
        com.pulumi.azurenative.hybridcloud.CloudConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hybridcloud.inputs.ResourceReferenceArgs.builder
      builder.cloudConnector(args(argsBuilder).build)

    /**
     * @param virtualHub The virtualHub to which the cloud connection belongs.
     * @return builder
     */
    inline def virtualHub(args: Endofunction[com.pulumi.azurenative.hybridcloud.inputs.ResourceReferenceArgs.Builder]):
        com.pulumi.azurenative.hybridcloud.CloudConnectionArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.hybridcloud.inputs.ResourceReferenceArgs.builder
      builder.virtualHub(args(argsBuilder).build)
