package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object widget:
  /**
   * Employee resource
   * 
   * Uses Azure REST API version 2021-11-01.
   * 
   * Other available API versions: 2024-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native widget [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Employee(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.widget.EmployeeArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.widget.EmployeeArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.widget.Employee(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object WidgetFunctions:
    /**
     * Get a Employee
     * 
     * Uses Azure REST API version 2021-11-01.
     * 
     * Other available API versions: 2024-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native widget [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getEmployee(args: Endofunction[com.pulumi.azurenative.widget.inputs.GetEmployeeArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.widget.outputs.GetEmployeeResult] =
      val argsBuilder = com.pulumi.azurenative.widget.inputs.GetEmployeeArgs.builder
      com.pulumi.azurenative.widget.WidgetFunctions.getEmployee(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Employee
     * 
     * Uses Azure REST API version 2021-11-01.
     * 
     * Other available API versions: 2024-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native widget [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getEmployeePlain(args: Endofunction[com.pulumi.azurenative.widget.inputs.GetEmployeePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.widget.outputs.GetEmployeeResult] =
      val argsBuilder = com.pulumi.azurenative.widget.inputs.GetEmployeePlainArgs.builder
      com.pulumi.azurenative.widget.WidgetFunctions.getEmployeePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)
