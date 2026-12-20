package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object vmwarecloudsimple:
  /**
   * Dedicated cloud node model
   * 
   * Uses Azure REST API version 2019-04-01. In version 2.x of the Azure Native provider, it used API version 2019-04-01.
   */
  inline def DedicatedCloudNode(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.vmwarecloudsimple.DedicatedCloudNodeArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.vmwarecloudsimple.DedicatedCloudNodeArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.vmwarecloudsimple.DedicatedCloudNode(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Dedicated cloud service model
   * 
   * Uses Azure REST API version 2019-04-01. In version 2.x of the Azure Native provider, it used API version 2019-04-01.
   */
  inline def DedicatedCloudService(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.vmwarecloudsimple.DedicatedCloudServiceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.vmwarecloudsimple.DedicatedCloudServiceArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.vmwarecloudsimple.DedicatedCloudService(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Virtual machine model
   * 
   * Uses Azure REST API version 2019-04-01. In version 2.x of the Azure Native provider, it used API version 2019-04-01.
   */
  inline def VirtualMachine(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.vmwarecloudsimple.VirtualMachineArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.vmwarecloudsimple.VirtualMachineArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.vmwarecloudsimple.VirtualMachine(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object VmwarecloudsimpleFunctions:
    /**
     * Returns dedicated cloud node
     * 
     * Uses Azure REST API version 2019-04-01.
     */
    inline def getDedicatedCloudNode(args: Endofunction[com.pulumi.azurenative.vmwarecloudsimple.inputs.GetDedicatedCloudNodeArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.vmwarecloudsimple.outputs.GetDedicatedCloudNodeResult] =
      val argsBuilder = com.pulumi.azurenative.vmwarecloudsimple.inputs.GetDedicatedCloudNodeArgs.builder
      com.pulumi.azurenative.vmwarecloudsimple.VmwarecloudsimpleFunctions.getDedicatedCloudNode(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns dedicated cloud node
     * 
     * Uses Azure REST API version 2019-04-01.
     */
    inline def getDedicatedCloudNodePlain(args: Endofunction[com.pulumi.azurenative.vmwarecloudsimple.inputs.GetDedicatedCloudNodePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.vmwarecloudsimple.outputs.GetDedicatedCloudNodeResult] =
      val argsBuilder = com.pulumi.azurenative.vmwarecloudsimple.inputs.GetDedicatedCloudNodePlainArgs.builder
      com.pulumi.azurenative.vmwarecloudsimple.VmwarecloudsimpleFunctions.getDedicatedCloudNodePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Returns Dedicate Cloud Service
     * 
     * Uses Azure REST API version 2019-04-01.
     */
    inline def getDedicatedCloudService(args: Endofunction[com.pulumi.azurenative.vmwarecloudsimple.inputs.GetDedicatedCloudServiceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.vmwarecloudsimple.outputs.GetDedicatedCloudServiceResult] =
      val argsBuilder = com.pulumi.azurenative.vmwarecloudsimple.inputs.GetDedicatedCloudServiceArgs.builder
      com.pulumi.azurenative.vmwarecloudsimple.VmwarecloudsimpleFunctions.getDedicatedCloudService(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Returns Dedicate Cloud Service
     * 
     * Uses Azure REST API version 2019-04-01.
     */
    inline def getDedicatedCloudServicePlain(args: Endofunction[com.pulumi.azurenative.vmwarecloudsimple.inputs.GetDedicatedCloudServicePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.vmwarecloudsimple.outputs.GetDedicatedCloudServiceResult] =
      val argsBuilder = com.pulumi.azurenative.vmwarecloudsimple.inputs.GetDedicatedCloudServicePlainArgs.builder
      com.pulumi.azurenative.vmwarecloudsimple.VmwarecloudsimpleFunctions.getDedicatedCloudServicePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get virtual machine
     * 
     * Uses Azure REST API version 2019-04-01.
     */
    inline def getVirtualMachine(args: Endofunction[com.pulumi.azurenative.vmwarecloudsimple.inputs.GetVirtualMachineArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.vmwarecloudsimple.outputs.GetVirtualMachineResult] =
      val argsBuilder = com.pulumi.azurenative.vmwarecloudsimple.inputs.GetVirtualMachineArgs.builder
      com.pulumi.azurenative.vmwarecloudsimple.VmwarecloudsimpleFunctions.getVirtualMachine(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get virtual machine
     * 
     * Uses Azure REST API version 2019-04-01.
     */
    inline def getVirtualMachinePlain(args: Endofunction[com.pulumi.azurenative.vmwarecloudsimple.inputs.GetVirtualMachinePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.vmwarecloudsimple.outputs.GetVirtualMachineResult] =
      val argsBuilder = com.pulumi.azurenative.vmwarecloudsimple.inputs.GetVirtualMachinePlainArgs.builder
      com.pulumi.azurenative.vmwarecloudsimple.VmwarecloudsimpleFunctions.getVirtualMachinePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)
