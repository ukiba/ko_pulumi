package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object managedops:
  /**
   * The Managed Operations resource.
   * 
   * Uses Azure REST API version 2025-07-28-preview.
   */
  inline def ManagedOp(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.managedops.ManagedOpArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.managedops.ManagedOpArgs.builder
    com.pulumi.azurenative.managedops.ManagedOp(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object ManagedopsFunctions:
    /**
     * Gets the information of the ManagedOps instance.
     * 
     * Uses Azure REST API version 2025-07-28-preview.
     */
    inline def getManagedOp(args: Endofunction[com.pulumi.azurenative.managedops.inputs.GetManagedOpArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.managedops.outputs.GetManagedOpResult] =
      val argsBuilder = com.pulumi.azurenative.managedops.inputs.GetManagedOpArgs.builder
      com.pulumi.azurenative.managedops.ManagedopsFunctions.getManagedOp(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the information of the ManagedOps instance.
     * 
     * Uses Azure REST API version 2025-07-28-preview.
     */
    inline def getManagedOpPlain(args: Endofunction[com.pulumi.azurenative.managedops.inputs.GetManagedOpPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.managedops.outputs.GetManagedOpResult] =
      val argsBuilder = com.pulumi.azurenative.managedops.inputs.GetManagedOpPlainArgs.builder
      com.pulumi.azurenative.managedops.ManagedopsFunctions.getManagedOpPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)
