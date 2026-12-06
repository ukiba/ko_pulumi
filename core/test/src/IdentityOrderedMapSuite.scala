package org.ukiba.ko_pulumi

class IdentityOrderedMapSuite extends munit.FunSuite:
  val key = Object()

  test("== compiles when the values have CanEqual"):
    assert(IdentityOrderedMap(key -> 1) == IdentityOrderedMap(key -> 1))
    assert(IdentityOrderedMap(key -> 1) != IdentityOrderedMap(key -> 2))
    assert(IdentityOrderedMap(key -> 1) != IdentityOrderedMap(Object() -> 1))  // keys compare by reference

  test("== does not compile when the values lack CanEqual"):
    assert(compileErrors("IdentityOrderedMap(key -> NoCanEqual(1)) == IdentityOrderedMap(key -> NoCanEqual(1))")
        .contains("cannot be compared with == or !="))

case class NoCanEqual(i: Int)
