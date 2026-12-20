package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object guestconfiguration:
  /**
   * Guest configuration assignment is an association between a machine and guest configuration.
   * 
   * Uses Azure REST API version 2024-04-05. In version 2.x of the Azure Native provider, it used API version 2022-01-25.
   * 
   * Other available API versions: 2022-01-25. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native guestconfiguration [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def GuestConfigurationAssignment(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.guestconfiguration.GuestConfigurationAssignmentArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.guestconfiguration.GuestConfigurationAssignmentArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    com.pulumi.azurenative.guestconfiguration.GuestConfigurationAssignment(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Guest configuration assignment is an association between a machine and guest configuration.
   * 
   * Uses Azure REST API version 2024-04-05. In version 2.x of the Azure Native provider, it used API version 2022-01-25.
   * 
   * Other available API versions: 2022-01-25. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native guestconfiguration [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def GuestConfigurationAssignmentsVMSS(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.guestconfiguration.GuestConfigurationAssignmentsVMSSArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.guestconfiguration.GuestConfigurationAssignmentsVMSSArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    com.pulumi.azurenative.guestconfiguration.GuestConfigurationAssignmentsVMSS(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Guest configuration assignment is an association between a machine and guest configuration.
   * 
   * Uses Azure REST API version 2024-04-05. In version 2.x of the Azure Native provider, it used API version 2022-01-25.
   * 
   * Other available API versions: 2022-01-25. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native guestconfiguration [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def GuestConfigurationConnectedVMwarevSphereAssignment(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.guestconfiguration.GuestConfigurationConnectedVMwarevSphereAssignmentArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.guestconfiguration.GuestConfigurationConnectedVMwarevSphereAssignmentArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    com.pulumi.azurenative.guestconfiguration.GuestConfigurationConnectedVMwarevSphereAssignment(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Guest configuration assignment is an association between a machine and guest configuration.
   * 
   * Uses Azure REST API version 2024-04-05. In version 2.x of the Azure Native provider, it used API version 2022-01-25.
   * 
   * Other available API versions: 2022-01-25. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native guestconfiguration [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def GuestConfigurationHCRPAssignment(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.guestconfiguration.GuestConfigurationHCRPAssignmentArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.guestconfiguration.GuestConfigurationHCRPAssignmentArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    com.pulumi.azurenative.guestconfiguration.GuestConfigurationHCRPAssignment(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object GuestconfigurationFunctions:
    /**
     * Get information about a guest configuration assignment
     * 
     * Uses Azure REST API version 2024-04-05.
     * 
     * Other available API versions: 2022-01-25. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native guestconfiguration [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getGuestConfigurationAssignment(args: Endofunction[com.pulumi.azurenative.guestconfiguration.inputs.GetGuestConfigurationAssignmentArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.guestconfiguration.outputs.GetGuestConfigurationAssignmentResult] =
      val argsBuilder = com.pulumi.azurenative.guestconfiguration.inputs.GetGuestConfigurationAssignmentArgs.builder
      com.pulumi.azurenative.guestconfiguration.GuestconfigurationFunctions.getGuestConfigurationAssignment(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get information about a guest configuration assignment
     * 
     * Uses Azure REST API version 2024-04-05.
     * 
     * Other available API versions: 2022-01-25. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native guestconfiguration [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getGuestConfigurationAssignmentPlain(args: Endofunction[com.pulumi.azurenative.guestconfiguration.inputs.GetGuestConfigurationAssignmentPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.guestconfiguration.outputs.GetGuestConfigurationAssignmentResult] =
      val argsBuilder = com.pulumi.azurenative.guestconfiguration.inputs.GetGuestConfigurationAssignmentPlainArgs.builder
      com.pulumi.azurenative.guestconfiguration.GuestconfigurationFunctions.getGuestConfigurationAssignmentPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get information about a guest configuration assignment for VMSS
     * 
     * Uses Azure REST API version 2024-04-05.
     * 
     * Other available API versions: 2022-01-25. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native guestconfiguration [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getGuestConfigurationAssignmentsVMSS(args: Endofunction[com.pulumi.azurenative.guestconfiguration.inputs.GetGuestConfigurationAssignmentsVMSSArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.guestconfiguration.outputs.GetGuestConfigurationAssignmentsVMSSResult] =
      val argsBuilder = com.pulumi.azurenative.guestconfiguration.inputs.GetGuestConfigurationAssignmentsVMSSArgs.builder
      com.pulumi.azurenative.guestconfiguration.GuestconfigurationFunctions.getGuestConfigurationAssignmentsVMSS(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get information about a guest configuration assignment for VMSS
     * 
     * Uses Azure REST API version 2024-04-05.
     * 
     * Other available API versions: 2022-01-25. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native guestconfiguration [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getGuestConfigurationAssignmentsVMSSPlain(args: Endofunction[com.pulumi.azurenative.guestconfiguration.inputs.GetGuestConfigurationAssignmentsVMSSPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.guestconfiguration.outputs.GetGuestConfigurationAssignmentsVMSSResult] =
      val argsBuilder = com.pulumi.azurenative.guestconfiguration.inputs.GetGuestConfigurationAssignmentsVMSSPlainArgs.builder
      com.pulumi.azurenative.guestconfiguration.GuestconfigurationFunctions.getGuestConfigurationAssignmentsVMSSPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get information about a guest configuration assignment
     * 
     * Uses Azure REST API version 2024-04-05.
     * 
     * Other available API versions: 2022-01-25. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native guestconfiguration [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getGuestConfigurationConnectedVMwarevSphereAssignment(args: Endofunction[com.pulumi.azurenative.guestconfiguration.inputs.GetGuestConfigurationConnectedVMwarevSphereAssignmentArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.guestconfiguration.outputs.GetGuestConfigurationConnectedVMwarevSphereAssignmentResult] =
      val argsBuilder = com.pulumi.azurenative.guestconfiguration.inputs.GetGuestConfigurationConnectedVMwarevSphereAssignmentArgs.builder
      com.pulumi.azurenative.guestconfiguration.GuestconfigurationFunctions.getGuestConfigurationConnectedVMwarevSphereAssignment(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get information about a guest configuration assignment
     * 
     * Uses Azure REST API version 2024-04-05.
     * 
     * Other available API versions: 2022-01-25. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native guestconfiguration [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getGuestConfigurationConnectedVMwarevSphereAssignmentPlain(args: Endofunction[com.pulumi.azurenative.guestconfiguration.inputs.GetGuestConfigurationConnectedVMwarevSphereAssignmentPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.guestconfiguration.outputs.GetGuestConfigurationConnectedVMwarevSphereAssignmentResult] =
      val argsBuilder = com.pulumi.azurenative.guestconfiguration.inputs.GetGuestConfigurationConnectedVMwarevSphereAssignmentPlainArgs.builder
      com.pulumi.azurenative.guestconfiguration.GuestconfigurationFunctions.getGuestConfigurationConnectedVMwarevSphereAssignmentPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get information about a guest configuration assignment
     * 
     * Uses Azure REST API version 2024-04-05.
     * 
     * Other available API versions: 2022-01-25. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native guestconfiguration [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getGuestConfigurationHCRPAssignment(args: Endofunction[com.pulumi.azurenative.guestconfiguration.inputs.GetGuestConfigurationHCRPAssignmentArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.guestconfiguration.outputs.GetGuestConfigurationHCRPAssignmentResult] =
      val argsBuilder = com.pulumi.azurenative.guestconfiguration.inputs.GetGuestConfigurationHCRPAssignmentArgs.builder
      com.pulumi.azurenative.guestconfiguration.GuestconfigurationFunctions.getGuestConfigurationHCRPAssignment(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get information about a guest configuration assignment
     * 
     * Uses Azure REST API version 2024-04-05.
     * 
     * Other available API versions: 2022-01-25. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native guestconfiguration [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getGuestConfigurationHCRPAssignmentPlain(args: Endofunction[com.pulumi.azurenative.guestconfiguration.inputs.GetGuestConfigurationHCRPAssignmentPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.guestconfiguration.outputs.GetGuestConfigurationHCRPAssignmentResult] =
      val argsBuilder = com.pulumi.azurenative.guestconfiguration.inputs.GetGuestConfigurationHCRPAssignmentPlainArgs.builder
      com.pulumi.azurenative.guestconfiguration.GuestconfigurationFunctions.getGuestConfigurationHCRPAssignmentPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)
