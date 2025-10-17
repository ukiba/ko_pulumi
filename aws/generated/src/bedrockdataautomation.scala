package org.ukiba.ko_pulumi
package aws

import com.pulumi.resources.CustomResourceOptions

object bedrockdataautomation:
  /** Manages an Amazon Bedrock Data Automation Blueprint. A blueprint defines the fields to extract from a document, image, audio, or video file. */
  inline def Blueprint(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.aws.bedrockdataautomation.BlueprintArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.aws.bedrockdataautomation.BlueprintArgs.builder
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
    com.pulumi.aws.bedrockdataautomation.Blueprint(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /** Manages an Amazon Bedrock Data Automation Library. A library holds entities, such as custom vocabulary, that a project uses when it processes files. */
  inline def Library(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.aws.bedrockdataautomation.LibraryArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.aws.bedrockdataautomation.LibraryArgs.builder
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
    com.pulumi.aws.bedrockdataautomation.Library(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * Manages an Amazon Bedrock Data Automation Project. A project defines the standard output that Amazon Bedrock Data Automation extracts from files and the blueprints it uses for custom output.
   * 
   * &gt; **NOTE:** Amazon Bedrock Data Automation fills in default values for settings in `standardOutputConfiguration` and `overrideConfiguration` that you don&#39;t set. Terraform keeps only the blocks and arguments you set in those two configurations, so the service defaults don&#39;t appear in state. Changes made outside Terraform to settings you haven&#39;t set aren&#39;t detected.
   */
  inline def Project(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.aws.bedrockdataautomation.ProjectArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.aws.bedrockdataautomation.ProjectArgs.builder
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
    com.pulumi.aws.bedrockdataautomation.Project(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
