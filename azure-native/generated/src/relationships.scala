package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object relationships:
  /**
   * Defines a dependencyOf relationship resource.
   * 
   * Uses Azure REST API version 2023-09-01-preview.
   */
  inline def DependencyOfRelationship(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.relationships.DependencyOfRelationshipArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.relationships.DependencyOfRelationshipArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    com.pulumi.azurenative.relationships.DependencyOfRelationship(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object RelationshipsFunctions:
    /**
     * Get a DependencyOfRelationship
     * 
     * Uses Azure REST API version 2023-09-01-preview.
     */
    inline def getDependencyOfRelationship(args: Endofunction[com.pulumi.azurenative.relationships.inputs.GetDependencyOfRelationshipArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.relationships.outputs.GetDependencyOfRelationshipResult] =
      val argsBuilder = com.pulumi.azurenative.relationships.inputs.GetDependencyOfRelationshipArgs.builder
      com.pulumi.azurenative.relationships.RelationshipsFunctions.getDependencyOfRelationship(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a DependencyOfRelationship
     * 
     * Uses Azure REST API version 2023-09-01-preview.
     */
    inline def getDependencyOfRelationshipPlain(args: Endofunction[com.pulumi.azurenative.relationships.inputs.GetDependencyOfRelationshipPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.relationships.outputs.GetDependencyOfRelationshipResult] =
      val argsBuilder = com.pulumi.azurenative.relationships.inputs.GetDependencyOfRelationshipPlainArgs.builder
      com.pulumi.azurenative.relationships.RelationshipsFunctions.getDependencyOfRelationshipPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a ServiceGroupMemberRelationship
     * 
     * Uses Azure REST API version 2023-09-01-preview.
     */
    inline def getServiceGroupMemberRelationship(args: Endofunction[com.pulumi.azurenative.relationships.inputs.GetServiceGroupMemberRelationshipArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.relationships.outputs.GetServiceGroupMemberRelationshipResult] =
      val argsBuilder = com.pulumi.azurenative.relationships.inputs.GetServiceGroupMemberRelationshipArgs.builder
      com.pulumi.azurenative.relationships.RelationshipsFunctions.getServiceGroupMemberRelationship(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a ServiceGroupMemberRelationship
     * 
     * Uses Azure REST API version 2023-09-01-preview.
     */
    inline def getServiceGroupMemberRelationshipPlain(args: Endofunction[com.pulumi.azurenative.relationships.inputs.GetServiceGroupMemberRelationshipPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.relationships.outputs.GetServiceGroupMemberRelationshipResult] =
      val argsBuilder = com.pulumi.azurenative.relationships.inputs.GetServiceGroupMemberRelationshipPlainArgs.builder
      com.pulumi.azurenative.relationships.RelationshipsFunctions.getServiceGroupMemberRelationshipPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * Defines a ServiceGroupMember relationship resource.
   * 
   * Uses Azure REST API version 2023-09-01-preview.
   */
  inline def ServiceGroupMemberRelationship(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.relationships.ServiceGroupMemberRelationshipArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.relationships.ServiceGroupMemberRelationshipArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    com.pulumi.azurenative.relationships.ServiceGroupMemberRelationship(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
