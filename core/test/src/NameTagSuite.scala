package org.ukiba.ko_pulumi

class NameTagSuite extends munit.FunSuite:
  test("withNameTag adds the Name tag and keeps the other tags"):
    assertEquals(withNameTag("website")(Map("Env" -> "prod")), Map("Env" -> "prod", "Name" -> "website"))

  test("withNameTag keeps a Name tag that is already set"):
    assertEquals(withNameTag("website")(Map("Name" -> "custom")), Map("Name" -> "custom"))
