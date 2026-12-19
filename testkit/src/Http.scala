package org.ukiba.ko_pulumi.testkit

import scala.concurrent.duration.*
import java.net.URI
import java.net.http.{HttpClient, HttpRequest, HttpResponse}
import java.net.http.HttpResponse.{BodyHandler, BodyHandlers}
import java.util.concurrent.TimeUnit

object Http:
  /** The status of the response to an unsigned GET: Floci AWS and Floci GCP do not require a signature */
  def getStatus(uri: URI): Int = get(uri, BodyHandlers.discarding, 10.seconds).statusCode

  /**
   * Throws `java.util.concurrent.TimeoutException` unless the whole response arrives within `timeout`.
   * `HttpRequest.timeout` is not used: on JDK 25 it stops counting when the response headers arrive.
   */
  private[testkit] def get[A](uri: URI, bodyHandler: BodyHandler[A], timeout: FiniteDuration): HttpResponse[A] =
    val response = client.sendAsync(HttpRequest.newBuilder(uri).build, bodyHandler)
    try response.get(timeout.toMillis, TimeUnit.MILLISECONDS).nn
    finally
      val _ = response.cancel(true)  // releases the connection after a timeout or an interrupt; no effect once done

  private val client = HttpClient.newHttpClient
