package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object sqlvirtualmachine:
  /**
   * A SQL Server availability group listener.
   * 
   * Uses Azure REST API version 2023-10-01. In version 2.x of the Azure Native provider, it used API version 2022-02-01.
   * 
   * Other available API versions: 2022-02-01, 2022-07-01-preview, 2022-08-01-preview, 2023-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native sqlvirtualmachine [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def AvailabilityGroupListener(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.sqlvirtualmachine.AvailabilityGroupListenerArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.sqlvirtualmachine.AvailabilityGroupListenerArgs.builder
    com.pulumi.azurenative.sqlvirtualmachine.AvailabilityGroupListener(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A SQL virtual machine.
   * 
   * Uses Azure REST API version 2023-10-01. In version 2.x of the Azure Native provider, it used API version 2022-02-01.
   * 
   * Other available API versions: 2022-02-01, 2022-07-01-preview, 2022-08-01-preview, 2023-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native sqlvirtualmachine [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def SqlVirtualMachine(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.sqlvirtualmachine.SqlVirtualMachineArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.sqlvirtualmachine.SqlVirtualMachineArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.sqlvirtualmachine.SqlVirtualMachine(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A SQL virtual machine group.
   * 
   * Uses Azure REST API version 2023-10-01. In version 2.x of the Azure Native provider, it used API version 2022-02-01.
   * 
   * Other available API versions: 2022-02-01, 2022-07-01-preview, 2022-08-01-preview, 2023-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native sqlvirtualmachine [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def SqlVirtualMachineGroup(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.sqlvirtualmachine.SqlVirtualMachineGroupArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.sqlvirtualmachine.SqlVirtualMachineGroupArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.sqlvirtualmachine.SqlVirtualMachineGroup(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object SqlvirtualmachineFunctions:
    /**
     * Gets an availability group listener.
     * 
     * Uses Azure REST API version 2023-10-01.
     * 
     * Other available API versions: 2022-02-01, 2022-07-01-preview, 2022-08-01-preview, 2023-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native sqlvirtualmachine [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAvailabilityGroupListener(args: Endofunction[com.pulumi.azurenative.sqlvirtualmachine.inputs.GetAvailabilityGroupListenerArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.sqlvirtualmachine.outputs.GetAvailabilityGroupListenerResult] =
      val argsBuilder = com.pulumi.azurenative.sqlvirtualmachine.inputs.GetAvailabilityGroupListenerArgs.builder
      com.pulumi.azurenative.sqlvirtualmachine.SqlvirtualmachineFunctions.getAvailabilityGroupListener(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets an availability group listener.
     * 
     * Uses Azure REST API version 2023-10-01.
     * 
     * Other available API versions: 2022-02-01, 2022-07-01-preview, 2022-08-01-preview, 2023-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native sqlvirtualmachine [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getAvailabilityGroupListenerPlain(args: Endofunction[com.pulumi.azurenative.sqlvirtualmachine.inputs.GetAvailabilityGroupListenerPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.sqlvirtualmachine.outputs.GetAvailabilityGroupListenerResult] =
      val argsBuilder = com.pulumi.azurenative.sqlvirtualmachine.inputs.GetAvailabilityGroupListenerPlainArgs.builder
      com.pulumi.azurenative.sqlvirtualmachine.SqlvirtualmachineFunctions.getAvailabilityGroupListenerPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a SQL virtual machine.
     * 
     * Uses Azure REST API version 2023-10-01.
     * 
     * Other available API versions: 2022-02-01, 2022-07-01-preview, 2022-08-01-preview, 2023-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native sqlvirtualmachine [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSqlVirtualMachine(args: Endofunction[com.pulumi.azurenative.sqlvirtualmachine.inputs.GetSqlVirtualMachineArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.sqlvirtualmachine.outputs.GetSqlVirtualMachineResult] =
      val argsBuilder = com.pulumi.azurenative.sqlvirtualmachine.inputs.GetSqlVirtualMachineArgs.builder
      com.pulumi.azurenative.sqlvirtualmachine.SqlvirtualmachineFunctions.getSqlVirtualMachine(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a SQL virtual machine.
     * 
     * Uses Azure REST API version 2023-10-01.
     * 
     * Other available API versions: 2022-02-01, 2022-07-01-preview, 2022-08-01-preview, 2023-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native sqlvirtualmachine [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSqlVirtualMachinePlain(args: Endofunction[com.pulumi.azurenative.sqlvirtualmachine.inputs.GetSqlVirtualMachinePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.sqlvirtualmachine.outputs.GetSqlVirtualMachineResult] =
      val argsBuilder = com.pulumi.azurenative.sqlvirtualmachine.inputs.GetSqlVirtualMachinePlainArgs.builder
      com.pulumi.azurenative.sqlvirtualmachine.SqlvirtualmachineFunctions.getSqlVirtualMachinePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a SQL virtual machine group.
     * 
     * Uses Azure REST API version 2023-10-01.
     * 
     * Other available API versions: 2022-02-01, 2022-07-01-preview, 2022-08-01-preview, 2023-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native sqlvirtualmachine [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSqlVirtualMachineGroup(args: Endofunction[com.pulumi.azurenative.sqlvirtualmachine.inputs.GetSqlVirtualMachineGroupArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.sqlvirtualmachine.outputs.GetSqlVirtualMachineGroupResult] =
      val argsBuilder = com.pulumi.azurenative.sqlvirtualmachine.inputs.GetSqlVirtualMachineGroupArgs.builder
      com.pulumi.azurenative.sqlvirtualmachine.SqlvirtualmachineFunctions.getSqlVirtualMachineGroup(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a SQL virtual machine group.
     * 
     * Uses Azure REST API version 2023-10-01.
     * 
     * Other available API versions: 2022-02-01, 2022-07-01-preview, 2022-08-01-preview, 2023-01-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native sqlvirtualmachine [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getSqlVirtualMachineGroupPlain(args: Endofunction[com.pulumi.azurenative.sqlvirtualmachine.inputs.GetSqlVirtualMachineGroupPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.sqlvirtualmachine.outputs.GetSqlVirtualMachineGroupResult] =
      val argsBuilder = com.pulumi.azurenative.sqlvirtualmachine.inputs.GetSqlVirtualMachineGroupPlainArgs.builder
      com.pulumi.azurenative.sqlvirtualmachine.SqlvirtualmachineFunctions.getSqlVirtualMachineGroupPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)
