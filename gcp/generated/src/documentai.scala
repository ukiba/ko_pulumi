package org.ukiba.ko_pulumi
package gcp

import com.pulumi.resources.CustomResourceOptions

object documentai:
  /**
   * NextSchema is a collection of SchemaVersions.
   * 
   * To get more information about Schema, see:
   * 
   * * [API documentation](https://cloud.google.com/document-ai/docs/reference/rest/v1/projects.locations.schemas)
   */
  inline def Schema(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.gcp.documentai.SchemaArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.gcp.documentai.SchemaArgs.builder
    com.pulumi.gcp.documentai.Schema(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * SchemaVersion is a version of the Schema which is created in Schema.
   * 
   * To get more information about SchemaVersion, see:
   * 
   * * [API documentation](https://cloud.google.com/document-ai/docs/reference/rest/v1/projects.locations.schemas.schemaVersions)
   */
  inline def SchemaVersion(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.gcp.documentai.SchemaVersionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.gcp.documentai.SchemaVersionArgs.builder
    com.pulumi.gcp.documentai.SchemaVersion(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
