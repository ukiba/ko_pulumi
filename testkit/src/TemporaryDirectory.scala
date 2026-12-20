package org.ukiba.ko_pulumi.testkit

import scala.util.Using
import java.nio.file.{Files, Path}
import java.util.Comparator

object TemporaryDirectory:
  /** Passes `body` a new directory, and deletes it with its content when `body` returns or throws */
  def use[A](prefix: String)(body: Path => A): A =
    val dir = Files.createTempDirectory(prefix).nn
    guarantee(deleteRecursively(dir)):
      body(dir)

  private def deleteRecursively(dir: Path): Unit =
    Using.resource(Files.walk(dir).nn): paths =>
      paths.sorted(Comparator.reverseOrder[Path]).forEach(Files.delete(_))
