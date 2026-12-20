package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object virtualmachineimages:
  /**
   * Represents a trigger that can invoke an image template build.
   * 
   * Uses Azure REST API version 2024-02-01. In version 2.x of the Azure Native provider, it used API version 2022-07-01.
   * 
   * Other available API versions: 2022-07-01, 2023-07-01, 2025-10-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native virtualmachineimages [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   */
  inline def Trigger(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.virtualmachineimages.TriggerArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.virtualmachineimages.TriggerArgs.builder
    com.pulumi.azurenative.virtualmachineimages.Trigger(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Image template is an ARM resource managed by Microsoft.VirtualMachineImages provider
   * 
   * Uses Azure REST API version 2024-02-01. In version 2.x of the Azure Native provider, it used API version 2022-07-01.
   * 
   * Other available API versions: 2022-07-01, 2023-07-01, 2025-10-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native virtualmachineimages [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
   * ## Import
   * 
   * An existing resource can be imported using its type token, name, and identifier, e.g.
   * 
   * ```sh
   * \$ pulumi import azure-native:virtualmachineimages:VirtualMachineImageTemplate myImageTemplate /subscriptions/{subscriptionId}/resourceGroups/{resourceGroupName}/providers/Microsoft.VirtualMachineImages/imageTemplates/{imageTemplateName}
   * ```
   */
  inline def VirtualMachineImageTemplate(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.virtualmachineimages.VirtualMachineImageTemplateArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.virtualmachineimages.VirtualMachineImageTemplateArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.virtualmachineimages.VirtualMachineImageTemplate(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object VirtualmachineimagesFunctions:
    /**
     * Get the specified trigger for the specified image template resource
     * 
     * Uses Azure REST API version 2024-02-01.
     * 
     * Other available API versions: 2022-07-01, 2023-07-01, 2025-10-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native virtualmachineimages [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getTrigger(args: Endofunction[com.pulumi.azurenative.virtualmachineimages.inputs.GetTriggerArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.virtualmachineimages.outputs.GetTriggerResult] =
      val argsBuilder = com.pulumi.azurenative.virtualmachineimages.inputs.GetTriggerArgs.builder
      com.pulumi.azurenative.virtualmachineimages.VirtualmachineimagesFunctions.getTrigger(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get the specified trigger for the specified image template resource
     * 
     * Uses Azure REST API version 2024-02-01.
     * 
     * Other available API versions: 2022-07-01, 2023-07-01, 2025-10-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native virtualmachineimages [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getTriggerPlain(args: Endofunction[com.pulumi.azurenative.virtualmachineimages.inputs.GetTriggerPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.virtualmachineimages.outputs.GetTriggerResult] =
      val argsBuilder = com.pulumi.azurenative.virtualmachineimages.inputs.GetTriggerPlainArgs.builder
      com.pulumi.azurenative.virtualmachineimages.VirtualmachineimagesFunctions.getTriggerPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get information about a virtual machine image template
     * 
     * Uses Azure REST API version 2024-02-01.
     * 
     * Other available API versions: 2022-07-01, 2023-07-01, 2025-10-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native virtualmachineimages [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getVirtualMachineImageTemplate(args: Endofunction[com.pulumi.azurenative.virtualmachineimages.inputs.GetVirtualMachineImageTemplateArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.virtualmachineimages.outputs.GetVirtualMachineImageTemplateResult] =
      val argsBuilder = com.pulumi.azurenative.virtualmachineimages.inputs.GetVirtualMachineImageTemplateArgs.builder
      com.pulumi.azurenative.virtualmachineimages.VirtualmachineimagesFunctions.getVirtualMachineImageTemplate(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get information about a virtual machine image template
     * 
     * Uses Azure REST API version 2024-02-01.
     * 
     * Other available API versions: 2022-07-01, 2023-07-01, 2025-10-01. These can be accessed by generating a local SDK package using the CLI command `pulumi package add azure-native virtualmachineimages [ApiVersion]`. See the [version guide](../../../version-guide/#accessing-any-api-version-via-local-packages) for details.
     */
    inline def getVirtualMachineImageTemplatePlain(args: Endofunction[com.pulumi.azurenative.virtualmachineimages.inputs.GetVirtualMachineImageTemplatePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.virtualmachineimages.outputs.GetVirtualMachineImageTemplateResult] =
      val argsBuilder = com.pulumi.azurenative.virtualmachineimages.inputs.GetVirtualMachineImageTemplatePlainArgs.builder
      com.pulumi.azurenative.virtualmachineimages.VirtualmachineimagesFunctions.getVirtualMachineImageTemplatePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)
