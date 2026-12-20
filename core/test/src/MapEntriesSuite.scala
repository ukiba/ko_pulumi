package org.ukiba.ko_pulumi

import scala.jdk.CollectionConverters.*

class MapEntriesSuite extends munit.FunSuite:
  val empty = MapEntries.empty[List[String], String](args => args(Nil).mkString(","))

  test("entry builds each value with a new builder"):
    assertEquals(empty.entry("a")("1" :: _).entry("b")("2" :: _).asJava.asScala.toMap, Map("a" -> "1", "b" -> "2"))

  test("entry does not change the entries it is called on"):
    val a = empty.entry("a")("1" :: _)
    val _ = a.entry("b")("2" :: _)
    assertEquals(a.asJava.asScala.toMap, Map("a" -> "1"))
