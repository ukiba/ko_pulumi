package org.ukiba.ko_pulumi.testkit

class ContainerfileSuite extends munit.FunSuite:
  test("the FROM line names the image, and the ENV lines after it set the variables, the last one winning"):
    val stage = Containerfile.parse(
      """# a comment
        |
        |FROM docker.io/floci/floci:2.7.0
        |ENV A=1
        |  ENV B=two#2
        |ENV A=3
        |ENV C=
        |""".stripMargin)
    assertEquals(stage, ContainerStage("docker.io/floci/floci:2.7.0", Map("A" -> "3", "B" -> "two#2", "C" -> "")))

  test("a line other than a comment, `FROM <image>` and `ENV <NAME>=<value>` is refused with its line number"):
    val refused = Seq(
      "EXPOSE 4566",
      "ARG VERSION=2.7.0",
      "FROM docker.io/floci/floci:2.7.1",  // a second stage
      "ENV A=1 B=2",
      "ENV A 1",
      """ENV A="1"""",
      "ENV A=$B",
      """ENV A=1 \""",
      "env A=1",
    )
    for line <- refused do
      val ex = intercept[IllegalArgumentException]:
        Containerfile.parse(s"FROM docker.io/floci/floci:2.7.0\n$line\n")
      assert(ex.getMessage.nn.startsWith("Containerfile line 2: "), clue((line, ex.getMessage)))

  test("a FROM line that is indented, substitutes a variable, has a flag or a stage name, " +
      "or names no tag or no registry is refused"):
    val refused = Seq(
      "  FROM docker.io/floci/floci:2.7.0",
      "FROM docker.io/floci/floci",
      "FROM docker.io/floci/floci:",
      "FROM docker.io/floci/floci@sha256:0000000000000000000000000000000000000000000000000000000000000000",
      "FROM localhost:5000/floci",
      "FROM docker.io/floci/floci:$VERSION",
      "FROM --platform=linux/amd64 docker.io/floci/floci:2.7.0",
      "FROM docker.io/floci/floci:2.7.0 AS aws",
      "FROM floci/floci:2.7.0",
      "FROM ubuntu",
    )
    for line <- refused do
      val _ = intercept[IllegalArgumentException](Containerfile.parse(s"$line\n"))

  test("an ENV line before the FROM line, and a file without a FROM line, are refused"):
    val _ = interceptMessage[IllegalArgumentException]("Containerfile line 1: ENV precedes FROM: ENV A=1"):
      Containerfile.parse("ENV A=1\nFROM docker.io/floci/floci:2.7.0\n")
    val _ = interceptMessage[IllegalArgumentException]("Containerfile has no FROM line"):
      Containerfile.parse("# only a comment\n")

  test("an image from a registry with a port, or from localhost, names its registry, and a digest can follow its tag"):
    val digest = "0000000000000000000000000000000000000000000000000000000000000000"
    for image <- Seq("registry.example.com:5000/floci:1", "localhost:5000/floci:1", "localhost/floci:1",
        s"docker.io/floci/floci:2.7.0@sha256:$digest") do
      assertEquals(Containerfile.parse(s"FROM $image\n").image, image)
