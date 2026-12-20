package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object consumption:
  /**
   * A budget resource.
   * 
   * Uses Azure REST API version 2024-08-01. In version 2.x of the Azure Native provider, it used API version 2023-05-01.
   * 
   * Other available API versions: 2023-05-01, 2023-11-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native consumption [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Budget(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.consumption.BudgetArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.consumption.BudgetArgs.builder
    com.pulumi.azurenative.consumption.Budget(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object ConsumptionFunctions:
    /**
     * Gets the budget for the scope by budget name.
     * 
     * Uses Azure REST API version 2024-08-01.
     * 
     * Other available API versions: 2023-05-01, 2023-11-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native consumption [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getBudget(args: Endofunction[com.pulumi.azurenative.consumption.inputs.GetBudgetArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.consumption.outputs.GetBudgetResult] =
      val argsBuilder = com.pulumi.azurenative.consumption.inputs.GetBudgetArgs.builder
      com.pulumi.azurenative.consumption.ConsumptionFunctions.getBudget(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the budget for the scope by budget name.
     * 
     * Uses Azure REST API version 2024-08-01.
     * 
     * Other available API versions: 2023-05-01, 2023-11-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native consumption [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getBudgetPlain(args: Endofunction[com.pulumi.azurenative.consumption.inputs.GetBudgetPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.consumption.outputs.GetBudgetResult] =
      val argsBuilder = com.pulumi.azurenative.consumption.inputs.GetBudgetPlainArgs.builder
      com.pulumi.azurenative.consumption.ConsumptionFunctions.getBudgetPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)
