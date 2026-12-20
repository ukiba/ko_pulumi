package org.ukiba.ko_pulumi.azurenative

import com.pulumi.azurenative.cosmosdb.DatabaseAccountArgs
import com.pulumi.azurenative.cosmosdb.enums.DatabaseAccountOfferType
import com.pulumi.azurenative.cosmosdb.inputs.PeriodicModeBackupPolicyArgs
import com.pulumi.test.PulumiTest.extractValue
import org.ukiba.ko_pulumi.azurenative.syntax.all.*

import scala.jdk.CollectionConverters.*

class NestedSettingSuite extends munit.FunSuite:
  test("a setting that takes one of two types passes a pulumi-java value next to generated setters"):
    val args = DatabaseAccountArgs.builder
      .resourceGroupName("group")
      .databaseAccountOfferType(DatabaseAccountOfferType.Standard)
      .locations(_.locationName("japaneast"))
      .backupPolicy:
        PeriodicModeBackupPolicyArgs.builder
          .periodicModeProperties(_.backupIntervalInMinutes(240))
          .build
      .build
    val locations = extractValue(args.locations).asScala.map(location => extractValue(location.locationName.get))
    assertEquals(locations.toSeq, Seq("japaneast"))
    val backupPolicy = extractValue(args.backupPolicy.get)
    val properties = extractValue(backupPolicy.right.periodicModeProperties.get)
    assertEquals(extractValue(properties.backupIntervalInMinutes.get).intValue, 240)
