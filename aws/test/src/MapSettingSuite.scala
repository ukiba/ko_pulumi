package org.ukiba.ko_pulumi.aws

import com.pulumi.aws.lex.V2modelsBotVersionArgs
import com.pulumi.test.PulumiTest.extractValue
import org.ukiba.ko_pulumi.aws.syntax.all.*

import scala.jdk.CollectionConverters.*

class MapSettingSuite extends munit.FunSuite:
  test("a generated setter that takes a map passes each key with its own value to pulumi-java"):
    val args = V2modelsBotVersionArgs.builder
      .botId("bot")
      .localeSpecification:
        _ .entry("en_US"):
            _.sourceBotVersion("DRAFT")
          .entry("ja_JP"):
            _.sourceBotVersion("1")
      .build
    val versions = extractValue(args.localeSpecification).asScala.view
        .mapValues(specification => extractValue(specification.sourceBotVersion)).toMap
    assertEquals(versions, Map("en_US" -> "DRAFT", "ja_JP" -> "1"))
