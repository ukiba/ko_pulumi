package org.ukiba.ko_pulumi
package azurenative

object appcomplianceautomation_ext:
  extension (builder: com.pulumi.azurenative.appcomplianceautomation.ReportArgs.Builder)
    /**
     * @param resources List of resource data.
     * @return builder
     */
    inline def resources(args: Endofunction[com.pulumi.azurenative.appcomplianceautomation.inputs.ResourceMetadataArgs.Builder]*):
        com.pulumi.azurenative.appcomplianceautomation.ReportArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.appcomplianceautomation.inputs.ResourceMetadataArgs.builder
      builder.resources(args.map(_(argsBuilder).build)*)

    /**
     * @param storageInfo The information of &#39;bring your own storage&#39; binding to the report
     * @return builder
     */
    inline def storageInfo(args: Endofunction[com.pulumi.azurenative.appcomplianceautomation.inputs.StorageInfoArgs.Builder]):
        com.pulumi.azurenative.appcomplianceautomation.ReportArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.appcomplianceautomation.inputs.StorageInfoArgs.builder
      builder.storageInfo(args(argsBuilder).build)

  extension (builder: com.pulumi.azurenative.appcomplianceautomation.ScopingConfigurationArgs.Builder)
    /**
     * @param answers List of scoping question answers.
     * @return builder
     */
    inline def answers(args: Endofunction[com.pulumi.azurenative.appcomplianceautomation.inputs.ScopingAnswerArgs.Builder]*):
        com.pulumi.azurenative.appcomplianceautomation.ScopingConfigurationArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.appcomplianceautomation.inputs.ScopingAnswerArgs.builder
      builder.answers(args.map(_(argsBuilder).build)*)
