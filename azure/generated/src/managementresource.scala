package org.ukiba.ko_pulumi
package azure

import com.pulumi.resources.CustomResourceOptions

object managementresource:
  /** Manages a Management Lock which is scoped to a Subscription, Resource Group or Resource. */
  @deprecated("azure.managementresource.ManangementLock has been deprecated in favor of azure.management.Lock") inline def ManangementLock(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azure.managementresource.ManangementLockArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azure.managementresource.ManangementLockArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    com.pulumi.azure.managementresource.ManangementLock(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
