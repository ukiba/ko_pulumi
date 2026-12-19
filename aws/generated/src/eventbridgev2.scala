package org.ukiba.ko_pulumi
package aws

import com.pulumi.resources.CustomResourceOptions

object eventbridgev2:
  /** Manages an Amazon EventBridge V2 event bus. An event bus receives events and delivers them to subscribers, and can optionally store events for replay. */
  inline def EventBus(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.aws.eventbridgev2.EventBusArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.aws.eventbridgev2.EventBusArgs.builder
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
    com.pulumi.aws.eventbridgev2.EventBus(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
