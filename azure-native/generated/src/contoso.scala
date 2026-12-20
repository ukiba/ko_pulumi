package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object contoso:
  object ContosoFunctions:
    /**
     * Get a Employee
     * 
     * Uses Azure REST API version 2021-11-01.
     * 
     * Other available API versions: 2021-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native contoso [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getEmployee(args: Endofunction[com.pulumi.azurenative.contoso.inputs.GetEmployeeArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.contoso.outputs.GetEmployeeResult] =
      val argsBuilder = com.pulumi.azurenative.contoso.inputs.GetEmployeeArgs.builder
      com.pulumi.azurenative.contoso.ContosoFunctions.getEmployee(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Employee
     * 
     * Uses Azure REST API version 2021-11-01.
     * 
     * Other available API versions: 2021-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native contoso [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getEmployeePlain(args: Endofunction[com.pulumi.azurenative.contoso.inputs.GetEmployeePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.contoso.outputs.GetEmployeeResult] =
      val argsBuilder = com.pulumi.azurenative.contoso.inputs.GetEmployeePlainArgs.builder
      com.pulumi.azurenative.contoso.ContosoFunctions.getEmployeePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * Employee resource
   * 
   * Uses Azure REST API version 2021-11-01. In version 2.x of the Azure Native provider, it used API version 2021-10-01-preview.
   * 
   * Other available API versions: 2021-10-01-preview. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native contoso [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Employee(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.contoso.EmployeeArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.contoso.EmployeeArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.contoso.Employee(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
