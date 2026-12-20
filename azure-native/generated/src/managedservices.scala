package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object managedservices:
  object ManagedservicesFunctions:
    /**
     * Gets the details of the specified registration assignment.
     * 
     * Uses Azure REST API version 2022-10-01.
     */
    inline def getRegistrationAssignment(args: Endofunction[com.pulumi.azurenative.managedservices.inputs.GetRegistrationAssignmentArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.managedservices.outputs.GetRegistrationAssignmentResult] =
      val argsBuilder = com.pulumi.azurenative.managedservices.inputs.GetRegistrationAssignmentArgs.builder
      com.pulumi.azurenative.managedservices.ManagedservicesFunctions.getRegistrationAssignment(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the details of the specified registration assignment.
     * 
     * Uses Azure REST API version 2022-10-01.
     */
    inline def getRegistrationAssignmentPlain(args: Endofunction[com.pulumi.azurenative.managedservices.inputs.GetRegistrationAssignmentPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.managedservices.outputs.GetRegistrationAssignmentResult] =
      val argsBuilder = com.pulumi.azurenative.managedservices.inputs.GetRegistrationAssignmentPlainArgs.builder
      com.pulumi.azurenative.managedservices.ManagedservicesFunctions.getRegistrationAssignmentPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the registration definition details.
     * 
     * Uses Azure REST API version 2022-10-01.
     */
    inline def getRegistrationDefinition(args: Endofunction[com.pulumi.azurenative.managedservices.inputs.GetRegistrationDefinitionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.managedservices.outputs.GetRegistrationDefinitionResult] =
      val argsBuilder = com.pulumi.azurenative.managedservices.inputs.GetRegistrationDefinitionArgs.builder
      com.pulumi.azurenative.managedservices.ManagedservicesFunctions.getRegistrationDefinition(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the registration definition details.
     * 
     * Uses Azure REST API version 2022-10-01.
     */
    inline def getRegistrationDefinitionPlain(args: Endofunction[com.pulumi.azurenative.managedservices.inputs.GetRegistrationDefinitionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.managedservices.outputs.GetRegistrationDefinitionResult] =
      val argsBuilder = com.pulumi.azurenative.managedservices.inputs.GetRegistrationDefinitionPlainArgs.builder
      com.pulumi.azurenative.managedservices.ManagedservicesFunctions.getRegistrationDefinitionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * The registration assignment.
   * 
   * Uses Azure REST API version 2022-10-01. In version 2.x of the Azure Native provider, it used API version 2022-10-01.
   */
  inline def RegistrationAssignment(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.managedservices.RegistrationAssignmentArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.managedservices.RegistrationAssignmentArgs.builder
    com.pulumi.azurenative.managedservices.RegistrationAssignment(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * The registration definition.
   * 
   * Uses Azure REST API version 2022-10-01. In version 2.x of the Azure Native provider, it used API version 2022-10-01.
   */
  inline def RegistrationDefinition(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.managedservices.RegistrationDefinitionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.managedservices.RegistrationDefinitionArgs.builder
    com.pulumi.azurenative.managedservices.RegistrationDefinition(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
