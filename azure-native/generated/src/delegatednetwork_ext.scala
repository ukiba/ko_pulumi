package org.ukiba.ko_pulumi
package azurenative

object delegatednetwork_ext:
  extension (builder: com.pulumi.azurenative.delegatednetwork.DelegatedSubnetServiceDetailsArgs.Builder)
    /**
     * @param controllerDetails Properties of the controller.
     * @return builder
     */
    inline def controllerDetails(args: Endofunction[com.pulumi.azurenative.delegatednetwork.inputs.ControllerDetailsArgs.Builder]):
        com.pulumi.azurenative.delegatednetwork.DelegatedSubnetServiceDetailsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.delegatednetwork.inputs.ControllerDetailsArgs.builder
      builder.controllerDetails(args(argsBuilder).build)

    /**
     * @param subnetDetails subnet details
     * @return builder
     */
    inline def subnetDetails(args: Endofunction[com.pulumi.azurenative.delegatednetwork.inputs.SubnetDetailsArgs.Builder]):
        com.pulumi.azurenative.delegatednetwork.DelegatedSubnetServiceDetailsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.delegatednetwork.inputs.SubnetDetailsArgs.builder
      builder.subnetDetails(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.delegatednetwork.OrchestratorInstanceServiceDetailsArgs.Builder)
    /**
     * @param controllerDetails Properties of the controller.
     * @return builder
     */
    inline def controllerDetails(args: Endofunction[com.pulumi.azurenative.delegatednetwork.inputs.ControllerDetailsArgs.Builder]):
        com.pulumi.azurenative.delegatednetwork.OrchestratorInstanceServiceDetailsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.delegatednetwork.inputs.ControllerDetailsArgs.builder
      builder.controllerDetails(args(argsBuilder).build)

    /**
     * @param identity The identity of the orchestrator
     * @return builder
     */
    inline def identity(args: Endofunction[com.pulumi.azurenative.delegatednetwork.inputs.OrchestratorIdentityArgs.Builder]):
        com.pulumi.azurenative.delegatednetwork.OrchestratorInstanceServiceDetailsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.delegatednetwork.inputs.OrchestratorIdentityArgs.builder
      builder.identity(args(argsBuilder).build)
