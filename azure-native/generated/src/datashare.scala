package org.ukiba.ko_pulumi
package azurenative

import com.pulumi.deployment.InvokeOptions
import com.pulumi.deployment.InvokeOutputOptions
import com.pulumi.resources.CustomResourceOptions

object datashare:
  /**
   * An ADLS Gen 1 file data set.
   * 
   * Uses Azure REST API version 2021-08-01. In version 2.x of the Azure Native provider, it used API version 2021-08-01.
   */
  inline def ADLSGen1FileDataSet(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.datashare.ADLSGen1FileDataSetArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.datashare.ADLSGen1FileDataSetArgs.builder
    com.pulumi.azurenative.datashare.ADLSGen1FileDataSet(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * An ADLS Gen 1 folder data set.
   * 
   * Uses Azure REST API version 2021-08-01. In version 2.x of the Azure Native provider, it used API version 2021-08-01.
   */
  inline def ADLSGen1FolderDataSet(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.datashare.ADLSGen1FolderDataSetArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.datashare.ADLSGen1FolderDataSetArgs.builder
    com.pulumi.azurenative.datashare.ADLSGen1FolderDataSet(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * An ADLS Gen 2 file data set.
   * 
   * Uses Azure REST API version 2021-08-01. In version 2.x of the Azure Native provider, it used API version 2021-08-01.
   */
  inline def ADLSGen2FileDataSet(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.datashare.ADLSGen2FileDataSetArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.datashare.ADLSGen2FileDataSetArgs.builder
    com.pulumi.azurenative.datashare.ADLSGen2FileDataSet(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * An ADLS Gen2 file data set mapping.
   * 
   * Uses Azure REST API version 2021-08-01. In version 2.x of the Azure Native provider, it used API version 2021-08-01.
   */
  inline def ADLSGen2FileDataSetMapping(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.datashare.ADLSGen2FileDataSetMappingArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.datashare.ADLSGen2FileDataSetMappingArgs.builder
    com.pulumi.azurenative.datashare.ADLSGen2FileDataSetMapping(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * An ADLS Gen 2 file system data set.
   * 
   * Uses Azure REST API version 2021-08-01. In version 2.x of the Azure Native provider, it used API version 2021-08-01.
   */
  inline def ADLSGen2FileSystemDataSet(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.datashare.ADLSGen2FileSystemDataSetArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.datashare.ADLSGen2FileSystemDataSetArgs.builder
    com.pulumi.azurenative.datashare.ADLSGen2FileSystemDataSet(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * An ADLS Gen2 file system data set mapping.
   * 
   * Uses Azure REST API version 2021-08-01. In version 2.x of the Azure Native provider, it used API version 2021-08-01.
   */
  inline def ADLSGen2FileSystemDataSetMapping(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.datashare.ADLSGen2FileSystemDataSetMappingArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.datashare.ADLSGen2FileSystemDataSetMappingArgs.builder
    com.pulumi.azurenative.datashare.ADLSGen2FileSystemDataSetMapping(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * An ADLS Gen 2 folder data set.
   * 
   * Uses Azure REST API version 2021-08-01. In version 2.x of the Azure Native provider, it used API version 2021-08-01.
   */
  inline def ADLSGen2FolderDataSet(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.datashare.ADLSGen2FolderDataSetArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.datashare.ADLSGen2FolderDataSetArgs.builder
    com.pulumi.azurenative.datashare.ADLSGen2FolderDataSet(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * An ADLS Gen2 folder data set mapping.
   * 
   * Uses Azure REST API version 2021-08-01. In version 2.x of the Azure Native provider, it used API version 2021-08-01.
   */
  inline def ADLSGen2FolderDataSetMapping(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.datashare.ADLSGen2FolderDataSetMappingArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.datashare.ADLSGen2FolderDataSetMappingArgs.builder
    com.pulumi.azurenative.datashare.ADLSGen2FolderDataSetMapping(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * An account data transfer object.
   * 
   * Uses Azure REST API version 2021-08-01. In version 2.x of the Azure Native provider, it used API version 2021-08-01.
   */
  inline def Account(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.datashare.AccountArgs.Builder] = identity)(using conf: KoPulumiConf) =
    var argsBuilder = com.pulumi.azurenative.datashare.AccountArgs.builder
    argsBuilder = args(argsBuilder)
    conf.logicalName2tagName(name) match
      case Some(tagName) =>
        argsBuilder = argsBuilder.tags:
          transformOptOutputMap(argsBuilder.build.tags, withNameTag(tagName))
      case None =>
    com.pulumi.azurenative.datashare.Account(name,
        argsBuilder.build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * An Azure storage blob container data set.
   * 
   * Uses Azure REST API version 2021-08-01. In version 2.x of the Azure Native provider, it used API version 2021-08-01.
   */
  inline def BlobContainerDataSet(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.datashare.BlobContainerDataSetArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.datashare.BlobContainerDataSetArgs.builder
    com.pulumi.azurenative.datashare.BlobContainerDataSet(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Blob container data set mapping.
   * 
   * Uses Azure REST API version 2021-08-01. In version 2.x of the Azure Native provider, it used API version 2021-08-01.
   */
  inline def BlobContainerDataSetMapping(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.datashare.BlobContainerDataSetMappingArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.datashare.BlobContainerDataSetMappingArgs.builder
    com.pulumi.azurenative.datashare.BlobContainerDataSetMapping(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * An Azure storage blob data set.
   * 
   * Uses Azure REST API version 2021-08-01. In version 2.x of the Azure Native provider, it used API version 2021-08-01.
   */
  inline def BlobDataSet(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.datashare.BlobDataSetArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.datashare.BlobDataSetArgs.builder
    com.pulumi.azurenative.datashare.BlobDataSet(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Blob data set mapping.
   * 
   * Uses Azure REST API version 2021-08-01. In version 2.x of the Azure Native provider, it used API version 2021-08-01.
   */
  inline def BlobDataSetMapping(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.datashare.BlobDataSetMappingArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.datashare.BlobDataSetMappingArgs.builder
    com.pulumi.azurenative.datashare.BlobDataSetMapping(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * An Azure storage blob folder data set.
   * 
   * Uses Azure REST API version 2021-08-01. In version 2.x of the Azure Native provider, it used API version 2021-08-01.
   */
  inline def BlobFolderDataSet(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.datashare.BlobFolderDataSetArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.datashare.BlobFolderDataSetArgs.builder
    com.pulumi.azurenative.datashare.BlobFolderDataSet(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Blob folder data set mapping.
   * 
   * Uses Azure REST API version 2021-08-01. In version 2.x of the Azure Native provider, it used API version 2021-08-01.
   */
  inline def BlobFolderDataSetMapping(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.datashare.BlobFolderDataSetMappingArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.datashare.BlobFolderDataSetMappingArgs.builder
    com.pulumi.azurenative.datashare.BlobFolderDataSetMapping(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  object DatashareFunctions:
    /**
     * Get a DataSet in a share
     * 
     * Uses Azure REST API version 2021-08-01.
     */
    inline def getADLSGen1FileDataSet(args: Endofunction[com.pulumi.azurenative.datashare.inputs.GetADLSGen1FileDataSetArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.datashare.outputs.GetADLSGen1FileDataSetResult] =
      val argsBuilder = com.pulumi.azurenative.datashare.inputs.GetADLSGen1FileDataSetArgs.builder
      com.pulumi.azurenative.datashare.DatashareFunctions.getADLSGen1FileDataSet(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a DataSet in a share
     * 
     * Uses Azure REST API version 2021-08-01.
     */
    inline def getADLSGen1FileDataSetPlain(args: Endofunction[com.pulumi.azurenative.datashare.inputs.GetADLSGen1FileDataSetPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.datashare.outputs.GetADLSGen1FileDataSetResult] =
      val argsBuilder = com.pulumi.azurenative.datashare.inputs.GetADLSGen1FileDataSetPlainArgs.builder
      com.pulumi.azurenative.datashare.DatashareFunctions.getADLSGen1FileDataSetPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a DataSet in a share
     * 
     * Uses Azure REST API version 2021-08-01.
     */
    inline def getADLSGen1FolderDataSet(args: Endofunction[com.pulumi.azurenative.datashare.inputs.GetADLSGen1FolderDataSetArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.datashare.outputs.GetADLSGen1FolderDataSetResult] =
      val argsBuilder = com.pulumi.azurenative.datashare.inputs.GetADLSGen1FolderDataSetArgs.builder
      com.pulumi.azurenative.datashare.DatashareFunctions.getADLSGen1FolderDataSet(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a DataSet in a share
     * 
     * Uses Azure REST API version 2021-08-01.
     */
    inline def getADLSGen1FolderDataSetPlain(args: Endofunction[com.pulumi.azurenative.datashare.inputs.GetADLSGen1FolderDataSetPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.datashare.outputs.GetADLSGen1FolderDataSetResult] =
      val argsBuilder = com.pulumi.azurenative.datashare.inputs.GetADLSGen1FolderDataSetPlainArgs.builder
      com.pulumi.azurenative.datashare.DatashareFunctions.getADLSGen1FolderDataSetPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a DataSet in a share
     * 
     * Uses Azure REST API version 2021-08-01.
     */
    inline def getADLSGen2FileDataSet(args: Endofunction[com.pulumi.azurenative.datashare.inputs.GetADLSGen2FileDataSetArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.datashare.outputs.GetADLSGen2FileDataSetResult] =
      val argsBuilder = com.pulumi.azurenative.datashare.inputs.GetADLSGen2FileDataSetArgs.builder
      com.pulumi.azurenative.datashare.DatashareFunctions.getADLSGen2FileDataSet(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a DataSet in a share
     * 
     * Uses Azure REST API version 2021-08-01.
     */
    inline def getADLSGen2FileDataSetPlain(args: Endofunction[com.pulumi.azurenative.datashare.inputs.GetADLSGen2FileDataSetPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.datashare.outputs.GetADLSGen2FileDataSetResult] =
      val argsBuilder = com.pulumi.azurenative.datashare.inputs.GetADLSGen2FileDataSetPlainArgs.builder
      com.pulumi.azurenative.datashare.DatashareFunctions.getADLSGen2FileDataSetPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a DataSetMapping in a shareSubscription
     * 
     * Uses Azure REST API version 2021-08-01.
     */
    inline def getADLSGen2FileDataSetMapping(args: Endofunction[com.pulumi.azurenative.datashare.inputs.GetADLSGen2FileDataSetMappingArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.datashare.outputs.GetADLSGen2FileDataSetMappingResult] =
      val argsBuilder = com.pulumi.azurenative.datashare.inputs.GetADLSGen2FileDataSetMappingArgs.builder
      com.pulumi.azurenative.datashare.DatashareFunctions.getADLSGen2FileDataSetMapping(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a DataSetMapping in a shareSubscription
     * 
     * Uses Azure REST API version 2021-08-01.
     */
    inline def getADLSGen2FileDataSetMappingPlain(args: Endofunction[com.pulumi.azurenative.datashare.inputs.GetADLSGen2FileDataSetMappingPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.datashare.outputs.GetADLSGen2FileDataSetMappingResult] =
      val argsBuilder = com.pulumi.azurenative.datashare.inputs.GetADLSGen2FileDataSetMappingPlainArgs.builder
      com.pulumi.azurenative.datashare.DatashareFunctions.getADLSGen2FileDataSetMappingPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a DataSet in a share
     * 
     * Uses Azure REST API version 2021-08-01.
     */
    inline def getADLSGen2FileSystemDataSet(args: Endofunction[com.pulumi.azurenative.datashare.inputs.GetADLSGen2FileSystemDataSetArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.datashare.outputs.GetADLSGen2FileSystemDataSetResult] =
      val argsBuilder = com.pulumi.azurenative.datashare.inputs.GetADLSGen2FileSystemDataSetArgs.builder
      com.pulumi.azurenative.datashare.DatashareFunctions.getADLSGen2FileSystemDataSet(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a DataSet in a share
     * 
     * Uses Azure REST API version 2021-08-01.
     */
    inline def getADLSGen2FileSystemDataSetPlain(args: Endofunction[com.pulumi.azurenative.datashare.inputs.GetADLSGen2FileSystemDataSetPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.datashare.outputs.GetADLSGen2FileSystemDataSetResult] =
      val argsBuilder = com.pulumi.azurenative.datashare.inputs.GetADLSGen2FileSystemDataSetPlainArgs.builder
      com.pulumi.azurenative.datashare.DatashareFunctions.getADLSGen2FileSystemDataSetPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a DataSetMapping in a shareSubscription
     * 
     * Uses Azure REST API version 2021-08-01.
     */
    inline def getADLSGen2FileSystemDataSetMapping(args: Endofunction[com.pulumi.azurenative.datashare.inputs.GetADLSGen2FileSystemDataSetMappingArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.datashare.outputs.GetADLSGen2FileSystemDataSetMappingResult] =
      val argsBuilder = com.pulumi.azurenative.datashare.inputs.GetADLSGen2FileSystemDataSetMappingArgs.builder
      com.pulumi.azurenative.datashare.DatashareFunctions.getADLSGen2FileSystemDataSetMapping(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a DataSetMapping in a shareSubscription
     * 
     * Uses Azure REST API version 2021-08-01.
     */
    inline def getADLSGen2FileSystemDataSetMappingPlain(args: Endofunction[com.pulumi.azurenative.datashare.inputs.GetADLSGen2FileSystemDataSetMappingPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.datashare.outputs.GetADLSGen2FileSystemDataSetMappingResult] =
      val argsBuilder = com.pulumi.azurenative.datashare.inputs.GetADLSGen2FileSystemDataSetMappingPlainArgs.builder
      com.pulumi.azurenative.datashare.DatashareFunctions.getADLSGen2FileSystemDataSetMappingPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a DataSet in a share
     * 
     * Uses Azure REST API version 2021-08-01.
     */
    inline def getADLSGen2FolderDataSet(args: Endofunction[com.pulumi.azurenative.datashare.inputs.GetADLSGen2FolderDataSetArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.datashare.outputs.GetADLSGen2FolderDataSetResult] =
      val argsBuilder = com.pulumi.azurenative.datashare.inputs.GetADLSGen2FolderDataSetArgs.builder
      com.pulumi.azurenative.datashare.DatashareFunctions.getADLSGen2FolderDataSet(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a DataSet in a share
     * 
     * Uses Azure REST API version 2021-08-01.
     */
    inline def getADLSGen2FolderDataSetPlain(args: Endofunction[com.pulumi.azurenative.datashare.inputs.GetADLSGen2FolderDataSetPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.datashare.outputs.GetADLSGen2FolderDataSetResult] =
      val argsBuilder = com.pulumi.azurenative.datashare.inputs.GetADLSGen2FolderDataSetPlainArgs.builder
      com.pulumi.azurenative.datashare.DatashareFunctions.getADLSGen2FolderDataSetPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a DataSetMapping in a shareSubscription
     * 
     * Uses Azure REST API version 2021-08-01.
     */
    inline def getADLSGen2FolderDataSetMapping(args: Endofunction[com.pulumi.azurenative.datashare.inputs.GetADLSGen2FolderDataSetMappingArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.datashare.outputs.GetADLSGen2FolderDataSetMappingResult] =
      val argsBuilder = com.pulumi.azurenative.datashare.inputs.GetADLSGen2FolderDataSetMappingArgs.builder
      com.pulumi.azurenative.datashare.DatashareFunctions.getADLSGen2FolderDataSetMapping(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a DataSetMapping in a shareSubscription
     * 
     * Uses Azure REST API version 2021-08-01.
     */
    inline def getADLSGen2FolderDataSetMappingPlain(args: Endofunction[com.pulumi.azurenative.datashare.inputs.GetADLSGen2FolderDataSetMappingPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.datashare.outputs.GetADLSGen2FolderDataSetMappingResult] =
      val argsBuilder = com.pulumi.azurenative.datashare.inputs.GetADLSGen2FolderDataSetMappingPlainArgs.builder
      com.pulumi.azurenative.datashare.DatashareFunctions.getADLSGen2FolderDataSetMappingPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get an account
     * 
     * Uses Azure REST API version 2021-08-01.
     */
    inline def getAccount(args: Endofunction[com.pulumi.azurenative.datashare.inputs.GetAccountArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.datashare.outputs.GetAccountResult] =
      val argsBuilder = com.pulumi.azurenative.datashare.inputs.GetAccountArgs.builder
      com.pulumi.azurenative.datashare.DatashareFunctions.getAccount(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get an account
     * 
     * Uses Azure REST API version 2021-08-01.
     */
    inline def getAccountPlain(args: Endofunction[com.pulumi.azurenative.datashare.inputs.GetAccountPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.datashare.outputs.GetAccountResult] =
      val argsBuilder = com.pulumi.azurenative.datashare.inputs.GetAccountPlainArgs.builder
      com.pulumi.azurenative.datashare.DatashareFunctions.getAccountPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a DataSet in a share
     * 
     * Uses Azure REST API version 2021-08-01.
     */
    inline def getBlobContainerDataSet(args: Endofunction[com.pulumi.azurenative.datashare.inputs.GetBlobContainerDataSetArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.datashare.outputs.GetBlobContainerDataSetResult] =
      val argsBuilder = com.pulumi.azurenative.datashare.inputs.GetBlobContainerDataSetArgs.builder
      com.pulumi.azurenative.datashare.DatashareFunctions.getBlobContainerDataSet(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a DataSet in a share
     * 
     * Uses Azure REST API version 2021-08-01.
     */
    inline def getBlobContainerDataSetPlain(args: Endofunction[com.pulumi.azurenative.datashare.inputs.GetBlobContainerDataSetPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.datashare.outputs.GetBlobContainerDataSetResult] =
      val argsBuilder = com.pulumi.azurenative.datashare.inputs.GetBlobContainerDataSetPlainArgs.builder
      com.pulumi.azurenative.datashare.DatashareFunctions.getBlobContainerDataSetPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a DataSetMapping in a shareSubscription
     * 
     * Uses Azure REST API version 2021-08-01.
     */
    inline def getBlobContainerDataSetMapping(args: Endofunction[com.pulumi.azurenative.datashare.inputs.GetBlobContainerDataSetMappingArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.datashare.outputs.GetBlobContainerDataSetMappingResult] =
      val argsBuilder = com.pulumi.azurenative.datashare.inputs.GetBlobContainerDataSetMappingArgs.builder
      com.pulumi.azurenative.datashare.DatashareFunctions.getBlobContainerDataSetMapping(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a DataSetMapping in a shareSubscription
     * 
     * Uses Azure REST API version 2021-08-01.
     */
    inline def getBlobContainerDataSetMappingPlain(args: Endofunction[com.pulumi.azurenative.datashare.inputs.GetBlobContainerDataSetMappingPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.datashare.outputs.GetBlobContainerDataSetMappingResult] =
      val argsBuilder = com.pulumi.azurenative.datashare.inputs.GetBlobContainerDataSetMappingPlainArgs.builder
      com.pulumi.azurenative.datashare.DatashareFunctions.getBlobContainerDataSetMappingPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a DataSet in a share
     * 
     * Uses Azure REST API version 2021-08-01.
     */
    inline def getBlobDataSet(args: Endofunction[com.pulumi.azurenative.datashare.inputs.GetBlobDataSetArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.datashare.outputs.GetBlobDataSetResult] =
      val argsBuilder = com.pulumi.azurenative.datashare.inputs.GetBlobDataSetArgs.builder
      com.pulumi.azurenative.datashare.DatashareFunctions.getBlobDataSet(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a DataSet in a share
     * 
     * Uses Azure REST API version 2021-08-01.
     */
    inline def getBlobDataSetPlain(args: Endofunction[com.pulumi.azurenative.datashare.inputs.GetBlobDataSetPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.datashare.outputs.GetBlobDataSetResult] =
      val argsBuilder = com.pulumi.azurenative.datashare.inputs.GetBlobDataSetPlainArgs.builder
      com.pulumi.azurenative.datashare.DatashareFunctions.getBlobDataSetPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a DataSetMapping in a shareSubscription
     * 
     * Uses Azure REST API version 2021-08-01.
     */
    inline def getBlobDataSetMapping(args: Endofunction[com.pulumi.azurenative.datashare.inputs.GetBlobDataSetMappingArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.datashare.outputs.GetBlobDataSetMappingResult] =
      val argsBuilder = com.pulumi.azurenative.datashare.inputs.GetBlobDataSetMappingArgs.builder
      com.pulumi.azurenative.datashare.DatashareFunctions.getBlobDataSetMapping(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a DataSetMapping in a shareSubscription
     * 
     * Uses Azure REST API version 2021-08-01.
     */
    inline def getBlobDataSetMappingPlain(args: Endofunction[com.pulumi.azurenative.datashare.inputs.GetBlobDataSetMappingPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.datashare.outputs.GetBlobDataSetMappingResult] =
      val argsBuilder = com.pulumi.azurenative.datashare.inputs.GetBlobDataSetMappingPlainArgs.builder
      com.pulumi.azurenative.datashare.DatashareFunctions.getBlobDataSetMappingPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a DataSet in a share
     * 
     * Uses Azure REST API version 2021-08-01.
     */
    inline def getBlobFolderDataSet(args: Endofunction[com.pulumi.azurenative.datashare.inputs.GetBlobFolderDataSetArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.datashare.outputs.GetBlobFolderDataSetResult] =
      val argsBuilder = com.pulumi.azurenative.datashare.inputs.GetBlobFolderDataSetArgs.builder
      com.pulumi.azurenative.datashare.DatashareFunctions.getBlobFolderDataSet(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a DataSet in a share
     * 
     * Uses Azure REST API version 2021-08-01.
     */
    inline def getBlobFolderDataSetPlain(args: Endofunction[com.pulumi.azurenative.datashare.inputs.GetBlobFolderDataSetPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.datashare.outputs.GetBlobFolderDataSetResult] =
      val argsBuilder = com.pulumi.azurenative.datashare.inputs.GetBlobFolderDataSetPlainArgs.builder
      com.pulumi.azurenative.datashare.DatashareFunctions.getBlobFolderDataSetPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a DataSetMapping in a shareSubscription
     * 
     * Uses Azure REST API version 2021-08-01.
     */
    inline def getBlobFolderDataSetMapping(args: Endofunction[com.pulumi.azurenative.datashare.inputs.GetBlobFolderDataSetMappingArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.datashare.outputs.GetBlobFolderDataSetMappingResult] =
      val argsBuilder = com.pulumi.azurenative.datashare.inputs.GetBlobFolderDataSetMappingArgs.builder
      com.pulumi.azurenative.datashare.DatashareFunctions.getBlobFolderDataSetMapping(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a DataSetMapping in a shareSubscription
     * 
     * Uses Azure REST API version 2021-08-01.
     */
    inline def getBlobFolderDataSetMappingPlain(args: Endofunction[com.pulumi.azurenative.datashare.inputs.GetBlobFolderDataSetMappingPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.datashare.outputs.GetBlobFolderDataSetMappingResult] =
      val argsBuilder = com.pulumi.azurenative.datashare.inputs.GetBlobFolderDataSetMappingPlainArgs.builder
      com.pulumi.azurenative.datashare.DatashareFunctions.getBlobFolderDataSetMappingPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get an invitation in a share
     * 
     * Uses Azure REST API version 2021-08-01.
     */
    inline def getInvitation(args: Endofunction[com.pulumi.azurenative.datashare.inputs.GetInvitationArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.datashare.outputs.GetInvitationResult] =
      val argsBuilder = com.pulumi.azurenative.datashare.inputs.GetInvitationArgs.builder
      com.pulumi.azurenative.datashare.DatashareFunctions.getInvitation(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get an invitation in a share
     * 
     * Uses Azure REST API version 2021-08-01.
     */
    inline def getInvitationPlain(args: Endofunction[com.pulumi.azurenative.datashare.inputs.GetInvitationPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.datashare.outputs.GetInvitationResult] =
      val argsBuilder = com.pulumi.azurenative.datashare.inputs.GetInvitationPlainArgs.builder
      com.pulumi.azurenative.datashare.DatashareFunctions.getInvitationPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a DataSet in a share
     * 
     * Uses Azure REST API version 2021-08-01.
     */
    inline def getKustoClusterDataSet(args: Endofunction[com.pulumi.azurenative.datashare.inputs.GetKustoClusterDataSetArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.datashare.outputs.GetKustoClusterDataSetResult] =
      val argsBuilder = com.pulumi.azurenative.datashare.inputs.GetKustoClusterDataSetArgs.builder
      com.pulumi.azurenative.datashare.DatashareFunctions.getKustoClusterDataSet(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a DataSet in a share
     * 
     * Uses Azure REST API version 2021-08-01.
     */
    inline def getKustoClusterDataSetPlain(args: Endofunction[com.pulumi.azurenative.datashare.inputs.GetKustoClusterDataSetPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.datashare.outputs.GetKustoClusterDataSetResult] =
      val argsBuilder = com.pulumi.azurenative.datashare.inputs.GetKustoClusterDataSetPlainArgs.builder
      com.pulumi.azurenative.datashare.DatashareFunctions.getKustoClusterDataSetPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a DataSetMapping in a shareSubscription
     * 
     * Uses Azure REST API version 2021-08-01.
     */
    inline def getKustoClusterDataSetMapping(args: Endofunction[com.pulumi.azurenative.datashare.inputs.GetKustoClusterDataSetMappingArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.datashare.outputs.GetKustoClusterDataSetMappingResult] =
      val argsBuilder = com.pulumi.azurenative.datashare.inputs.GetKustoClusterDataSetMappingArgs.builder
      com.pulumi.azurenative.datashare.DatashareFunctions.getKustoClusterDataSetMapping(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a DataSetMapping in a shareSubscription
     * 
     * Uses Azure REST API version 2021-08-01.
     */
    inline def getKustoClusterDataSetMappingPlain(args: Endofunction[com.pulumi.azurenative.datashare.inputs.GetKustoClusterDataSetMappingPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.datashare.outputs.GetKustoClusterDataSetMappingResult] =
      val argsBuilder = com.pulumi.azurenative.datashare.inputs.GetKustoClusterDataSetMappingPlainArgs.builder
      com.pulumi.azurenative.datashare.DatashareFunctions.getKustoClusterDataSetMappingPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a DataSet in a share
     * 
     * Uses Azure REST API version 2021-08-01.
     */
    inline def getKustoDatabaseDataSet(args: Endofunction[com.pulumi.azurenative.datashare.inputs.GetKustoDatabaseDataSetArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.datashare.outputs.GetKustoDatabaseDataSetResult] =
      val argsBuilder = com.pulumi.azurenative.datashare.inputs.GetKustoDatabaseDataSetArgs.builder
      com.pulumi.azurenative.datashare.DatashareFunctions.getKustoDatabaseDataSet(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a DataSet in a share
     * 
     * Uses Azure REST API version 2021-08-01.
     */
    inline def getKustoDatabaseDataSetPlain(args: Endofunction[com.pulumi.azurenative.datashare.inputs.GetKustoDatabaseDataSetPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.datashare.outputs.GetKustoDatabaseDataSetResult] =
      val argsBuilder = com.pulumi.azurenative.datashare.inputs.GetKustoDatabaseDataSetPlainArgs.builder
      com.pulumi.azurenative.datashare.DatashareFunctions.getKustoDatabaseDataSetPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a DataSetMapping in a shareSubscription
     * 
     * Uses Azure REST API version 2021-08-01.
     */
    inline def getKustoDatabaseDataSetMapping(args: Endofunction[com.pulumi.azurenative.datashare.inputs.GetKustoDatabaseDataSetMappingArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.datashare.outputs.GetKustoDatabaseDataSetMappingResult] =
      val argsBuilder = com.pulumi.azurenative.datashare.inputs.GetKustoDatabaseDataSetMappingArgs.builder
      com.pulumi.azurenative.datashare.DatashareFunctions.getKustoDatabaseDataSetMapping(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a DataSetMapping in a shareSubscription
     * 
     * Uses Azure REST API version 2021-08-01.
     */
    inline def getKustoDatabaseDataSetMappingPlain(args: Endofunction[com.pulumi.azurenative.datashare.inputs.GetKustoDatabaseDataSetMappingPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.datashare.outputs.GetKustoDatabaseDataSetMappingResult] =
      val argsBuilder = com.pulumi.azurenative.datashare.inputs.GetKustoDatabaseDataSetMappingPlainArgs.builder
      com.pulumi.azurenative.datashare.DatashareFunctions.getKustoDatabaseDataSetMappingPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a DataSet in a share
     * 
     * Uses Azure REST API version 2021-08-01.
     */
    inline def getKustoTableDataSet(args: Endofunction[com.pulumi.azurenative.datashare.inputs.GetKustoTableDataSetArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.datashare.outputs.GetKustoTableDataSetResult] =
      val argsBuilder = com.pulumi.azurenative.datashare.inputs.GetKustoTableDataSetArgs.builder
      com.pulumi.azurenative.datashare.DatashareFunctions.getKustoTableDataSet(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a DataSet in a share
     * 
     * Uses Azure REST API version 2021-08-01.
     */
    inline def getKustoTableDataSetPlain(args: Endofunction[com.pulumi.azurenative.datashare.inputs.GetKustoTableDataSetPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.datashare.outputs.GetKustoTableDataSetResult] =
      val argsBuilder = com.pulumi.azurenative.datashare.inputs.GetKustoTableDataSetPlainArgs.builder
      com.pulumi.azurenative.datashare.DatashareFunctions.getKustoTableDataSetPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a DataSetMapping in a shareSubscription
     * 
     * Uses Azure REST API version 2021-08-01.
     */
    inline def getKustoTableDataSetMapping(args: Endofunction[com.pulumi.azurenative.datashare.inputs.GetKustoTableDataSetMappingArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.datashare.outputs.GetKustoTableDataSetMappingResult] =
      val argsBuilder = com.pulumi.azurenative.datashare.inputs.GetKustoTableDataSetMappingArgs.builder
      com.pulumi.azurenative.datashare.DatashareFunctions.getKustoTableDataSetMapping(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a DataSetMapping in a shareSubscription
     * 
     * Uses Azure REST API version 2021-08-01.
     */
    inline def getKustoTableDataSetMappingPlain(args: Endofunction[com.pulumi.azurenative.datashare.inputs.GetKustoTableDataSetMappingPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.datashare.outputs.GetKustoTableDataSetMappingResult] =
      val argsBuilder = com.pulumi.azurenative.datashare.inputs.GetKustoTableDataSetMappingPlainArgs.builder
      com.pulumi.azurenative.datashare.DatashareFunctions.getKustoTableDataSetMappingPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a synchronizationSetting in a share
     * 
     * Uses Azure REST API version 2021-08-01.
     */
    inline def getScheduledSynchronizationSetting(args: Endofunction[com.pulumi.azurenative.datashare.inputs.GetScheduledSynchronizationSettingArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.datashare.outputs.GetScheduledSynchronizationSettingResult] =
      val argsBuilder = com.pulumi.azurenative.datashare.inputs.GetScheduledSynchronizationSettingArgs.builder
      com.pulumi.azurenative.datashare.DatashareFunctions.getScheduledSynchronizationSetting(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a synchronizationSetting in a share
     * 
     * Uses Azure REST API version 2021-08-01.
     */
    inline def getScheduledSynchronizationSettingPlain(args: Endofunction[com.pulumi.azurenative.datashare.inputs.GetScheduledSynchronizationSettingPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.datashare.outputs.GetScheduledSynchronizationSettingResult] =
      val argsBuilder = com.pulumi.azurenative.datashare.inputs.GetScheduledSynchronizationSettingPlainArgs.builder
      com.pulumi.azurenative.datashare.DatashareFunctions.getScheduledSynchronizationSettingPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a Trigger in a shareSubscription
     * 
     * Uses Azure REST API version 2021-08-01.
     */
    inline def getScheduledTrigger(args: Endofunction[com.pulumi.azurenative.datashare.inputs.GetScheduledTriggerArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.datashare.outputs.GetScheduledTriggerResult] =
      val argsBuilder = com.pulumi.azurenative.datashare.inputs.GetScheduledTriggerArgs.builder
      com.pulumi.azurenative.datashare.DatashareFunctions.getScheduledTrigger(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a Trigger in a shareSubscription
     * 
     * Uses Azure REST API version 2021-08-01.
     */
    inline def getScheduledTriggerPlain(args: Endofunction[com.pulumi.azurenative.datashare.inputs.GetScheduledTriggerPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.datashare.outputs.GetScheduledTriggerResult] =
      val argsBuilder = com.pulumi.azurenative.datashare.inputs.GetScheduledTriggerPlainArgs.builder
      com.pulumi.azurenative.datashare.DatashareFunctions.getScheduledTriggerPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a share
     * 
     * Uses Azure REST API version 2021-08-01.
     */
    inline def getShare(args: Endofunction[com.pulumi.azurenative.datashare.inputs.GetShareArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.datashare.outputs.GetShareResult] =
      val argsBuilder = com.pulumi.azurenative.datashare.inputs.GetShareArgs.builder
      com.pulumi.azurenative.datashare.DatashareFunctions.getShare(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a share
     * 
     * Uses Azure REST API version 2021-08-01.
     */
    inline def getSharePlain(args: Endofunction[com.pulumi.azurenative.datashare.inputs.GetSharePlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.datashare.outputs.GetShareResult] =
      val argsBuilder = com.pulumi.azurenative.datashare.inputs.GetSharePlainArgs.builder
      com.pulumi.azurenative.datashare.DatashareFunctions.getSharePlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a shareSubscription in an account
     * 
     * Uses Azure REST API version 2021-08-01.
     */
    inline def getShareSubscription(args: Endofunction[com.pulumi.azurenative.datashare.inputs.GetShareSubscriptionArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.datashare.outputs.GetShareSubscriptionResult] =
      val argsBuilder = com.pulumi.azurenative.datashare.inputs.GetShareSubscriptionArgs.builder
      com.pulumi.azurenative.datashare.DatashareFunctions.getShareSubscription(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a shareSubscription in an account
     * 
     * Uses Azure REST API version 2021-08-01.
     */
    inline def getShareSubscriptionPlain(args: Endofunction[com.pulumi.azurenative.datashare.inputs.GetShareSubscriptionPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.datashare.outputs.GetShareSubscriptionResult] =
      val argsBuilder = com.pulumi.azurenative.datashare.inputs.GetShareSubscriptionPlainArgs.builder
      com.pulumi.azurenative.datashare.DatashareFunctions.getShareSubscriptionPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a DataSet in a share
     * 
     * Uses Azure REST API version 2021-08-01.
     */
    inline def getSqlDBTableDataSet(args: Endofunction[com.pulumi.azurenative.datashare.inputs.GetSqlDBTableDataSetArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.datashare.outputs.GetSqlDBTableDataSetResult] =
      val argsBuilder = com.pulumi.azurenative.datashare.inputs.GetSqlDBTableDataSetArgs.builder
      com.pulumi.azurenative.datashare.DatashareFunctions.getSqlDBTableDataSet(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a DataSet in a share
     * 
     * Uses Azure REST API version 2021-08-01.
     */
    inline def getSqlDBTableDataSetPlain(args: Endofunction[com.pulumi.azurenative.datashare.inputs.GetSqlDBTableDataSetPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.datashare.outputs.GetSqlDBTableDataSetResult] =
      val argsBuilder = com.pulumi.azurenative.datashare.inputs.GetSqlDBTableDataSetPlainArgs.builder
      com.pulumi.azurenative.datashare.DatashareFunctions.getSqlDBTableDataSetPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a DataSetMapping in a shareSubscription
     * 
     * Uses Azure REST API version 2021-08-01.
     */
    inline def getSqlDBTableDataSetMapping(args: Endofunction[com.pulumi.azurenative.datashare.inputs.GetSqlDBTableDataSetMappingArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.datashare.outputs.GetSqlDBTableDataSetMappingResult] =
      val argsBuilder = com.pulumi.azurenative.datashare.inputs.GetSqlDBTableDataSetMappingArgs.builder
      com.pulumi.azurenative.datashare.DatashareFunctions.getSqlDBTableDataSetMapping(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a DataSetMapping in a shareSubscription
     * 
     * Uses Azure REST API version 2021-08-01.
     */
    inline def getSqlDBTableDataSetMappingPlain(args: Endofunction[com.pulumi.azurenative.datashare.inputs.GetSqlDBTableDataSetMappingPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.datashare.outputs.GetSqlDBTableDataSetMappingResult] =
      val argsBuilder = com.pulumi.azurenative.datashare.inputs.GetSqlDBTableDataSetMappingPlainArgs.builder
      com.pulumi.azurenative.datashare.DatashareFunctions.getSqlDBTableDataSetMappingPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a DataSet in a share
     * 
     * Uses Azure REST API version 2021-08-01.
     */
    inline def getSqlDWTableDataSet(args: Endofunction[com.pulumi.azurenative.datashare.inputs.GetSqlDWTableDataSetArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.datashare.outputs.GetSqlDWTableDataSetResult] =
      val argsBuilder = com.pulumi.azurenative.datashare.inputs.GetSqlDWTableDataSetArgs.builder
      com.pulumi.azurenative.datashare.DatashareFunctions.getSqlDWTableDataSet(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a DataSet in a share
     * 
     * Uses Azure REST API version 2021-08-01.
     */
    inline def getSqlDWTableDataSetPlain(args: Endofunction[com.pulumi.azurenative.datashare.inputs.GetSqlDWTableDataSetPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.datashare.outputs.GetSqlDWTableDataSetResult] =
      val argsBuilder = com.pulumi.azurenative.datashare.inputs.GetSqlDWTableDataSetPlainArgs.builder
      com.pulumi.azurenative.datashare.DatashareFunctions.getSqlDWTableDataSetPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a DataSetMapping in a shareSubscription
     * 
     * Uses Azure REST API version 2021-08-01.
     */
    inline def getSqlDWTableDataSetMapping(args: Endofunction[com.pulumi.azurenative.datashare.inputs.GetSqlDWTableDataSetMappingArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.datashare.outputs.GetSqlDWTableDataSetMappingResult] =
      val argsBuilder = com.pulumi.azurenative.datashare.inputs.GetSqlDWTableDataSetMappingArgs.builder
      com.pulumi.azurenative.datashare.DatashareFunctions.getSqlDWTableDataSetMapping(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a DataSetMapping in a shareSubscription
     * 
     * Uses Azure REST API version 2021-08-01.
     */
    inline def getSqlDWTableDataSetMappingPlain(args: Endofunction[com.pulumi.azurenative.datashare.inputs.GetSqlDWTableDataSetMappingPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.datashare.outputs.GetSqlDWTableDataSetMappingResult] =
      val argsBuilder = com.pulumi.azurenative.datashare.inputs.GetSqlDWTableDataSetMappingPlainArgs.builder
      com.pulumi.azurenative.datashare.DatashareFunctions.getSqlDWTableDataSetMappingPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a DataSet in a share
     * 
     * Uses Azure REST API version 2021-08-01.
     */
    inline def getSynapseWorkspaceSqlPoolTableDataSet(args: Endofunction[com.pulumi.azurenative.datashare.inputs.GetSynapseWorkspaceSqlPoolTableDataSetArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.datashare.outputs.GetSynapseWorkspaceSqlPoolTableDataSetResult] =
      val argsBuilder = com.pulumi.azurenative.datashare.inputs.GetSynapseWorkspaceSqlPoolTableDataSetArgs.builder
      com.pulumi.azurenative.datashare.DatashareFunctions.getSynapseWorkspaceSqlPoolTableDataSet(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a DataSet in a share
     * 
     * Uses Azure REST API version 2021-08-01.
     */
    inline def getSynapseWorkspaceSqlPoolTableDataSetPlain(args: Endofunction[com.pulumi.azurenative.datashare.inputs.GetSynapseWorkspaceSqlPoolTableDataSetPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.datashare.outputs.GetSynapseWorkspaceSqlPoolTableDataSetResult] =
      val argsBuilder = com.pulumi.azurenative.datashare.inputs.GetSynapseWorkspaceSqlPoolTableDataSetPlainArgs.builder
      com.pulumi.azurenative.datashare.DatashareFunctions.getSynapseWorkspaceSqlPoolTableDataSetPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get a DataSetMapping in a shareSubscription
     * 
     * Uses Azure REST API version 2021-08-01.
     */
    inline def getSynapseWorkspaceSqlPoolTableDataSetMapping(args: Endofunction[com.pulumi.azurenative.datashare.inputs.GetSynapseWorkspaceSqlPoolTableDataSetMappingArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.datashare.outputs.GetSynapseWorkspaceSqlPoolTableDataSetMappingResult] =
      val argsBuilder = com.pulumi.azurenative.datashare.inputs.GetSynapseWorkspaceSqlPoolTableDataSetMappingArgs.builder
      com.pulumi.azurenative.datashare.DatashareFunctions.getSynapseWorkspaceSqlPoolTableDataSetMapping(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get a DataSetMapping in a shareSubscription
     * 
     * Uses Azure REST API version 2021-08-01.
     */
    inline def getSynapseWorkspaceSqlPoolTableDataSetMappingPlain(args: Endofunction[com.pulumi.azurenative.datashare.inputs.GetSynapseWorkspaceSqlPoolTableDataSetMappingPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.datashare.outputs.GetSynapseWorkspaceSqlPoolTableDataSetMappingResult] =
      val argsBuilder = com.pulumi.azurenative.datashare.inputs.GetSynapseWorkspaceSqlPoolTableDataSetMappingPlainArgs.builder
      com.pulumi.azurenative.datashare.DatashareFunctions.getSynapseWorkspaceSqlPoolTableDataSetMappingPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * Get synchronization settings set on a share
     * 
     * Uses Azure REST API version 2021-08-01.
     */
    inline def listShareSubscriptionSourceShareSynchronizationSettings(args: Endofunction[com.pulumi.azurenative.datashare.inputs.ListShareSubscriptionSourceShareSynchronizationSettingsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.datashare.outputs.ListShareSubscriptionSourceShareSynchronizationSettingsResult] =
      val argsBuilder = com.pulumi.azurenative.datashare.inputs.ListShareSubscriptionSourceShareSynchronizationSettingsArgs.builder
      com.pulumi.azurenative.datashare.DatashareFunctions.listShareSubscriptionSourceShareSynchronizationSettings(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * Get synchronization settings set on a share
     * 
     * Uses Azure REST API version 2021-08-01.
     */
    inline def listShareSubscriptionSourceShareSynchronizationSettingsPlain(args: Endofunction[com.pulumi.azurenative.datashare.inputs.ListShareSubscriptionSourceShareSynchronizationSettingsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.datashare.outputs.ListShareSubscriptionSourceShareSynchronizationSettingsResult] =
      val argsBuilder = com.pulumi.azurenative.datashare.inputs.ListShareSubscriptionSourceShareSynchronizationSettingsPlainArgs.builder
      com.pulumi.azurenative.datashare.DatashareFunctions.listShareSubscriptionSourceShareSynchronizationSettingsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * List synchronization details
     * 
     * Uses Azure REST API version 2021-08-01.
     */
    inline def listShareSubscriptionSynchronizationDetails(args: Endofunction[com.pulumi.azurenative.datashare.inputs.ListShareSubscriptionSynchronizationDetailsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.datashare.outputs.ListShareSubscriptionSynchronizationDetailsResult] =
      val argsBuilder = com.pulumi.azurenative.datashare.inputs.ListShareSubscriptionSynchronizationDetailsArgs.builder
      com.pulumi.azurenative.datashare.DatashareFunctions.listShareSubscriptionSynchronizationDetails(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * List synchronization details
     * 
     * Uses Azure REST API version 2021-08-01.
     */
    inline def listShareSubscriptionSynchronizationDetailsPlain(args: Endofunction[com.pulumi.azurenative.datashare.inputs.ListShareSubscriptionSynchronizationDetailsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.datashare.outputs.ListShareSubscriptionSynchronizationDetailsResult] =
      val argsBuilder = com.pulumi.azurenative.datashare.inputs.ListShareSubscriptionSynchronizationDetailsPlainArgs.builder
      com.pulumi.azurenative.datashare.DatashareFunctions.listShareSubscriptionSynchronizationDetailsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * List synchronizations of a share subscription
     * 
     * Uses Azure REST API version 2021-08-01.
     */
    inline def listShareSubscriptionSynchronizations(args: Endofunction[com.pulumi.azurenative.datashare.inputs.ListShareSubscriptionSynchronizationsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.datashare.outputs.ListShareSubscriptionSynchronizationsResult] =
      val argsBuilder = com.pulumi.azurenative.datashare.inputs.ListShareSubscriptionSynchronizationsArgs.builder
      com.pulumi.azurenative.datashare.DatashareFunctions.listShareSubscriptionSynchronizations(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * List synchronizations of a share subscription
     * 
     * Uses Azure REST API version 2021-08-01.
     */
    inline def listShareSubscriptionSynchronizationsPlain(args: Endofunction[com.pulumi.azurenative.datashare.inputs.ListShareSubscriptionSynchronizationsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.datashare.outputs.ListShareSubscriptionSynchronizationsResult] =
      val argsBuilder = com.pulumi.azurenative.datashare.inputs.ListShareSubscriptionSynchronizationsPlainArgs.builder
      com.pulumi.azurenative.datashare.DatashareFunctions.listShareSubscriptionSynchronizationsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * List synchronization details
     * 
     * Uses Azure REST API version 2021-08-01.
     */
    inline def listShareSynchronizationDetails(args: Endofunction[com.pulumi.azurenative.datashare.inputs.ListShareSynchronizationDetailsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.datashare.outputs.ListShareSynchronizationDetailsResult] =
      val argsBuilder = com.pulumi.azurenative.datashare.inputs.ListShareSynchronizationDetailsArgs.builder
      com.pulumi.azurenative.datashare.DatashareFunctions.listShareSynchronizationDetails(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * List synchronization details
     * 
     * Uses Azure REST API version 2021-08-01.
     */
    inline def listShareSynchronizationDetailsPlain(args: Endofunction[com.pulumi.azurenative.datashare.inputs.ListShareSynchronizationDetailsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.datashare.outputs.ListShareSynchronizationDetailsResult] =
      val argsBuilder = com.pulumi.azurenative.datashare.inputs.ListShareSynchronizationDetailsPlainArgs.builder
      com.pulumi.azurenative.datashare.DatashareFunctions.listShareSynchronizationDetailsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

    /**
     * List synchronizations of a share
     * 
     * Uses Azure REST API version 2021-08-01.
     */
    inline def listShareSynchronizations(args: Endofunction[com.pulumi.azurenative.datashare.inputs.ListShareSynchronizationsArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOutputOptions.Builder] = identity):
        com.pulumi.core.Output[com.pulumi.azurenative.datashare.outputs.ListShareSynchronizationsResult] =
      val argsBuilder = com.pulumi.azurenative.datashare.inputs.ListShareSynchronizationsArgs.builder
      com.pulumi.azurenative.datashare.DatashareFunctions.listShareSynchronizations(args(argsBuilder).build,
          invokeOptions(InvokeOutputOptions.Builder()).build)

    /**
     * List synchronizations of a share
     * 
     * Uses Azure REST API version 2021-08-01.
     */
    inline def listShareSynchronizationsPlain(args: Endofunction[com.pulumi.azurenative.datashare.inputs.ListShareSynchronizationsPlainArgs.Builder] = identity,
        invokeOptions: Endofunction[InvokeOptions.Builder] = identity):
        java.util.concurrent.CompletableFuture[com.pulumi.azurenative.datashare.outputs.ListShareSynchronizationsResult] =
      val argsBuilder = com.pulumi.azurenative.datashare.inputs.ListShareSynchronizationsPlainArgs.builder
      com.pulumi.azurenative.datashare.DatashareFunctions.listShareSynchronizationsPlain(args(argsBuilder).build,
          invokeOptions(InvokeOptions.builder).build)

  /**
   * A Invitation data transfer object.
   * 
   * Uses Azure REST API version 2021-08-01. In version 2.x of the Azure Native provider, it used API version 2021-08-01.
   */
  inline def Invitation(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.datashare.InvitationArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.datashare.InvitationArgs.builder
    com.pulumi.azurenative.datashare.Invitation(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A kusto cluster data set.
   * 
   * Uses Azure REST API version 2021-08-01. In version 2.x of the Azure Native provider, it used API version 2021-08-01.
   */
  inline def KustoClusterDataSet(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.datashare.KustoClusterDataSetArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.datashare.KustoClusterDataSetArgs.builder
    com.pulumi.azurenative.datashare.KustoClusterDataSet(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Kusto cluster data set mapping
   * 
   * Uses Azure REST API version 2021-08-01. In version 2.x of the Azure Native provider, it used API version 2021-08-01.
   */
  inline def KustoClusterDataSetMapping(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.datashare.KustoClusterDataSetMappingArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.datashare.KustoClusterDataSetMappingArgs.builder
    com.pulumi.azurenative.datashare.KustoClusterDataSetMapping(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A kusto database data set.
   * 
   * Uses Azure REST API version 2021-08-01. In version 2.x of the Azure Native provider, it used API version 2021-08-01.
   */
  inline def KustoDatabaseDataSet(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.datashare.KustoDatabaseDataSetArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.datashare.KustoDatabaseDataSetArgs.builder
    com.pulumi.azurenative.datashare.KustoDatabaseDataSet(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Kusto database data set mapping
   * 
   * Uses Azure REST API version 2021-08-01. In version 2.x of the Azure Native provider, it used API version 2021-08-01.
   */
  inline def KustoDatabaseDataSetMapping(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.datashare.KustoDatabaseDataSetMappingArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.datashare.KustoDatabaseDataSetMappingArgs.builder
    com.pulumi.azurenative.datashare.KustoDatabaseDataSetMapping(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A kusto table data set.
   * 
   * Uses Azure REST API version 2021-08-01. In version 2.x of the Azure Native provider, it used API version 2021-08-01.
   */
  inline def KustoTableDataSet(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.datashare.KustoTableDataSetArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.datashare.KustoTableDataSetArgs.builder
    com.pulumi.azurenative.datashare.KustoTableDataSet(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Kusto database data set mapping
   * 
   * Uses Azure REST API version 2021-08-01. In version 2.x of the Azure Native provider, it used API version 2021-08-01.
   */
  inline def KustoTableDataSetMapping(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.datashare.KustoTableDataSetMappingArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.datashare.KustoTableDataSetMappingArgs.builder
    com.pulumi.azurenative.datashare.KustoTableDataSetMapping(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A type of synchronization setting based on schedule
   * 
   * Uses Azure REST API version 2021-08-01. In version 2.x of the Azure Native provider, it used API version 2021-08-01.
   */
  inline def ScheduledSynchronizationSetting(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.datashare.ScheduledSynchronizationSettingArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.datashare.ScheduledSynchronizationSettingArgs.builder
    com.pulumi.azurenative.datashare.ScheduledSynchronizationSetting(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A type of trigger based on schedule
   * 
   * Uses Azure REST API version 2021-08-01. In version 2.x of the Azure Native provider, it used API version 2021-08-01.
   */
  inline def ScheduledTrigger(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.datashare.ScheduledTriggerArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.datashare.ScheduledTriggerArgs.builder
    com.pulumi.azurenative.datashare.ScheduledTrigger(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A share data transfer object.
   * 
   * Uses Azure REST API version 2021-08-01. In version 2.x of the Azure Native provider, it used API version 2021-08-01.
   */
  inline def Share(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.datashare.ShareArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.datashare.ShareArgs.builder
    com.pulumi.azurenative.datashare.Share(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A share subscription data transfer object.
   * 
   * Uses Azure REST API version 2021-08-01. In version 2.x of the Azure Native provider, it used API version 2021-08-01.
   */
  inline def ShareSubscription(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.datashare.ShareSubscriptionArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.datashare.ShareSubscriptionArgs.builder
    com.pulumi.azurenative.datashare.ShareSubscription(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A SQL DB table data set.
   * 
   * Uses Azure REST API version 2021-08-01. In version 2.x of the Azure Native provider, it used API version 2021-08-01.
   */
  inline def SqlDBTableDataSet(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.datashare.SqlDBTableDataSetArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.datashare.SqlDBTableDataSetArgs.builder
    com.pulumi.azurenative.datashare.SqlDBTableDataSet(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A SQL DB Table data set mapping.
   * 
   * Uses Azure REST API version 2021-08-01. In version 2.x of the Azure Native provider, it used API version 2021-08-01.
   */
  inline def SqlDBTableDataSetMapping(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.datashare.SqlDBTableDataSetMappingArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.datashare.SqlDBTableDataSetMappingArgs.builder
    com.pulumi.azurenative.datashare.SqlDBTableDataSetMapping(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A SQL DW table data set.
   * 
   * Uses Azure REST API version 2021-08-01. In version 2.x of the Azure Native provider, it used API version 2021-08-01.
   */
  inline def SqlDWTableDataSet(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.datashare.SqlDWTableDataSetArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.datashare.SqlDWTableDataSetArgs.builder
    com.pulumi.azurenative.datashare.SqlDWTableDataSet(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A SQL DW Table data set mapping.
   * 
   * Uses Azure REST API version 2021-08-01. In version 2.x of the Azure Native provider, it used API version 2021-08-01.
   */
  inline def SqlDWTableDataSetMapping(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.datashare.SqlDWTableDataSetMappingArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.datashare.SqlDWTableDataSetMappingArgs.builder
    com.pulumi.azurenative.datashare.SqlDWTableDataSetMapping(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Synapse Workspace Sql Pool Table data set.
   * 
   * Uses Azure REST API version 2021-08-01. In version 2.x of the Azure Native provider, it used API version 2021-08-01.
   */
  inline def SynapseWorkspaceSqlPoolTableDataSet(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.datashare.SynapseWorkspaceSqlPoolTableDataSetArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.datashare.SynapseWorkspaceSqlPoolTableDataSetArgs.builder
    com.pulumi.azurenative.datashare.SynapseWorkspaceSqlPoolTableDataSet(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)

  /**
   * A Synapse Workspace Sql Pool Table data set mapping
   * 
   * Uses Azure REST API version 2021-08-01. In version 2.x of the Azure Native provider, it used API version 2021-08-01.
   */
  inline def SynapseWorkspaceSqlPoolTableDataSetMapping(name: String, resourceOptions: Endofunction[CustomResourceOptions.Builder] = identity)
      (args: Endofunction[com.pulumi.azurenative.datashare.SynapseWorkspaceSqlPoolTableDataSetMappingArgs.Builder] = identity)(using conf: KoPulumiConf) =
    val argsBuilder = com.pulumi.azurenative.datashare.SynapseWorkspaceSqlPoolTableDataSetMappingArgs.builder
    com.pulumi.azurenative.datashare.SynapseWorkspaceSqlPoolTableDataSetMapping(name,
        args(argsBuilder).build,
        resourceOptions(conf.customResourceOptionsBuilder).build)
