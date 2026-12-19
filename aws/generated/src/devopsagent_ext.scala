package org.ukiba.ko_pulumi
package aws

object devopsagent_ext:
  extension (builder: com.pulumi.aws.devopsagent.AssetArgs.Builder)
    /**
     * @param content Content to upload. Exactly one block is required. See `content` Block below.
     * 
     * The following arguments are optional:
     * @return builder
     */
    inline def content(args: Endofunction[com.pulumi.aws.devopsagent.inputs.AssetContentArgs.Builder]):
        com.pulumi.aws.devopsagent.AssetArgs.Builder =
      val argsBuilder = com.pulumi.aws.devopsagent.inputs.AssetContentArgs.builder
      builder.content(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.devopsagent.AssetFileArgs.Builder)
    /**
     * @param content File content. Exactly one block is required. See `content` Block below.
     * @return builder
     */
    inline def content(args: Endofunction[com.pulumi.aws.devopsagent.inputs.AssetFileContentArgs.Builder]):
        com.pulumi.aws.devopsagent.AssetFileArgs.Builder =
      val argsBuilder = com.pulumi.aws.devopsagent.inputs.AssetFileContentArgs.builder
      builder.content(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.devopsagent.inputs.AssetContentArgs.Builder)
    /**
     * @param file Single file to add or replace. See `file` Block below.
     * @return builder
     */
    inline def file(args: Endofunction[com.pulumi.aws.devopsagent.inputs.AssetContentFileArgs.Builder]):
        com.pulumi.aws.devopsagent.inputs.AssetContentArgs.Builder =
      val argsBuilder = com.pulumi.aws.devopsagent.inputs.AssetContentFileArgs.builder
      builder.file(args(argsBuilder).build)

    /**
     * @param sourceUrl Source URL to import. See `sourceUrl` Block below.
     * @return builder
     */
    inline def sourceUrl(args: Endofunction[com.pulumi.aws.devopsagent.inputs.AssetContentSourceUrlArgs.Builder]):
        com.pulumi.aws.devopsagent.inputs.AssetContentArgs.Builder =
      val argsBuilder = com.pulumi.aws.devopsagent.inputs.AssetContentSourceUrlArgs.builder
      builder.sourceUrl(args(argsBuilder).build)

    /**
     * @param zip ZIP archive containing asset files. See `zip` Block below.
     * @return builder
     */
    inline def zip(args: Endofunction[com.pulumi.aws.devopsagent.inputs.AssetContentZipArgs.Builder]):
        com.pulumi.aws.devopsagent.inputs.AssetContentArgs.Builder =
      val argsBuilder = com.pulumi.aws.devopsagent.inputs.AssetContentZipArgs.builder
      builder.zip(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.devopsagent.inputs.AssetContentFileArgs.Builder)
    /**
     * @param body File content. See `body` Block below.
     * @return builder
     */
    inline def body(args: Endofunction[com.pulumi.aws.devopsagent.inputs.AssetContentFileBodyArgs.Builder]):
        com.pulumi.aws.devopsagent.inputs.AssetContentFileArgs.Builder =
      val argsBuilder = com.pulumi.aws.devopsagent.inputs.AssetContentFileBodyArgs.builder
      builder.body(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.devopsagent.inputs.AssetFileState.Builder)
    /**
     * @param content File content. Exactly one block is required. See `content` Block below.
     * @return builder
     */
    inline def content(args: Endofunction[com.pulumi.aws.devopsagent.inputs.AssetFileContentArgs.Builder]):
        com.pulumi.aws.devopsagent.inputs.AssetFileState.Builder =
      val argsBuilder = com.pulumi.aws.devopsagent.inputs.AssetFileContentArgs.builder
      builder.content(args(argsBuilder).build)

  extension (builder: com.pulumi.aws.devopsagent.inputs.AssetState.Builder)
    /**
     * @param content Content to upload. Exactly one block is required. See `content` Block below.
     * 
     * The following arguments are optional:
     * @return builder
     */
    inline def content(args: Endofunction[com.pulumi.aws.devopsagent.inputs.AssetContentArgs.Builder]):
        com.pulumi.aws.devopsagent.inputs.AssetState.Builder =
      val argsBuilder = com.pulumi.aws.devopsagent.inputs.AssetContentArgs.builder
      builder.content(args(argsBuilder).build)
