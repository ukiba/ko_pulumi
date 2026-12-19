package org.ukiba.ko_pulumi
package aws

import com.pulumi.resources.CustomResourceOptions

object devopsagent:
  /** Manages an AWS DevOps Agent Space. */
  inline def AgentSpace(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.aws.devopsagent.AgentSpaceArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.aws.devopsagent.AgentSpaceArgs.builder
    conf.logicalName2physicalName(name) match
      case Some(physicalName) => argsBuilder = argsBuilder.name(physicalName)
      case None               =>
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, map =>
              if map.contains("Name") then map else map + ("Name" -> tagName))
      case None =>
    com.pulumi.aws.devopsagent.AgentSpace(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Manages an AWS DevOps Agent Asset.
   * 
   * &gt; **Note:** `content` and `metadata` are inputs retained in Terraform state. Terraform does not detect out-of-band changes to these inputs. `metadataActual` exposes the current metadata returned by AWS. Import cannot recover the original content or metadata input.
   * 
   * &gt; **Note:** Updating ZIP content replaces all files in the asset, including files managed separately. Updating single-file content adds or replaces that file without deleting other files. Updating source URL content re-syncs from the original source; an unchanged URL does not trigger a re-sync.
   */
  inline def Asset(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.aws.devopsagent.AssetArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.aws.devopsagent.AssetArgs.builder
    com.pulumi.aws.devopsagent.Asset(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Manages a file within an AWS DevOps Agent Asset.
   * 
   * &gt; **Note:** `metadata` is an input retained in Terraform state. Terraform does not detect out-of-band changes to it. `metadataActual` exposes the current metadata returned by AWS. Import cannot recover the original metadata input.
   * 
   * &gt; **Note:** Terraform serializes its own writes to files in the same asset. Concurrent writes to the same asset from outside a single Terraform run can cause AWS to drop a file from the asset&#39;s latest version.
   */
  inline def AssetFile(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.aws.devopsagent.AssetFileArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.aws.devopsagent.AssetFileArgs.builder
    com.pulumi.aws.devopsagent.AssetFile(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
