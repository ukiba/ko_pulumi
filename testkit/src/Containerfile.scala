package org.ukiba.ko_pulumi.testkit

import org.ukiba.ko_pulumi.JavaResource

/** What a [[Containerfile]] says: the image of its `FROM` line, and the variables of its `ENV` lines */
final case class ContainerStage(image: String, environment: Map[String, String])

/**
 * A test module's `resources/Containerfile`, which names the image and the settings of the module's emulator.
 * It is a Containerfile so that Dependabot updates the image's tag.
 * Nothing builds it: with nerdctl a build needs BuildKit, and the built images would need removing once outdated.
 */
object Containerfile:
  /** The Containerfile of the test module that runs this JVM */
  def read(): ContainerStage = parse(JavaResource.readResource(getClass)("/Containerfile"))

  /**
   * Reads only the lines whose meaning for `podman build` and `docker build` this method keeps,
   * and throws on any other: a line that the tests ignored would mislead its reader.
   * It also throws where Dependabot would not update the image: on a FROM that does not start its line,
   * and on an image without a tag. It throws on an image that names no registry,
   * since podman, nerdctl and docker would pull it from different ones.
   */
  def parse(text: String): ContainerStage =
    val stage = text.linesIterator.zipWithIndex.foldLeft(Option.empty[ContainerStage]):
      case (stage, (line, index)) =>
        def refuse(reason: String) = throw IllegalArgumentException(s"Containerfile line ${index + 1}: $reason: $line")
        line.trim match
          case "" => stage
          case comment if comment.startsWith("#") => stage
          case fromLine(image) =>  // the groups of a match are not null
            if stage.nonEmpty then refuse("a second FROM")
            if !line.startsWith("FROM") then refuse("Dependabot reads FROM only at the start of a line")
            if !hasTag(image.nn) then refuse("the image has no tag for Dependabot to update")
            if !hasRegistry(image.nn) then refuse("the image names no registry, e.g. docker.io/")
            Some(ContainerStage(image.nn, Map.empty))
          case envLine(variable, value) =>
            stage match
              case Some(stage) => Some(stage.copy(environment = stage.environment + (variable.nn -> value.nn)))
              case None        => refuse("ENV precedes FROM")
          case _ => refuse(
              "testkit reads only `FROM <image>` and `ENV <NAME>=<value>`, without quotes, `$` or `\\`; " +
              "set anything else in the tests' code")
    stage.getOrElse(throw IllegalArgumentException("Containerfile has no FROM line"))

  // `$` would substitute an ARG or ENV value, and quotes and `\` would be removed
  private val fromLine = """FROM\s+([^\s$]+)""".r
  private val envLine  = """ENV\s+([A-Za-z_][A-Za-z0-9_]*)=([^\s"'$\\]*)""".r

  // Only the last component, since a `:` in the first one precedes a registry's port.
  // Before any `@`: for an image with only a digest, Dependabot updates the digest of `latest`.
  private def hasTag(image: String): Boolean =
    image.split('/').last.takeWhile(_ != '@').split(":", -1) match
      case Array(name, tag) => name.nonEmpty && tag.nonEmpty
      case _                => false

  // as Docker tells a registry from a Docker Hub namespace: by a `.` or `:` in the first component, or `localhost`
  private def hasRegistry(image: String): Boolean =
    image.split('/') match
      case Array(first, _, _*) => first.contains('.') || first.contains(':') || first == "localhost"
      case _                   => false
