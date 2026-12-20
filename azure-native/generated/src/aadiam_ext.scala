package org.ukiba.ko_pulumi
package azurenative

object aadiam_ext:
  extension (builder: com.pulumi.azurenative.aadiam.DiagnosticSettingArgs.Builder)
    /**
     * @param logs The list of logs settings.
     * @return builder
     */
    inline def logs(args: Endofunction[com.pulumi.azurenative.aadiam.inputs.LogSettingsArgs.Builder]*):
        com.pulumi.azurenative.aadiam.DiagnosticSettingArgs.Builder =
      def argsBuilder = com.pulumi.azurenative.aadiam.inputs.LogSettingsArgs.builder
      builder.logs(args.map(_(argsBuilder).build)*)

  extension (builder: com.pulumi.azurenative.aadiam.inputs.LogSettingsArgs.Builder)
    /**
     * @param retentionPolicy The retention policy for this log.
     * @return builder
     */
    inline def retentionPolicy(args: Endofunction[com.pulumi.azurenative.aadiam.inputs.RetentionPolicyArgs.Builder]):
        com.pulumi.azurenative.aadiam.inputs.LogSettingsArgs.Builder =
      val argsBuilder = com.pulumi.azurenative.aadiam.inputs.RetentionPolicyArgs.builder
      builder.retentionPolicy(args(argsBuilder).build)
