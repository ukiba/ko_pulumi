package org.ukiba.ko_pulumi

import scala.jdk.CollectionConverters.*
import java.util.{Map as JMap}

/**
 * The entries of a setting that pulumi-java takes as `Map<String, XxxArgs>`, e.g.
 *
 *     .envVars:
 *       _ .entry("API_URL"):
 *           _.`type`("plain_text") .value("https://example.com")
 *         .entry("API_TOKEN"):
 *           _.`type`("secret_text").value(apiToken)
 */
final class MapEntries[ArgsBuilder, Args] private (
  build: Endofunction[ArgsBuilder] => Args,
  entries: Map[String, Args],
):
  def entry(key: String)(args: Endofunction[ArgsBuilder]): MapEntries[ArgsBuilder, Args] =
    new MapEntries(build, entries + (key -> build(args)))

  def asJava: JMap[String, Args] = entries.asJava

object MapEntries:
  def empty[ArgsBuilder, Args](build: Endofunction[ArgsBuilder] => Args): MapEntries[ArgsBuilder, Args] =
    new MapEntries(build, Map.empty)
