package org.ukiba.ko_pulumi.testkit

import scala.annotation.tailrec
import scala.concurrent.duration.*
import scala.util.Using
import java.net.{InetAddress, ServerSocket, URI}
import java.net.http.HttpRequest
import java.net.http.HttpResponse.BodyHandlers
import java.util.UUID
import java.util.concurrent.{ExecutionException, TimeoutException}

/**
 * A container of one of the Floci emulators (AWS, Azure, GCP, OCI), which
 * [[https://github.com/floci-io/floci/blob/2.7.0/docs/configuration/endpoints.md serve the same endpoints]]
 * under `/_floci`.
 */
object FlociContainer:
  /**
   * Starts a container of `image`, passes `body` the URI that reaches `containerPort` once Floci is ready,
   * and removes the container when `body` returns or throws.
   *
   * @param image with its registry, e.g. `docker.io/floci/floci:2.7.0`, so that every CLI pulls from the same one
   * @param environment variables for Floci
   */
  def use[A](image: String, containerPort: Int, environment: Map[String, String] = Map.empty,
      readyWithin: FiniteDuration = 1.minute)(body: URI => A): A =
    val cli = ContainerCli.firstAvailable()

    // Pulled before the host port is chosen, so that the download is not part of the time
    // in which another process can take the port.
    if !cli.succeeds("image", "inspect", image) then
      val _ = cli("pull", image)

    // The host port is chosen here, since nerdctl does not choose one in rootless mode.
    // Another process can take the port before the container binds it, which fails `run`.
    val hostPort = Using.resource(ServerSocket(0, 0, InetAddress.getByName("127.0.0.1")))(_.getLocalPort)

    // 127.0.0.1 keeps the emulator, which does not validate credentials, unreachable from other machines
    System.err.println(s"${cli.executable} runs $image, published on 127.0.0.1:$hostPort")
    // `run` can fail after it created the container, so the removal covers `run` and names the container itself
    val containerName = s"ko_pulumi-test-${UUID.randomUUID}"
    def remove(): Unit =
      val _ = cli("rm", "--force", "--volumes", containerName)  // --volumes: the images declare one for their data
    guarantee(remove()):
      val published = s"127.0.0.1:$hostPort:$containerPort"
      val variables = environment.toSeq.flatMap((name, value) => Seq("--env", s"$name=$value"))
      val _ = cli(Seq("run", "--detach", "--name", containerName, "--publish", published) ++ variables :+ image*)
      val endpoint = URI(s"http://127.0.0.1:$hostPort")
      if !isReadyWithin(endpoint, readyWithin) then
        throw IllegalStateException(s"$image is not ready after $readyWithin: ${cli("logs", containerName)}")
      body(endpoint)

  // The HEALTHCHECK script of Floci's AWS image looks for the same text in the same response.
  private def isReadyWithin(endpoint: URI, timeout: FiniteDuration): Boolean =
    val deadline = timeout.fromNow
    @tailrec def poll(): Boolean =
      val isReady =
        try
          val request = HttpRequest.newBuilder(endpoint.resolve("/_floci/init"))
          val response = Http.send(request, BodyHandlers.ofString, 3.seconds)
          response.statusCode == 200 && response.body.contains("\"ready\":true")
        // the connection is refused or reset until Floci listens
        catch case _: (ExecutionException | TimeoutException) => false
      if isReady then true
      else if deadline.isOverdue() then false
      else
        Thread.sleep(100)
        poll()
    poll()
