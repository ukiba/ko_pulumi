package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object devtestlab:
  /**
   * Properties of an artifact source.
   * 
   * Uses Azure REST API version 2018-09-15. In version 2.x of the Azure Native provider, it used API version 2018-09-15.
   */
  inline def ArtifactSource(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.devtestlab.ArtifactSourceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.devtestlab.ArtifactSourceArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.devtestlab.ArtifactSource(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A custom image.
   * 
   * Uses Azure REST API version 2018-09-15. In version 2.x of the Azure Native provider, it used API version 2018-09-15.
   */
  inline def CustomImage(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.devtestlab.CustomImageArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.devtestlab.CustomImageArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.devtestlab.CustomImage(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object DevtestlabFunctions:
    /**
     * Get artifact source.
     * 
     * Uses Azure REST API version 2018-09-15.
     */
    inline def getArtifactSource(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.GetArtifactSourceArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.devtestlab.outputs.GetArtifactSourceResult] =
      val argsBuilder = com.pulumi.azurenative.devtestlab.inputs.GetArtifactSourceArgs.builder
      com.pulumi.azurenative.devtestlab.DevtestlabFunctions.getArtifactSource(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get artifact source.
     * 
     * Uses Azure REST API version 2018-09-15.
     */
    inline def getArtifactSourcePlain(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.GetArtifactSourcePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.devtestlab.outputs.GetArtifactSourceResult] =
      val argsBuilder = com.pulumi.azurenative.devtestlab.inputs.GetArtifactSourcePlainArgs.builder
      com.pulumi.azurenative.devtestlab.DevtestlabFunctions.getArtifactSourcePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get custom image.
     * 
     * Uses Azure REST API version 2018-09-15.
     */
    inline def getCustomImage(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.GetCustomImageArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.devtestlab.outputs.GetCustomImageResult] =
      val argsBuilder = com.pulumi.azurenative.devtestlab.inputs.GetCustomImageArgs.builder
      com.pulumi.azurenative.devtestlab.DevtestlabFunctions.getCustomImage(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get custom image.
     * 
     * Uses Azure REST API version 2018-09-15.
     */
    inline def getCustomImagePlain(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.GetCustomImagePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.devtestlab.outputs.GetCustomImageResult] =
      val argsBuilder = com.pulumi.azurenative.devtestlab.inputs.GetCustomImagePlainArgs.builder
      com.pulumi.azurenative.devtestlab.DevtestlabFunctions.getCustomImagePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get disk.
     * 
     * Uses Azure REST API version 2018-09-15.
     */
    inline def getDisk(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.GetDiskArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.devtestlab.outputs.GetDiskResult] =
      val argsBuilder = com.pulumi.azurenative.devtestlab.inputs.GetDiskArgs.builder
      com.pulumi.azurenative.devtestlab.DevtestlabFunctions.getDisk(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get disk.
     * 
     * Uses Azure REST API version 2018-09-15.
     */
    inline def getDiskPlain(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.GetDiskPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.devtestlab.outputs.GetDiskResult] =
      val argsBuilder = com.pulumi.azurenative.devtestlab.inputs.GetDiskPlainArgs.builder
      com.pulumi.azurenative.devtestlab.DevtestlabFunctions.getDiskPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get environment.
     * 
     * Uses Azure REST API version 2018-09-15.
     */
    inline def getEnvironment(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.GetEnvironmentArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.devtestlab.outputs.GetEnvironmentResult] =
      val argsBuilder = com.pulumi.azurenative.devtestlab.inputs.GetEnvironmentArgs.builder
      com.pulumi.azurenative.devtestlab.DevtestlabFunctions.getEnvironment(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get environment.
     * 
     * Uses Azure REST API version 2018-09-15.
     */
    inline def getEnvironmentPlain(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.GetEnvironmentPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.devtestlab.outputs.GetEnvironmentResult] =
      val argsBuilder = com.pulumi.azurenative.devtestlab.inputs.GetEnvironmentPlainArgs.builder
      com.pulumi.azurenative.devtestlab.DevtestlabFunctions.getEnvironmentPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get formula.
     * 
     * Uses Azure REST API version 2018-09-15.
     */
    inline def getFormula(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.GetFormulaArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.devtestlab.outputs.GetFormulaResult] =
      val argsBuilder = com.pulumi.azurenative.devtestlab.inputs.GetFormulaArgs.builder
      com.pulumi.azurenative.devtestlab.DevtestlabFunctions.getFormula(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get formula.
     * 
     * Uses Azure REST API version 2018-09-15.
     */
    inline def getFormulaPlain(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.GetFormulaPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.devtestlab.outputs.GetFormulaResult] =
      val argsBuilder = com.pulumi.azurenative.devtestlab.inputs.GetFormulaPlainArgs.builder
      com.pulumi.azurenative.devtestlab.DevtestlabFunctions.getFormulaPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get schedule.
     * 
     * Uses Azure REST API version 2018-09-15.
     */
    inline def getGlobalSchedule(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.GetGlobalScheduleArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.devtestlab.outputs.GetGlobalScheduleResult] =
      val argsBuilder = com.pulumi.azurenative.devtestlab.inputs.GetGlobalScheduleArgs.builder
      com.pulumi.azurenative.devtestlab.DevtestlabFunctions.getGlobalSchedule(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get schedule.
     * 
     * Uses Azure REST API version 2018-09-15.
     */
    inline def getGlobalSchedulePlain(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.GetGlobalSchedulePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.devtestlab.outputs.GetGlobalScheduleResult] =
      val argsBuilder = com.pulumi.azurenative.devtestlab.inputs.GetGlobalSchedulePlainArgs.builder
      com.pulumi.azurenative.devtestlab.DevtestlabFunctions.getGlobalSchedulePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get lab.
     * 
     * Uses Azure REST API version 2018-09-15.
     */
    inline def getLab(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.GetLabArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.devtestlab.outputs.GetLabResult] =
      val argsBuilder = com.pulumi.azurenative.devtestlab.inputs.GetLabArgs.builder
      com.pulumi.azurenative.devtestlab.DevtestlabFunctions.getLab(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get lab.
     * 
     * Uses Azure REST API version 2018-09-15.
     */
    inline def getLabPlain(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.GetLabPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.devtestlab.outputs.GetLabResult] =
      val argsBuilder = com.pulumi.azurenative.devtestlab.inputs.GetLabPlainArgs.builder
      com.pulumi.azurenative.devtestlab.DevtestlabFunctions.getLabPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get notification channel.
     * 
     * Uses Azure REST API version 2018-09-15.
     */
    inline def getNotificationChannel(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.GetNotificationChannelArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.devtestlab.outputs.GetNotificationChannelResult] =
      val argsBuilder = com.pulumi.azurenative.devtestlab.inputs.GetNotificationChannelArgs.builder
      com.pulumi.azurenative.devtestlab.DevtestlabFunctions.getNotificationChannel(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get notification channel.
     * 
     * Uses Azure REST API version 2018-09-15.
     */
    inline def getNotificationChannelPlain(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.GetNotificationChannelPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.devtestlab.outputs.GetNotificationChannelResult] =
      val argsBuilder = com.pulumi.azurenative.devtestlab.inputs.GetNotificationChannelPlainArgs.builder
      com.pulumi.azurenative.devtestlab.DevtestlabFunctions.getNotificationChannelPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get policy.
     * 
     * Uses Azure REST API version 2018-09-15.
     */
    inline def getPolicy(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.GetPolicyArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.devtestlab.outputs.GetPolicyResult] =
      val argsBuilder = com.pulumi.azurenative.devtestlab.inputs.GetPolicyArgs.builder
      com.pulumi.azurenative.devtestlab.DevtestlabFunctions.getPolicy(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get policy.
     * 
     * Uses Azure REST API version 2018-09-15.
     */
    inline def getPolicyPlain(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.GetPolicyPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.devtestlab.outputs.GetPolicyResult] =
      val argsBuilder = com.pulumi.azurenative.devtestlab.inputs.GetPolicyPlainArgs.builder
      com.pulumi.azurenative.devtestlab.DevtestlabFunctions.getPolicyPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get schedule.
     * 
     * Uses Azure REST API version 2018-09-15.
     */
    inline def getSchedule(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.GetScheduleArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.devtestlab.outputs.GetScheduleResult] =
      val argsBuilder = com.pulumi.azurenative.devtestlab.inputs.GetScheduleArgs.builder
      com.pulumi.azurenative.devtestlab.DevtestlabFunctions.getSchedule(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get schedule.
     * 
     * Uses Azure REST API version 2018-09-15.
     */
    inline def getSchedulePlain(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.GetSchedulePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.devtestlab.outputs.GetScheduleResult] =
      val argsBuilder = com.pulumi.azurenative.devtestlab.inputs.GetSchedulePlainArgs.builder
      com.pulumi.azurenative.devtestlab.DevtestlabFunctions.getSchedulePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get secret.
     * 
     * Uses Azure REST API version 2018-09-15.
     */
    inline def getSecret(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.GetSecretArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.devtestlab.outputs.GetSecretResult] =
      val argsBuilder = com.pulumi.azurenative.devtestlab.inputs.GetSecretArgs.builder
      com.pulumi.azurenative.devtestlab.DevtestlabFunctions.getSecret(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get secret.
     * 
     * Uses Azure REST API version 2018-09-15.
     */
    inline def getSecretPlain(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.GetSecretPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.devtestlab.outputs.GetSecretResult] =
      val argsBuilder = com.pulumi.azurenative.devtestlab.inputs.GetSecretPlainArgs.builder
      com.pulumi.azurenative.devtestlab.DevtestlabFunctions.getSecretPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get service fabric.
     * 
     * Uses Azure REST API version 2018-09-15.
     */
    inline def getServiceFabric(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.GetServiceFabricArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.devtestlab.outputs.GetServiceFabricResult] =
      val argsBuilder = com.pulumi.azurenative.devtestlab.inputs.GetServiceFabricArgs.builder
      com.pulumi.azurenative.devtestlab.DevtestlabFunctions.getServiceFabric(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get service fabric.
     * 
     * Uses Azure REST API version 2018-09-15.
     */
    inline def getServiceFabricPlain(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.GetServiceFabricPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.devtestlab.outputs.GetServiceFabricResult] =
      val argsBuilder = com.pulumi.azurenative.devtestlab.inputs.GetServiceFabricPlainArgs.builder
      com.pulumi.azurenative.devtestlab.DevtestlabFunctions.getServiceFabricPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get schedule.
     * 
     * Uses Azure REST API version 2018-09-15.
     */
    inline def getServiceFabricSchedule(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.GetServiceFabricScheduleArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.devtestlab.outputs.GetServiceFabricScheduleResult] =
      val argsBuilder = com.pulumi.azurenative.devtestlab.inputs.GetServiceFabricScheduleArgs.builder
      com.pulumi.azurenative.devtestlab.DevtestlabFunctions.getServiceFabricSchedule(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get schedule.
     * 
     * Uses Azure REST API version 2018-09-15.
     */
    inline def getServiceFabricSchedulePlain(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.GetServiceFabricSchedulePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.devtestlab.outputs.GetServiceFabricScheduleResult] =
      val argsBuilder = com.pulumi.azurenative.devtestlab.inputs.GetServiceFabricSchedulePlainArgs.builder
      com.pulumi.azurenative.devtestlab.DevtestlabFunctions.getServiceFabricSchedulePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get service runner.
     * 
     * Uses Azure REST API version 2018-09-15.
     */
    inline def getServiceRunner(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.GetServiceRunnerArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.devtestlab.outputs.GetServiceRunnerResult] =
      val argsBuilder = com.pulumi.azurenative.devtestlab.inputs.GetServiceRunnerArgs.builder
      com.pulumi.azurenative.devtestlab.DevtestlabFunctions.getServiceRunner(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get service runner.
     * 
     * Uses Azure REST API version 2018-09-15.
     */
    inline def getServiceRunnerPlain(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.GetServiceRunnerPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.devtestlab.outputs.GetServiceRunnerResult] =
      val argsBuilder = com.pulumi.azurenative.devtestlab.inputs.GetServiceRunnerPlainArgs.builder
      com.pulumi.azurenative.devtestlab.DevtestlabFunctions.getServiceRunnerPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get user profile.
     * 
     * Uses Azure REST API version 2018-09-15.
     */
    inline def getUser(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.GetUserArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.devtestlab.outputs.GetUserResult] =
      val argsBuilder = com.pulumi.azurenative.devtestlab.inputs.GetUserArgs.builder
      com.pulumi.azurenative.devtestlab.DevtestlabFunctions.getUser(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get user profile.
     * 
     * Uses Azure REST API version 2018-09-15.
     */
    inline def getUserPlain(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.GetUserPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.devtestlab.outputs.GetUserResult] =
      val argsBuilder = com.pulumi.azurenative.devtestlab.inputs.GetUserPlainArgs.builder
      com.pulumi.azurenative.devtestlab.DevtestlabFunctions.getUserPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get virtual machine.
     * 
     * Uses Azure REST API version 2018-09-15.
     */
    inline def getVirtualMachine(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.GetVirtualMachineArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.devtestlab.outputs.GetVirtualMachineResult] =
      val argsBuilder = com.pulumi.azurenative.devtestlab.inputs.GetVirtualMachineArgs.builder
      com.pulumi.azurenative.devtestlab.DevtestlabFunctions.getVirtualMachine(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get virtual machine.
     * 
     * Uses Azure REST API version 2018-09-15.
     */
    inline def getVirtualMachinePlain(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.GetVirtualMachinePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.devtestlab.outputs.GetVirtualMachineResult] =
      val argsBuilder = com.pulumi.azurenative.devtestlab.inputs.GetVirtualMachinePlainArgs.builder
      com.pulumi.azurenative.devtestlab.DevtestlabFunctions.getVirtualMachinePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets a string that represents the contents of the RDP file for the virtual machine
     * 
     * Uses Azure REST API version 2018-09-15.
     */
    inline def getVirtualMachineRdpFileContents(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.GetVirtualMachineRdpFileContentsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.devtestlab.outputs.GetVirtualMachineRdpFileContentsResult] =
      val argsBuilder = com.pulumi.azurenative.devtestlab.inputs.GetVirtualMachineRdpFileContentsArgs.builder
      com.pulumi.azurenative.devtestlab.DevtestlabFunctions.getVirtualMachineRdpFileContents(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets a string that represents the contents of the RDP file for the virtual machine
     * 
     * Uses Azure REST API version 2018-09-15.
     */
    inline def getVirtualMachineRdpFileContentsPlain(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.GetVirtualMachineRdpFileContentsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.devtestlab.outputs.GetVirtualMachineRdpFileContentsResult] =
      val argsBuilder = com.pulumi.azurenative.devtestlab.inputs.GetVirtualMachineRdpFileContentsPlainArgs.builder
      com.pulumi.azurenative.devtestlab.DevtestlabFunctions.getVirtualMachineRdpFileContentsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get schedule.
     * 
     * Uses Azure REST API version 2018-09-15.
     */
    inline def getVirtualMachineSchedule(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.GetVirtualMachineScheduleArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.devtestlab.outputs.GetVirtualMachineScheduleResult] =
      val argsBuilder = com.pulumi.azurenative.devtestlab.inputs.GetVirtualMachineScheduleArgs.builder
      com.pulumi.azurenative.devtestlab.DevtestlabFunctions.getVirtualMachineSchedule(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get schedule.
     * 
     * Uses Azure REST API version 2018-09-15.
     */
    inline def getVirtualMachineSchedulePlain(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.GetVirtualMachineSchedulePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.devtestlab.outputs.GetVirtualMachineScheduleResult] =
      val argsBuilder = com.pulumi.azurenative.devtestlab.inputs.GetVirtualMachineSchedulePlainArgs.builder
      com.pulumi.azurenative.devtestlab.DevtestlabFunctions.getVirtualMachineSchedulePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get virtual network.
     * 
     * Uses Azure REST API version 2018-09-15.
     */
    inline def getVirtualNetwork(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.GetVirtualNetworkArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.devtestlab.outputs.GetVirtualNetworkResult] =
      val argsBuilder = com.pulumi.azurenative.devtestlab.inputs.GetVirtualNetworkArgs.builder
      com.pulumi.azurenative.devtestlab.DevtestlabFunctions.getVirtualNetwork(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get virtual network.
     * 
     * Uses Azure REST API version 2018-09-15.
     */
    inline def getVirtualNetworkPlain(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.GetVirtualNetworkPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.devtestlab.outputs.GetVirtualNetworkResult] =
      val argsBuilder = com.pulumi.azurenative.devtestlab.inputs.GetVirtualNetworkPlainArgs.builder
      com.pulumi.azurenative.devtestlab.DevtestlabFunctions.getVirtualNetworkPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * List disk images available for custom image creation.
     * 
     * Uses Azure REST API version 2018-09-15.
     */
    inline def listLabVhds(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.ListLabVhdsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.devtestlab.outputs.ListLabVhdsResult] =
      val argsBuilder = com.pulumi.azurenative.devtestlab.inputs.ListLabVhdsArgs.builder
      com.pulumi.azurenative.devtestlab.DevtestlabFunctions.listLabVhds(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * List disk images available for custom image creation.
     * 
     * Uses Azure REST API version 2018-09-15.
     */
    inline def listLabVhdsPlain(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.ListLabVhdsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.devtestlab.outputs.ListLabVhdsResult] =
      val argsBuilder = com.pulumi.azurenative.devtestlab.inputs.ListLabVhdsPlainArgs.builder
      com.pulumi.azurenative.devtestlab.DevtestlabFunctions.listLabVhdsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Lists all applicable schedules
     * 
     * Uses Azure REST API version 2018-09-15.
     */
    inline def listScheduleApplicable(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.ListScheduleApplicableArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.devtestlab.outputs.ListScheduleApplicableResult] =
      val argsBuilder = com.pulumi.azurenative.devtestlab.inputs.ListScheduleApplicableArgs.builder
      com.pulumi.azurenative.devtestlab.DevtestlabFunctions.listScheduleApplicable(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Lists all applicable schedules
     * 
     * Uses Azure REST API version 2018-09-15.
     */
    inline def listScheduleApplicablePlain(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.ListScheduleApplicablePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.devtestlab.outputs.ListScheduleApplicableResult] =
      val argsBuilder = com.pulumi.azurenative.devtestlab.inputs.ListScheduleApplicablePlainArgs.builder
      com.pulumi.azurenative.devtestlab.DevtestlabFunctions.listScheduleApplicablePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Lists the applicable start/stop schedules, if any.
     * 
     * Uses Azure REST API version 2018-09-15.
     */
    inline def listServiceFabricApplicableSchedules(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.ListServiceFabricApplicableSchedulesArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.devtestlab.outputs.ListServiceFabricApplicableSchedulesResult] =
      val argsBuilder = com.pulumi.azurenative.devtestlab.inputs.ListServiceFabricApplicableSchedulesArgs.builder
      com.pulumi.azurenative.devtestlab.DevtestlabFunctions.listServiceFabricApplicableSchedules(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Lists the applicable start/stop schedules, if any.
     * 
     * Uses Azure REST API version 2018-09-15.
     */
    inline def listServiceFabricApplicableSchedulesPlain(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.ListServiceFabricApplicableSchedulesPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.devtestlab.outputs.ListServiceFabricApplicableSchedulesResult] =
      val argsBuilder = com.pulumi.azurenative.devtestlab.inputs.ListServiceFabricApplicableSchedulesPlainArgs.builder
      com.pulumi.azurenative.devtestlab.DevtestlabFunctions.listServiceFabricApplicableSchedulesPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Lists the applicable start/stop schedules, if any.
     * 
     * Uses Azure REST API version 2018-09-15.
     */
    inline def listVirtualMachineApplicableSchedules(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.ListVirtualMachineApplicableSchedulesArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.devtestlab.outputs.ListVirtualMachineApplicableSchedulesResult] =
      val argsBuilder = com.pulumi.azurenative.devtestlab.inputs.ListVirtualMachineApplicableSchedulesArgs.builder
      com.pulumi.azurenative.devtestlab.DevtestlabFunctions.listVirtualMachineApplicableSchedules(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Lists the applicable start/stop schedules, if any.
     * 
     * Uses Azure REST API version 2018-09-15.
     */
    inline def listVirtualMachineApplicableSchedulesPlain(args: Endofunction[com.pulumi.azurenative.devtestlab.inputs.ListVirtualMachineApplicableSchedulesPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.devtestlab.outputs.ListVirtualMachineApplicableSchedulesResult] =
      val argsBuilder = com.pulumi.azurenative.devtestlab.inputs.ListVirtualMachineApplicableSchedulesPlainArgs.builder
      com.pulumi.azurenative.devtestlab.DevtestlabFunctions.listVirtualMachineApplicableSchedulesPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * A Disk.
   * 
   * Uses Azure REST API version 2018-09-15. In version 2.x of the Azure Native provider, it used API version 2018-09-15.
   */
  inline def Disk(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.devtestlab.DiskArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.devtestlab.DiskArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.devtestlab.Disk(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * An environment, which is essentially an ARM template deployment.
   * 
   * Uses Azure REST API version 2018-09-15. In version 2.x of the Azure Native provider, it used API version 2018-09-15.
   */
  inline def Environment(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.devtestlab.EnvironmentArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.devtestlab.EnvironmentArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.devtestlab.Environment(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A formula for creating a VM, specifying an image base and other parameters
   * 
   * Uses Azure REST API version 2018-09-15. In version 2.x of the Azure Native provider, it used API version 2018-09-15.
   */
  inline def Formula(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.devtestlab.FormulaArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.devtestlab.FormulaArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.devtestlab.Formula(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A schedule.
   * 
   * Uses Azure REST API version 2018-09-15. In version 2.x of the Azure Native provider, it used API version 2018-09-15.
   */
  inline def GlobalSchedule(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.devtestlab.GlobalScheduleArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.devtestlab.GlobalScheduleArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.devtestlab.GlobalSchedule(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A lab.
   * 
   * Uses Azure REST API version 2018-09-15. In version 2.x of the Azure Native provider, it used API version 2018-09-15.
   */
  inline def Lab(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.devtestlab.LabArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.devtestlab.LabArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.devtestlab.Lab(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A notification.
   * 
   * Uses Azure REST API version 2018-09-15. In version 2.x of the Azure Native provider, it used API version 2018-09-15.
   */
  inline def NotificationChannel(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.devtestlab.NotificationChannelArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.devtestlab.NotificationChannelArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.devtestlab.NotificationChannel(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Policy.
   * 
   * Uses Azure REST API version 2018-09-15. In version 2.x of the Azure Native provider, it used API version 2018-09-15.
   */
  inline def Policy(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.devtestlab.PolicyArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.devtestlab.PolicyArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.devtestlab.Policy(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A schedule.
   * 
   * Uses Azure REST API version 2018-09-15. In version 2.x of the Azure Native provider, it used API version 2018-09-15.
   */
  inline def Schedule(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.devtestlab.ScheduleArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.devtestlab.ScheduleArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.devtestlab.Schedule(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A secret.
   * 
   * Uses Azure REST API version 2018-09-15. In version 2.x of the Azure Native provider, it used API version 2018-09-15.
   */
  inline def Secret(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.devtestlab.SecretArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.devtestlab.SecretArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.devtestlab.Secret(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Service Fabric.
   * 
   * Uses Azure REST API version 2018-09-15. In version 2.x of the Azure Native provider, it used API version 2018-09-15.
   */
  inline def ServiceFabric(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.devtestlab.ServiceFabricArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.devtestlab.ServiceFabricArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.devtestlab.ServiceFabric(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A schedule.
   * 
   * Uses Azure REST API version 2018-09-15. In version 2.x of the Azure Native provider, it used API version 2018-09-15.
   */
  inline def ServiceFabricSchedule(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.devtestlab.ServiceFabricScheduleArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.devtestlab.ServiceFabricScheduleArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.devtestlab.ServiceFabricSchedule(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A container for a managed identity to execute DevTest lab services.
   * 
   * Uses Azure REST API version 2018-09-15. In version 2.x of the Azure Native provider, it used API version 2018-09-15.
   */
  inline def ServiceRunner(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.devtestlab.ServiceRunnerArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.devtestlab.ServiceRunnerArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.devtestlab.ServiceRunner(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A user profile.
   * 
   * Uses Azure REST API version 2018-09-15. In version 2.x of the Azure Native provider, it used API version 2018-09-15.
   */
  inline def User(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.devtestlab.UserArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.devtestlab.UserArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.devtestlab.User(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A virtual machine.
   * 
   * Uses Azure REST API version 2018-09-15. In version 2.x of the Azure Native provider, it used API version 2018-09-15.
   */
  inline def VirtualMachine(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.devtestlab.VirtualMachineArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.devtestlab.VirtualMachineArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.devtestlab.VirtualMachine(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A schedule.
   * 
   * Uses Azure REST API version 2018-09-15. In version 2.x of the Azure Native provider, it used API version 2018-09-15.
   */
  inline def VirtualMachineSchedule(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.devtestlab.VirtualMachineScheduleArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.devtestlab.VirtualMachineScheduleArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.devtestlab.VirtualMachineSchedule(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A virtual network.
   * 
   * Uses Azure REST API version 2018-09-15. In version 2.x of the Azure Native provider, it used API version 2018-09-15.
   */
  inline def VirtualNetwork(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.devtestlab.VirtualNetworkArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.devtestlab.VirtualNetworkArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.devtestlab.VirtualNetwork(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
