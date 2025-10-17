package org.ukiba.ko_pulumi
package gcp

import com.pulumi.resources.CustomResourceOptions

object parallelstore:
  /**
   * &gt; **Warning:** `gcp.parallelstore.Instance` is deprecated and will be removed in a future major release. Use `gcp.lustre.Instance` instead.
   * 
   * A Parallelstore Instance.
   */
  inline def Instance(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.gcp.parallelstore.InstanceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.gcp.parallelstore.InstanceArgs.builder
    com.pulumi.gcp.parallelstore.Instance(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
