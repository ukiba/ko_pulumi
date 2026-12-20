package org.ukiba.ko_pulumi.testkit

import scala.concurrent.duration.*
import java.io.IOException
import java.net.URI
import java.net.http.{HttpClient, HttpRequest, HttpResponse}
import java.net.http.HttpRequest.BodyPublishers
import java.net.http.HttpResponse.{BodyHandler, BodyHandlers}
import java.util.concurrent.TimeUnit

object Http:
  /** The status of the response to an unsigned GET */
  def getStatus(uri: URI): Int = send(HttpRequest.newBuilder(uri), BodyHandlers.discarding, 10.seconds).statusCode

  /**
   * The response to an unsigned GET.
   * @param host the Host header instead of the one from `uri`;
   *             it needs the JVM option `-Djdk.httpclient.allowRestrictedHeaders=host`
   */
  def get(uri: URI, host: Option[String] = None): HttpResponse[String] =
    val request = HttpRequest.newBuilder(uri)
    host.foreach(request.header("Host", _))
    send(request, BodyHandlers.ofString, 10.seconds)

  /** The body of the response; throws unless the status is 200 */
  def postJson(uri: URI, json: String): String =
    val request = HttpRequest.newBuilder(uri).header("Content-Type", "application/json")
        .POST(BodyPublishers.ofString(json))
    val response = send(request, BodyHandlers.ofString, 10.seconds)
    if response.statusCode != 200 then
      throw IOException(s"POST $uri returned ${response.statusCode}: ${response.body}")
    response.body

  /**
   * Throws `java.util.concurrent.TimeoutException` unless the whole response arrives within `timeout`.
   * `HttpRequest.timeout` is not used: on JDK 25 it stops counting when the response headers arrive.
   */
  private[testkit] def send[A](request: HttpRequest.Builder, bodyHandler: BodyHandler[A], timeout: FiniteDuration):
      HttpResponse[A] =
    val response = client.sendAsync(request.build, bodyHandler)
    try response.get(timeout.toMillis, TimeUnit.MILLISECONDS).nn
    finally
      val _ = response.cancel(true)  // releases the connection after a timeout or an interrupt; no effect once done

  private val client = HttpClient.newHttpClient
