package org.ukiba.ko_pulumi
package azurenative

object communication_ext:
  extension (builder: com.pulumi.azurenative.communication.CommunicationServiceArgs.Builder)
    /**
     * @param identity The managed service identities assigned to this resource.
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.communication.inputs.ManagedServiceIdentityArgs.Builder]):
        com.pulumi.azurenative.communication.CommunicationServiceArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.communication.inputs.ManagedServiceIdentityArgs.builder
      builder.identity(args(argsBuilder).build)
