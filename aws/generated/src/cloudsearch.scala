package org.ukiba.ko_pulumi
package aws

import com.pulumi.resources.CustomResourceOptions

object cloudsearch:
  /**
   * Provides an CloudSearch domain resource.
   * 
   * The provider waits for the domain to become `Active` when applying a configuration.
   */
  inline def Domain(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.aws.cloudsearch.DomainArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.aws.cloudsearch.DomainArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    com.pulumi.aws.cloudsearch.Domain(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Provides an CloudSearch domain service access policy resource.
   * 
   * The provider waits for the domain service access policy to become `Active` when applying a configuration.
   */
  inline def DomainServiceAccessPolicy(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.aws.cloudsearch.DomainServiceAccessPolicyArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.aws.cloudsearch.DomainServiceAccessPolicyArgs.builder
    com.pulumi.aws.cloudsearch.DomainServiceAccessPolicy(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
