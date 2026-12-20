package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.resources.CustomResourceOptions

object azurenative:
  /** The provider type for the native Azure package. */
  inline def Provider(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.ProviderArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.ProviderArgs.builder
    com.pulumi.azurenative.Provider(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
