package org.ukiba.ko_pulumi.testkit

import scala.concurrent.duration.*
import scala.jdk.CollectionConverters.*
import java.io.IOException
import java.lang.ProcessBuilder.Redirect
import java.util.concurrent.TimeUnit

/** A command line program that runs containers: the first of [[ContainerCli.candidates]] whose `info` succeeds */
class ContainerCli private (val executable: String):
  /** Returns what the subcommand prints to stdout; the subcommand's stderr goes to the test's stderr */
  def apply(subcommand: String*): String =
    ContainerCli.run(executable +: subcommand) match
      case (0, stdout)        => stdout
      case (exitCode, stdout) => throw IOException(
          s"`${(executable +: subcommand).mkString(" ")}` exited with $exitCode: $stdout")

  /** Whether the subcommand exits with 0; what it prints is discarded */
  def succeeds(subcommand: String*): Boolean =
    val process = ProcessBuilder((executable +: subcommand).asJava)
        .redirectOutput(Redirect.DISCARD).redirectError(Redirect.DISCARD).start()
    process.getOutputStream.close()
    process.waitFor() == 0

object ContainerCli:
  val candidates = Seq("podman", "nerdctl", "docker")

  def firstAvailable(): ContainerCli =
    // lazy, so that `info` does not run on the candidates after the first available one
    val attempts = LazyList.from(candidates).map(executable => executable -> infoFailure(executable))
    attempts.collectFirst { case (executable, None) => ContainerCli(executable) }.getOrElse:
      throw IllegalStateException(
          s"None of ${candidates.mkString(", ")} can run a container; install or start one of them. " +
          attempts.flatMap(_._2).mkString("; "))

  // an installed program whose daemon or machine is stopped fails `info`, or does not answer
  private def infoFailure(executable: String): Option[String] =
    try
      val process = ProcessBuilder(executable, "info")
          .redirectOutput(Redirect.DISCARD).redirectError(Redirect.DISCARD).start()
      process.getOutputStream.close()
      if !process.waitFor(infoTimeout.toSeconds, TimeUnit.SECONDS) then
        val _ = process.destroyForcibly().waitFor()
        Some(s"`$executable info` did not finish in $infoTimeout")
      else if process.exitValue == 0 then None
      else Some(s"`$executable info` exited with ${process.exitValue}")
    catch case ex: IOException => Some(ex.getMessage.nn)  // the executable is not on PATH

  private val infoTimeout = 30.seconds

  private def run(command: Seq[String]): (Int, String) =
    val process = ProcessBuilder(command.asJava).redirectError(Redirect.INHERIT).start()
    process.getOutputStream.close()  // a subcommand that reads stdin sees the end instead of waiting
    val stdout = String(process.getInputStream.readAllBytes).trim
    (process.waitFor(), stdout)
