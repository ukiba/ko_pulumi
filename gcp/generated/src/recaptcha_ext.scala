package org.ukiba.ko_pulumi
package gcp

object recaptcha_ext:
  extension (builder: com.pulumi.gcp.recaptcha.EnterpriseKeyArgs.Builder)
    /**
     * @param androidSettings Settings for keys that can be used by Android apps.
     * @return builder
     */
    inline def androidSettings(args: Endofunction[com.pulumi.gcp.recaptcha.inputs.EnterpriseKeyAndroidSettingsArgs.Builder]):
        com.pulumi.gcp.recaptcha.EnterpriseKeyArgs.Builder =
      val argsBuilder = com.pulumi.gcp.recaptcha.inputs.EnterpriseKeyAndroidSettingsArgs.builder
      builder.androidSettings(args(argsBuilder).build)

    /**
     * @param expressSettings Settings for keys that can be used by reCAPTCHA Express.
     * @return builder
     */
    inline def expressSettings(args: Endofunction[com.pulumi.gcp.recaptcha.inputs.EnterpriseKeyExpressSettingsArgs.Builder]):
        com.pulumi.gcp.recaptcha.EnterpriseKeyArgs.Builder =
      val argsBuilder = com.pulumi.gcp.recaptcha.inputs.EnterpriseKeyExpressSettingsArgs.builder
      builder.expressSettings(args(argsBuilder).build)

    /**
     * @param iosSettings Settings for keys that can be used by iOS apps.
     * @return builder
     */
    inline def iosSettings(args: Endofunction[com.pulumi.gcp.recaptcha.inputs.EnterpriseKeyIosSettingsArgs.Builder]):
        com.pulumi.gcp.recaptcha.EnterpriseKeyArgs.Builder =
      val argsBuilder = com.pulumi.gcp.recaptcha.inputs.EnterpriseKeyIosSettingsArgs.builder
      builder.iosSettings(args(argsBuilder).build)

    /**
     * @param testingOptions Options for user acceptance testing.
     * @return builder
     */
    inline def testingOptions(args: Endofunction[com.pulumi.gcp.recaptcha.inputs.EnterpriseKeyTestingOptionsArgs.Builder]):
        com.pulumi.gcp.recaptcha.EnterpriseKeyArgs.Builder =
      val argsBuilder = com.pulumi.gcp.recaptcha.inputs.EnterpriseKeyTestingOptionsArgs.builder
      builder.testingOptions(args(argsBuilder).build)

    /**
     * @param universalSettings Settings for keys that can be used by universal frontend integrations.
     * @return builder
     */
    inline def universalSettings(args: Endofunction[com.pulumi.gcp.recaptcha.inputs.EnterpriseKeyUniversalSettingsArgs.Builder]):
        com.pulumi.gcp.recaptcha.EnterpriseKeyArgs.Builder =
      val argsBuilder = com.pulumi.gcp.recaptcha.inputs.EnterpriseKeyUniversalSettingsArgs.builder
      builder.universalSettings(args(argsBuilder).build)

    /**
     * @param wafSettings Settings specific to keys that can be used for WAF (Web Application Firewall).
     * @return builder
     */
    inline def wafSettings(args: Endofunction[com.pulumi.gcp.recaptcha.inputs.EnterpriseKeyWafSettingsArgs.Builder]):
        com.pulumi.gcp.recaptcha.EnterpriseKeyArgs.Builder =
      val argsBuilder = com.pulumi.gcp.recaptcha.inputs.EnterpriseKeyWafSettingsArgs.builder
      builder.wafSettings(args(argsBuilder).build)

    /**
     * @param webSettings Settings for keys that can be used by websites.
     * @return builder
     */
    inline def webSettings(args: Endofunction[com.pulumi.gcp.recaptcha.inputs.EnterpriseKeyWebSettingsArgs.Builder]):
        com.pulumi.gcp.recaptcha.EnterpriseKeyArgs.Builder =
      val argsBuilder = com.pulumi.gcp.recaptcha.inputs.EnterpriseKeyWebSettingsArgs.builder
      builder.webSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.recaptcha.inputs.EnterpriseKeyState.Builder)
    /**
     * @param androidSettings Settings for keys that can be used by Android apps.
     * @return builder
     */
    inline def androidSettings(args: Endofunction[com.pulumi.gcp.recaptcha.inputs.EnterpriseKeyAndroidSettingsArgs.Builder]):
        com.pulumi.gcp.recaptcha.inputs.EnterpriseKeyState.Builder =
      val argsBuilder = com.pulumi.gcp.recaptcha.inputs.EnterpriseKeyAndroidSettingsArgs.builder
      builder.androidSettings(args(argsBuilder).build)

    /**
     * @param expressSettings Settings for keys that can be used by reCAPTCHA Express.
     * @return builder
     */
    inline def expressSettings(args: Endofunction[com.pulumi.gcp.recaptcha.inputs.EnterpriseKeyExpressSettingsArgs.Builder]):
        com.pulumi.gcp.recaptcha.inputs.EnterpriseKeyState.Builder =
      val argsBuilder = com.pulumi.gcp.recaptcha.inputs.EnterpriseKeyExpressSettingsArgs.builder
      builder.expressSettings(args(argsBuilder).build)

    /**
     * @param iosSettings Settings for keys that can be used by iOS apps.
     * @return builder
     */
    inline def iosSettings(args: Endofunction[com.pulumi.gcp.recaptcha.inputs.EnterpriseKeyIosSettingsArgs.Builder]):
        com.pulumi.gcp.recaptcha.inputs.EnterpriseKeyState.Builder =
      val argsBuilder = com.pulumi.gcp.recaptcha.inputs.EnterpriseKeyIosSettingsArgs.builder
      builder.iosSettings(args(argsBuilder).build)

    /**
     * @param testingOptions Options for user acceptance testing.
     * @return builder
     */
    inline def testingOptions(args: Endofunction[com.pulumi.gcp.recaptcha.inputs.EnterpriseKeyTestingOptionsArgs.Builder]):
        com.pulumi.gcp.recaptcha.inputs.EnterpriseKeyState.Builder =
      val argsBuilder = com.pulumi.gcp.recaptcha.inputs.EnterpriseKeyTestingOptionsArgs.builder
      builder.testingOptions(args(argsBuilder).build)

    /**
     * @param universalSettings Settings for keys that can be used by universal frontend integrations.
     * @return builder
     */
    inline def universalSettings(args: Endofunction[com.pulumi.gcp.recaptcha.inputs.EnterpriseKeyUniversalSettingsArgs.Builder]):
        com.pulumi.gcp.recaptcha.inputs.EnterpriseKeyState.Builder =
      val argsBuilder = com.pulumi.gcp.recaptcha.inputs.EnterpriseKeyUniversalSettingsArgs.builder
      builder.universalSettings(args(argsBuilder).build)

    /**
     * @param wafSettings Settings specific to keys that can be used for WAF (Web Application Firewall).
     * @return builder
     */
    inline def wafSettings(args: Endofunction[com.pulumi.gcp.recaptcha.inputs.EnterpriseKeyWafSettingsArgs.Builder]):
        com.pulumi.gcp.recaptcha.inputs.EnterpriseKeyState.Builder =
      val argsBuilder = com.pulumi.gcp.recaptcha.inputs.EnterpriseKeyWafSettingsArgs.builder
      builder.wafSettings(args(argsBuilder).build)

    /**
     * @param webSettings Settings for keys that can be used by websites.
     * @return builder
     */
    inline def webSettings(args: Endofunction[com.pulumi.gcp.recaptcha.inputs.EnterpriseKeyWebSettingsArgs.Builder]):
        com.pulumi.gcp.recaptcha.inputs.EnterpriseKeyState.Builder =
      val argsBuilder = com.pulumi.gcp.recaptcha.inputs.EnterpriseKeyWebSettingsArgs.builder
      builder.webSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.recaptcha.inputs.EnterpriseKeyWebSettingsArgs.Builder)
    /**
     * @param challengeSettings Settings for POLICY_BASED_CHALLENGE keys to control when a challenge is triggered.
     * Structure is documented below.
     * @return builder
     */
    inline def challengeSettings(args: Endofunction[com.pulumi.gcp.recaptcha.inputs.EnterpriseKeyWebSettingsChallengeSettingsArgs.Builder]):
        com.pulumi.gcp.recaptcha.inputs.EnterpriseKeyWebSettingsArgs.Builder =
      val argsBuilder = com.pulumi.gcp.recaptcha.inputs.EnterpriseKeyWebSettingsChallengeSettingsArgs.builder
      builder.challengeSettings(args(argsBuilder).build)

  extension (builder: com.pulumi.gcp.recaptcha.inputs.EnterpriseKeyWebSettingsChallengeSettingsArgs.Builder)
    /**
     * @param actionSettings The action to score threshold map. The action name should be the same as the action name passed in the `data-action` attribute. Action names are case-insensitive.
     * Structure is documented below.
     * @return builder
     */
    inline def actionSettings(args: Endofunction[com.pulumi.gcp.recaptcha.inputs.EnterpriseKeyWebSettingsChallengeSettingsActionSettingArgs.Builder]*):
        com.pulumi.gcp.recaptcha.inputs.EnterpriseKeyWebSettingsChallengeSettingsArgs.Builder =
      def argsBuilder = com.pulumi.gcp.recaptcha.inputs.EnterpriseKeyWebSettingsChallengeSettingsActionSettingArgs.builder
      builder.actionSettings(args.map(_(argsBuilder).build)*)

    /**
     * @param defaultSettings Defines when a challenge is triggered by default.
     * Structure is documented below.
     * @return builder
     */
    inline def defaultSettings(args: Endofunction[com.pulumi.gcp.recaptcha.inputs.EnterpriseKeyWebSettingsChallengeSettingsDefaultSettingsArgs.Builder]):
        com.pulumi.gcp.recaptcha.inputs.EnterpriseKeyWebSettingsChallengeSettingsArgs.Builder =
      val argsBuilder = com.pulumi.gcp.recaptcha.inputs.EnterpriseKeyWebSettingsChallengeSettingsDefaultSettingsArgs.builder
      builder.defaultSettings(args(argsBuilder).build)
