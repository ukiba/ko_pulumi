package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object customproviders:
  /**
   * The resource definition of this association.
   * 
   * Uses Azure REST API version 2018-09-01-preview. In version 2.x of the Azure Native provider, it used API version 2018-09-01-preview.
   */
  inline def Association(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.customproviders.AssociationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.customproviders.AssociationArgs.builder
    com.pulumi.azurenative.customproviders.Association(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A manifest file that defines the custom resource provider resources.
   * 
   * Uses Azure REST API version 2018-09-01-preview. In version 2.x of the Azure Native provider, it used API version 2018-09-01-preview.
   */
  inline def CustomResourceProvider(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.customproviders.CustomResourceProviderArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.customproviders.CustomResourceProviderArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.customproviders.CustomResourceProvider(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object CustomprovidersFunctions:
    /**
     * Get an association.
     * 
     * Uses Azure REST API version 2018-09-01-preview.
     */
    inline def getAssociation(args: Endofunction[com.pulumi.azurenative.customproviders.inputs.GetAssociationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.customproviders.outputs.GetAssociationResult] =
      val argsBuilder = com.pulumi.azurenative.customproviders.inputs.GetAssociationArgs.builder
      com.pulumi.azurenative.customproviders.CustomprovidersFunctions.getAssociation(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get an association.
     * 
     * Uses Azure REST API version 2018-09-01-preview.
     */
    inline def getAssociationPlain(args: Endofunction[com.pulumi.azurenative.customproviders.inputs.GetAssociationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.customproviders.outputs.GetAssociationResult] =
      val argsBuilder = com.pulumi.azurenative.customproviders.inputs.GetAssociationPlainArgs.builder
      com.pulumi.azurenative.customproviders.CustomprovidersFunctions.getAssociationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Gets the custom resource provider manifest.
     * 
     * Uses Azure REST API version 2018-09-01-preview.
     */
    inline def getCustomResourceProvider(args: Endofunction[com.pulumi.azurenative.customproviders.inputs.GetCustomResourceProviderArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.customproviders.outputs.GetCustomResourceProviderResult] =
      val argsBuilder = com.pulumi.azurenative.customproviders.inputs.GetCustomResourceProviderArgs.builder
      com.pulumi.azurenative.customproviders.CustomprovidersFunctions.getCustomResourceProvider(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Gets the custom resource provider manifest.
     * 
     * Uses Azure REST API version 2018-09-01-preview.
     */
    inline def getCustomResourceProviderPlain(args: Endofunction[com.pulumi.azurenative.customproviders.inputs.GetCustomResourceProviderPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.customproviders.outputs.GetCustomResourceProviderResult] =
      val argsBuilder = com.pulumi.azurenative.customproviders.inputs.GetCustomResourceProviderPlainArgs.builder
      com.pulumi.azurenative.customproviders.CustomprovidersFunctions.getCustomResourceProviderPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)
