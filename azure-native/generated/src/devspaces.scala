package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object devspaces:
  /** Uses Azure REST API version 2019-04-01. In version 2.x of the Azure Native provider, it used API version 2019-04-01. */
  inline def Controller(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.devspaces.ControllerArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.devspaces.ControllerArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.devspaces.Controller(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object DevspacesFunctions:
    /**
     * Gets the properties for an Azure Dev Spaces Controller.
     * 
     * Uses Azure REST API version 2019-04-01.
     */
    inline def getController(args: Endofunction[com.pulumi.azurenative.devspaces.inputs.GetControllerArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.devspaces.outputs.GetControllerResult] =
      val argsBuilder = com.pulumi.azurenative.devspaces.inputs.GetControllerArgs.builder
      com.pulumi.azurenative.devspaces.DevspacesFunctions.getController(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the properties for an Azure Dev Spaces Controller.
     * 
     * Uses Azure REST API version 2019-04-01.
     */
    inline def getControllerPlain(args: Endofunction[com.pulumi.azurenative.devspaces.inputs.GetControllerPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.devspaces.outputs.GetControllerResult] =
      val argsBuilder = com.pulumi.azurenative.devspaces.inputs.GetControllerPlainArgs.builder
      com.pulumi.azurenative.devspaces.DevspacesFunctions.getControllerPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Lists connection details for the underlying container resources of an Azure Dev Spaces Controller.
     * 
     * Uses Azure REST API version 2019-04-01.
     */
    inline def listControllerConnectionDetails(args: Endofunction[com.pulumi.azurenative.devspaces.inputs.ListControllerConnectionDetailsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.devspaces.outputs.ListControllerConnectionDetailsResult] =
      val argsBuilder = com.pulumi.azurenative.devspaces.inputs.ListControllerConnectionDetailsArgs.builder
      com.pulumi.azurenative.devspaces.DevspacesFunctions.listControllerConnectionDetails(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Lists connection details for the underlying container resources of an Azure Dev Spaces Controller.
     * 
     * Uses Azure REST API version 2019-04-01.
     */
    inline def listControllerConnectionDetailsPlain(args: Endofunction[com.pulumi.azurenative.devspaces.inputs.ListControllerConnectionDetailsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.devspaces.outputs.ListControllerConnectionDetailsResult] =
      val argsBuilder = com.pulumi.azurenative.devspaces.inputs.ListControllerConnectionDetailsPlainArgs.builder
      com.pulumi.azurenative.devspaces.DevspacesFunctions.listControllerConnectionDetailsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)
