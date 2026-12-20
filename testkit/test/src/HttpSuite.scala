package org.ukiba.ko_pulumi.testkit

import scala.concurrent.{Await, ExecutionContext, Future}
import scala.concurrent.duration.*
import scala.util.Using
import java.net.{InetAddress, ServerSocket, SocketException, URI}
import java.net.http.HttpRequest
import java.net.http.HttpResponse.BodyHandlers
import java.util.concurrent.TimeoutException

class HttpSuite extends munit.FunSuite:
  given ExecutionContext = ExecutionContext.global

  test("send times out and closes the connection when the server sends the headers and withholds the body"):
    Using.resource(ServerSocket(0, 0, InetAddress.getByName("127.0.0.1"))): server =>
      val clientClosed = Future:
        Using.resource(server.accept()): connection =>
          connection.setSoTimeout(10.seconds.toMillis.toInt)  // fails this Future when the client stays connected
          connection.getOutputStream.write("HTTP/1.1 200 OK\r\nContent-Length: 10\r\n\r\n".getBytes)
          connection.getOutputStream.flush()
          try
            val _ = connection.getInputStream.readAllBytes()  // returns when the client closes the connection
          catch case _: SocketException => ()                 // the client reset the connection
      val uri = URI(s"http://127.0.0.1:${server.getLocalPort}/")
      val _ = intercept[TimeoutException](Http.send(HttpRequest.newBuilder(uri), BodyHandlers.ofString, 1.second))
      Await.result(clientClosed, 20.seconds)
